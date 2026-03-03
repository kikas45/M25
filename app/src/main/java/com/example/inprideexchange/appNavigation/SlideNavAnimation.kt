package com.example.inprideexchange.appNavigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween

object SlideNavAnimation {

    private const val DURATION = 800

    // ---------- Forward: A → B ----------
    val enter: AnimatedContentTransitionScope<*>.() -> EnterTransition = {
        slideIntoContainer(
            AnimatedContentTransitionScope.SlideDirection.Left,
            animationSpec = tween(DURATION)
        )
    }

    val exit: AnimatedContentTransitionScope<*>.() -> ExitTransition = {
        slideOutOfContainer(
            AnimatedContentTransitionScope.SlideDirection.Left,
            animationSpec = tween(DURATION)
        )
    }

    // ---------- Back: B → A ----------
    val popEnter: AnimatedContentTransitionScope<*>.() -> EnterTransition = {
        slideIntoContainer(
            AnimatedContentTransitionScope.SlideDirection.Right,
            animationSpec = tween(DURATION)
        )
    }

    val popExit: AnimatedContentTransitionScope<*>.() -> ExitTransition = {
        slideOutOfContainer(
            AnimatedContentTransitionScope.SlideDirection.Right,
            animationSpec = tween(DURATION)
        )
    }
}