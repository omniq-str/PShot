package a1;

import java.util.Comparator;
import java.util.function.ToLongFunction;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: c, reason: collision with root package name */
    public static final Comparator f1062c = Comparator.comparingLong(new ToLongFunction() { // from class: a1.d
        @Override // java.util.function.ToLongFunction
        public final long applyAsLong(Object obj) {
            return ((e) obj).f1063a;
        }
    });

    /* renamed from: a, reason: collision with root package name */
    public final long f1063a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1064b;

    public static abstract class a extends e {

        /* renamed from: d, reason: collision with root package name */
        private final byte[] f1065d;

        public a(long j2, int i2, byte[] bArr) {
            super(j2, i2);
            this.f1065d = bArr;
        }
    }

    public e(long j2, int i2) {
        this.f1063a = j2;
        this.f1064b = i2;
    }
}
