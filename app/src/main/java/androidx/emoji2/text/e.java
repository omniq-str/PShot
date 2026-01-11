package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k.C0254b;

/* loaded from: classes.dex */
public class e {

    /* renamed from: o, reason: collision with root package name */
    private static final Object f2658o = new Object();

    /* renamed from: p, reason: collision with root package name */
    private static final Object f2659p = new Object();

    /* renamed from: q, reason: collision with root package name */
    private static volatile e f2660q;

    /* renamed from: b, reason: collision with root package name */
    private final Set f2662b;

    /* renamed from: e, reason: collision with root package name */
    private final b f2665e;

    /* renamed from: f, reason: collision with root package name */
    final h f2666f;

    /* renamed from: g, reason: collision with root package name */
    private final j f2667g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f2668h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f2669i;

    /* renamed from: j, reason: collision with root package name */
    final int[] f2670j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f2671k;

    /* renamed from: l, reason: collision with root package name */
    private final int f2672l;

    /* renamed from: m, reason: collision with root package name */
    private final int f2673m;

    /* renamed from: n, reason: collision with root package name */
    private final InterfaceC0032e f2674n;

    /* renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f2661a = new ReentrantReadWriteLock();

    /* renamed from: c, reason: collision with root package name */
    private volatile int f2663c = 3;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f2664d = new Handler(Looper.getMainLooper());

    private static final class a extends b {

        /* renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.h f2675b;

        /* renamed from: c, reason: collision with root package name */
        private volatile m f2676c;

        /* renamed from: androidx.emoji2.text.e$a$a, reason: collision with other inner class name */
        class C0031a extends i {
            C0031a() {
            }

            @Override // androidx.emoji2.text.e.i
            public void a(Throwable th) {
                a.this.f2678a.n(th);
            }

            @Override // androidx.emoji2.text.e.i
            public void b(m mVar) {
                a.this.d(mVar);
            }
        }

        a(e eVar) {
            super(eVar);
        }

        @Override // androidx.emoji2.text.e.b
        void a() {
            try {
                this.f2678a.f2666f.a(new C0031a());
            } catch (Throwable th) {
                this.f2678a.n(th);
            }
        }

        @Override // androidx.emoji2.text.e.b
        CharSequence b(CharSequence charSequence, int i2, int i3, int i4, boolean z2) {
            return this.f2675b.h(charSequence, i2, i3, i4, z2);
        }

        @Override // androidx.emoji2.text.e.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f2676c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f2678a.f2668h);
        }

        void d(m mVar) {
            if (mVar == null) {
                this.f2678a.n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f2676c = mVar;
            m mVar2 = this.f2676c;
            j jVar = this.f2678a.f2667g;
            InterfaceC0032e interfaceC0032e = this.f2678a.f2674n;
            e eVar = this.f2678a;
            this.f2675b = new androidx.emoji2.text.h(mVar2, jVar, interfaceC0032e, eVar.f2669i, eVar.f2670j, androidx.emoji2.text.g.a());
            this.f2678a.o();
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final e f2678a;

        b(e eVar) {
            this.f2678a = eVar;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i2, int i3, int i4, boolean z2);

        abstract void c(EditorInfo editorInfo);
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final h f2679a;

        /* renamed from: b, reason: collision with root package name */
        j f2680b;

        /* renamed from: c, reason: collision with root package name */
        boolean f2681c;

        /* renamed from: d, reason: collision with root package name */
        boolean f2682d;

        /* renamed from: e, reason: collision with root package name */
        int[] f2683e;

        /* renamed from: f, reason: collision with root package name */
        Set f2684f;

        /* renamed from: g, reason: collision with root package name */
        boolean f2685g;

        /* renamed from: h, reason: collision with root package name */
        int f2686h = -16711936;

        /* renamed from: i, reason: collision with root package name */
        int f2687i = 0;

        /* renamed from: j, reason: collision with root package name */
        InterfaceC0032e f2688j = new androidx.emoji2.text.d();

        protected c(h hVar) {
            A.e.g(hVar, "metadataLoader cannot be null.");
            this.f2679a = hVar;
        }

        protected final h a() {
            return this.f2679a;
        }

        public c b(int i2) {
            this.f2687i = i2;
            return this;
        }
    }

    public static class d implements j {
        @Override // androidx.emoji2.text.e.j
        public androidx.emoji2.text.i a(o oVar) {
            return new p(oVar);
        }
    }

    /* renamed from: androidx.emoji2.text.e$e, reason: collision with other inner class name */
    public interface InterfaceC0032e {
        boolean a(CharSequence charSequence, int i2, int i3, int i4);
    }

    public static abstract class f {
        public void a(Throwable th) {
        }

        public void b() {
        }
    }

    private static class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final List f2689a;

        /* renamed from: b, reason: collision with root package name */
        private final Throwable f2690b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2691c;

        g(f fVar, int i2) {
            this(Arrays.asList((f) A.e.g(fVar, "initCallback cannot be null")), i2, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2689a.size();
            int i2 = 0;
            if (this.f2691c != 1) {
                while (i2 < size) {
                    ((f) this.f2689a.get(i2)).a(this.f2690b);
                    i2++;
                }
            } else {
                while (i2 < size) {
                    ((f) this.f2689a.get(i2)).b();
                    i2++;
                }
            }
        }

        g(Collection collection, int i2) {
            this(collection, i2, null);
        }

        g(Collection collection, int i2, Throwable th) {
            A.e.g(collection, "initCallbacks cannot be null");
            this.f2689a = new ArrayList(collection);
            this.f2691c = i2;
            this.f2690b = th;
        }
    }

    public interface h {
        void a(i iVar);
    }

    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(m mVar);
    }

