package Service;

import Model.Book;
import Model.IssueRecord;
import Model.Member;
import Repo.BookRepo;
import Repo.MemberIssueRecordRepo;
import Repo.MemberRepo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static Repo.Helper.scanner;

public class MemberIssueRecordService {

    MemberIssueRecordRepo memberIssueRecordRepo = new MemberIssueRecordRepo();
    MemberRepo memberRepo = new MemberRepo();
    BookRepo bookRepo = new BookRepo();

//    public void issueBook(){
//
//        System.out.println("Enter member id: ");
//        long id =scanner.nextLong();
//
//        Member member = memberRepo.findById(id);
//        if (member!=null ){
//            if (member.getFineAmount()>0){
//                System.out.println("You have pending "+member.getFineAmount() +" fine amount. Please clear it first.");
//                return;
//            }
//
//            try {
//                IssueRecord issueRecord = new IssueRecord();
//
//                List<Book> books= new ArrayList<>();
//                System.out.println("Enter the number of books.(you can't get more then 5 books): ");
//                int range =scanner.nextInt();
//                for (int i = 0; i <range; i++) {
//                    System.out.println("Enter book Isbn: ");
//                    String bookIsbn=scanner.next();
//                    Book book =bookRepo.findByIsbn(bookIsbn);
//                    if (book!=null && book.getAvailable()){
//                        book.setAvailable(false);
//                        book.setIssueRecords(issueRecord);
//                        books.add(book);
//
//                        issueRecord.setBook(books);
//                        issueRecord.setMember(member);
//                        issueRecord.setIssueDate(LocalDate.now());
//                        issueRecord.setReturnDate(LocalDate.now().plusDays(10));
//                    }
//                    else{
//                        System.err.println("Book not exist");
//                        return;
//
//                    }
//                }
//
//                memberIssueRecordRepo.issueBook(issueRecord);
//                System.out.println("Success full");
//            } catch (Exception e) {
//                System.out.println(e);
//            }
//
//
//        }else {
//            System.err.println("User not exist");
//        }
//
//    }



    public void issueBook(){

        System.out.println("Enter member id: ");
        long id = scanner.nextLong();
                memberIssueRecordRepo.calcFine(id);

        Member member = memberRepo.findById(id);

        if (member != null) {

            if (member.getFineAmount() > 0) {
                System.out.println(
                        "You have pending ₹" + member.getFineAmount() +
                                " fine amount. Please clear it first."
                );
                return;
            }

            try {
                IssueRecord issueRecord = new IssueRecord();
                List<Book> books = new ArrayList<>();

                System.out.println("Enter the number of books (max 5): ");
                int range = scanner.nextInt();

                if (range > 5) {
                    System.out.println("You cannot issue more than 5 books");
                    return;
                }

                for (int i = 0; i < range; i++) {
                    System.out.println("Enter book ISBN: ");
                    String bookIsbn = scanner.next();

                    Book book = bookRepo.findByIsbn(bookIsbn);

                    if (book != null && book.getAvailable()) {

                        book.setAvailable(false);
                        book.setIssueRecords(issueRecord);
                        books.add(book);

                    } else {
                        System.err.println("Book not available or does not exist");
                        return;
                    }
                }

                issueRecord.setBook(books);
                issueRecord.setMember(member);
                issueRecord.setIssueDate(LocalDate.now());
                issueRecord.setReturnDate(LocalDate.now().plusDays(10));

                memberIssueRecordRepo.issueBook(issueRecord);
                System.out.println("Issue successful");

            } catch (Exception e) {
                System.out.println(e);
            }

        } else {
            System.err.println("User does not exist");
        }
    }


    public void returnBook(){
        System.out.println("Enter book isbn number: ");
        String isbn= scanner.next();
        try {
            memberIssueRecordRepo.returnBook(isbn);
            System.out.println("Book return successfully");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void clearFine() {
        System.out.println("Enter member id: ");
        long id = scanner.nextLong();
        System.out.println("Enter fine amount: ");
        double fine = scanner.nextDouble();
            if (id !=0 && fine>0){
                try {
                    memberIssueRecordRepo.clearFine(id,fine);
                    System.out.println("Your fine amount clear successfully.");
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

            } else {
                System.out.println("You have no fine amount.");
            }

    }


}
