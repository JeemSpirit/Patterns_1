import java.io.File
import java.security.MessageDigest

data class Article(
    val title: String,
    val authors: String,
    val content: String,
    val hash: String,
    val isValid: Boolean,
)

class ArticleBuilder {
    private var title: String = ""
    private var authors: String = ""
    private var content: String = ""
    private var hash: String = ""
    private var isValid: Boolean = false

    fun setTitle(t: String) = apply { title = t }
    fun setAuthors(a: String) = apply { authors = a }
    fun setContent(c: String) = apply { content = c }
    fun setHash(h: String) = apply { hash = h }
    fun setValid(v: Boolean) = apply { isValid = v }

    fun build(): Article {
        return Article(title, authors, content, hash, isValid)
    }
}

fun calculateHash(text: String): String {
    val digest = MessageDigest.getInstance("SHA-256")
    val hashBytes = digest.digest(text.toByteArray())
    return hashBytes.joinToString("") { "%02x".format(it) }
}


fun main() {
    val lines = File("article.txt").readLines()

    val title = lines[0]
    val authors = lines[1]
    val content = lines.subList(2, lines.size - 1).joinToString("\n")
    val givenHash = lines.last()

    val calculatedHash = calculateHash(content)
    val isValid = (calculatedHash == givenHash)

    val article = ArticleBuilder()
        .setTitle(title)
        .setAuthors(authors)
        .setContent(content)
        .setHash(givenHash)
        .setValid(isValid)
        .build()

    // Собираем JSON вручную
    val json = """
        {
          "title": "${article.title}",
          "authors": "${article.authors}",
          "content": "${article.content.replace("\n", "\\n")}",
          "hash": "${article.hash}",
          "isValid": ${article.isValid}
        }
    """.trimIndent()

    File("article.json").writeText(json)

    println("JSON сохранён в article.json")
}