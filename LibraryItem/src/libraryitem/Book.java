/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package libraryitem;


public final class Book extends LibraryItem {
    private String author ;
    public Book(String title, String author){
        super(title);
       setAuthor(author);
    }
    public String getAuthor(){
        return author ;
    }
    public void setAuthor(String author){
         if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author=author.trim() ;
    }
    @Override
    public   String getDetails(){
        return "Book" + getTitle() + " by " + author +"[" + getStatus()+"]";
    }
    @Override
     public double calculateLateFee(int daysLate){
          if (daysLate < 0) {
            throw new IllegalArgumentException("Days late cannot be negative.");
        }
         return daysLate * 2.0;
     }

    
}
