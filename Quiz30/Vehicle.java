public abstract class Vehicle {
    protected String registrationNumber;
    protected String ownerName;
    protected int year;
    protected double price;

    public Vehicle(String registrationNumber, String ownerName, int year, double price) {
        this.registrationNumber = registrationNumber;
        this.ownerName = ownerName;
        this.year = year;
        this.price = price;
    }

    public abstract String getBrand();

    public abstract String getExtraDetails();

    public abstract String toFileString();

    public void displayInfo() {
        System.out.println("Brand         : " + getBrand());
        System.out.println("Reg. Number   : " + registrationNumber);
        System.out.println("Owner         : " + ownerName);
        System.out.println("Year          : " + year);
        System.out.printf("Price         : $%.2f%n", price);
        System.out.println(getExtraDetails());
    }

    public static Vehicle fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 7) {
            return null;
        }

        String brand = parts[0].trim();
        String regNo = parts[1].trim();
        String owner = parts[2].trim();
        int year = Integer.parseInt(parts[3].trim());
        double price = Double.parseDouble(parts[4].trim());

        if (brand.equalsIgnoreCase("BMW")) {
            String series = parts[5].trim();
            boolean mSport = Boolean.parseBoolean(parts[6].trim());
            return new BMW(regNo, owner, year, price, series, mSport);
        } else if (brand.equalsIgnoreCase("Toyota")) {
            String model = parts[5].trim();
            boolean hybrid = Boolean.parseBoolean(parts[6].trim());
            return new Toyota(regNo, owner, year, price, model, hybrid);
        }

        return null;
    }
}