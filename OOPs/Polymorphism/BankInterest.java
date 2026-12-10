
class Bank {
    int amount;

    Bank(int amount) {
        this.amount = amount;
    }

    double getInterestRate() {
        return 0;
    }
}

class SBI extends Bank {
    SBI(int amount) {
        super(amount);
    }

    @Override
    double getInterestRate() {
        return amount * 3 / 100.0;
    }
}

class HDFC extends Bank {
    HDFC(int amount) {
        super(amount);
    }

    @Override
    double getInterestRate() {
        return amount * 5 / 100.0;
    }
}

class BankInterest {
    public static void main(String[] args) {

        SBI sbi = new SBI(2212);
        HDFC hdfc = new HDFC(2212);

        System.out.println("SBI Interest: " + sbi.getInterestRate());
        System.out.println("HDFC Interest: " + hdfc.getInterestRate());
    }
}
