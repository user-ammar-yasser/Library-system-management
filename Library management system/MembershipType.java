public enum MembershipType {
    STUDENT(3),REGULAR(5),PREMIUM(10);

    private final int maxItems;

    MembershipType(int maxItems) {
        this.maxItems=maxItems;
    }

    public int getMaxItems(){
        return maxItems;
    }
}
