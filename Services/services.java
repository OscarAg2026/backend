@Service
public class ProductService {
	private final ProductRepository producpublic interface ProductRepository extends JpaRepository<Product, Long> {}blic ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}

