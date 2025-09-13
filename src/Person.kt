class Person {
    lateinit var name: String
    private set //this makes the setter private

    fun setName(newName: String) {
        name = newName
    }
}

fun main() {
    val p = Person()
    p.setName("Alice")
    println(p.name)
}