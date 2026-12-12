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

    interface UploadableStorage {
        void upload(String file);
    }

    interface DownloadableStorage {
        String download(String file);
    }

    interface DeletableStorage {
        void delete(String file);
    }

    // TODO: Split FileStorage into smaller abstractions (e.g. ReadableStorage / WritableStorage / DeletableStorage).
    // TODO: Make S3Storage implement everything, but ArchiveStorage only what it truly supports.
    // TODO: Change CleanupJob to accept only storages that can delete, with no instanceof checks.

    static class S3Storage implements UploadableStorage, DownloadableStorage, DeletableStorage {
        @Override
        public void delete(String file) {
            System.out.println("Deleted " + file);
        }

        @Override
        public void upload(String file) {
            System.out.println("Uploaded " + file);
        }

        @Override
        public String download(String file) {
            return "content-of-" + file;
        }
    }

    static class ArchiveStorage implements DownloadableStorage, UploadableStorage {

        @Override
        public String download(String file) {
            return "content-of-" + file;
        }

        @Override
        public void upload(String file) {
            System.out.println("Uploaded " + file);
        }
    }

    static class CleanupJob {
        void run(List<DeletableStorage> storages) {
            for (DeletableStorage storage : storages) {
                storage.delete("tmp-report.csv");
            }
        }
    }

    public static void main(String[] args) {
        new CleanupJob().run(List.of(new S3Storage()));  // ArchiveStorage would not compile here, as intended
    }
}
