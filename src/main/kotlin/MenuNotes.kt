class MenuNotes(
    private val archive: Archive,
    private val input: Console
) {
    fun show() {
        val menu = Menu(
            title = "Заметки архива «${archive.title}»:",
            itemsProvider = {
                val items = mutableListOf<MenuItem>()

                items.add(
                    MenuItem("Создать заметку") {
                        val title = input.readNonBlank(
                            "Введите название заметки: "
                        )
                        val text = input.readNonBlank(
                            "Введите текст заметки: "
                        )

                        archive.notes.add(Note(title, text))
                        println("Заметка «$title» создана.")
                    }
                )

                archive.notes.forEach { note ->
                    items.add(
                        MenuItem(note.title) {
                            showNote(note)
                        }
                    )
                }

                items
            },
            exitTitle = "Назад"
        )

        menu.show()
    }

    private fun showNote(note: Note) {
        Menu(
            title = "${note.title}\n${note.text}",
            itemsProvider = { emptyList<MenuItem>() },
            exitTitle = "Назад"
        ).show()
    }
}