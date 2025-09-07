public class Start {
    /*6. В методе main создайте несколько объектов «Книга» (достаточно двух) и несколько объектов «Автор» (достаточно тоже двух)
и инициализируйте их. Создайте отдельный класс для запуска приложения и объявите метод main в нем.*/
    public static void main(String[] args) {
        Book book1 = new Book("Dyuymovochka", "Gans C. Anderson", 1965);
        Book book2 = new Book("Kapitanskaya Dochka", "Aleksandr Pushkin", 1999);
        Author author1 = new Author("Gans C.", "Anderson");
        Author author2 = new Author("Aleksandr", "Pushkin");
        String firstBook = "Название книги: " + book1.getTitle() + ", Автор: " + book1.getAuthor() + ", Год издания: " + book1.getYearOfPublication();
        String firstAuthor = "Имя автора: " + author1.getAuthorName() + ", Фамилия автора: " + author1.getAuthorSurname();
        String secondBook = "Название книги: " + book2.getTitle() + ", Автор: " + book2.getAuthor() + ", Год издания: " + book2.getYearOfPublication();
        String secondAuthor = "Имя автора: " + author2.getAuthorName() + ", Фамилия автора: " + author2.getAuthorSurname();
        System.out.println(firstBook);
        System.out.println(firstAuthor);
        System.out.println(secondBook);
        System.out.println(secondAuthor);
    // 7. В том же методе main измените год публикации одной из книг с помощью сеттера.
        book1.setYearOfPublication(1998);
        System.out.println("Новый год изнания книги " + book1.getYearOfPublication());
    }
}
