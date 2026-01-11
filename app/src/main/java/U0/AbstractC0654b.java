package u0;

import java.util.List;

/* renamed from: u0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0654b extends AbstractC0653a implements List {

    /* renamed from: a, reason: collision with root package name */
    public static final a f7442a = new a(null);

    /* renamed from: u0.b$a */
    public static final class a {
        public /* synthetic */ a(B0.e eVar) {
            this();
        }

        public final void a(int i2, int i3) {
            if (i2 < 0 || i2 >= i3) {
                throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
            }
        }

        public final void b(int i2, int i3) {
            if (i2 < 0 || i2 > i3) {
                throw new IndexOutOfBoundsException("index: " + i2 + ", size: " + i3);
            }
        }

        public final int c(int i2, int i3) {
            int i4 = i2 + (i2 >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                return i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            return i4;
        }

        private a() {
        }
    }
}
