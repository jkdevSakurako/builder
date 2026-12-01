package builder;

public class Pizza {
    public String pate;
    public String sauce;
    public String garniture;

    public void setPate(String pate) {
        this.pate = pate;
    }

    public void setSauce(String sauce) {
        this.sauce = sauce;
    }

    public void setGarniture(String garniture) {
        this.garniture = garniture;
    }

    @Override
    public String toString() {
        return "Pizza [pate=" + pate + ", sauce=" + sauce + ", garniture=" + garniture + "]";
    }
}
