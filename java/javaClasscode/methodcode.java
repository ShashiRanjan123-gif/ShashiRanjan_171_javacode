

    public class methodcode {
   int id;
   String name;

   methodcode(int m, String n) {
      System.out.println("Details are: " + m + " " + n);
   }

   public void displayMethod() {
      System.out.println("Details are: " + this.id + " " + this.name);
   }

   public static void main(String[] args) {
      methodcode obj = new methodcode(21, "Shashi");
      obj.displayMethod();
   }
}

    

