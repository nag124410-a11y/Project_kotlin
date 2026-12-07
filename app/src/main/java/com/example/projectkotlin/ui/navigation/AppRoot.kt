package com.example.projectkotlin.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.projectkotlin.ui.components.AppBottomBar
import com.example.projectkotlin.ui.components.BottomTab
import com.example.projectkotlin.ui.model.sampleFoundItems
import com.example.projectkotlin.ui.screens.AnnouncementsScreen
import com.example.projectkotlin.ui.screens.AssignmentDetailsScreen
import com.example.projectkotlin.ui.screens.AssignmentsScreen
import com.example.projectkotlin.ui.screens.BookDetailsScreen
import com.example.projectkotlin.ui.screens.ClaimItemScreen
import com.example.projectkotlin.ui.screens.EditProfileScreen
import com.example.projectkotlin.ui.screens.EventDetailsScreen
import com.example.projectkotlin.ui.screens.EventsScreen
import com.example.projectkotlin.ui.screens.GradeDetailsScreen
import com.example.projectkotlin.ui.screens.GradesScreen
import com.example.projectkotlin.ui.screens.HomeScreen
import com.example.projectkotlin.ui.screens.LectureDetailsScreen
import com.example.projectkotlin.ui.screens.LibraryScreen
import com.example.projectkotlin.ui.screens.LostAndFoundScreen
import com.example.projectkotlin.ui.screens.ProfileScreen
import com.example.projectkotlin.ui.screens.ReportItemScreen
import com.example.projectkotlin.ui.screens.ScheduleScreen
import com.example.projectkotlin.ui.theme.BackgroundColor
import com.example.projectkotlin.ui.viewmodel.AuthViewModel


@Composable
fun AppRoot(authViewModel: AuthViewModel, onLogout: () -> Unit) {
    var current by remember {
        mutableStateOf(BottomTab.entries.first { it.label == "الرئيسية" })
    }
    val stack = remember { mutableStateListOf<String>() }
    var reportIsLost by remember { mutableStateOf(true) }
    var claimItemId by remember { mutableStateOf("") }
    val page = stack.lastOrNull()

    fun open(name: String) { stack.add(name) }
    fun back() { if (stack.isNotEmpty()) stack.removeAt(stack.lastIndex) }

    BackHandler(enabled = stack.isNotEmpty()) { back() }
    LaunchedEffect(page) { authViewModel.clearError() }

    Scaffold(
        containerColor = BackgroundColor,
        bottomBar = {
            if (page == null || page in listOf("grades", "assignments", "announcements")) {
                AppBottomBar(selected = current, onSelect = {
                    stack.clear()
                    current = it
                })
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (page) {
                "grades" -> GradesScreen(onCourseClick = { open("gradeDetails") })
                "gradeDetails" -> GradeDetailsScreen(onBack = { back() })
                "assignments" -> AssignmentsScreen(onActionClick = { open("assignmentDetails") })
                "assignmentDetails" -> AssignmentDetailsScreen(onBack = { back() })
                "announcements" -> AnnouncementsScreen()
                "lectureDetails" -> LectureDetailsScreen(onBack = { back() })
                "bookDetails" -> BookDetailsScreen(onBack = { back() })
                "eventDetails" -> EventDetailsScreen(onBack = { back() })

                // ---- صفحات الحساب والمفقودات ----
                "editProfile" -> {
                    val user = authViewModel.currentUser
                    if (user != null) {
                        EditProfileScreen(
                            fullName = user.name,
                            email = user.email,
                            onBackClick = { back() },
                            onSave = { name, currentPassword, newPassword ->
                                authViewModel.updateProfile(name, currentPassword, newPassword) { back() }
                            },
                            errorMessage = authViewModel.errorMessage,
                            isLoading = authViewModel.isLoading
                        )
                    }
                }
                "lostAndFound" -> LostAndFoundScreen(
                    foundItems = sampleFoundItems,
                    myReports = emptyList(),
                    onBackClick = { back() },
                    onReportLostClick = { reportIsLost = true; open("reportItem") },
                    onReportFoundClick = { reportIsLost = false; open("reportItem") },
                    onClaimClick = { item -> claimItemId = item.id; open("claimItem") }
                )
                "reportItem" -> ReportItemScreen(
                    initialIsLost = reportIsLost,
                    onBackClick = { back() },
                    onSubmit = { back() } // Backend
                )
                "claimItem" -> {
                    val item = sampleFoundItems.firstOrNull { it.id == claimItemId }
                    if (item == null) {
                        LaunchedEffect(Unit) { back() }
                    } else {
                        ClaimItemScreen(
                            item = item,
                            onBackClick = { back() },
                            onSubmit = { _, _ -> back() }
                        )
                    }
                }

                else -> when (current.label) {
                    "الرئيسية" -> HomeScreen(
                        onGrades = { open("grades") },
                        onAssignments = { open("assignments") },
                        onAnnouncements = { open("announcements") },
                        onLecture = { open("lectureDetails") },
                        onLostAndFound = { open("lostAndFound") },
                        userName = authViewModel.currentUser?.name.orEmpty()
                    )
                    "الجدول" -> ScheduleScreen(onLectureClick = { open("lectureDetails") })
                    "المكتبة" -> LibraryScreen(
                        onBookClick = { open("bookDetails") },
                        onActionClick = { open("bookDetails") }
                    )
                    "الفعاليات" -> EventsScreen(onEventClick = { open("eventDetails") })
                    // تاب "حسابي"
                    else -> {
                        val user = authViewModel.currentUser
                        if (user != null) {
                            ProfileScreen(
                                name = user.name,
                                email = user.email,
                                universityId = user.universityId,
                                department = "علوم الحاسب", //  Backend
                                year = "الثالثة",
                                onEditAccountClick = { open("editProfile") },
                                onBooksClick = { current = BottomTab.entries.first { it.label == "المكتبة" } },
                                onEventsClick = { current = BottomTab.entries.first { it.label == "الفعاليات" } },
                                onReportsClick = { open("lostAndFound") },
                                onLogout = onLogout
                            )
                        }
                    }
                }
            }
        }
    }
}
