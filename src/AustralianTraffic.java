public class AustralianTraffic implements CentralTraffic, continentalTraffic
{

    public void main (String[] args){
        CentralTraffic a = new AustralianTraffic();
        a.redStop();
        a.FlashYellow();
        a.greenGo();

        AustralianTraffic at = new AustralianTraffic();
        at.walkonsymbol();

        continentalTraffic ct = new AustralianTraffic();
        ct.Trainsymbol();


    }

    @Override
    public void greenGo() {
        System.out.println("Green Implementation");

    }

    public void walkonsymbol(){
        System.out.println("Walking");
    }

    @Override
    public void redStop() {
        System.out.println("redstop implementation");

    }

    @Override
    public void FlashYellow() {
        System.out.println("Flash Yellow Implementation");

    }

    @Override
    public void Trainsymbol() {
        System.out.println("Train Symbol");

    }
}
