package Repo;

import Model.Book;
import Model.IssueRecord;
import Model.Member;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

import static Repo.Helper.em;
import static Repo.Helper.et;

public class MemberIssueRecordRepo {

    public void issueBook(IssueRecord issueRecord) {
        et.begin();
        em.persist(issueRecord);
        et.commit();

    }


    public void returnBook(String isbn)throws Exception{
            et.begin();
            String qu ="Select b from Book b where b.isbn=:Isbn";
            Query query = em.createQuery(qu);
            query.setParameter("Isbn",isbn);
            Book findBook = (Book) query.getSingleResult();
            if (findBook==null) {
                System.err.println("Book are not same...");
                return;
            }
            IssueRecord issueRecords =findBook.getIssueRecords();
            calcFine(isbn);
            if (issueRecords!=null){
                findBook.setIssueRecords(null);
                issueRecords.getBook().remove(findBook);

                if (issueRecords.getBook().isEmpty()) {
                    em.remove(issueRecords);
                }
            }
            findBook.setAvailable(true);
            em.merge(findBook);
            et.commit();
    }


    public void calcFine(String isbn)throws Exception{
        String qu ="Select b from Book b where b.isbn=:Isbn";
        Query query = em.createQuery(qu);
        query.setParameter("Isbn",isbn);

        Book findBook = (Book) query.getSingleResult();

        if (findBook==null) {
            System.err.println("Book are not same...");
            return;
        }
        IssueRecord issueRecords = findBook.getIssueRecords();


        if (issueRecords!=null){
            Member member = issueRecords.getMember();
                LocalDate returnDate = issueRecords.getReturnDate();
                LocalDate currentDate = LocalDate.now();

                if (currentDate.isAfter(returnDate)){
                    long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(returnDate, currentDate);
                    double fine = daysBetween * 10;
                    member.setFineAmount(fine);

                    em.merge(member);
                    System.out.println("Fine amount: " + fine);
                }else {
                    System.out.println("No fine. Book returned on time.");
                }
        }else {
            System.err.println("No issue record found for this book.");
        }

    }



    public void calcFine(long memberId) {

        Member member = em.find(Member.class, memberId);


        if (member == null) {
            System.out.println("Member not found");
            return;
        }

        List<IssueRecord> issueRecords = member.getIssueRecords();

        if (issueRecords == null || issueRecords.isEmpty()) {
            System.out.println("No issue records found");
            return;
        }

            double totalFine = 0;
            LocalDate currentDate = LocalDate.now();

            for (IssueRecord issue : issueRecords) {

                LocalDate returnDate = issue.getReturnDate();

                if (returnDate != null && currentDate.isAfter(returnDate)) {
                    long daysLate = java.time.temporal.ChronoUnit.DAYS
                            .between(returnDate, currentDate);

                    totalFine += daysLate * 10; // ₹10 per day
                }
            }

            member.setFineAmount(totalFine);
            em.merge(member);

            System.out.println("Total fine for Member ID " + memberId + " = ₹" + totalFine);
    }

    public void clearFine(long memberId , double amount)throws Exception{
        Member member = em.find(Member.class,memberId);
        double totalClearFine=member.getFineAmount()-amount;
        if (totalClearFine<0){
            totalClearFine=0;
        }
            member.setFineAmount(totalClearFine);
            et.begin();
            em.merge(member);
            et.commit();
    }


}