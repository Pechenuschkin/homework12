//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Author tolstoy = new Author("Толстой", "Лев", "Николаевич");
        Author bulgakov = new Author("Булгаков", "Михаил", "Афанасьевич");
        Book book = new Book("Война и мир", 1873, tolstoy);
        System.out.println("Название книги" + " " + book.getTitle());
        System.out.println("Год выпуска" + " " + book.getPublishingYear());
        System.out.println("Автор" + " " + book.getNameAuthor().getSurname() + " " + book.getNameAuthor().getName() + " " + book.getNameAuthor().getPatronymic());
        Book book1 = new Book("Мастер и Маргарита", 1967, bulgakov);
        System.out.println("Название книги" + " " + book1.getTitle());
        System.out.println("Год выпуска" + " " + book1.getPublishingYear());
        System.out.println("Автор" + " " + book1.getNameAuthor().getSurname() + " " + book1.getNameAuthor().getName() + " " + book1.getNameAuthor().getPatronymic());
        System.out.println();
        System.out.println("Меняем год выпуска книги <Мастер и Маргарита>");
        book1.setPublishingYear(2023);
        System.out.println("Год выпуска" + " " + book1.getPublishingYear());
    }
}