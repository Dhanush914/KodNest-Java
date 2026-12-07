
// Book.java
public class Book {
    private int pageNum;

    public void setData(int x) {
        if (x > 0) {
            pageNum = x;
        } 
    }
     
     public int getData() {
return pageNum;
System.out.println("Invalid");
     }
     }

    public class BookApp {
        public static void main(String[] args) {
           book b = new book();
           b.setData(100);
           System.out.println(b.getData());
        }
    }

