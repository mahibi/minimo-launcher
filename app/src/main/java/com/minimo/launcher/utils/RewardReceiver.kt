package com.minimo.launcher.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.minimo.launcher.data.RewardPreferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RewardReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == "rewardPointsIntent") {
            val rewardValue = intent.getIntExtra("rewardValue", 0)
            val taskName = intent.getStringExtra("taskName")

            Log.d("RewardReceiver", "Received reward: $rewardValue for $taskName")

            // Update DataStore asynchronously
            CoroutineScope(Dispatchers.IO).launch {
                RewardPreferences.addRewardPoints(context, rewardValue)
            }
        }
    }
}
