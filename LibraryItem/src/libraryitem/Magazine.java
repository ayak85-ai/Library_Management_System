/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package libraryitem;


public class Magazine extends LibraryItem {
    private int issueNumber ;
    public Magazine(String title,int issueNumber){
        super(title);
        this.issueNumber=issueNumber;
    }
    public int getIssueNember(){
        return issueNumber;
    }
    public void setIssueNember(int issueNember){
        if (issueNember <= 0) {
            throw new IllegalArgumentException(
                    "Issue number must be greater than zero."
            );
        }
        this.issueNumber=issueNumber;
    }
    @Override
    public String getDetails(){
      return "Magazin:"  + getTitle()+"(Issue"+ issueNumber + ") [" + getStatus() + "]" ;
    }
     @Override
    public double calculateLateFee(int daysLate ){
         if (daysLate < 0) {
            throw new IllegalArgumentException("Days late cannot be negative.");
        }
       return daysLate*1.0; 
    }
}
