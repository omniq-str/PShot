package T0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class c extends d implements Comparable {

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f896f;

    /* renamed from: g, reason: collision with root package name */
    public final int f897g;

    /* renamed from: h, reason: collision with root package name */
    public final int f898h;

    public c(int i2, byte[] bArr) {
        this(i2, bArr.length, new ByteArrayInputStream(bArr));
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.f897g == ((c) obj).f897g;
    }

    public int hashCode() {
        return this.f897g;
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        return this.f897g - cVar.f897g;
    }

    public c(int i2, int i3, InputStream inputStream) throws IOException, I0.e {
        super(i2, i3, inputStream);
        byte[] bArrG = g();
        J0.a aVar = R0.a.f612h;
        if (!J0.c.w(bArrG, aVar)) {
            this.f897g = -1;
            this.f898h = -1;
            this.f896f = null;
        } else {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(g());
            J0.c.m(byteArrayInputStream, aVar, "Not a Valid App2 Segment: missing ICC Profile label");
            this.f897g = J0.c.o("curMarker", byteArrayInputStream, "Not a valid App2 Marker");
            this.f898h = J0.c.o("numMarkers", byteArrayInputStream, "Not a valid App2 Marker");
            this.f896f = J0.c.q("App2 Data", byteArrayInputStream, (i3 - aVar.c()) - 2, "Invalid App2 Segment: insufficient data");
        }
    }
}
