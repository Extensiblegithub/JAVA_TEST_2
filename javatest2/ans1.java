package com.lpu.javatest2;


    public class ans1 {
        static abstract class  payment{
            int value;
            abstract double pay(int value);
        }
        static class CreditCardPayment extends payment{

            @Override
            double pay(int value){
                System.out.println("Payment Mode is CreditCardPayment");
                return value;
            }
        }
        static class UPIPayment extends payment{
            @Override
            double pay(int value){
                System.out.println("Payment Mode is UPIPayment ");
                return value;
            }
        }
        public static void main(String[] args){
            CreditCardPayment c = new CreditCardPayment();
            UPIPayment u = new UPIPayment();
            System.out.println(c.pay(99));
            System.out.println(u.pay(52));


        }
    }
//}
