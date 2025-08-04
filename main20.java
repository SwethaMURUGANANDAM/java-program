class main20{
    /**
     * @param args
     */
    public static void main(String[] args) {
        Car  myCar =new Car();
       System.out.println(myCar.name); 
      System.out.println(myCar.brand);
      System.out.println(myCar.price);
    

        myCar.drive();
    }
}
            class Car{
                String name="volvo";
                String brand=" x20";
                long price=2000000;
                public void drive() {
                System.out.println("car moves fastly");
            
                }


    }
        



    
