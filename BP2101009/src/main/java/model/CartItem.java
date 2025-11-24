package model;

public class CartItem {

    private int pno;
    private String name;
    private int price;
    private int qty;

    public CartItem(int pno, String name, int price, int qty) {
        this.pno = pno;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }

    public int getPno() { return pno; }
    public void setPno(int pno) { this.pno = pno; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
}
