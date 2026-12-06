package mftplus.model.entity;

public class LenovoLaptop extends Laptop{

    private String series;
    private String model;
    private String graphicsCard;


    public String getType() {
        return "Lenovo Laptop";
    }

    public void displayInformation() {
        System.out.println("Brand: Lenovo");
        System.out.println("Series: " + series);
        System.out.println("Model: " + model);
        System.out.println("Graphics Card: " + graphicsCard);
    }

    public String getSeries() {
        return series;
    }

    public String getModel() {
        return model;
    }

    public String getGraphicsCard() {
        return graphicsCard;
    }
}
