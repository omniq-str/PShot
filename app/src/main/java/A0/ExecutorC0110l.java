package a0;

import java.util.concurrent.Executor;

/* renamed from: a0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class ExecutorC0110l implements Executor {
    ExecutorC0110l() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
