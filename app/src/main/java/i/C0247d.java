package i;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: i.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0247d extends AbstractC0248e {

    /* renamed from: a, reason: collision with root package name */
    private final Object f5050a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final ExecutorService f5051b = Executors.newFixedThreadPool(4, new a());

    /* renamed from: c, reason: collision with root package name */
    private volatile Handler f5052c;

    /* renamed from: i.d$a */
    class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicInteger f5053a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f5053a.getAndIncrement());
            return thread;
        }
    }

    /* renamed from: i.d$b */
    private static class b {
        public static Handler a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    private static Handler d(Looper looper) {
        return b.a(looper);
    }

    @Override // i.AbstractC0248e
    public void a(Runnable runnable) {
        this.f5051b.execute(runnable);
    }

    @Override // i.AbstractC0248e
    public boolean b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // i.AbstractC0248e
    public void c(Runnable runnable) {
        if (this.f5052c == null) {
            synchronized (this.f5050a) {
                try {
                    if (this.f5052c == null) {
                        this.f5052c = d(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        this.f5052c.post(runnable);
    }
}
