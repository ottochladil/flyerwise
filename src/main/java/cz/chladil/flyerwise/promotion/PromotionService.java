package cz.chladil.flyerwise.promotion;

import cz.chladil.flyerwise.price.PriceRecord;
import cz.chladil.flyerwise.price.PriceRecordRepository;
import cz.chladil.flyerwise.product.Product;
import cz.chladil.flyerwise.product.ProductNotFoundException;
import cz.chladil.flyerwise.product.ProductRepository;
import cz.chladil.flyerwise.store.Store;
import cz.chladil.flyerwise.store.StoreNotFoundException;
import cz.chladil.flyerwise.store.StoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Service
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final ProductRepository productRepository;
    private final StoreRepository storeRepository;
    private final PriceRecordRepository priceRecordRepository;

    public PromotionService(PromotionRepository promotionRepository, ProductRepository productRepository, StoreRepository storeRepository, PriceRecordRepository priceRecordRepository) {
        this.promotionRepository = promotionRepository;
        this.productRepository = productRepository;
        this.storeRepository = storeRepository;
        this.priceRecordRepository = priceRecordRepository;
    }

    @Transactional
    public PromotionResponse create(CreatePromotionRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ProductNotFoundException(request.productId()));
        Store store = storeRepository.findById(request.storeId())
                .orElseThrow(() -> new StoreNotFoundException(request.storeId()));

        Promotion promotion = new Promotion(
                product,
                store,
                request.price(),
                request.regularPrice(),
                request.validFrom(),
                request.validTo(),
                request.loyaltyCardOnly()
        );
        Promotion saved = promotionRepository.save(promotion);

        PriceRecord priceRecord = new PriceRecord(
                product,
                store,
                saved,
                request.price(),
                product.unitPriceFor(request.price()),
                request.validFrom()
        );
        priceRecordRepository.save(priceRecord);

        return PromotionResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<PromotionResponse> findValidOn(Long storeId, LocalDate validOn) {
        LocalDate date = validOn != null ? validOn : LocalDate.now();
        return promotionRepository.findValidOn(date, storeId)
                .stream()
                .map(PromotionResponse::from)
                .toList();
    }

}
