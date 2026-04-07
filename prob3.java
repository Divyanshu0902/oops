class Staff {
    private int code;
    private String name;

    public Staff() {}
    public Staff(int code, String name) {
        this.code = code;
        this.name = name;
    }

    public void displayInfo() {
        System.out.print("Code: " + code + ", Name: " + name);
    }
}

class Teacher extends Staff {
    private String subject;
    private String publication;

    public Teacher() { super(); }
    public Teacher(int code, String name, String subject, String publication) {
        super(code, name);
        this.subject = subject;
        this.publication = publication;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(", Subject: " + subject + ", Publication: " + publication);
    }
}

class Officer extends Staff {
    private String grade;

    public Officer() { super(); }
    public Officer(int code, String name, String grade) {
        super(code, name);
        this.grade = grade;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(", Grade: " + grade);
    }
}

class Typist extends Staff {
    private int speed;

    public Typist() { super(); }
    public Typist(int code, String name, int speed) {
        super(code, name);
        this.speed = speed;
    }

    public int getSpeed() { return speed; }
}

class RegularTypist extends Typist {
    private double remuneration;

    public RegularTypist() { super(); }
    public RegularTypist(int code, String name, int speed, double remuneration) {
        super(code, name, speed);
        this.remuneration = remuneration;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(", Speed: " + getSpeed() + ", Remuneration: " + remuneration);
    }
}

class CasualTypist extends Typist {
    private double dailyWages;

    public CasualTypist() { super(); }
    public CasualTypist(int code, String name, int speed, double dailyWages) {
        super(code, name, speed);
        this.dailyWages = dailyWages;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(", Speed: " + getSpeed() + ", Daily Wages: " + dailyWages);
    }
}

public class InstitutionDriver {
    public static void main(String[] args) {
        Teacher t = new Teacher(101, "Dr. Smith", "Physics", "Quantum Mechanics Vol 1");
        Officer o = new Officer(201, "Alice Jones", "Grade A");
        RegularTypist rt = new RegularTypist(301, "John Doe", 80, 15000);
        CasualTypist ct = new CasualTypist(302, "Jane Roe", 60, 500);

        System.out.println("--- Employee Database ---");
        t.displayInfo();
        o.displayInfo();
        rt.displayInfo();
        ct.displayInfo();
    }
}