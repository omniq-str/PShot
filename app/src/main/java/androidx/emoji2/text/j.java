package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.emoji2.text.e;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import t.AbstractC0639j;
import y.k;

/* loaded from: classes.dex */
public class j extends e.c {

    /* renamed from: k, reason: collision with root package name */
    private static final a f2716k = new a();

    public static class a {
        public Typeface a(Context context, k.b bVar) {
            return y.k.a(context, null, new k.b[]{bVar});
        }

        public k.a b(Context context, y.e eVar) {
            return y.k.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements e.h {

        /* renamed from: a, reason: collision with root package name */
        private final Context f2717a;

        /* renamed from: b, reason: collision with root package name */
        private final y.e f2718b;

        /* renamed from: c, reason: collision with root package name */
        private final a f2719c;

        /* renamed from: d, reason: collision with root package name */
        private final Object f2720d = new Object();

        /* renamed from: e, reason: collision with root package name */
        private Handler f2721e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f2722f;

        /* renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f2723g;

        /* renamed from: h, reason: collision with root package name */
        e.i f2724h;

        /* renamed from: i, reason: collision with root package name */
        private ContentObserver f2725i;

        /* renamed from: j, reason: collision with root package name */
        private Runnable f2726j;

        b(Context context, y.e eVar, a aVar) {
            A.e.g(context, "Context cannot be null");
            A.e.g(eVar, "FontRequest cannot be null");
            this.f2717a = context.getApplicationContext();
            this.f2718b = eVar;
            this.f2719c = aVar;
        }

        private void b() {
            synchronized (this.f2720d) {
                try {
                    this.f2724h = null;
                    ContentObserver contentObserver = this.f2725i;
                    if (contentObserver != null) {
                        this.f2719c.c(this.f2717a, contentObserver);
                        this.f2725i = null;
                    }
                    Handler handler = this.f2721e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f2726j);
                    }
                    this.f2721e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f2723g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f2722f = null;
                    this.f2723g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private k.b e() {
            try {
                k.a aVarB = this.f2719c.b(this.f2717a, this.f2718b);
                if (aVarB.e() == 0) {
                    k.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.e() + ")");
            } catch (PackageManager.NameNotFoundException e2) {
                throw new RuntimeException("provider not found", e2);
            }
        }

        @Override // androidx.emoji2.text.e.h
        public void a(e.i iVar) {
            A.e.g(iVar, "LoaderCallback cannot be null");
            synchronized (this.f2720d) {
                this.f2724h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f2720d) {
                try {
                    if (this.f2724h == null) {
                        return;
                    }
                    try {
                        k.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f2720d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            x.e.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f2719c.a(this.f2717a, bVarE);
                            ByteBuffer byteBufferA = AbstractC0639j.a(this.f2717a, null, bVarE.d());
                            if (byteBufferA == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            m mVarB = m.b(typefaceA, byteBufferA);
                            x.e.b();
                            synchronized (this.f2720d) {
                                try {
                                    e.i iVar = this.f2724h;
                                    if (iVar != null) {
                                        iVar.b(mVarB);
                                    }
                                } finally {
                                }
                            }
                            b();
                        } catch (Throwable th) {
                            x.e.b();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (this.f2720d) {
                            try {
                                e.i iVar2 = this.f2724h;
                                if (iVar2 != null) {
                                    iVar2.a(th2);
                                }
                                b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        void d() {
            synchronized (this.f2720d) {
                try {
                    if (this.f2724h == null) {
                        return;
                    }
                    if (this.f2722f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = androidx.emoji2.text.b.b("emojiCompat");
                        this.f2723g = threadPoolExecutorB;
                        this.f2722f = threadPoolExecutorB;
                    }
                    this.f2722f.execute(new Runnable() { // from class: androidx.emoji2.text.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f2727a.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f2720d) {
                this.f2722f = executor;
            }
        }
    }

    public j(Context context, y.e eVar) {
        super(new b(context, eVar, f2716k));
    }

    public j c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
