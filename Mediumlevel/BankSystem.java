class Bank {
    double getRateOfInterest() {
        return 0;
    }
}

class SBI extends Bank {
    double getRateOfInterest() {
        return 8.4;
    }
}

class ICICI extends Bank {
    double getRateOfInterest() {
        return 7.3;
    }
}

class AXIS extends Bank {
    double getRateOfInterest() {
        return 9.7;
    }
}

public class BankSystem {
    public static void main(String[] args) {
        // Creating objects for different banks
        Bank s = new SBI();
        Bank i = new ICICI();
        Bank a = new AXIS();

        System.out.println("SBI Rate of Interest: " + s.getRateOfInterest() + "%");
        System.out.println("ICICI Rate of Interest: " + i.getRateOfInterest() + "%");
        System.out.println("AXIS Rate of Interest: " + a.getRateOfInterest() + "%");
    }
}