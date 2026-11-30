The modularity principle is applied in `ProductService.java`, which depends on the `ProductRepository` contract instead of owning or constructing storage.
Testability improves because `ProductService` can be created with a constructor and supplied a fake or test `ProductRepository`, instead of relying on a private field set by Spring.
Moving to a database would require a new `ProductRepository` implementation, but `ProductService.java`, `ProductController.java`, and the other callers would not need storage-specific changes.
