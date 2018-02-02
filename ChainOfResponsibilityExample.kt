class Handler(
    private val team: String,
    private val accepts: (String) -> Boolean,
    private val next: Handler? = null
) {
    fun resolve(ticket: String): String =
        if (accepts(ticket)) team else next?.resolve(ticket) ?: "unassigned"
}

fun support(): Handler {
    val billing = Handler("Billing", { it == "invoice" })
    return Handler("Help desk", { it == "password" }, billing)
}

fun main() {
    println(support().resolve("invoice"))
}
