public class DetailedNote extends PersonalNote {
    private String category;
    private String additionalInfo;

    public DetailedNote(String category, String heading, String description, String additionalInfo) {
        super(heading, description);
        this.category = category;
        this.additionalInfo = additionalInfo;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
    }

    @Override
    public String getDetails() {
        return "Category: " + category + "\n"
             + "Heading: " + getHeading() + "\n"
             + "Description: " + getDescription() + "\n"
             + "Additional information: " + additionalInfo + "\n"
             + "----------------------------------------";
    }
}