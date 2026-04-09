package com.example.replyapp.ui

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.replyapp.data.SportsDataProvider
import com.example.replyapp.model.Sport
import com.example.replyapp.ui.utils.ReplyNavigationType
import com.example.replyapp.ui.utils.SportsContentType

@Composable
fun SportsApp(
    windowSize: WindowWidthSizeClass
) {
    val sports = SportsDataProvider.getSportsData()

    val navigationType = when (windowSize) {
        WindowWidthSizeClass.Compact -> ReplyNavigationType.BOTTOM_NAVIGATION
        WindowWidthSizeClass.Medium -> ReplyNavigationType.NAVIGATION_RAIL
        WindowWidthSizeClass.Expanded -> ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER
        else -> ReplyNavigationType.BOTTOM_NAVIGATION
    }

    val contentType = when (windowSize) {
        WindowWidthSizeClass.Expanded -> SportsContentType.LIST_AND_DETAIL
        else -> SportsContentType.LIST_ONLY
    }

    var selectedSport by remember {
        mutableStateOf(sports.first())
    }

    var isShowingListPage by rememberSaveable {
        mutableStateOf(true)
    }

    SportsHomeScreen(
        navigationType = navigationType,
        contentType = contentType,
        sports = sports,
        selectedSport = selectedSport,
        isShowingListPage = isShowingListPage,
        onSportCardClicked = { sport: Sport ->
            selectedSport = sport
            isShowingListPage = false
        },
        onBackPressed = {
            isShowingListPage = true
        }
    )
}