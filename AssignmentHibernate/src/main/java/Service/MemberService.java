package Service;

import Model.Book;
import Model.Member;
import Repo.MemberRepo;

import java.util.List;

import static Repo.Helper.scanner;

public class MemberService {
    MemberRepo memberRepo = new MemberRepo();

    public void save(){
        try {
            Member member = new Member();

            System.out.println("Enter Name: " );
            member.setName(scanner.nextLine());

            System.out.println("Enter Email: " );
            member.setEmail(scanner.next());

            System.out.println("Enter Phone number: " );
            member.setPhone(scanner.next());

            memberRepo.register(member);
            System.out.println("Insert successfully");
        } catch (Exception e) {
            System.err.println("Data not insert;");
            System.out.println(e);

        }
    }


    public void update() {

        System.out.println("Enter user id: ");
        Member existingMember = memberRepo.findById(scanner.nextLong());
        scanner.nextLine();
        if (existingMember != null) {
            try {
                Member member = new Member();
                System.out.println("Enter Name: ");
                member.setName(scanner.nextLine());

                System.out.println("Enter Email: ");
                member.setEmail(scanner.nextLine());

                System.out.println("Enter Phone number: ");
                member.setPhone(scanner.nextLine());

                memberRepo.updateMember(member, 1);
                System.out.println("Insert successfully");
            } catch (Exception e) {
                System.err.println("Data not insert;");
                System.out.println(e);
            }
        }
        else
            System.err.println("User not found");

    }

    public void delete(){
        System.out.println("Enter the user id: ");
        long id = scanner.nextLong();
        try {
            Member member = memberRepo.findById(id);
            if (member!=null ){
                if (member.getIssueRecords()!=null){
                    System.err.println("Cannot delete member with issued books");
                }else {
                    memberRepo.deleteMember(id);
                    System.out.println("User delete successfully");
                }
            }else{
                System.err.println("User not found");
            }

        } catch (Exception e) {
            System.err.println("User not delete");
            System.out.println(e);

        }
    }

    public void getAllBooks(){
        System.out.println("Enter user id: ");
        long id =scanner.nextLong();
        Member member = memberRepo.findById(id);
        if(member!=null){
            List<Book> bookList= memberRepo.getIssuedBooks(id);
            if (bookList!=null && bookList.size()==0){
                System.out.println("No books issued to this member");
                return;
            }
            System.out.println("Name: "+member.getName());
            System.out.println("Phone: "+member.getPhone());
            System.out.println("email: "+member.getEmail());
            System.out.println("Fine Amount: "+member.getFineAmount());
            System.out.println("Books issued to this member: ");
            for (Book b: bookList){
                System.out.println("Book Name: "+b.getTitle()+"\nAuthor: "+b.getAuthor());
            }
        }else
            System.err.println("User not found");
    }



}
