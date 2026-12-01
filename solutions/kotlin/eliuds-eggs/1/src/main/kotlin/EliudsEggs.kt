object EliudsEggs {

    fun eggCount(number: Int): Int{
        val binary = number.toBinary()
        
        return binary.count { it == '1'}
    }
    
    private fun Int.toBinary(): StringBuilder {
        var decimal = this
        val binary = StringBuilder()
        
        while (decimal > 0) {
            binary.append(decimal % 2)
            decimal /= 2
        }
        
        return binary
    }
}