package B;

import android.view.DisplayCutout;

/* renamed from: B.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0088q {

    /* renamed from: a, reason: collision with root package name */
    private final DisplayCutout f95a;

    /* renamed from: B.q$a */
    static class a {
        static int a(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        static int b(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        static int c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        static int d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    private C0088q(DisplayCutout displayCutout) {
        this.f95a = displayCutout;
    }

    static C0088q e(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C0088q(displayCutout);
    }

    public int a() {
        return a.a(this.f95a);
    }

    public int b() {
        return a.b(this.f95a);
    }

    public int c() {
        return a.c(this.f95a);
    }

    public int d() {
        return a.d(this.f95a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0088q.class != obj.getClass()) {
            return false;
        }
        return A.c.a(this.f95a, ((C0088q) obj).f95a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f95a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f95a + "}";
    }
}
