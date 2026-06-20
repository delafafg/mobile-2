package ru.mirea.nefimov.securitymonitor.data.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AppExecutors {
    private final ExecutorService ioExecutor = Executors.newSingleThreadExecutor();

    public ExecutorService io() {
        return ioExecutor;
    }
}
