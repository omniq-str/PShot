package T0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class f extends i {

    /* renamed from: e, reason: collision with root package name */
    public final List f899e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f900a;

        /* renamed from: b, reason: collision with root package name */
        public final int f901b;

        /* renamed from: c, reason: collision with root package name */
        private final int[] f902c;

        public a(int i2, int i3, int[] iArr) {
            this.f900a = i2;
            this.f901b = i3;
            this.f902c = iArr;
        }
    }

    public f(int i2, byte[] bArr) {
        this(i2, bArr.length, new ByteArrayInputStream(bArr));
    }

    @Override // T0.i
    public String e() {
        return "DQT (" + f() + ")";
    }

    public f(int i2, int i3, InputStream inputStream) throws IOException, I0.e {
        super(i2, i3);
        this.f899e = new ArrayList();
        while (i3 > 0) {
            byte bO = J0.c.o("QuantizationTablePrecisionAndDestination", inputStream, "Not a Valid JPEG File");
            i3--;
            int i4 = (bO >> 4) & 15;
            int i5 = bO & 15;
            int[] iArr = new int[64];
            for (int i6 = 0; i6 < 64; i6++) {
                if (i4 == 0) {
                    iArr[i6] = J0.c.o("QuantizationTableElement", inputStream, "Not a Valid JPEG File") & 255;
                    i3--;
                } else {
                    if (i4 != 1) {
                        throw new I0.e("Quantization table precision '" + i4 + "' is invalid");
                    }
                    iArr[i6] = J0.c.k("QuantizationTableElement", inputStream, "Not a Valid JPEG File", c());
                    i3 -= 2;
                }
            }
            this.f899e.add(new a(i4, i5, iArr));
        }
    }
}
