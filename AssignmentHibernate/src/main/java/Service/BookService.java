package Service;

import Model.Book;
import Repo.BookRepo;

import java.util.List;

import static Repo.Helper.scanner;

public class BookService {

    BookRepo bookRepo = new BookRepo();

    public void addBook(){
        Book book = new Book();

        try {
            System.out.println("Enter book title: " );
            book.setTitle(scanner.nextLine());

            System.out.println("Enter book author: " );
            book.setAuthor(scanner.nextLine());

            System.out.println("Enter book isbn: " );
            book.setIsbn(scanner.nextLine());

//            System.out.println("Enter book available: " );
            book.setAvailable(true);

            bookRepo.addBook(book);
            System.out.println("Insert successfully");

        } catch (Exception e) {
            System.out.println(e);
            System.out.println("Data not insert;");
        }

    }



    public void updateBook(){

        try {
            System.out.println("Enter book Id: ");
            long id=scanner.nextLong();
            scanner.nextLine();

            Book book =bookRepo.findById(id);
            if (book!=null && book.getIssueRecords()==null){

                System.out.println("Enter book title" );
                book.setTitle(scanner.nextLine());

                System.out.println("Enter book author" );
                book.setAuthor(scanner.nextLine());

                bookRepo.updateBook(book);
                System.out.println("Insert successfully");
            }else{
                System.err.println("Book is already mapped");
            }

        } catch (Exception e) {
            System.out.println(e);
            System.err.println("Data not insert;");
        }

    }

    public void deleteBook(){
        System.out.println("Enter the book id: ");
        long id = scanner.nextLong();
        try {
            Book book = bookRepo.findById(id);
            if (book==null){
                System.err.println("Book not found");
                return;
            }
            if (book.getIssueRecords()!=null){
                System.err.println("Book is already mapped with Member, can't delete");
                return;
            }else {
                bookRepo.deleteBook(book);
                System.out.println("Book delete successfully");

            }

        } catch (Exception e) {
            System.err.println("Book not delete");
            System.out.println(e);


        }
    }


    public void getAllBooks() {
        System.out.println("Available Books: ");
        List<Book> books = bookRepo.findAllAvailableBooks();
        if (!books.isEmpty()){
            for (Book b : books) {
                System.out.println("ID: " + b.getId() + ", Title: " + b.getTitle() + ", Author: " + b.getAuthor() + ", ISBN: " + b.getIsbn());
            }
        }
        else
            System.err.println("No available book is there..");

    }

    public void getAllIssuedBooks() {
//        System.out.println("\u001B[41mError occurred\u001B[0m");   // Red background
        System.out.println("\u001B[42mIssued Books:\u001B[0m");          // Green background
//        System.out.println("u001B[42m  \u001B[0m");
        List<Book> books = bookRepo.getAllIssuedBooks();
        for (Book b : books) {
            System.out.println("ID: " + b.getId() + ", Title: " + b.getTitle()+ ", ISBN: " + b.getIsbn() +"\nMember Name: "+ b.getIssueRecords().getMember().getName());
        }
    }


}
