package t;

import android.graphics.Insets;
import android.graphics.Rect;

/* renamed from: t.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0631b {

    /* renamed from: e, reason: collision with root package name */
    public static final C0631b f7425e = new C0631b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f7426a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7427b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7428c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7429d;

    /* renamed from: t.b$a */
    static class a {
        static Insets a(int i2, int i3, int i4, int i5) {
            return Insets.of(i2, i3, i4, i5);
        }
    }

    private C0631b(int i2, int i3, int i4, int i5) {
        this.f7426a = i2;
        this.f7427b = i3;
        this.f7428c = i4;
        this.f7429d = i5;
    }

    public static C0631b a(C0631b c0631b, C0631b c0631b2) {
        return b(Math.max(c0631b.f7426a, c0631b2.f7426a), Math.max(c0631b.f7427b, c0631b2.f7427b), Math.max(c0631b.f7428c, c0631b2.f7428c), Math.max(c0631b.f7429d, c0631b2.f7429d));
    }

    public static C0631b b(int i2, int i3, int i4, int i5) {
        return (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) ? f7425e : new C0631b(i2, i3, i4, i5);
    }

    public static C0631b c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static C0631b d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return a.a(this.f7426a, this.f7427b, this.f7428c, this.f7429d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0631b.class != obj.getClass()) {
            return false;
        }
        C0631b c0631b = (C0631b) obj;
        return this.f7429d == c0631b.f7429d && this.f7426a == c0631b.f7426a && this.f7428c == c0631b.f7428c && this.f7427b == c0631b.f7427b;
    }

    public int hashCode() {
        return (((((this.f7426a * 31) + this.f7427b) * 31) + this.f7428c) * 31) + this.f7429d;
    }

    public String toString() {
        return "Insets{left=" + this.f7426a + ", top=" + this.f7427b + ", right=" + this.f7428c + ", bottom=" + this.f7429d + '}';
    }
}
