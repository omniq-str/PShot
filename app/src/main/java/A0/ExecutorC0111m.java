package a0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: a0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class ExecutorC0111m implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f1046a = new Z.a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f1046a.post(runnable);
    }
}
