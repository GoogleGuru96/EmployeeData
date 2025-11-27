package org.example.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.example.entity.Employee;
import org.example.exception.EmployeeNotFoundException;

import java.util.Scanner;

public class EmpService {
    public static void Insertion() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();
        t.begin();
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the number of Employee to be Inserted");
        int num = scn.nextInt();
        int max = 0;
        while (max < num) {
            System.out.println("Enter the Name to be Inserted");
            String name = scn.next();
            em.persist(new Employee( name));
            max++;
        }
        t.commit();
        em.close();
        emf.close();
    }

    public static void Updation(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();
        t.begin();
            Scanner scn=new Scanner(System.in);
            System.out.println("Enter the Id to be Updated");
            int id=scn.nextInt();
        Employee employee = em.find(Employee.class, id);
        String name=scn.nextLine();
        System.out.println("enter the name to be updated");
        employee.setName(name);
            t.commit();
            em.close();
            emf.close();
    }

    public static void Fetching() throws EmployeeNotFoundException{
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();
        t.begin();
        Scanner scn=new Scanner(System.in);
        System.out.println("Enter the Id to be Fetched");
        int id= scn.nextInt();
        Employee employee = em.find(Employee.class, id);
        if (employee==null)
        {
            throw new EmployeeNotFoundException("No Such employee");
        }
        System.out.println(employee);
        t.commit();
        em.close();
        emf.close();
    }

    public static void Deletion(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();
        t.begin();
        Scanner scn=new Scanner(System.in);
        System.out.println("Enter the Id to be Deleted");
        int id= scn.nextInt();
        Employee employee = em.find(Employee.class, id);
        em.remove(employee);
        t.commit();
        em.close();
        emf.close();
    }

    public static void Caching(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();
        t.begin();
        Employee employee = em.find(Employee.class, 1);
        System.out.println(employee);

        Employee employee1 = em.find(Employee.class, 1);
        System.out.println(employee);
    }
    public static void Cachingtwo(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();
        t.begin();
        Employee employee = em.find(Employee.class, 1);
        System.out.println(employee);
        em.close();
        EntityManager em1 = emf.createEntityManager();
        Employee employee1 = em1.find(Employee.class, 1);
        System.out.println(employee);
        em1.close();
        emf.close();
    }

    }
