package com.lld.solid.isp.exercise;

import java.util.List;

/**
 * EXERCISE: Order data access (ISP)
 *
 * Problem:
 * OrderRepository mixes CRUD, analytics and CSV export. The new
 * AnalyticsReadReplica is a read-only database replica used for dashboards.
 * It must implement save() and delete() and throw exceptions, and the
 * DashboardService can now see (and accidentally call) save().
 *
 * Goal: split the interface so each implementation and each client depends only
 * on what it actually uses.
 */
public class ReportRepositoryExercise {

    // TODO: Split OrderRepository into focused interfaces (e.g. OrderWriter, OrderReader, OrderAnalytics, OrderExporter).
    // TODO: Make PrimaryOrderRepository implement the ones it supports.
    // TODO: Make AnalyticsReadReplica implement only the read and analytics ones, with no throwing stubs.
    // TODO: Make DashboardService depend only on the analytics interface.
    interface OrderRepository {
        void save(String orderId);
        void delete(String orderId);
        String findById(String orderId);
        double totalRevenue();
        List<String> topProducts();
        String exportCsv();
    }

    static class AnalyticsReadReplica implements OrderRepository {
        public void save(String orderId) { throw new UnsupportedOperationException("read-only"); }
        public void delete(String orderId) { throw new UnsupportedOperationException("read-only"); }
        public String findById(String orderId) { return "order-" + orderId; }
        public double totalRevenue() { return 125_000.0; }
        public List<String> topProducts() { return List.of("Laptop", "Phone"); }
        public String exportCsv() { throw new UnsupportedOperationException("not supported"); }
    }

    static class DashboardService {
        private final OrderRepository repository;
        DashboardService(OrderRepository repository) { this.repository = repository; }

        void render() {
            System.out.println("Revenue: " + repository.totalRevenue());
            System.out.println("Top: " + repository.topProducts());
        }
    }

    public static void main(String[] args) {
        new DashboardService(new AnalyticsReadReplica()).render();
    }
}
