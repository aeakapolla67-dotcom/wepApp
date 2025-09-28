package model;

public class Food {
    private String id;
    private String name;
    private int price;
    private String type;
    private String[] nutrient;
    private String hotLevel;

    public String getid() {
        return id;
    }

    public void setid(String id) {
        this.id = id;
    
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String[] getNutrient() {
        return nutrient;
    }

    public void setNutrient(String[] nutrient) {
        this.nutrient = nutrient;
    }

    public String getHotLevel() {
        return hotLevel;
    }

    public void setHotLevel(String hotLevel) {
        this.hotLevel = hotLevel;
    
    }
}

