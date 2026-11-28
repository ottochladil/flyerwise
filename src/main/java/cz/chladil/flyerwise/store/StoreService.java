package cz.chladil.flyerwise.store;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StoreService {

    private final StoreRepository storeRepository;

    public StoreService(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    @Transactional(readOnly = true)
    public List<StoreResponse> findAll() {
        return storeRepository.findAll()
                .stream()
                .map(StoreResponse::from)
                .toList();
    }
}
