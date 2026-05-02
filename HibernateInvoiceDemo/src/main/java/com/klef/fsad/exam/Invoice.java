package com.klef.fsad.exam;

import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "invoice_table")
public class Invoice
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "invoice_id")
  private Integer id;

  @Column(name = "invoice_name", nullable = false, length = 100)
  private String name;

  @Column(name = "invoice_date", nullable = false)
  private LocalDate date;

  @Column(name = "invoice_status", nullable = false, length = 30)
  private String status;

  @Column(name = "customer_name", nullable = false, length = 100)
  private String customerName;

  @Column(name = "invoice_amount", nullable = false)
  private double amount;

  @Column(name = "tax_amount", nullable = false)
  private double taxAmount;

  @Column(name = "description", length = 255)
  private String description;

  public Invoice()
  {
  }

  public Invoice(String name, LocalDate date, String status, String customerName,
      double amount, double taxAmount, String description)
  {
    this.name = name;
    this.date = date;
    this.status = status;
    this.customerName = customerName;
    this.amount = amount;
    this.taxAmount = taxAmount;
    this.description = description;
  }

  public Integer getId()
  {
    return id;
  }

  public void setId(Integer id)
  {
    this.id = id;
  }

  public String getName()
  {
    return name;
  }

  public void setName(String name)
  {
    this.name = name;
  }

  public LocalDate getDate()
  {
    return date;
  }

  public void setDate(LocalDate date)
  {
    this.date = date;
  }

  public String getStatus()
  {
    return status;
  }

  public void setStatus(String status)
  {
    this.status = status;
  }

  public String getCustomerName()
  {
    return customerName;
  }

  public void setCustomerName(String customerName)
  {
    this.customerName = customerName;
  }

  public double getAmount()
  {
    return amount;
  }

  public void setAmount(double amount)
  {
    this.amount = amount;
  }

  public double getTaxAmount()
  {
    return taxAmount;
  }

  public void setTaxAmount(double taxAmount)
  {
    this.taxAmount = taxAmount;
  }

  public String getDescription()
  {
    return description;
  }

  public void setDescription(String description)
  {
    this.description = description;
  }

  @Override
  public String toString()
  {
    return "Invoice [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status
        + ", customerName=" + customerName + ", amount=" + amount + ", taxAmount="
        + taxAmount + ", description=" + description + "]";
  }
}
