package T0;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public class b extends d {

    /* renamed from: f, reason: collision with root package name */
    private static final byte[] f895f = "Adobe".getBytes(StandardCharsets.US_ASCII);

    public b(int i2, byte[] bArr) {
        this(i2, bArr.length, new ByteArrayInputStream(bArr));
    }

    public b(int i2, int i3, InputStream inputStream) {
        super(i2, i3, inputStream);
    }
}
