public class Toyota extends Vehicle {
    private String modelName;
    private boolean hybrid;

    public Toyota(String registrationNumber, String ownerName, int year, double price,
                  String modelName, boolean hybrid) {
        super(registrationNumber, ownerName, year, price);
        this.modelName = modelName;
        this.hybrid = hybrid;
    }

    @Override
    public String getBrand() {
        return "Toyota";
    }

    @Override
    public String getExtraDetails() {
        return "Model         : " + modelName + "\nHybrid        : " + (hybrid ? "Yes" : "No");
    }

    @Override
    public String toFileString() {
        return "Toyota|" + registrationNumber + "|" + ownerName + "|" + year + "|" + price +
               "|" + modelName + "|" + hybrid;
    }
}