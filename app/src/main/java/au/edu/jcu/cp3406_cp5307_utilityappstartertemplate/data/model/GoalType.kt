package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model

enum class GoalType(val displayName: String, val defaultGoal: Double, val description: String) {
    CUT("Cut", 130.0, "Higher protein helps protect muscle while eating fewer calories."),
    MAINTAIN("Maintain", 120.0, "Balanced goal for normal daily intake."),
    BULK("Bulk", 150.0, "Higher protein and calories to support muscle growth.")
}
