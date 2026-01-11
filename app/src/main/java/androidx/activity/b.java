package androidx.activity;

import android.window.BackEvent;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final a f1224e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final float f1225a;

    /* renamed from: b, reason: collision with root package name */
    private final float f1226b;

    /* renamed from: c, reason: collision with root package name */
    private final float f1227c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1228d;

    public static final class a {
        public /* synthetic */ a(B0.e eVar) {
            this();
        }

        private a() {
        }
    }

    public b(float f2, float f3, float f4, int i2) {
        this.f1225a = f2;
        this.f1226b = f3;
        this.f1227c = f4;
        this.f1228d = i2;
    }

    public final float a() {
        return this.f1227c;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f1225a + ", touchY=" + this.f1226b + ", progress=" + this.f1227c + ", swipeEdge=" + this.f1228d + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(BackEvent backEvent) {
        B0.i.e(backEvent, "backEvent");
        androidx.activity.a aVar = androidx.activity.a.f1223a;
        this(aVar.d(backEvent), aVar.e(backEvent), aVar.b(backEvent), aVar.c(backEvent));
    }
}
