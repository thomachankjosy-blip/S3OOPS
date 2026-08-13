package Totorial4;
import java.util.Scanner;


class Book {

 String title;
 String author;
 double price;


 public Book(String title, String author, double price) {
     this.title = title;
     this.author = author;
     this.price = price;
 }

 
 public void displayDetails() {
     System.out.println("Title : " + title);
     System.out.println("Author: " + author);
     System.out.println("Price : $" + price);
     System.out.println("---------------------------");
 }


public class BookDemo{
 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     
     System.out.println("Enter details for Book 1:");
     System.out.print("Title: ");
     String title1 = scanner.nextLine();
     System.out.print("Author: ");
     String author1 = scanner.nextLine();
     System.out.print("Price: ");
     double price1 = scanner.nextDouble();
     
     scanner.nextLine();
     System.out.println("\nEnter details for Book 2:");
     System.out.print("Title: ");
     String title2 = scanner.nextLine();
     System.out.print("Author: ");
     String author2 = scanner.nextLine();
     System.out.print("Price: ");
     double price2 = scanner.nextDouble();

    
     Book book1 = new Book(title1, author1, price1);
     Book book2 = new Book(title2, author2, price2);

    
     System.out.println("\n=== Book Details ===");
     book1.displayDetails();
     book2.displayDetails();

     scanner.close();
 }
}}