package t;

import android.graphics.Paint;

/* renamed from: t.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0632c {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f7430a = new ThreadLocal();

    /* renamed from: t.c$a */
    static class a {
        static boolean a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    public static boolean a(Paint paint, String str) {
        return a.a(paint, str);
    }
}
