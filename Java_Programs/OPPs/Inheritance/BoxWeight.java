public class BoxWeight extends Box {
    double weight;

    public BoxWeight() {
        this.weight = 63;
    }

    public BoxWeight(double l, double w, double h, double weight) {
        super(l, w, h); // what is this? call the parent class constructor
        // used to initialise values present in the parent class
        
        this.weight = weight;
    }


    double weight1; // weight of box

    // construct clone of an object

    public BoxWeight(BoxWeight ob) { // pass object to constructor
       super(ob);
       weight = ob.weight1;
    }
}
