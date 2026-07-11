// Kotlin inventory application (build variant 3)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Inventory(val id: Int, val name: String, val tags: String? = null)

fun main() {
    val items = mutableListOf<Inventory>()
    items.add(Inventory(1, "first"))

    val first: Inventory? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
