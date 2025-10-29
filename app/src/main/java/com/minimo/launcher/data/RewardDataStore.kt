package com.minimo.launcher.data

import android.content.Context
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.rewardDataStore by preferencesDataStore("reward_prefs")

object RewardPreferences {
    val REWARD_POINTS_KEY = intPreferencesKey("rewardPoints")

    suspend fun addRewardPoints(context: Context, newPoints: Int) {
        context.rewardDataStore.edit { prefs ->
            prefs[REWARD_POINTS_KEY] = prefs[REWARD_POINTS_KEY]?.plus(newPoints) ?: 0
        }
    }

    suspend fun decreaseRewardPoints(context: Context, pointsToSubtract: Int) {
        context.rewardDataStore.edit { prefs ->
            val currentPoints = prefs[REWARD_POINTS_KEY] ?: 0
            prefs[REWARD_POINTS_KEY] = (currentPoints - pointsToSubtract).coerceAtLeast(0)
        }
    }

    suspend fun resetRewardPoints(context: Context) {
        context.rewardDataStore.edit { prefs ->
            prefs[REWARD_POINTS_KEY] = 0
        }
    }

    fun getRewardPoints(context: Context): Flow<Int> =
        context.rewardDataStore.data.map { prefs ->
            prefs[REWARD_POINTS_KEY] ?: 0
        }
}
