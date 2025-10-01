class Cat (val name: String, var age: Int, var weight: Int) {

    fun walk() : Boolean {
        if(weight > 5) {
            weight--
            return true
        }
        return false
    }


    fun eat(change: Int) : Boolean {
        if(change + weight < 20)
        {
            weight += change
            return true
        }
        return false
    }

    override fun toString() : String {
        return "Name: $name Age: $age Weight: $weight"
    }
}