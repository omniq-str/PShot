package q0;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: q0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class ExecutorC0579p implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f7153a;

    public ExecutorC0579p(Handler handler) {
        this.f7153a = handler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f7153a.post(runnable);
    }
}
