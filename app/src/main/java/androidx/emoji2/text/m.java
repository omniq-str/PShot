package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final H.b f2731a;

    /* renamed from: b, reason: collision with root package name */
    private final char[] f2732b;

    /* renamed from: c, reason: collision with root package name */
    private final a f2733c = new a(1024);

    /* renamed from: d, reason: collision with root package name */
    private final Typeface f2734d;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final SparseArray f2735a;

        /* renamed from: b, reason: collision with root package name */
        private o f2736b;

        private a() {
            this(1);
        }

        a a(int i2) {
            SparseArray sparseArray = this.f2735a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i2);
        }

        final o b() {
            return this.f2736b;
        }

        void c(o oVar, int i2, int i3) {
            a aVarA = a(oVar.b(i2));
            if (aVarA == null) {
                aVarA = new a();
                this.f2735a.put(oVar.b(i2), aVarA);
            }
            if (i3 > i2) {
                aVarA.c(oVar, i2 + 1, i3);
            } else {
                aVarA.f2736b = oVar;
            }
        }

        a(int i2) {
            this.f2735a = new SparseArray(i2);
        }
    }

    private m(Typeface typeface, H.b bVar) {
        this.f2734d = typeface;
        this.f2731a = bVar;
        this.f2732b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(H.b bVar) {
        int iK = bVar.k();
        for (int i2 = 0; i2 < iK; i2++) {
            o oVar = new o(this, i2);
            Character.toChars(oVar.f(), this.f2732b, i2 * 2);
            h(oVar);
        }
    }

    public static m b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            x.e.a("EmojiCompat.MetadataRepo.create");
            return new m(typeface, l.b(byteBuffer));
        } finally {
            x.e.b();
        }
    }

    public char[] c() {
        return this.f2732b;
    }

    public H.b d() {
        return this.f2731a;
    }

    int e() {
        return this.f2731a.l();
    }

    a f() {
        return this.f2733c;
    }

    Typeface g() {
        return this.f2734d;
    }

    void h(o oVar) {
        A.e.g(oVar, "emoji metadata cannot be null");
        A.e.a(oVar.c() > 0, "invalid metadata codepoint length");
        this.f2733c.c(oVar, 0, oVar.c() - 1);
    }
}
