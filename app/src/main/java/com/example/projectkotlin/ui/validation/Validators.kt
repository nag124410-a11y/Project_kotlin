package com.example.projectkotlin.ui.validation


object Validators {


    const val MIN_PASSWORD_LENGTH = 8
    const val MIN_ID_LENGTH = 6
    const val MAX_ID_LENGTH = 12

   
    private val EMAIL_REGEX = Regex("^[^@\\s]+@[^@\\s]+$")
    private val SPACES = Regex("\\s+")

    fun fullName(value: String): String? {
        val v = value.trim()
        return when {
            v.isEmpty() -> "اكتب اسمك الكامل"
            v.split(SPACES).size < 2 -> "اكتب الاسم الأول واسم العائلة على الأقل"
            !v.all {
                it.isLetter() || it.isWhitespace() ||
                        it.category == CharCategory.NON_SPACING_MARK // التشكيل
            } -> "الاسم يجب أن يحتوي على حروف فقط"
            else -> null
        }
    }

    fun universityEmail(value: String): String? {
        val v = value.trim()
        return when {
            v.isEmpty() -> "اكتب بريدك الجامعي"
            !EMAIL_REGEX.matches(v) -> "صيغة البريد غير صحيحة"
            else -> null
        }
    }

    fun universityId(value: String): String? {
        val v = value.trim()
        return when {
            v.isEmpty() -> "اكتب رقمك الجامعي"
            !v.all { it.isDigit() } -> "الرقم الجامعي أرقام فقط"
            v.length !in MIN_ID_LENGTH..MAX_ID_LENGTH ->
                "الرقم الجامعي من $MIN_ID_LENGTH إلى $MAX_ID_LENGTH رقماً"
            else -> null
        }
    }

    /** تسجيل الدخول: كفاية إنها مش فاضية (القواعد بتتطبق وقت الإنشاء) */
    fun loginPassword(value: String): String? =
        if (value.isEmpty()) "اكتب كلمة المرور" else null

    /** إنشاء حساب */
    fun newPassword(value: String): String? = when {
        value.isEmpty() -> "اكتب كلمة المرور"
        value.length < MIN_PASSWORD_LENGTH -> "كلمة المرور يجب ألا تقل عن $MIN_PASSWORD_LENGTH أحرف"
        else -> null
    }

    /** تعديل الحساب: كلمة المرور الحالية مطلوبة بس لو في كلمة جديدة */
    fun currentPasswordForChange(current: String, new: String): String? =
        if (new.isNotEmpty() && current.isEmpty()) "اكتب كلمة المرور الحالية لتغيير كلمة المرور" else null

    /** تعديل الحساب: الجديدة اختيارية */
    fun optionalNewPassword(current: String, new: String): String? = when {
        new.isEmpty() -> null
        new.length < MIN_PASSWORD_LENGTH -> "كلمة المرور يجب ألا تقل عن $MIN_PASSWORD_LENGTH أحرف"
        new == current -> "كلمة المرور الجديدة يجب أن تختلف عن الحالية"
        else -> null
    }

    const val RESET_CODE_LENGTH = 6

    /** كود إعادة التعيين (الخطوة 2) */
    fun resetCode(value: String): String? {
        val v = value.trim()
        return when {
            v.isEmpty() -> "اكتب الكود"
            !v.all { it.isDigit() } -> "الكود أرقام فقط"
            v.length != RESET_CODE_LENGTH -> "الكود مكوّن من $RESET_CODE_LENGTH أرقام"
            else -> null
        }
    }

    fun confirmPassword(password: String, confirm: String): String? = when {
        confirm.isEmpty() -> "أعد كتابة كلمة المرور"
        confirm != password -> "كلمتا المرور غير متطابقتين"
        else -> null
    }
}
