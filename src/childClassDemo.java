public class childClassDemo extends parentClassDemo {

    public static void engine(){

        System.out.println("new engine");
    }

    public void colour(){

        System.out.print(colour);
    }



    public static void main (String[] args){

        childClassDemo cd = new childClassDemo();
        cd.colour();
        cd.brakes();


    }
}
