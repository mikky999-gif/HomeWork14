    /*1. Создайте класс Book, который будет содержать в себе данные о названии, авторе и годе публикации книги.
Убедитесь, что типы полей класса Book выбраны правильно: это String, Author и int.*/

public class Book {
    private String title;
    private String author;
    private int yearOfPublication;
    //3. Напишите конструкторы для обоих классов, заполняющие все поля.
    public Book(String title, String author, int yearOfPublication) {
        this.title = title;
        this.author = author;
        this.yearOfPublication = yearOfPublication;
    }
    //4. Создайте геттеры для всех полей автора и всех полей книги.
    public String getTitle () {
        return title;
    }

    public String getAuthor () {
        return author;
    }

    public int getYearOfPublication () {
        return yearOfPublication;
    }

    //5. Создайте сеттер для поля «Год публикации» у книги.
    public void setYearOfPublication(int yearOfPublication) {
        this.yearOfPublication = yearOfPublication;
    }
  }
