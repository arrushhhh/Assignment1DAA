package org.example;

import java.io.*;
import java.nio.file.*;
import java.time.Instant;

public class CSVWriter {
    private final Path out;
    private final boolean wroteHeader;
    public CSVWriter(String path) throws IOException {
        this.out = Paths.get(path);
        wroteHeader = Files.exists(out);
        if (!wroteHeader) Files.writeString(out, "timestamp,algorithm,n,time_ms,comparisons,swaps,allocations,maxDepth\n", StandardOpenOption.CREATE);
    }
    public synchronized void write(String algorithm, int n, long timeMs, Metrics m) throws IOException {
        String line = String.format("%s,%s,%d,%d,%d,%d,%d,%d\n",
                Instant.now().toString(), algorithm, n, timeMs,
                m.comparisons.get(), m.swaps.get(), m.allocations.get(), m.getMaxDepth());
        Files.writeString(out, line, StandardOpenOption.APPEND);
    }
}
