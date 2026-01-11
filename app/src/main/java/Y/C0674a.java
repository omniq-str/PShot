package y;

import android.graphics.Typeface;
import java.util.concurrent.Executor;
import y.i;
import y.k;

/* renamed from: y.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0674a {

    /* renamed from: a, reason: collision with root package name */
    private final k.c f7460a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f7461b;

    /* renamed from: y.a$a, reason: collision with other inner class name */
    class RunnableC0068a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k.c f7462a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f7463b;

        RunnableC0068a(k.c cVar, Typeface typeface) {
            this.f7462a = cVar;
            this.f7463b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7462a.b(this.f7463b);
        }
    }

    /* renamed from: y.a$b */
    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k.c f7465a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7466b;

        b(k.c cVar, int i2) {
            this.f7465a = cVar;
            this.f7466b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7465a.a(this.f7466b);
        }
    }

    C0674a(k.c cVar, Executor executor) {
        this.f7460a = cVar;
        this.f7461b = executor;
    }

    private void a(int i2) {
        this.f7461b.execute(new b(this.f7460a, i2));
    }

    private void c(Typeface typeface) {
        this.f7461b.execute(new RunnableC0068a(this.f7460a, typeface));
    }

    void b(i.e eVar) {
        if (eVar.a()) {
            c(eVar.f7494a);
        } else {
            a(eVar.f7495b);
        }
    }
}
