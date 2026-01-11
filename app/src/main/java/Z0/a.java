package Z0;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final InputStream f1018a;

    a(InputStream inputStream) {
        this.f1018a = inputStream;
    }

    private char a() throws IOException {
        int i2 = this.f1018a.read();
        if (i2 >= 0) {
            return (char) i2;
        }
        throw new IOException("HDR: Unexpected EOF");
    }

    public String b() throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            char cA = a();
            if (cA == '\n') {
                return sb.toString();
            }
            sb.append(cA);
        }
    }
}
