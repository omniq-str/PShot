package k;

import java.util.ConcurrentModificationException;
import l.AbstractC0258a;

/* loaded from: classes.dex */
public abstract class d {
    public static final void a(C0254b c0254b, int i2) {
        B0.i.e(c0254b, "<this>");
        c0254b.h(new int[i2]);
        c0254b.g(new Object[i2]);
    }

    public static final int b(C0254b c0254b, int i2) {
        B0.i.e(c0254b, "<this>");
        try {
            return AbstractC0258a.a(c0254b.c(), c0254b.e(), i2);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final int c(C0254b c0254b, Object obj, int i2) {
        B0.i.e(c0254b, "<this>");
        int iE = c0254b.e();
        if (iE == 0) {
            return -1;
        }
        int iB = b(c0254b, i2);
        if (iB < 0 || B0.i.a(obj, c0254b.b()[iB])) {
            return iB;
        }
        int i3 = iB + 1;
        while (i3 < iE && c0254b.c()[i3] == i2) {
            if (B0.i.a(obj, c0254b.b()[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iB - 1; i4 >= 0 && c0254b.c()[i4] == i2; i4--) {
            if (B0.i.a(obj, c0254b.b()[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    public static final int d(C0254b c0254b) {
        B0.i.e(c0254b, "<this>");
        return c(c0254b, null, 0);
    }
}
