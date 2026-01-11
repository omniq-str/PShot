package W0;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.InflaterInputStream;

/* loaded from: classes.dex */
public class c extends a {

    /* renamed from: p, reason: collision with root package name */
    private static final Logger f983p = Logger.getLogger(c.class.getName());

    /* renamed from: l, reason: collision with root package name */
    public final String f984l;

    /* renamed from: m, reason: collision with root package name */
    public final int f985m;

    /* renamed from: n, reason: collision with root package name */
    private final byte[] f986n;

    /* renamed from: o, reason: collision with root package name */
    private final byte[] f987o;

    public c(int i2, int i3, int i4, byte[] bArr) throws I0.e {
        super(i2, i3, i4, bArr);
        int iD = J0.c.d(bArr);
        if (iD < 0) {
            throw new I0.e("PngChunkIccp: No Profile Name");
        }
        byte[] bArr2 = new byte[iD];
        System.arraycopy(bArr, 0, bArr2, 0, iD);
        String str = new String(bArr2, StandardCharsets.ISO_8859_1);
        this.f984l = str;
        byte b2 = bArr[iD + 1];
        this.f985m = b2;
        int i5 = iD + 2;
        int length = bArr.length - i5;
        byte[] bArr3 = new byte[length];
        this.f986n = bArr3;
        System.arraycopy(bArr, i5, bArr3, 0, length);
        Logger logger = f983p;
        Level level = Level.FINEST;
        if (logger.isLoggable(level)) {
            logger.finest("ProfileName: " + str);
            logger.finest("ProfileName.length(): " + str.length());
            logger.finest("CompressionMethod: " + ((int) b2));
            logger.finest("CompressedProfileLength: " + length);
            logger.finest("bytes.length: " + bArr.length);
        }
        this.f987o = J0.c.f(new InflaterInputStream(new ByteArrayInputStream(bArr3)));
        if (logger.isLoggable(level)) {
            logger.finest("UncompressedProfile: " + bArr.length);
        }
    }
}
