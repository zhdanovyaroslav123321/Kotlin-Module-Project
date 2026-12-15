import java.util.Scanner

class InputHandler(var stem: Tree) {
    private val scanner = Scanner(System.`in`)
    private val exitCommand = 6

    private fun ReadNextCommand(): Boolean {
        var nextCommand = scanner.nextLine().trim().toIntOrNull()

        while(nextCommand == null) {
            println("Введенная команда не является числом. Введите другую команду:")
            nextCommand = scanner.nextLine().trim().toIntOrNull()
        }

        if (nextCommand == exitCommand) {
            return false
        }

        val nextAction = actions.get(nextCommand)

        if(nextAction != null) {
            nextAction()
            println("Введите следующую команду:")
            return true
        }

        println("Неизвестная команда")
        return true
    }

    private fun GetNotEmptyString(): String {
        var name = scanner.nextLine().trim()
        while (name == "") {
            println("Введена пустая строка. Введите другие данные:")
            name = scanner.nextLine().trim()
        }
        return name
    }

    fun Start() {
        println("Приложение «Заметки» готово к работе. Введите команду:")
        println("[0: показать текст заметки или содержимое папки]")
        println("[1: вернуться на шаг назад]")
        println("[2: создать новую папку (если открыта другая папка)]")
        println("[3: создать новую заметку (если открыта папка)]")
        println("[4: заменить текущий текст на новый, старый удаляется (если открыта заметка)]")
        println("[5: открыть папку или заметку по ее имени]")
        println("[6: выйти из приложения]")

        while(ReadNextCommand()) {}
    }

    private val actions = mutableMapOf<Int, () -> Unit>(
        0 to {println(stem.GetContents())},

        1 to {
            val success = stem.GetParent()?.let{stem = it}
            if(success == null) println("Вы уже находитесь в корневой папке")
            },

        2 to {
            println("Введите название папки:")
            val name = GetNotEmptyString()
            if (!stem.AddNewBranch(name, Archive(stem))) {
                println("Не удалось создать папку")
            }
        },

        3 to {
            println("Введите название заметки:")
            val name = GetNotEmptyString()
            println("Введите текст заметки:")
            val text = GetNotEmptyString()
            if(!stem.AddNewBranch(name, Note(text, stem))) {
                println("Не удалось создать заметку")
            }
        },

        4 to {
            println("Введите текст заметки:")
            val text = GetNotEmptyString()
            if(!stem.AddContents(text)) println("Не удалось выполнить действие")
        },

        5 to {
            println("Введите название папки или заметки:")
            val name = GetNotEmptyString()
            val success = stem.GetElement(name)?.let{stem = it}
            if (success == null) println("Объект с таким названием не найден")
        }
    )
}