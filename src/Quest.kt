////class Quest(val title: String, val type: QuestType, val duration: Int, val reward: Int) {
//    fun describe() {
//        when (type) {
//            QuestType.EXPLORE -> println("Квест \"$title\": Исследуйте неизвестные территории")
//            QuestType.HUNT -> println("Квест \"$title\": Охотитесь на опасных существ")
//            QuestType.DEFEND -> println("Квест \"$title\": Защищайте важные объекты")
//        }
//    }
//    fun printInfo() {
//        println("Название: $title")
//        println("Тип: $type")
//        println("Длительность: $duration часов")
//        println("Награда: $reward золотых")
//    }
//}
class Quest(val title: String, val tip: QuestType, val duration: Int, val reward: Int) {

    fun describe() {
        when (tip) {
            QuestType.EXPLORE -> println("Квест '$title': Исследуйте неизвестные территории")
            QuestType.HUNT -> println("Квест '$title': Охотитесь на опасных существ")
            QuestType.DEFEND -> println("Квест '$title': Защищайте важные объекты")
        }
    }

    fun printInfo() {
        println("Название: $title")
        println("Тип: $tip")
        println("Длительность: $duration часов")
        println("Награда: $reward золотых")
    }
}