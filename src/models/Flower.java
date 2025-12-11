package models;

public class Flower {
    private Long id;
    private String manufacturerCountry;
    private  int shelfLifeInDays;
    private String colour;
    private int price;

    public Flower() {
    }

    public Flower( String manufacturerCountry, int shelfLifeInDays, String colour, int price) {
        this.manufacturerCountry = manufacturerCountry;
        this.shelfLifeInDays = shelfLifeInDays;
        this.colour = colour;
        this.price = price;
    }

    public Flower(Long id) {
        this.id = id;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getManufacturerCountry() {
        return manufacturerCountry;
    }

    public void setManufacturerCountry(String manufacturerCountry) {
        this.manufacturerCountry = manufacturerCountry;
    }

    public int getShelfLifeInDays() {
        return shelfLifeInDays;
    }

    public void setShelfLifeInDays(int shelfLifeInDays) {
        this.shelfLifeInDays = shelfLifeInDays;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Flower{" +
                "id=" + id +
                ", manufacturerCountry='" + manufacturerCountry + '\'' +
                ", shelfLifeInDays=" + shelfLifeInDays +
                ", colour='" + colour + '\'' +
                ", price=" + price +
                '}';
    }
}
