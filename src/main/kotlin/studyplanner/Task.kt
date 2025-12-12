package studyplanner

data class Task(
    val id: Int,
    val text: String,
    var done: Boolean = false
)
