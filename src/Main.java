public class Main {
    public static void main(String[] args) {

        Author author1 = new Author("Джордж", "Оруэлл");
        Author author2 = new Author("Дж.К.", "Роулинг");

        Book book1 = new Book("1984", author1, 1949);
        Book book2 = new Book("Гарри Поттер и философский камень", author2, 1997);

        System.out.println(book1.getTitle() + " автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName() + ", год публикации: " + book1.getPublicationYear());
        System.out.println(book2.getTitle() + " автор: " + book2.getAuthor().getFirstName() + " " + book2.getAuthor().getLastName() + ", год публикации: " + book2.getPublicationYear());

        book1.setPublicationYear(1950);

        System.out.println("Обновлено: " + book1.getTitle() + " год публикации: " + book1.getPublicationYear());
    }
}