public class BoxPrice {
    public static void main(String[] args) {
        BoxWeight box3 = new BoxWeight();
        System.out.println(box3.weight+ "    " +box3.l+ "    " +box3.h+ "    " +box3.w);

        BoxWeight box4 = new BoxWeight(34, 23, 12, 50);

        System.out.println(box4.weight+ "    " +box4.l+ "    " +box4.h+ "    " +box4.w);


        // Box box10 = new BoxWeight(2, 3, 4, 5);
        // System.out.println(box10.h);


/*
        BoxWeight box11 = new Box(2, 3, 4);
        System.out.println(box11);
*/
        // there are many variables in both parent and child classes
        // you are given access to variablea that are in the ref type i.e Main
        // hence, you should have access to weight variable 
        // this also means, that the once you are trying to access should be initialised 
        // but here, when the obj itself is of type parent class, how will you call the constructor
        // this is why error

        BoxCost Box12 = new BoxCost(3, 20, 43, 23, 23);
        System.out.println(Box12.l+" "+Box12.w+" "+Box12.h+" "+Box12.weight+" "+Box12.cost);


        BoxColor Box13 = new BoxColor();
        System.out.println(Box13.color);

        BoxColor Box14 = new BoxColor(1, 2, 3, "Green");
        System.out.println(Box14.color+" "+Box14.h+" "+Box14.w+" "+Box14.l);
    }
}

