public class BMW extends Vehicle {
    private String series;
    private boolean mSportPackage;

    public BMW(String registrationNumber, String ownerName, int year, double price,
               String series, boolean mSportPackage) {
        super(registrationNumber, ownerName, year, price);
        this.series = series;
        this.mSportPackage = mSportPackage;
    }

    @Override
    public String getBrand() {
        return "BMW";
        
    }

    @Override
    public String getExtraDetails() {
        return "Series        : " + series + "\nM Sport Pkg   : " + (mSportPackage ? "Yes" : "No");
    }

    @Override
    public String toFileString() {
        return "BMW|" + registrationNumber + "|" + ownerName + "|" + year + "|" + price +
               "|" + series + "|" + mSportPackage;
    }
}