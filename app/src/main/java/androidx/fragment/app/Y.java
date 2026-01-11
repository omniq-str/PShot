package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* loaded from: classes.dex */
final class Y extends Writer {

    /* renamed from: a, reason: collision with root package name */
    private final String f3026a;

    /* renamed from: b, reason: collision with root package name */
    private StringBuilder f3027b = new StringBuilder(128);

    Y(String str) {
        this.f3026a = str;
    }

    private void a() {
        if (this.f3027b.length() > 0) {
            Log.d(this.f3026a, this.f3027b.toString());
            StringBuilder sb = this.f3027b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            char c2 = cArr[i2 + i4];
            if (c2 == '\n') {
                a();
            } else {
                this.f3027b.append(c2);
            }
        }
    }
}
