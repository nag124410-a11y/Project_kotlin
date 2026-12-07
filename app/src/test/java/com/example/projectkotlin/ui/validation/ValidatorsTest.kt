package com.example.projectkotlin.ui.validation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class ValidatorsTest {

    @Test fun email_valid() = assertNull(Validators.universityEmail("ahmed@univ.edu.eg"))
    @Test fun email_valid_trimsSpaces() = assertNull(Validators.universityEmail("  ahmed@univ.edu.eg "))
    @Test fun email_empty() = assertNotNull(Validators.universityEmail(""))
    @Test fun email_badFormat() = assertNotNull(Validators.universityEmail("ahmed@@univ"))
    @Test fun email_anyDomain_isOk() = assertNull(Validators.universityEmail("ahmed@gmail.com"))
    @Test fun email_noAt() = assertNotNull(Validators.universityEmail("ahmed.univ.edu.eg"))
    @Test fun email_nothingAfterAt() = assertNotNull(Validators.universityEmail("ahmed@"))
    @Test fun email_withSpaces() = assertNotNull(Validators.universityEmail("ah med@univ.com"))

    @Test fun name_valid() = assertNull(Validators.fullName("محمد أحمد"))
    @Test fun name_oneWord() = assertNotNull(Validators.fullName("محمد"))
    @Test fun name_withDigits() = assertNotNull(Validators.fullName("محمد 123"))
    @Test fun name_empty() = assertNotNull(Validators.fullName("   "))

    @Test fun id_valid() = assertNull(Validators.universityId("20230142"))
    @Test fun id_letters() = assertNotNull(Validators.universityId("2023abc1"))
    @Test fun id_tooShort() = assertNotNull(Validators.universityId("123"))
    @Test fun id_tooLong() = assertNotNull(Validators.universityId("1234567890123"))

    @Test fun password_valid() = assertNull(Validators.newPassword("12345678"))
    @Test fun password_short() = assertNotNull(Validators.newPassword("1234567"))
    @Test fun password_empty() = assertNotNull(Validators.newPassword(""))

    @Test fun edit_noNewPassword_isOk() {
        assertNull(Validators.currentPasswordForChange("", ""))
        assertNull(Validators.optionalNewPassword("", ""))
    }

    @Test fun edit_newWithoutCurrent() =
        assertNotNull(Validators.currentPasswordForChange("", "12345678"))

    @Test fun edit_sameAsCurrent() =
        assertNotNull(Validators.optionalNewPassword("12345678", "12345678"))

    @Test fun edit_shortNew() =
        assertEquals(
            "كلمة المرور يجب ألا تقل عن 8 أحرف",
            Validators.optionalNewPassword("oldpass1", "123")
        )

    @Test fun code_valid() = assertNull(Validators.resetCode("123456"))
    @Test fun code_short() = assertNotNull(Validators.resetCode("123"))
    @Test fun code_letters() = assertNotNull(Validators.resetCode("12ab56"))
    @Test fun code_empty() = assertNotNull(Validators.resetCode(""))

    @Test fun confirm_match() = assertNull(Validators.confirmPassword("12345678", "12345678"))
    @Test fun confirm_mismatch() = assertNotNull(Validators.confirmPassword("12345678", "1234567"))
    @Test fun confirm_empty() = assertNotNull(Validators.confirmPassword("12345678", ""))
}
