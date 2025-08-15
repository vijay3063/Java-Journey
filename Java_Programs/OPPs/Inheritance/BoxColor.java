public class BoxColor extends Box {
    String color;

    BoxColor () {
        this.color = "red";
    }

    BoxColor (double l, double w, double h, String Color) {
        super(l, w, h);
        this.color = Color;
    }
}
