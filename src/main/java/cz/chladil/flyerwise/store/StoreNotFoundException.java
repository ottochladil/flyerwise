package cz.chladil.flyerwise.store;

public class StoreNotFoundException extends RuntimeException {

    public StoreNotFoundException(Long id) {
        super("Store " + id + " not found");
    }
}
