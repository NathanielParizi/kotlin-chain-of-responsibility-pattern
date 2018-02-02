object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        val handler = support()
        check(handler.resolve("password") == "Help desk")
        check(handler.resolve("invoice") == "Billing")
        check(handler.resolve("other") == "unassigned")
        println("Tests passed")
    }
}
