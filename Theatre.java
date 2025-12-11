public class Theatre {
    public static void main(String[] args) {
        System.out.println("=== Театр начинает работу! ===\n");

        Actor actor1 = new Actor("Алексей", "Петров", Gender.MALE, 185.5);
        Actor actor2 = new Actor("Мария", "Сидорова", Gender.FEMALE, 170.0);
        Actor actor3 = new Actor("Алексей", "Иванов", Gender.MALE, 180.0);
        Actor actor4 = new Actor("Ольга", "Смирнова", Gender.FEMALE, 168.5);

        Director director1 = new Director("Сергей", "Васильев", Gender.MALE, 15);
        Director director2 = new Director("Анна", "Кузнецова", Gender.FEMALE, 8);

        String musicAuthor = "Валентин Чайковский";
        String choreographer = "Марк Влентайн";

        Show regularShow = new Show("Горе от ума", 180, director1);
        Opera operaShow = new Opera("Травиата", 150, director2, "Джузеппе Верди",
                "История любви Виолетты и Альфреда...", 30);
        Ballet balletShow = new Ballet("Лебединое озеро", 120, director1, musicAuthor,
                "Принц Зигфрид влюбляется в Одетту, заколдованную принцессу-лебедь...",
                choreographer);

        System.out.println("Распределяем актеров по спектаклям:");

        regularShow.addActor(actor1);
        regularShow.addActor(actor2);

        operaShow.addActor(actor2);
        operaShow.addActor(actor3);
        operaShow.addActor(actor4);

        balletShow.addActor(actor1);
        balletShow.addActor(actor4);

        System.out.println("\nПробуем добавить дубликат актера:");
        balletShow.addActor(actor1);

        System.out.println("\n" + "=".repeat(50));
        regularShow.printActors();
        System.out.println();
        operaShow.printActors();
        System.out.println();
        balletShow.printActors();

        System.out.println("\n" + "=".repeat(50));
        System.out.println("Заменяем актера в опере:");
        Actor newActor = new Actor("Елена", "Попова", Gender.FEMALE, 172.0);
        operaShow.replaceActor(newActor, "Иванов");

        System.out.println("\nОбновленный состав оперы:");
        operaShow.printActors();

        System.out.println("\n" + "=".repeat(50));
        System.out.println("Пробуем заменить несуществующего актера:");
        balletShow.replaceActor(newActor, "Кузнецов");

        System.out.println("\n" + "=".repeat(50));
        regularShow.printDirectorInfo();
        operaShow.printDirectorInfo();
        balletShow.printDirectorInfo();


        System.out.println("\n" + "=".repeat(50));
        operaShow.printLibretto();
        balletShow.printLibretto();

        System.out.println("=== Представление начинается! ===");
    }
}