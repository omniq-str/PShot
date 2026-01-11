package u;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* renamed from: u.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0649a {

    /* renamed from: u.a$a, reason: collision with other inner class name */
    static class C0065a {
        static void a(Drawable drawable, float f2, float f3) {
            drawable.setHotspot(f2, f3);
        }

        static void b(Drawable drawable, int i2, int i3, int i4, int i5) {
            drawable.setHotspotBounds(i2, i3, i4, i5);
        }

        static void c(Drawable drawable, int i2) {
            drawable.setTint(i2);
        }

        static void d(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        static void e(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    /* renamed from: u.a$b */
    static class b {
        static boolean a(Drawable drawable, int i2) {
            return drawable.setLayoutDirection(i2);
        }
    }

    public static boolean a(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    public static void b(Drawable drawable, boolean z2) {
        drawable.setAutoMirrored(z2);
    }

    public static void c(Drawable drawable, float f2, float f3) {
        C0065a.a(drawable, f2, f3);
    }

    public static void d(Drawable drawable, int i2, int i3, int i4, int i5) {
        C0065a.b(drawable, i2, i3, i4, i5);
    }

    public static boolean e(Drawable drawable, int i2) {
        return b.a(drawable, i2);
    }

    public static void f(Drawable drawable, int i2) {
        C0065a.c(drawable, i2);
    }

    public static void g(Drawable drawable, ColorStateList colorStateList) {
        C0065a.d(drawable, colorStateList);
    }

    public static void h(Drawable drawable, PorterDuff.Mode mode) {
        C0065a.e(drawable, mode);
    }

    public static Drawable i(Drawable drawable) {
        return drawable;
    }
}
