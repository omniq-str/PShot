package y;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
abstract class l {

    private static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private String f7503a;

        /* renamed from: b, reason: collision with root package name */
        private int f7504b;

        /* renamed from: y.l$a$a, reason: collision with other inner class name */
        private static class C0069a extends Thread {

            /* renamed from: a, reason: collision with root package name */
            private final int f7505a;

            C0069a(Runnable runnable, String str, int i2) {
                super(runnable, str);
                this.f7505a = i2;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(this.f7505a);
                super.run();
            }
        }

        a(String str, int i2) {
            this.f7503a = str;
            this.f7504b = i2;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0069a(runnable, this.f7503a, this.f7504b);
        }
    }

    private static class b implements Executor {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f7506a;

        b(Handler handler) {
            this.f7506a = (Handler) A.e.f(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f7506a.post((Runnable) A.e.f(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f7506a + " is shutting down");
        }
    }

    private static class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private Callable f7507a;

        /* renamed from: b, reason: collision with root package name */
        private A.a f7508b;

        /* renamed from: c, reason: collision with root package name */
        private Handler f7509c;

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ A.a f7510a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f7511b;

            a(A.a aVar, Object obj) {
                this.f7510a = aVar;
                this.f7511b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f7510a.a(this.f7511b);
            }
        }

        c(Handler handler, Callable callable, A.a aVar) {
            this.f7507a = callable;
            this.f7508b = aVar;
            this.f7509c = handler;
        }

        @Override // java.lang.Runnable
        public void run() throws Exception {
            Object objCall;
            try {
                objCall = this.f7507a.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f7509c.post(new a(this.f7508b, objCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i2, int i3) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i3, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i2));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static void c(Executor executor, Callable callable, A.a aVar) {
        executor.execute(new c(AbstractC0675b.a(), callable, aVar));
    }

    static Object d(ExecutorService executorService, Callable callable, int i2) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i2, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            throw e2;
        } catch (ExecutionException e3) {
            throw new RuntimeException(e3);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
