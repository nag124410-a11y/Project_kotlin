package com.example.projectkotlin.data

import android.content.Context
import android.util.Base64
import org.json.JSONException
import org.json.JSONObject
import java.security.MessageDigest
import java.security.SecureRandom
import kotlin.collections.iterator


class LocalAuthRepository(context: Context) : AuthRepository {

    private val prefs = context.getSharedPreferences("unipath_auth", Context.MODE_PRIVATE)

    override fun register(
        name: String,
        email: String,
        universityId: String,
        password: String
    ): AuthResult {
        val key = normalize(email)
        val id = universityId.trim()
        val accounts = loadAccounts()

        if (accounts.has(key)) return AuthResult.Error("هذا البريد مسجّل بالفعل")
        for (existingKey in accounts.keys()) {
            if (accounts.getJSONObject(existingKey).optString("id") == id) {
                return AuthResult.Error("هذا الرقم الجامعي مسجّل بالفعل")
            }
        }

        val salt = newSalt()
        val account = JSONObject()
            .put("name", name.trim())
            .put("id", id)
            .put("salt", Base64.encodeToString(salt, Base64.NO_WRAP))
            .put("hash", Base64.encodeToString(digest(password, salt), Base64.NO_WRAP))

        accounts.put(key, account)
        saveAccounts(accounts)
        return AuthResult.Success(toUser(key, account))
    }

    override fun login(email: String, password: String): AuthResult {
        val key = normalize(email)
        val account = loadAccounts().optJSONObject(key)

        // نفس الرسالة للحالتين عشان ما نكشفش إن الإيميل موجود
        if (account == null || !passwordMatches(account, password)) {
            return AuthResult.Error(INVALID_LOGIN)
        }

        prefs.edit().putString(KEY_SESSION, key).apply()
        return AuthResult.Success(toUser(key, account))
    }

    override fun currentUser(): User? {
        val key = prefs.getString(KEY_SESSION, null) ?: return null
        val account = loadAccounts().optJSONObject(key) ?: return null
        return toUser(key, account)
    }

    override fun logout() {
        prefs.edit().remove(KEY_SESSION).apply()
    }

    override fun updateProfile(
        email: String,
        newName: String,
        currentPassword: String,
        newPassword: String
    ): AuthResult {
        val key = normalize(email)
        val accounts = loadAccounts()
        val account = accounts.optJSONObject(key) ?: return AuthResult.Error("الحساب غير موجود")

        if (newPassword.isNotEmpty()) {
            if (!passwordMatches(account, currentPassword)) {
                return AuthResult.Error("كلمة المرور الحالية غير صحيحة")
            }
            val salt = newSalt()
            account.put("salt", Base64.encodeToString(salt, Base64.NO_WRAP))
            account.put("hash", Base64.encodeToString(digest(newPassword, salt), Base64.NO_WRAP))
        }

        account.put("name", newName.trim())
        accounts.put(key, account)
        saveAccounts(accounts)
        return AuthResult.Success(toUser(key, account))
    }

    // ---------- helpers ----------

    private fun normalize(email: String) = email.trim().lowercase()

    private fun toUser(email: String, account: JSONObject) = User(
        name = account.optString("name"),
        email = email,
        universityId = account.optString("id")
    )

    private fun loadAccounts(): JSONObject = try {
        JSONObject(prefs.getString(KEY_ACCOUNTS, "{}") ?: "{}")
    } catch (e: JSONException) {
        JSONObject()
    }

    private fun saveAccounts(accounts: JSONObject) {
        prefs.edit().putString(KEY_ACCOUNTS, accounts.toString()).apply()
    }

    private fun newSalt(): ByteArray = ByteArray(16).also { SecureRandom().nextBytes(it) }

    private fun digest(password: String, salt: ByteArray): ByteArray {
        val md = MessageDigest.getInstance("SHA-256")
        md.update(salt)
        return md.digest(password.toByteArray(Charsets.UTF_8))
    }

    private fun passwordMatches(account: JSONObject, password: String): Boolean {
        val salt = Base64.decode(account.optString("salt"), Base64.NO_WRAP)
        val expected = Base64.decode(account.optString("hash"), Base64.NO_WRAP)
        return MessageDigest.isEqual(expected, digest(password, salt))
    }

    private companion object {
        const val KEY_ACCOUNTS = "accounts"
        const val KEY_SESSION = "session_email"
        const val INVALID_LOGIN = "البريد الجامعي أو كلمة المرور غير صحيحة"
    }
}