class Call {
    private int durationMinutes;

    public Call() {}
    public Call(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
}

class LocalCall extends Call {
    public LocalCall() { super(); }
    public LocalCall(int duration) { super(duration); }

    public double calculateBill() {
        // Rate: 1 unit per 3 minutes or fraction thereof. 
        // Example: 4 mins = 2 units.
        return Math.ceil(getDurationMinutes() / 3.0);
    }
}

class LongCall extends Call {
    private String startTime; // e.g., "14:00"
    private String areaCode;

    public LongCall() { super(); }
    public LongCall(int duration, String startTime, String areaCode) {
        super(duration);
        this.startTime = startTime;
        this.areaCode = areaCode;
    }

    // Standardized rating method (Placeholder for specific rates from your attachment)
    public double calculateBill(double ratePerMinute) {
        return getDurationMinutes() * ratePerMinute;
    }

    // Getters and Setters
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public String getAreaCode() { return areaCode; }
    public void setAreaCode(String areaCode) { this.areaCode = areaCode; }
}

public class BillingDriver {
    public static void main(String[] args) {
        LocalCall lc = new LocalCall(7); // Should be 3 units
        System.out.println("Local Call Cost (7 mins): " + lc.calculateBill() + " units");

        LongCall std = new LongCall(10, "22:00", "011");
        System.out.println("Long Call Cost (10 mins @ 2.5/min): $" + std.calculateBill(2.5));
    }
}