package com.klef.fsad.exam;

import java.time.LocalDate;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
  public static void main(String[] args)
  {
    try (SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory())
    {
      insertInvoices(sessionFactory);
      viewAllInvoices(sessionFactory, "ASC");
      viewInvoicesByStatus(sessionFactory, "PAID");
    }
    catch (Exception exception)
    {
      exception.printStackTrace();
    }
  }

  private static void insertInvoices(SessionFactory sessionFactory)
  {
    Transaction transaction = null;

    try (Session session = sessionFactory.openSession())
    {
      transaction = session.beginTransaction();

      Long invoiceCount =
          session.createQuery("select count(i.id) from Invoice i", Long.class).uniqueResult();

      if (invoiceCount != null && invoiceCount == 0L)
      {
        session.save(new Invoice("Office Supplies", LocalDate.of(2026, 5, 1), "PAID",
            "ABC Traders", 12500.00, 2250.00, "Stationery and printer materials"));
        session.save(new Invoice("Laptop Purchase", LocalDate.of(2026, 5, 2), "PENDING",
            "Tech World", 58500.00, 10530.00, "Developer workstation order"));
        session.save(new Invoice("Internet Bill", LocalDate.of(2026, 5, 3), "PAID",
            "FiberNet Services", 3500.00, 630.00, "Monthly leased line bill"));
        System.out.println("Invoice records inserted successfully.");
      }
      else
      {
        System.out.println("Invoice table already contains records. Insert step skipped.");
      }

      transaction.commit();
    }
    catch (Exception exception)
    {
      if (transaction != null)
      {
        transaction.rollback();
      }

      throw exception;
    }
  }

  private static void viewAllInvoices(SessionFactory sessionFactory, String sortDirection)
  {
    try (Session session = sessionFactory.openSession())
    {
      String hql = "from Invoice i "
          + "order by case when ?1 = 'DESC' then i.id end desc, "
          + "case when ?1 <> 'DESC' then i.id end asc";
      Query<Invoice> query = session.createQuery(hql, Invoice.class);
      query.setParameter(1, sortDirection);
      List<Invoice> invoices = query.list();

      System.out.println();
      System.out.println("All invoice records using HQL without WHERE clause:");
      invoices.forEach(System.out::println);
    }
  }

  private static void viewInvoicesByStatus(SessionFactory sessionFactory, String status)
  {
    try (Session session = sessionFactory.openSession())
    {
      String hql = "from Invoice i where i.status = ?1 order by i.id";
      Query<Invoice> query = session.createQuery(hql, Invoice.class);
      query.setParameter(1, status);
      List<Invoice> invoices = query.list();

      System.out.println();
      System.out.println("Invoices fetched with HQL positional parameter for status = " + status);
      invoices.forEach(System.out::println);
    }
  }
}
