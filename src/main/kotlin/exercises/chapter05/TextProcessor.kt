package org.sau.exercises.chapter05

class TextProcessor {
    fun processStrings(strings: List<String>, transformer: (String) -> String, predicate: (String) -> Boolean): List<String> {
        return strings.filter {
            predicate(it)
        }.map {
            transformer(it)
        }
    }
}

val String.isPalindrome : Boolean
    get() {
        // Clean the string: convert to lowercase and filter out non-letters/numbers
        val cleaned = this.filter { it.isLetterOrDigit() }.lowercase()

        // Check if the cleaned string is equal to its reversed self
        return cleaned == cleaned.reversed()
    }