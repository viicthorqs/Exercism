object ETL {
    fun transform(source: Map<Int, Collection<Char>>): Map<Char, Int> {
        val flat = source.flatMap {
            it.value.map { letter ->
          		letter.lowercaseChar() to it.key 
            }
        }

        return flat.toMap()
    }
}