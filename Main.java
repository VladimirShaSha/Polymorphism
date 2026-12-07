import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        int amount = 0;
        int choice = 0;
        Scanner scanner = new Scanner(System.in);
        Company company = new Company();
        System.out.println("Введи название компании");
        company.FNS("15");

        String input2 = scanner.nextLine();
        company.reName(input2);


        while (true) {
            //    printText();
            amount = 0;
            System.out.println("Введите сумму дохода или расхода. Для завершения введите End");
            String input = scanner.nextLine();
            if (input.equals("End")) {
                company.payTaxes();

                break;
            } else {
                amount = Integer.parseInt(input);
                company.shiftMoney(amount);
            }

        }

    }
    }



public class Company {
    String title;
    int debit=0;
    int credit=0;
    int amount;
    private boolean setFNS = true; //true для 6%, false для 15%
    String usn;
    USN6 usn6 = new USN6();
    USN15 usn15 = new USN15();

    public void reName (String title) {
        this.title = title;
    }

    public void FNS (String usn) {
        if (usn == "6") {
            setFNS = true;
        } else if (usn == "15") {
            setFNS = false;
        }
    }

    public void shiftMoney(int amount) {
        if (amount > 0) {
            debit += amount;
        } else if (amount < 0) {
            credit += Math.abs(amount);
        }
    }

    public void payTaxes() {
        if (setFNS == true) {
            //USN6.calcTaxFor (int debit, int credit);
            System.out.println("Компания " + title + " уплатила налог в размере: "+ usn6.calcTaxFor (debit, credit)+ " руб");
        } else if (setFNS == false) {
            System.out.println("Компания " + title + " уплатила налог в размере: "+ usn15.calcTaxFor(debit)+ " руб");
        }
    }
}

public class TaxSystem {
    public int calcTaxFor(int debit, int credit) {
        return 0;
    }
}


public class USN6 extends TaxSystem{
    public int calcTaxFor(int debit, int credit) {
        int tax = (debit - credit) * 15 / 100;
        return (tax >= 0) ? tax : 0;
    }
}

public class USN15 extends TaxSystem{
    public int calcTaxFor(int debit) {
        int tax = debit * 6 / 100;
        return (tax >= 0) ? tax : 0;
    }
}




