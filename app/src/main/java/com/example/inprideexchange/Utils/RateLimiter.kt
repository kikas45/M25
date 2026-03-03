package com.example.inprideexchange.Utils


import android.content.Context
import androidx.core.content.edit

object RateLimiter {

    private const val PREF_NAME = "rate_limit_prefs"
    private const val KEY_TIMESTAMPS = "timestamps"
    private const val DELIMITER = ","

    // Configure these as needed
    private const val maxRequests = 6
    private const val windowMs = 2 * 60 * 1000L // 2 minutes

    /**
     * Checks if a request is allowed.
     * @return Pair<Boolean, Long> -> first = allowed, second = retryAfterSeconds
     */
    fun runIfAllowed(context: Context): Pair<Boolean, Long> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val currentTime = System.currentTimeMillis()

        // Load stored timestamps
        val stored = prefs.getString(KEY_TIMESTAMPS, "") ?: ""
        val timestamps = stored
            .split(DELIMITER)
            .filter { it.isNotBlank() }
            .mapNotNull { it.toLongOrNull() }
            .filter { currentTime - it <= windowMs }
            .toMutableList()

        return if (timestamps.size < maxRequests) {
            // Add current timestamp and save
            timestamps.add(currentTime)
            prefs.edit {
                putString(KEY_TIMESTAMPS, timestamps.joinToString(DELIMITER))
            }
            true to 0L
        } else {
            // Calculate retry time in seconds
            val retryAfter = ((windowMs - (currentTime - (timestamps.minOrNull() ?: currentTime))) / 1000)
                .coerceAtLeast(1)
            false to retryAfter
        }
    }

    /** Reset rate limiter (for testing or manual reset) */
    fun reset(context: Context) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit { remove(KEY_TIMESTAMPS) }
    }
}
