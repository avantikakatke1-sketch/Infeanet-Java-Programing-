package oops;

@FunctionalInterface
interface Bank {

    void provideLoanInformation();  //abstract method
}


class AxisBank implements Bank
{
    @Override
    public void provideLoanInformation() {
        System.out.println("Axis bank provides car loan at 9.2% ROI PA");
    }
}


class SBIBank implements Bank
{
    @Override
    public void provideLoanInformation() {
        System.out.println("SBI bank provides car loan at 8.2% ROI PA");
    }
}


class PnbBank implements Bank
{
    @Override
    public void provideLoanInformation() {
        System.out.println("Pnb bank provides car loan at 7.2% ROI PA");
    }
}


class ICICI implements Bank
{
    @Override
    public void provideLoanInformation() {
        System.out.println("ICICI bank provides car loan at 10.2% ROI PA");
    }
}

public class Interface {

    public void applyForCarLoan(Bank bank)
    {
        bank.provideLoanInformation();
    }

    public static void main(String[] args) {

        Interface arti=new Interface();
        arti.applyForCarLoan(new Bank()
        {

            @Override
            public void provideLoanInformation() {
                System.out.println("Maharashtra bank provides car loan at 8.92% ROI PA ");
            }
        });


        arti.applyForCarLoan(()-> {
            System.out.println("Sriram finance provides car loan at 13% ROI");
        });

    }
}

