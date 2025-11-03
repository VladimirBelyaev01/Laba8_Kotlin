//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//fun main() {
//
//    val quest1 = Quest("Поиск затерянного города", QuestType.EXPLORE, 8, 700)
//    val quest2 = Quest("Охота на гоблинов", QuestType.HUNT, 3, 250)
//    val quest3 = Quest("Защита крепости", QuestType.DEFEND, 6, 600)
//    val quest4 = Quest("Исследование подземелья", QuestType.EXPLORE, 5, 450)
//    println("Описание квестов ")
//    quest1.describe()
//    quest1.printInfo()
//    quest2.describe()
//    quest2.printInfo()
//    quest3.describe()
//    quest3.printInfo()
//    quest4.describe()
//    quest4.printInfo()
//
//    fun printExploreQuests(quests: List<Quest>) {
//        println("Только квесты исследования (EXPLORE)")
//        for (quest in quests) {
//            if (quest.tip === QuestType.EXPLORE) {
//                quest.describe()
//                quest.printInfo()
//            }
//        }
//    }
//
//    val allQuests = listOf(quest1, quest2, quest3, quest4)
//    printExploreQuests(allQuests)
//    val myTrader = Trader()
//    myTrader.startMenu()
//}
fun main() {
    val myTrader = zd2()
    myTrader.startMenu()
}