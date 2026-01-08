package Repo;

import Model.Book;
import Model.IssueRecord;
import Model.Member;

import jakarta.persistence.Query;
import java.util.List;

import static Repo.Helper.em;
import static Repo.Helper.et;

public class MemberRepo {

    public void register(Member m) throws Exception{
           et.begin();
           em.persist(m);
           et.commit();
    }

    public void updateMember(Member m,long id) throws Exception{
        Member member =em.find(Member.class,id);
        if (member!=null){
            if (m.getEmail()!=null && !m.getEmail().isBlank())
                member.setEmail(m.getEmail());

            if (m.getName()!=null && !m.getName().isBlank())
                member.setName(m.getName());

            if (m.getPhone()!=null && !m.getPhone().isBlank())
                member.setPhone(m.getPhone());

            et.begin();
            em.merge(member);
            et.commit();
        }

    }

    public void deleteMember(long id)throws Exception{
        Member member =em.find(Member.class,id);
        if (member!=null){
            et.begin();
            em.remove(member);
            et.commit();
        }
    }

    public Member findById(long id){
        return em.find(Member.class,id);
    }

    public List<Book> getIssuedBooks(long id){
        String qu="SELECT b FROM Book b JOIN b.issueRecords ir JOIN ir.member m WHERE m.id = :memberId";
        Query query =em.createQuery(qu);
        query.setParameter("memberId",id);
        return query.getResultList();
    }
}
