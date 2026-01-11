package d1;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public final class n extends AbstractC0194a {

    /* renamed from: g, reason: collision with root package name */
    private static final a f4724g;

    /* renamed from: h, reason: collision with root package name */
    private static final a f4725h;

    /* renamed from: i, reason: collision with root package name */
    private static final a f4726i;

    /* renamed from: j, reason: collision with root package name */
    private static final a f4727j;

    /* renamed from: k, reason: collision with root package name */
    private static final a f4728k;

    /* renamed from: l, reason: collision with root package name */
    private static final a[] f4729l;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        final byte[] f4730a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4731b;

        a(byte[] bArr, String str) {
            this.f4730a = bArr;
            this.f4731b = str;
        }
    }

    static {
        a aVar = new a(new byte[]{65, 83, 67, 73, 73, 0, 0, 0}, "US-ASCII");
        f4724g = aVar;
        a aVar2 = new a(new byte[]{74, 73, 83, 0, 0, 0, 0, 0}, "JIS");
        f4725h = aVar2;
        a aVar3 = new a(new byte[]{85, 78, 73, 67, 79, 68, 69, 0}, "UTF-16LE");
        f4726i = aVar3;
        a aVar4 = new a(new byte[]{85, 78, 73, 67, 79, 68, 69, 0}, "UTF-16BE");
        f4727j = aVar4;
        a aVar5 = new a(new byte[]{0, 0, 0, 0, 0, 0, 0, 0}, "ISO-8859-1");
        f4728k = aVar5;
        f4729l = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
    }

    public n(String str, int i2, b1.q qVar) {
        super(str, i2, c1.a.f4034j, -1, qVar);
    }

    @Override // d1.AbstractC0194a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String b(a1.f fVar) throws UnsupportedEncodingException, I0.e {
        c1.a aVarG = fVar.g();
        c1.b bVar = c1.a.f4029e;
        if (aVarG == bVar) {
            Object objE = bVar.e(fVar);
            if (objE instanceof String) {
                return (String) objE;
            }
            if (objE instanceof String[]) {
                return ((String[]) objE)[0];
            }
            throw new I0.e("Unexpected ASCII type decoded");
        }
        if (fVar.g() != c1.a.f4034j && fVar.g() != c1.a.f4028d) {
            h1.a.a("entry.type: " + fVar.g());
            h1.a.a("entry.directoryType: " + fVar.f());
            h1.a.a("entry.type: " + fVar.e());
            h1.a.a("entry.type: " + fVar.g());
            throw new I0.e("GPS text field not encoded as bytes.");
        }
        byte[] bArrA = fVar.a();
        if (bArrA.length < 8) {
            return new String(bArrA, StandardCharsets.US_ASCII);
        }
        for (a aVar : f4729l) {
            byte[] bArr = aVar.f4730a;
            if (J0.c.b(bArrA, 0, bArr, 0, bArr.length)) {
                try {
                    byte[] bArr2 = aVar.f4730a;
                    String str = new String(bArrA, bArr2.length, bArrA.length - bArr2.length, aVar.f4731b);
                    byte[] bytes = str.getBytes(aVar.f4731b);
                    if (J0.c.b(bArrA, aVar.f4730a.length, bytes, 0, bytes.length)) {
                        return str;
                    }
                } catch (UnsupportedEncodingException e2) {
                    throw new I0.e(e2.getMessage(), e2);
                }
            }
        }
        return new String(bArrA, StandardCharsets.US_ASCII);
    }
}
