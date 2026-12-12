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
    interface OrderWriter {
        void save(String orderId);
        void delete(String orderId);
    }

    interface OrderReader {
        String findById(String orderId);
    }

    interface OrderAnalytics {
        double totalRevenue();
        List<String> topProducts();
    }

    interface OrderExporter {
        String exportCsv();
    }

    static class PrimaryOrderRepository implements OrderWriter, OrderReader, OrderAnalytics, OrderExporter {

        @Override
        public double totalRevenue() {
            return 125_000.0;
        }

        @Override
        public List<String> topProducts() {
            return List.of("Laptop", "Phone");
        }

        @Override
        public String findById(String orderId) {
            return "order-" + orderId;
        }

        @Override
        public String exportCsv() {
                return "orderId,status\n101,COMPLETED";
        }

        @Override
        public void save(String orderId) {}

        @Override
        public void delete(String orderId) {}
    }

    static class AnalyticsReadReplica implements OrderReader, OrderAnalytics {
        public String findById(String orderId) {
            return "order-" + orderId;
        }

        public double totalRevenue() {
            return 125_000.0;
        }

        public List<String> topProducts() {
            return List.of("Laptop", "Phone");
        }
    }

    static class DashboardService {
        private final OrderAnalytics orderAnalytics;
        DashboardService(OrderAnalytics orderAnalytics)
        {
            this.orderAnalytics = orderAnalytics;
        }

        void render() {
            System.out.println("Revenue: " + orderAnalytics.totalRevenue());
            System.out.println("Top: " + orderAnalytics.topProducts());
        }
    }

    public static void main(String[] args) {
        new DashboardService(new AnalyticsReadReplica()).render();
    }
}