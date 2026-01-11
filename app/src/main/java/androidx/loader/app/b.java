package androidx.loader.app;

import androidx.lifecycle.A;
import androidx.lifecycle.k;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import k.j;

/* loaded from: classes.dex */
class b extends androidx.loader.app.a {

    /* renamed from: a, reason: collision with root package name */
    private final k f3306a;

    /* renamed from: b, reason: collision with root package name */
    private final a f3307b;

    static class a extends x {

        /* renamed from: f, reason: collision with root package name */
        private static final y.b f3308f = new C0042a();

        /* renamed from: d, reason: collision with root package name */
        private j f3309d = new j();

        /* renamed from: e, reason: collision with root package name */
        private boolean f3310e = false;

        /* renamed from: androidx.loader.app.b$a$a, reason: collision with other inner class name */
        static class C0042a implements y.b {
            C0042a() {
            }

            @Override // androidx.lifecycle.y.b
            public x a(Class cls) {
                return new a();
            }
        }

        a() {
        }

        static a f(A a2) {
            return (a) new y(a2, f3308f).a(a.class);
        }

        @Override // androidx.lifecycle.x
        protected void d() {
            super.d();
            if (this.f3309d.g() <= 0) {
                this.f3309d.b();
            } else {
                android.support.v4.media.session.b.a(this.f3309d.h(0));
                throw null;
            }
        }

        public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f3309d.g() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("    ");
                if (this.f3309d.g() <= 0) {
                    return;
                }
                android.support.v4.media.session.b.a(this.f3309d.h(0));
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.f3309d.e(0));
                printWriter.print(": ");
                throw null;
            }
        }

        void g() {
            if (this.f3309d.g() <= 0) {
                return;
            }
            android.support.v4.media.session.b.a(this.f3309d.h(0));
            throw null;
        }
    }

    b(k kVar, A a2) {
        this.f3306a = kVar;
        this.f3307b = a.f(a2);
    }

    @Override // androidx.loader.app.a
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f3307b.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.f3307b.g();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        A.b.a(this.f3306a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
