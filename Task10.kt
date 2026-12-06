data class Book(
    val title: String,
    val author: String,
    var isAvailable: Boolean = true
)

interface ReaderActions {
    fun borrowBook(title: String)
    fun returnBook(title: String)
}

interface AdminActions {
    fun addBook(book: Book)
}

class Library : ReaderActions, AdminActions {

    private val books = mutableListOf<Book>()

    override fun addBook(book: Book) {
        books.add(book)
        println("Книга \"${book.title}\" добавлена в библиотеку.")
    }

    override fun borrowBook(title: String) {
        val book = books.find { it.title == title }

        when {
            book == null ->
                println("Книга не найдена.")

            !book.isAvailable ->
                println("Книга \"$title\" уже занята.")

            else -> {
                book.isAvailable = false
                println("Книга \"$title\" выдана читателю.")
            }
        }
    }

    override fun returnBook(title: String) {
        val book = books.find { it.title == title }

        when {
            book == null ->
                println("Книга не найдена.")

            book.isAvailable ->
                println("Книга уже находится в библиотеке.")

            else -> {
                book.isAvailable = true
                println("Книга \"$title\" возвращена.")
            }
        }
    }

    fun showBooks() {
        println("\nКаталог библиотеки:")

        for (book in books) {
            val status = if (book.isAvailable)
                "Доступна"
            else
                "Выдана"

            println("${book.title} — ${book.author} | $status")
        }
    }
}

class Reader(
    val name: String,
    library: Library
) : ReaderActions by library

class Admin(
    val name: String,
    library: Library
) : AdminActions by library

fun main() {
    val library = Library()

    val admin = Admin("Александр", library)
    val reader = Reader("Даниил", library)

    println("Администратор: ${admin.name}")

    admin.addBook(Book("Война и мир", "Лев Толстой"))
    admin.addBook(Book("Преступление и наказание", "Фёдор Достоевский"))
    admin.addBook(Book("Мастер и Маргарита", "Михаил Булгаков"))

    library.showBooks()

    println("\nЧитатель: ${reader.name}")

    reader.borrowBook("Война и мир")
    reader.borrowBook("Война и мир")

    library.showBooks()

    reader.returnBook("Война и мир")

    library.showBooks()
}
