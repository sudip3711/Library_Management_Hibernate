import Service.BookService;
import Service.MemberIssueRecordService;
import Service.MemberService;

import static Repo.Helper.scanner;

public class App {

    public static void main(String[] args) {

        MemberService memberService = new MemberService();
        BookService bookService = new BookService();
        MemberIssueRecordService memberIssueRecordService = new MemberIssueRecordService();

        System.out.println("📚 Welcome to Book Library Management System");

        boolean flag = true;

        do {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add New Member");
            System.out.println("2. Update Member");
            System.out.println("3. Delete Member");
            System.out.println("4. View Member's Issued Books");

            System.out.println("5. Add New Book");
            System.out.println("6. Update Book");
            System.out.println("7. Delete Book");
            System.out.println("8. View All Available Books");

            System.out.println("9. Issue Book");
            System.out.println("10. Return Book");
            System.out.println("11. Clear Member Fine");

            System.out.println("12. View All Issued Books");
            System.out.println("13. Exit");

            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    memberService.save();
                    break;

                case 2:
                    memberService.update();
                    break;

                case 3:
                    memberService.delete();
                    break;

                case 4:
                    memberService.getAllBooks();
                    break;

                case 5:
                    bookService.addBook();
                    break;

                case 6:
                    bookService.updateBook();
                    break;

                case 7:
                    bookService.deleteBook();
                    break;

                case 8:
                    bookService.getAllBooks();
                    break;


                case 9:
                    memberIssueRecordService.issueBook();
                    break;

                case 10:
                    memberIssueRecordService.returnBook();
                    break;

                case 11:
                    memberIssueRecordService.clearFine();
                    break;

                case 12:
                    bookService.getAllIssuedBooks();
                    break;

                case 13:
                    flag = false;
                    System.out.println("Thank you for using Library Management System.");
                    break;

                default:
                    System.err.println(" Please enter a valid choice.");
            }

        } while (flag);

        scanner.close();
    }
}