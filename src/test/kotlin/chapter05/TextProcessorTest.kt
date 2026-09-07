package chapter05

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.sau.exercises.chapter05.TextProcessor
import org.sau.exercises.chapter05.isPalindrome

class TextProcessorTest {

    @Test
    fun `processStrings should filter and transform correctly`() {
        val processor = TextProcessor()

        val input = listOf("racecar", "hello", "madam", "kotlin")

        val result = processor.processStrings(
            strings = input,
            transformer = { it.uppercase() },
            predicate = { it.isPalindrome }
        )

        assertEquals(listOf("RACECAR", "MADAM"), result)
    }
}