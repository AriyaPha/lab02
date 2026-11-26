class Lab02 {
    public static void main(String[] args) {

        AirPurifier p1 = new AirPurifier("AirPurifier", "KD680610648");
        p1.turnOn();
        p1.setFanSpeed(3);
        p1.setFanSpeed(2);
        p1.setFanSpeed(1);
        p1.turnOff();

    }
}