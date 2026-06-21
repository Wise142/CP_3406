package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.util

import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model.ReminderTone

object ProteinStatusHelper {
    fun getStatusMessage(progress: Double): String {
        val percentage = progress * 100
        return when {
            percentage <= 30 -> "Low protein so far"
            percentage <= 70 -> "Good progress"
            percentage < 100 -> "Almost there"
            else -> "Goal reached"
        }
    }

    fun getSmartSuggestion(remaining: Double, tone: ReminderTone): String {
        if (remaining <= 0) {
            return when (tone) {
                ReminderTone.SIMPLE -> "Protein goal reached."
                ReminderTone.MOTIVATIONAL -> "Nice work. You reached your protein goal today."
                ReminderTone.GYM_STYLE -> "Goal smashed! Muscles fully fueled."
            }
        }

        val remainingInt = remaining.toInt()
        
        return when (tone) {
            ReminderTone.SIMPLE -> {
                "You still need ${remainingInt}g protein."
            }
            ReminderTone.MOTIVATIONAL -> {
                when {
                    remaining > 40 -> "You may need a high-protein meal like chicken breast, tuna, eggs, or Greek yogurt."
                    remaining >= 15 -> "One protein snack could help you finish your goal."
                    else -> "You’re getting close. Add one more protein meal."
                }
            }
            ReminderTone.GYM_STYLE -> {
                when {
                    remaining > 40 -> "Fuel up. Your muscles still need ${remainingInt}g protein. Grab chicken breast or eggs!"
                    remaining >= 15 -> "Fuel up. Your muscles still need ${remainingInt}g protein."
                    else -> "Get those last gains! Only ${remainingInt}g protein left to hit your daily goal."
                }
            }
        }
    }
}