    public interface j {
        androidx.emoji2.text.i a(o oVar);
    }

    private e(c cVar) {
        this.f2668h = cVar.f2681c;
        this.f2669i = cVar.f2682d;
        this.f2670j = cVar.f2683e;
        this.f2671k = cVar.f2685g;
        this.f2672l = cVar.f2686h;
        this.f2666f = cVar.f2679a;
        this.f2673m = cVar.f2687i;
        this.f2674n = cVar.f2688j;
        C0254b c0254b = new C0254b();
        this.f2662b = c0254b;
        j jVar = cVar.f2680b;
        this.f2667g = jVar == null ? new d() : jVar;
        Set set = cVar.f2684f;
        if (set != null && !set.isEmpty()) {
            c0254b.addAll(cVar.f2684f);
        }
        this.f2665e = new a(this);
        m();
    }

    public static e c() {
        e eVar;
        synchronized (f2658o) {
            eVar = f2660q;
            A.e.h(eVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return eVar;
    }

    public static boolean f(InputConnection inputConnection, Editable editable, int i2, int i3, boolean z2) {
        return androidx.emoji2.text.h.b(inputConnection, editable, i2, i3, z2);
    }

    public static boolean g(Editable editable, int i2, KeyEvent keyEvent) {
        return androidx.emoji2.text.h.c(editable, i2, keyEvent);
    }

    public static e h(c cVar) {
        e eVar = f2660q;
        if (eVar == null) {
            synchronized (f2658o) {
                try {
                    eVar = f2660q;
                    if (eVar == null) {
                        eVar = new e(cVar);
                        f2660q = eVar;
                    }
                } finally {
                }
            }
        }
        return eVar;
    }

    public static boolean i() {
        return f2660q != null;
    }

    private boolean k() {
        return e() == 1;
    }

    private void m() {
        this.f2661a.writeLock().lock();
        try {
            if (this.f2673m == 0) {
                this.f2663c = 0;
            }
            this.f2661a.writeLock().unlock();
            if (e() == 0) {
                this.f2665e.a();
            }
        } catch (Throwable th) {
            this.f2661a.writeLock().unlock();
            throw th;
        }
    }

    public int d() {
        return this.f2672l;
    }

    public int e() {
        this.f2661a.readLock().lock();
        try {
            return this.f2663c;
        } finally {
            this.f2661a.readLock().unlock();
        }
    }

    public boolean j() {
        return this.f2671k;
    }

    public void l() {
        A.e.h(this.f2673m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (k()) {
            return;
        }
        this.f2661a.writeLock().lock();
        try {
            if (this.f2663c == 0) {
                return;
            }
            this.f2663c = 0;
            this.f2661a.writeLock().unlock();
            this.f2665e.a();
        } finally {
            this.f2661a.writeLock().unlock();
        }
    }

    void n(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f2661a.writeLock().lock();
        try {
            this.f2663c = 2;
            arrayList.addAll(this.f2662b);
            this.f2662b.clear();
            this.f2661a.writeLock().unlock();
            this.f2664d.post(new g(arrayList, this.f2663c, th));
        } catch (Throwable th2) {
            this.f2661a.writeLock().unlock();
            throw th2;
        }
    }

    void o() {
        ArrayList arrayList = new ArrayList();
        this.f2661a.writeLock().lock();
        try {
            this.f2663c = 1;
            arrayList.addAll(this.f2662b);
            this.f2662b.clear();
            this.f2661a.writeLock().unlock();
            this.f2664d.post(new g(arrayList, this.f2663c));
        } catch (Throwable th) {
            this.f2661a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence p(CharSequence charSequence) {
        return q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence q(CharSequence charSequence, int i2, int i3) {
        return r(charSequence, i2, i3, Integer.MAX_VALUE);
    }

    public CharSequence r(CharSequence charSequence, int i2, int i3, int i4) {
        return s(charSequence, i2, i3, i4, 0);
    }

    public CharSequence s(CharSequence charSequence, int i2, int i3, int i4, int i5) {
        boolean z2;
        A.e.h(k(), "Not initialized yet");
        A.e.d(i2, "start cannot be negative");
        A.e.d(i3, "end cannot be negative");
        A.e.d(i4, "maxEmojiCount cannot be negative");
        A.e.a(i2 <= i3, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        A.e.a(i2 <= charSequence.length(), "start should be < than charSequence length");
        A.e.a(i3 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i2 == i3) {
            return charSequence;
        }
        if (i5 != 1) {
            z2 = i5 != 2 ? this.f2668h : false;
        } else {
            z2 = true;
        }
        return this.f2665e.b(charSequence, i2, i3, i4, z2);
    }

    public void t(f fVar) {
        A.e.g(fVar, "initCallback cannot be null");
        this.f2661a.writeLock().lock();
        try {
            if (this.f2663c == 1 || this.f2663c == 2) {
                this.f2664d.post(new g(fVar, this.f2663c));
            } else {
                this.f2662b.add(fVar);
            }
            this.f2661a.writeLock().unlock();
        } catch (Throwable th) {
            this.f2661a.writeLock().unlock();
            throw th;
        }
    }

    public void u(f fVar) {
        A.e.g(fVar, "initCallback cannot be null");
        this.f2661a.writeLock().lock();
        try {
            this.f2662b.remove(fVar);
        } finally {
            this.f2661a.writeLock().unlock();
        }
    }

    public void v(EditorInfo editorInfo) {
        if (!k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f2665e.c(editorInfo);
    }
}
