package Repo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.Scanner;

public class Helper {
    public static Scanner scanner = new Scanner(System.in);

    public static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("Assign_Hibernate");
    public static EntityManager em = emf.createEntityManager();
    public static EntityTransaction et =em.getTransaction();
}
