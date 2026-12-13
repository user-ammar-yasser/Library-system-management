public interface Borrowable {
    void giveBack();
    void borrow() throws ItemNotAvailableException;
}
