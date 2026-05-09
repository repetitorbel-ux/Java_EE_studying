package by.study;

public class Main {
    public static void main(String[] args) {

        TestApi testApi = new TestApi();
        String result = testApi.helloTestApi("Виктор Ирчиц");
        System.out.println(result);
    }
}

/*
5.  Вам необходимо в модуле core в методе main создать объект класса TestApi и на нём вызвать метод helloTestApi (передайте в качестве параметра ваше имя и фамилию).
Для этого вам необходимо подключить модуль api в модуль core.
 */