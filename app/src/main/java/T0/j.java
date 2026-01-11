package T0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class j extends i {

    /* renamed from: j, reason: collision with root package name */
    private static final Logger f914j = Logger.getLogger(j.class.getName());

    /* renamed from: e, reason: collision with root package name */
    public final int f915e;

    /* renamed from: f, reason: collision with root package name */
    public final int f916f;

    /* renamed from: g, reason: collision with root package name */
    public final int f917g;

    /* renamed from: h, reason: collision with root package name */
    public final int f918h;

    /* renamed from: i, reason: collision with root package name */
    private final a[] f919i;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f920a;

        /* renamed from: b, reason: collision with root package name */
        public final int f921b;

        /* renamed from: c, reason: collision with root package name */
        public final int f922c;

        /* renamed from: d, reason: collision with root package name */
        public final int f923d;

        public a(int i2, int i3, int i4, int i5) {
            this.f920a = i2;
            this.f921b = i3;
            this.f922c = i4;
            this.f923d = i5;
        }
    }

    public j(int i2, byte[] bArr) {
        this(i2, bArr.length, new ByteArrayInputStream(bArr));
    }

    @Override // T0.i
    public String e() {
        return "SOFN (SOF" + (this.f912c - 65472) + ") (" + f() + ")";
    }

    public j(int i2, int i3, InputStream inputStream) throws IOException, I0.e {
        super(i2, i3);
        Logger logger = f914j;
        if (logger.isLoggable(Level.FINEST)) {
            logger.finest("SOF0Segment marker_length: " + i3);
        }
        this.f918h = J0.c.o("Data_precision", inputStream, "Not a Valid JPEG File");
        this.f916f = J0.c.k("Image_height", inputStream, "Not a Valid JPEG File", c());
        this.f915e = J0.c.k("Image_Width", inputStream, "Not a Valid JPEG File", c());
        int iO = J0.c.o("Number_of_components", inputStream, "Not a Valid JPEG File");
        this.f917g = iO;
        if (iO < 0) {
            throw new I0.e("The number of components in a SOF0Segment cannot be less than 0!");
        }
        this.f919i = new a[iO];
        for (int i4 = 0; i4 < this.f917g; i4++) {
            byte bO = J0.c.o("ComponentIdentifier", inputStream, "Not a Valid JPEG File");
            byte bO2 = J0.c.o("SamplingFactors", inputStream, "Not a Valid JPEG File");
            this.f919i[i4] = new a(bO, (bO2 >> 4) & 15, bO2 & 15, J0.c.o("QuantTabDestSel", inputStream, "Not a Valid JPEG File"));
        }
    }
}
