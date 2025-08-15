package AccessControl;

public class ObjectDemo extends Parent{

    int num;

    public ObjectDemo(int num) {
        this.num = num;
    }

    @Override 
    public int hashCode() {
        return num;
    }

    // @Override
    // public boolean equals(Object obj) {
    //     return super.equals(obj);
    // }

    // @Override
    // public Object clone() throws CloneNotSupportedException {
    //     return super.clone();
    // }

    // @Override
    // public String toString() {
    //     return super.toString();
    // }

    // @Override 
    // protected void finalize() throws Throwable {
    //      super.finalize();
    // }

    public static void main(String[] args) {
        ObjectDemo obj = new ObjectDemo(34);
        ObjectDemo obj2 = new ObjectDemo(34);


        System.out.println(obj.hashCode());
        System.out.println(obj2.hashCode());

        System.out.println(obj instanceof Parent);

        System.out.println(obj.getClass().getName());
    }
}
