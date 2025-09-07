//2. Создайте класс Author, который содержит в себе данные об имени и фамилии автора.
public class Author {
    private String authorName;
    private String authorSurname;
    //3. Напишите конструкторы для обоих классов, заполняющие все поля.
    public Author(String authorName, String authorSurname) {
        this.authorName = authorName;
        this.authorSurname = authorSurname;
    }
    //4. Создайте геттеры для всех полей автора и всех полей книги.
    public String getAuthorName () {
        return authorName;
    }
    public String getAuthorSurname () {
        return authorSurname;
    }




}
