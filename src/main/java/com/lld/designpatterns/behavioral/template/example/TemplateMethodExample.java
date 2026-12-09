package com.lld.designpatterns.behavioral.template.example;

import java.util.Arrays;
import java.util.List;

public class TemplateMethodExample {

    /** Abstract class with the template method */
    abstract static class DataImporter {

        /** The template method: final, so subclasses can't change the order of steps */
        public final void importData(String raw) {
            List<String> records = parse(raw);             // varies
            records.forEach(this::validate);               // shared
            save(records);                                 // shared
            afterImport(records.size());                   // optional hook
        }

        protected abstract List<String> parse(String raw); // subclasses MUST implement

        private void validate(String record) {
            if (record.isBlank()) throw new IllegalArgumentException("Empty record");
        }

        private void save(List<String> records) {
            System.out.println("  Saving " + records + " to DB");
        }

        protected void afterImport(int count) { }          // hook: subclasses MAY override
    }

    static class CsvImporter extends DataImporter {
        protected List<String> parse(String raw) {
            System.out.println("Parsing CSV");
            return Arrays.asList(raw.split(","));
        }
    }

    static class JsonImporter extends DataImporter {
        protected List<String> parse(String raw) {
            System.out.println("Parsing JSON array");
            return Arrays.stream(raw.replaceAll("[\\[\\]\"]", "").split(","))
                    .map(String::trim)
                    .toList();
        }

        @Override
        protected void afterImport(int count) {
            System.out.println("  JSON hook: published ImportCompleted event (" + count + " records)");
        }
    }

    public static void main(String[] args) {
        new CsvImporter().importData("alice,bob,carol");
        new JsonImporter().importData("[\"dave\", \"erin\"]");
    }
}
