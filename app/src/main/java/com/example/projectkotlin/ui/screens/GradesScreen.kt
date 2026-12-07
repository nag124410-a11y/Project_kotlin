package com.example.projectkotlin.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectkotlin.ui.components.ScreenTitle
import com.example.projectkotlin.ui.theme.BorderColor
import com.example.projectkotlin.ui.theme.ChipBg
import com.example.projectkotlin.ui.theme.HintColor
import com.example.projectkotlin.ui.theme.ItemSpacing
import com.example.projectkotlin.ui.theme.PrimaryBlue
import com.example.projectkotlin.ui.theme.ScreenPadding
import com.example.projectkotlin.ui.theme.TextColor
import com.example.projectkotlin.ui.theme.WhiteColor


private data class CourseGrade(val code: String, val name: String, val letter: String, val percent: Int)

private val sampleCourses = listOf(
    CourseGrade("AI230", "الرؤية الحاسوبية", "B", 82),
    CourseGrade("AI201", "تعلم الآلة", "A-", 90),
    CourseGrade("CS231", "هياكل البيانات", "B+", 85),
    CourseGrade("IS220", "نظم قواعد البيانات", "A", 94),
    CourseGrade("MATH241", "التفاضل المتعدد", "C+", 76)
)

@Composable
fun GradesScreen(onCourseClick: () -> Unit = {}) {
    val average = sampleCourses.map { it.percent }.average().toInt()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = ScreenPadding)
    ) {
        ScreenTitle("الدرجات")

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = PrimaryBlue
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("المتوسط العام", fontSize = 14.sp, color = WhiteColor)
                    Spacer(Modifier.height(6.dp))
                    Text("$average%", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = WhiteColor)
                }
                Text("${sampleCourses.size} مواد", fontSize = 15.sp, color = WhiteColor)
            }
        }
        Spacer(Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(ItemSpacing),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(sampleCourses, key = { it.code }) { course ->
                CourseCard(course, onClick = onCourseClick)
            }
        }
    }
}

@Composable
private fun CourseCard(course: CourseGrade, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = WhiteColor,
        border = BorderStroke(1.dp, BorderColor)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(course.code, fontSize = 13.sp, color = PrimaryBlue)
                Spacer(Modifier.height(4.dp))
                Text(course.name, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = TextColor)
                Spacer(Modifier.height(4.dp))
                Text("${course.percent}%", fontSize = 14.sp, color = HintColor)
            }
            Spacer(Modifier.width(12.dp))
            Surface(shape = RoundedCornerShape(14.dp), color = ChipBg) {
                Text(
                    course.letter,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                )
            }
        }
    }
}
