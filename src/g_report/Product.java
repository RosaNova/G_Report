package g_report;
public class Product {
                  int no;
                  String description;
                  int qty;
                  double price , total ;
                  
                  public Product(int no , String description , int qty , double price ){
                      this.no = no;
                      this.description = description;
                      this.qty = qty;
                      this.price = price;
                      this.total = price * qty;
                  }
                  public int getNo(){return no;}
                  public String getDescription(){return description ;}
                  public int getQty(){ return qty;}
                  public double getPrice(){return price;}
                  public double getTotal(){return total;}    
}
