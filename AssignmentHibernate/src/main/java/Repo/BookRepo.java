package Repo;

import Model.Book;

import java.util.List;

import static Repo.Helper.em;
import static Repo.Helper.et;

public class BookRepo {

    public void addBook(Book book) throws Exception{
        et.begin();
        em.persist(book);
        et.commit();

    }

    public void updateBook(Book b) throws Exception{
            et.begin();
            em.merge(b);
            et.commit();

    }

    public void deleteBook(Book b) throws  Exception{
            et.begin();
            em.remove(b);
            et.commit();
    }

    public Book findById(long id){
        return em.find(Book.class,id);
    }

    public Book findByIsbn(String isbn){
        String qu ="Select b from Book b where b.isbn=:isbn";
        return em.createQuery(qu,Book.class).setParameter("isbn",isbn).getSingleResult();
    }


    public List<Book> findAllAvailableBooks(){
        String qu ="Select b from Book b where b.available=true";
        return em.createQuery(qu,Book.class).getResultList();
    }

    public List<Book> getAllIssuedBooks(){
        String qu ="Select b from Book b where b.available=false";
        return em.createQuery(qu,Book.class).getResultList();
    }
}
