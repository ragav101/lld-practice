package com.lld.designpatterns.creational.builder.exercise;

/**
 * EXERCISE: Product search API (Builder)
 *
 * Problem:
 * GET /products supports many OPTIONAL filters: keyword, category, minPrice,
 * maxPrice, brand, inStockOnly, sortBy, page, pageSize. The current
 * ProductSearchQuery uses telescoping constructors and setters. Calls look like
 * `new ProductSearchQuery("phone", null, 0, 0, null, true)`, which nobody can read,
 * and the object is mutable, so a shared query can be changed halfway through a request.
 *
 * Goal: make ProductSearchQuery immutable and built with a fluent Builder.
 */
public class ProductSearchQueryExercise {

    // TODO: Make all fields private final and remove the setters.
    // TODO: Add a static nested Builder with fluent methods (keyword(), category(), priceRange(), ...).
    // TODO: Give sensible defaults: page = 0, pageSize = 20, sortBy = "relevance".
    // TODO: Validate in build(): minPrice <= maxPrice, pageSize between 1 and 100.
    // TODO: Rewrite main() using the builder.
    static class ProductSearchQuery {
        String keyword;
        String category;
        double minPrice;
        double maxPrice;
        String brand;
        boolean inStockOnly;
        String sortBy;
        int page;
        int pageSize;

        ProductSearchQuery(String keyword) {
            this(keyword, null, 0, 0, null, false);
        }

        ProductSearchQuery(String keyword, String category, double minPrice, double maxPrice,
                           String brand, boolean inStockOnly) {
            this.keyword = keyword;
            this.category = category;
            this.minPrice = minPrice;
            this.maxPrice = maxPrice;
            this.brand = brand;
            this.inStockOnly = inStockOnly;
        }

        void setSortBy(String sortBy) { this.sortBy = sortBy; }
        void setPage(int page) { this.page = page; }
        void setPageSize(int pageSize) { this.pageSize = pageSize; }

        @Override
        public String toString() {
            return "keyword=" + keyword + ", category=" + category + ", price=" + minPrice + "-" + maxPrice
                    + ", brand=" + brand + ", inStockOnly=" + inStockOnly + ", sortBy=" + sortBy
                    + ", page=" + page + ", pageSize=" + pageSize;
        }
    }

    public static void main(String[] args) {
        ProductSearchQuery query = new ProductSearchQuery("phone", "electronics", 10000, 50000, null, true);
        query.setSortBy("price_asc");
        query.setPageSize(50);
        System.out.println(query);
    }
}
