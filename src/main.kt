fun main() {
    val binnie = Cat("Binnie", 10, 10)
    val clyde = Cat("Clyde", 5, 5)
    binnie.walk()
    clyde.walk()
    println(binnie)
    println(clyde)

    val flathead = Cat("Flathead", 7, 10)
    val cupra = Cat("Cupra", 2, 7)

    println(flathead)
    println(cupra)

    for(i in 1..2)
    {
        flathead.eat()
    }

    for(i in 1..4)
    {
        cupra.walk()
    }

    println(flathead)
    println(cupra)
}