package E0;

import u0.z;
import w0.AbstractC0669c;

/* loaded from: classes.dex */
public class a implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public static final C0006a f209d = new C0006a(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f210a;

    /* renamed from: b, reason: collision with root package name */
    private final int f211b;

    /* renamed from: c, reason: collision with root package name */
    private final int f212c;

    /* renamed from: E0.a$a, reason: collision with other inner class name */
    public static final class C0006a {
        public /* synthetic */ C0006a(B0.e eVar) {
            this();
        }

        public final a a(int i2, int i3, int i4) {
            return new a(i2, i3, i4);
        }

        private C0006a() {
        }
    }

    public a(int i2, int i3, int i4) {
        if (i4 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i4 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f210a = i2;
        this.f211b = AbstractC0669c.b(i2, i3, i4);
        this.f212c = i4;
    }

    public final int a() {
        return this.f210a;
    }

    public final int b() {
        return this.f211b;
    }

    public final int c() {
        return this.f212c;
    }

    @Override // java.lang.Iterable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public z iterator() {
        return new b(this.f210a, this.f211b, this.f212c);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f210a != aVar.f210a || this.f211b != aVar.f211b || this.f212c != aVar.f212c) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.f212c + (((this.f210a * 31) + this.f211b) * 31);
    }

    public boolean isEmpty() {
        if (this.f212c > 0) {
            if (this.f210a <= this.f211b) {
                return false;
            }
        } else if (this.f210a >= this.f211b) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb;
        int i2;
        if (this.f212c > 0) {
            sb = new StringBuilder();
            sb.append(this.f210a);
            sb.append("..");
            sb.append(this.f211b);
            sb.append(" step ");
            i2 = this.f212c;
        } else {
            sb = new StringBuilder();
            sb.append(this.f210a);
            sb.append(" downTo ");
            sb.append(this.f211b);
            sb.append(" step ");
            i2 = -this.f212c;
        }
        sb.append(i2);
        return sb.toString();
    }
}
