package org.example;

import java.util.concurrent.atomic.AtomicLong;

public class Metrics {
    public final AtomicLong comparisons = new AtomicLong();
    public final AtomicLong swaps = new AtomicLong();
    public final AtomicLong allocations = new AtomicLong();
    private final ThreadLocal<Integer> depth = ThreadLocal.withInitial(() -> 0);
    private final AtomicLong maxDepth = new AtomicLong();

    public void enterRecursion() {
        int d = depth.get() + 1;
        depth.set(d);
        maxDepth.updateAndGet(prev -> Math.max(prev, d));
    }
    public void exitRecursion() {
        depth.set(Math.max(0, depth.get() - 1));
    }
    public long getMaxDepth() { return maxDepth.get(); }

    public void incComparisons(long n) { comparisons.addAndGet(n); }
    public void incSwaps(long n) { swaps.addAndGet(n); }
    public void incAllocations(long n) { allocations.addAndGet(n); }

    public void reset() {
        comparisons.set(0);
        swaps.set(0);
        allocations.set(0);
        maxDepth.set(0);
    }
}
