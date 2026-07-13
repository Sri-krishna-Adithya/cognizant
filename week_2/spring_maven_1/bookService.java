package week_2.spring_maven_1;

class BookService {

    private BookRepository repository;

    public void setRepository(BookRepository repository) {
        this.repository = repository;
    }

    public void showBooks() {
        repository.displayBooks();
    }
}