class AirPurifier {
    // Instance variables
    private String model;
    private String serialNo;
    private int fanSpeed;
    private boolean power;

    // Constructor
    AirPurifier(String model, String serialNo) {
        this.model = model;
        this.serialNo = serialNo;
        this.fanSpeed = 0;
        this.power = false;
    }

    // Instance methods
    void turnOn() {
        if (!power) {
            power = true;
            fanSpeed = 1;
            System.out.println(serialNo + " is now ON (Fan speed: 1).");
        } else {
            System.out.println(serialNo + " is already ON.");
        }
    }

    void turnOff() {
        if (power) {
            power = false;
            fanSpeed = 0;
            System.out.println(serialNo + " is now OFF.");
        } else {
            System.out.println(serialNo + " is already OFF.");
        }
    }

    void setFanSpeed(int speed) {
        if (!power) {
            System.out.println("Cannot set fan speed. " + serialNo + " is OFF.");
            return;
        }
        if (speed >= 1 && speed <= 3) {
            this.fanSpeed = speed;
            System.out.println(serialNo + " fan speed set to " + fanSpeed + ".");
        } else {
            System.out.println("Invalid fan speed. Please choose between 1 and 3.");
        }
    }
}