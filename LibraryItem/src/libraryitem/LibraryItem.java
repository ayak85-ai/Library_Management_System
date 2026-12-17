/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package libraryitem;
public  abstract class LibraryItem {

     private String title;  
     private boolean borrowed;
     public LibraryItem(String title){
        this.title=title; 
     }
     public String getTitle(){
         return title;
     }
     public void setTitle(String title){
          if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
         this.title=title.trim();
     }
     public boolean isBorrowed(){
          
         return borrowed ;
     }
     public void setBorrowed(boolean borrowed){
         this.borrowed=borrowed;
     }
     public String getStatus(){
         return borrowed ? "Borrowed" :"Available" ;
     }
     public abstract String getDetails();
     public  abstract double calculateLateFee(int daysLate);
       
}
