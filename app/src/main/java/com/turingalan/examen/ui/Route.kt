package com.turingalan.examen.ui

import kotlinx.serialization.Serializable

@Serializable
sealed class Route(val route: String) {
    @Serializable
    object List: Route(route = "BookScreen")

    @Serializable
    object Form: Route(route = "BookForm")


    @Serializable
    data class Detail(val id: Int): Route(route = "BookDetail/{$id}")
}