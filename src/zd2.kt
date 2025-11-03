class zd2 {
    private val allQuests = mutableListOf<Quest>()

    fun addNewQuest(quest: Quest) {
        allQuests.add(quest)
        println("Квест '${quest.title}' добавлен.")
    }

    fun showAllQuests() {
        if (allQuests.isEmpty()) {
            println("Нет доступных квестов.")
            return
        }
        println("=== Список квестов ===")
        for ((number, quest) in allQuests.withIndex()) {
            println("$number - ${quest.title} (${quest.tip}, ${quest.duration}ч, ${quest.reward} зол.)")
        }
    }

    fun deleteQuest(number: Int) {
        if (number in 0 until allQuests.size) {
            val deletedQuest = allQuests.removeAt(number)
            println("Квест '${deletedQuest.title}' удалён.")
        } else {
            println("Неверный номер квеста.")
        }
    }

    fun startMenu() {
        var vibor: Int

        do {
            println("Меню ")
            println("1 - Добавить квест")
            println("2 - Показать квесты")
            println("3 - Взять квест")
            println("0 - Выйти")
            print("Ваш выбор: ")

            vibor = readLine()?.toIntOrNull() ?: -1

            when (vibor) {
                1 -> addQuestMenu()
                2 -> showAllQuests()
                3 -> takeQuestMenu()
                0 -> println("Выход.")
                else -> println("Неверный выбор.")
            }
        } while (vibor != 0)
    }

    private fun addQuestMenu() {
        print("Введите название квеста: ")
        val name = readLine() ?: ""

        print("Введите длительность (часы): ")
        val time = readLine()?.toIntOrNull() ?: 0

        print("Введите награду (золото): ")
        val gold = readLine()?.toIntOrNull() ?: 0

        println("Введите тип квеста (EXPLORE, HUNT, DEFEND): ")
        val tipinput = readLine() ?: ""
        val tip = when (tipinput.uppercase()) {
            "EXPLORE" -> QuestType.EXPLORE
            "HUNT" -> QuestType.HUNT
            "DEFEND" -> QuestType.DEFEND
            else -> QuestType.EXPLORE
        }

        val newQuest = Quest(name, tip, time, gold)
        addNewQuest(newQuest)
    }

    private fun takeQuestMenu() {
        showAllQuests()
        if (allQuests.isNotEmpty()) {
            print("Введите номер квеста для взятия: ")
            val questNumber = readLine()?.toIntOrNull() ?: -1
            deleteQuest(questNumber)
        }
    }
}