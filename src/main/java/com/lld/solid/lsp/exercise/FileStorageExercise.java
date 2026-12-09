package com.lld.solid.lsp.exercise;

import java.util.List;

/**
 * EXERCISE: File storage (LSP)
 *
 * Problem:
 * Your platform stores invoices and reports. The compliance team added an
 * ArchiveStorage (write-once, read-many, as regulations require), so files can never be
 * deleted. It extends FileStorage and throws on delete(). The nightly CleanupJob
 * now crashes whenever it hits an archive bucket.
 *
 * Goal: redesign the hierarchy so every subtype can safely replace its parent.
 */
public class FileStorageExercise {

    // TODO: Split FileStorage into smaller abstractions (e.g. ReadableStorage / WritableStorage / DeletableStorage).
    // TODO: Make S3Storage implement everything, but ArchiveStorage only what it truly supports.
    // TODO: Change CleanupJob to accept only storages that can delete, with no instanceof checks.
    static class FileStorage {
        void upload(String file) { System.out.println("Uploaded " + file); }
        String download(String file) { return "content-of-" + file; }
        void delete(String file) { System.out.println("Deleted " + file); }
    }

    static class S3Storage extends FileStorage { }

    static class ArchiveStorage extends FileStorage {
        @Override
        void delete(String file) {
            throw new UnsupportedOperationException("Archive is write-once, cannot delete");
        }
    }

    static class CleanupJob {
        void run(List<FileStorage> storages) {
            for (FileStorage storage : storages) {
                storage.delete("tmp-report.csv");
            }
        }
    }

    public static void main(String[] args) {
        new CleanupJob().run(List.of(new S3Storage(), new ArchiveStorage()));  // crashes
    }
}
