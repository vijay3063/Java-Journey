package Interfaces;

public class Car implements Engine , Break {
    @Override
    public void brake() {
        System.out.println("Break system");
    }

    @Override
    public void acc() {
        System.out.println("Accelaration system");
    }
     
    @Override
    public void start() {
        System.out.println("Start module");
    }

    @Override
    public void stop() {
        System.out.println("Stop module");
    }
}
