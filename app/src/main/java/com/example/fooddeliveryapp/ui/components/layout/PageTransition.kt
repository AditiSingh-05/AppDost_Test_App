package com.example.fooddeliveryapp.ui.components.layout

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.navigation.NavBackStackEntry

object PageTransition {
    val enterTransition: AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition = {
        fadeIn(animationSpec = tween(300)) + slideInHorizontally(
            initialOffsetX = { 100 },
            animationSpec = tween(300)
        )
    }

    val exitTransition: AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition = {
        fadeOut(animationSpec = tween(300)) + slideOutHorizontally(
            targetOffsetX = { -100 },
            animationSpec = tween(300)
        )
    }

    val popEnterTransition: AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition = {
        fadeIn(animationSpec = tween(300)) + slideInHorizontally(
            initialOffsetX = { -100 },
            animationSpec = tween(300)
        )
    }

    val popExitTransition: AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition = {
        fadeOut(animationSpec = tween(300)) + slideOutHorizontally(
            targetOffsetX = { 100 },
            animationSpec = tween(300)
        )
    }
}
