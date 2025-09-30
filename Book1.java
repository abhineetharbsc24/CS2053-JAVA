class Book {
   String title;
   String author;
   double price;
   int Year;

   public Book(String var1, String var2, double var3, int var5) {
      this.title = var1;
      this.author = var2;
      this.price = var3;
      this.Year = var5;
   }

   public void display() {
      System.out.println("Title: " + this.title);
      System.out.println("Author: " + this.author);
      System.out.println("Price: ₹" + this.price);
      System.out.println("Year: " + this.Year);
   }

}
public class Book1 {
   public Book1() {
   }

   public static void main(String[] var0) {
      Book var1 = new Book("Harry Potter ", "J.K. Rowling", 450.0, 1997);
      Book var2 = new Book("Wings of Fire", "A.P.J. Abdul Kalam", 350.0, 1990);
      var1.display();
      var2.display();
   }
}
