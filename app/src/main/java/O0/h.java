package O0;

import J0.f;

/* loaded from: classes.dex */
public class h implements f.a {

    /* renamed from: e, reason: collision with root package name */
    private static final String f533e = System.getProperty("line.separator");

    /* renamed from: a, reason: collision with root package name */
    private final int f534a;

    /* renamed from: b, reason: collision with root package name */
    private final int f535b;

    /* renamed from: c, reason: collision with root package name */
    private final int f536c;

    /* renamed from: d, reason: collision with root package name */
    private final a f537d;

    h(int i2, int i3, int i4, a aVar) {
        this.f534a = i2;
        this.f535b = i3;
        this.f536c = i4;
        this.f537d = aVar;
    }

    @Override // J0.f.a
    public String a(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        Integer numValueOf = Integer.valueOf(this.f534a);
        String str2 = f533e;
        sb.append(String.format("%sDelay: %d%s", str, numValueOf, str2));
        sb.append(String.format("%sLeft position: %d%s", str, Integer.valueOf(this.f535b), str2));
        sb.append(String.format("%sTop position: %d%s", str, Integer.valueOf(this.f536c), str2));
        sb.append(String.format("%sDisposal method: %s%s", str, this.f537d, str2));
        return sb.toString();
    }
}
