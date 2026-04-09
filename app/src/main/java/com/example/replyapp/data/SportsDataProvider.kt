package com.example.replyapp.data

import com.example.replyapp.R
import com.example.replyapp.model.Sport

object SportsDataProvider {
    fun getSportsData(): List<Sport> {
        return listOf(
            Sport(
                id = 1,
                title = "Soccer",
                subtitle = "Team sport",
                description = "Played worldwide with 11 players.",
                imageRes = R.drawable.soccer
            ),
            Sport(
                id = 2,
                title = "Basketball",
                subtitle = "Indoor sport",
                description = "Fast-paced 5 player game.",
                imageRes = R.drawable.basketball
            ),
            Sport(
                id = 3,
                title = "Tennis",
                subtitle = "Racket sport",
                description = "Singles or doubles match play.",
                imageRes = R.drawable.tennis
            ),
            Sport(
                id = 4,
                title = "Baseball",
                subtitle = "Bat and ball",
                description = "Popular in the US and Japan.",
                imageRes = R.drawable.baseball
            )
        )
    }
}