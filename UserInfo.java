package main;

public class UserInfo {
    private String fullName;
    private String userID;

    public void setFullName(String fullName) {
        this.fullName = fullName.trim();
        generateUserID();
    }

    private boolean hasSpaces() {
        return fullName.contains(" ");
    }

    private void generateUserID() {
        if (hasSpaces()) {
            String[] parts = fullName.split("\\s+");
            String firstInitial = parts[0].substring(0, 1);
            String surname = parts[parts.length - 1];
            this.userID = firstInitial + surname;
        } else {
            this.userID = "guest";
        }
    }

    public String getUserID() {
        return userID;
    }
}


