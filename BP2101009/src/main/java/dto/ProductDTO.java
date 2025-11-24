package dto;

import java.sql.Timestamp;

public class ProductDTO {

    private int pno;
    private String name;
    private int price;
    private String description;
    private int stock;
    private Timestamp regdate;

    public ProductDTO() {}

    public ProductDTO(int pno, String name, int price, String description, int stock, Timestamp regdate) {
        this.pno = pno;
        this.name = name;
        this.price = price;
        this.description = description;
        this.stock = stock;
        this.regdate = regdate;
    }

    public int getPno() { return pno; }
    public void setPno(int pno) { this.pno = pno; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public Timestamp getRegdate() { return regdate; }
    public void setRegdate(Timestamp regdate) { this.regdate = regdate; }
}
