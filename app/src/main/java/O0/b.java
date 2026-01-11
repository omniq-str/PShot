package O0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
class b extends c {

    /* renamed from: b, reason: collision with root package name */
    final List f507b;

    b(int i2, List list) {
        super(i2);
        this.f507b = list;
    }

    public byte[] a() {
        return b(false);
    }

    public byte[] b(boolean z2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i2 = 0; i2 < this.f507b.size(); i2++) {
            byte[] bArr = (byte[]) this.f507b.get(i2);
            if (z2 && i2 > 0) {
                byteArrayOutputStream.write(bArr.length);
            }
            byteArrayOutputStream.write(bArr);
        }
        return byteArrayOutputStream.toByteArray();
    }
}
