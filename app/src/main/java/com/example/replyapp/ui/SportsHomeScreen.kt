package com.example.replyapp.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.replyapp.model.Sport
import com.example.replyapp.ui.utils.ReplyNavigationType
import com.example.replyapp.ui.utils.SportsContentType

@Composable
fun SportsHomeScreen(
    navigationType: ReplyNavigationType,
    contentType: SportsContentType,
    sports: List<Sport>,
    selectedSport: Sport,
    isShowingListPage: Boolean,
    onSportCardClicked: (Sport) -> Unit,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (contentType) {
        SportsContentType.LIST_AND_DETAIL -> {
            BoxWithConstraints(
                modifier = modifier
                    .fillMaxSize()
                    .padding(12.dp)
            ) {
                val paneWidth = (maxWidth - 12.dp) / 2

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    when (navigationType) {
                        ReplyNavigationType.BOTTOM_NAVIGATION -> {
                            SportsList(
                                sports = sports,
                                onSportCardClicked = onSportCardClicked,
                                modifier = Modifier
                                    .width(paneWidth)
                                    .fillMaxHeight()
                            )
                        }

                        ReplyNavigationType.NAVIGATION_RAIL -> {
                            Row(
                                modifier = Modifier
                                    .width(paneWidth)
                                    .fillMaxHeight(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                NavigationRailBar()

                                SportsList(
                                    sports = sports,
                                    onSportCardClicked = onSportCardClicked,
                                    modifier = Modifier.fillMaxHeight()
                                )
                            }
                        }

                        ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER -> {
                            Row(
                                modifier = Modifier
                                    .width(paneWidth)
                                    .fillMaxHeight(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                PermanentDrawer()

                                SportsList(
                                    sports = sports,
                                    onSportCardClicked = onSportCardClicked,
                                    modifier = Modifier.fillMaxHeight()
                                )
                            }
                        }
                    }

                    SportsDetail(
                        selectedSport = selectedSport,
                        modifier = Modifier
                            .width(paneWidth)
                            .fillMaxHeight(),
                        showBackButton = false
                    )
                }
            }
        }

        SportsContentType.LIST_ONLY -> {
            if (isShowingListPage) {
                when (navigationType) {
                    ReplyNavigationType.BOTTOM_NAVIGATION -> {
                        SportsListScreen(
                            sports = sports,
                            onSportCardClicked = onSportCardClicked,
                            modifier = modifier.fillMaxSize()
                        )
                    }

                    ReplyNavigationType.NAVIGATION_RAIL -> {
                        Row(modifier = modifier.fillMaxSize()) {
                            NavigationRailBar()

                            SportsList(
                                sports = sports,
                                onSportCardClicked = onSportCardClicked,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }

                    ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER -> {
                        Row(modifier = modifier.fillMaxSize()) {
                            PermanentDrawer()

                            SportsList(
                                sports = sports,
                                onSportCardClicked = onSportCardClicked,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            } else {
                BackHandler(onBack = onBackPressed)

                SportsDetail(
                    selectedSport = selectedSport,
                    modifier = modifier.fillMaxSize(),
                    showBackButton = true,
                    onBackPressed = onBackPressed
                )
            }
        }
    }
}