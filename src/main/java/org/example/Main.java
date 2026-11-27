package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    static void main() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Employee_Details");
        EntityManager em =emf.createEntityManager();
        try{
            em.getTransaction().begin();
            Employee e1 = new Employee("sid",60000.00);
            em.persist(e1);
            em.getTransaction().commit();
            System.out.println("Employee Inserted Successfull...");
        }
        catch (Exception e){
            em.getTransaction().rollback();
            e.printStackTrace();
        }
        finally {
            em.close();
            emf.close();
        }
        em.getTransaction().begin();
    }
}
