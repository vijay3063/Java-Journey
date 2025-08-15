public class BoxCost extends BoxWeight {
    double cost;

    BoxCost () {
        super();
        this.cost = -1;
    } 

    BoxCost (BoxCost other) {
        super();
        this.cost = other.cost;
    } 
     
    BoxCost (double h, double w, double l, double weight, double cost) {
        super(h, w, l, weight);
        this.cost = cost;
    }
}
