public class Main {
    public static void main(String[] args) {
        Logger simple = new SimpleLogger();
        simple.log("Привет");
        simple.log("Что-то пошло не так");

        Logger smart = new SmartLogger();
        smart.log("Старт программы");
        smart.log("Error: файл не найден");
        smart.log("Продолжаем работу");
        smart.log("КРИТИЧЕСКАЯ ERROR");
    }
}