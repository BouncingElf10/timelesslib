package dev.bouncingelf10.timelesslib.api.scheduler;

import dev.bouncingelf10.timelesslib.api.time.Duration;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

final class SequenceHandle<T> implements TaskHandle {
    private final ResourceLocation id;
    private final Scheduler<T> scheduler;
    private final List<Sequence.Step<T>> steps;
    private final AtomicBoolean cancelled = new AtomicBoolean(false);
    private final AtomicBoolean paused = new AtomicBoolean(false);
    private final AtomicInteger nextStep = new AtomicInteger(0);
    private volatile TaskHandle current;

    SequenceHandle(ResourceLocation id, Scheduler<T> scheduler, List<Sequence.Step<T>> steps) {
        this.id = id;
        this.scheduler = scheduler;
        this.steps = steps;
    }

    synchronized void runStep(int index) {
        if (cancelled.get()) return;
        if (index >= steps.size()) {
            scheduler.tasks.remove(id);
            return;
        }

        Sequence.Step<T> step = steps.get(index);
        current = scheduler.after(step.delay(), ctx -> {
            if (cancelled.get() || !nextStep.compareAndSet(index, index + 1)) return;
            try {
                step.action().accept(ctx);
            } finally {
                runStep(index + 1);
            }
        });
        if (paused.get()) current.pause();
    }

    @Override
    public synchronized boolean cancel() {
        if (!cancelled.compareAndSet(false, true)) return false;
        TaskHandle handle = current;
        if (handle != null) handle.cancel();
        scheduler.tasks.remove(id);
        return true;
    }

    private boolean isDone() { return cancelled.get() || nextStep.get() >= steps.size(); }

    @Override
    public synchronized boolean pause() {
        if (isDone() || !paused.compareAndSet(false, true)) return false;
        current.pause();
        return true;
    }

    @Override
    public synchronized boolean resume() {
        if (isDone() || !paused.compareAndSet(true, false)) return false;
        current.resume();
        return true;
    }

    @Override
    public synchronized boolean runNow() {
        if (isDone() || paused.get() || !current.runNow()) return false;
        current.cancel();
        return true;
    }

    @Override public boolean pauseOrUnpause() { return !paused.get() ? pause() : resume(); }
    @Override public boolean isCancelled() { return cancelled.get(); }
    @Override public boolean isPaused() { return paused.get(); }
    @Override public boolean isRunning() { TaskHandle handle = current; return handle != null && handle.isRunning(); }
    @Override public boolean isScheduled() { TaskHandle handle = current; return handle != null && handle.isScheduled(); }
    @Override public Optional<Duration> getRemainingDelay() { TaskHandle handle = current; return handle == null ? Optional.empty() : handle.getRemainingDelay(); }
    @Override public Optional<Duration> getPeriod() { return Optional.empty(); }
    @Override public ResourceLocation id() { return id; }
}
