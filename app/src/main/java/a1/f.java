package a1;

import b1.s;
import d1.AbstractC0194a;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class f {

    /* renamed from: j, reason: collision with root package name */
    private static final Logger f1066j = Logger.getLogger(f.class.getName());

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC0194a f1067a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1068b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1069c;

    /* renamed from: d, reason: collision with root package name */
    private final c1.a f1070d;

    /* renamed from: e, reason: collision with root package name */
    private final long f1071e;

    /* renamed from: f, reason: collision with root package name */
    private final long f1072f;

    /* renamed from: g, reason: collision with root package name */
    private final byte[] f1073g;

    /* renamed from: h, reason: collision with root package name */
    private final ByteOrder f1074h;

    /* renamed from: i, reason: collision with root package name */
    private final int f1075i;

    public f(int i2, int i3, c1.a aVar, long j2, long j3, byte[] bArr, ByteOrder byteOrder, int i4) {
        this.f1068b = i2;
        this.f1069c = i3;
        this.f1070d = aVar;
        this.f1071e = j2;
        this.f1072f = j3;
        this.f1073g = bArr;
        this.f1074h = byteOrder;
        this.f1075i = i4;
        this.f1067a = o.c(i3, i2);
    }

    private String o(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return obj.toString();
        }
        if (obj instanceof String) {
            return "'" + obj.toString().trim() + "'";
        }
        if (obj instanceof Date) {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.ENGLISH).format((Date) obj);
        }
        int i2 = 0;
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            StringBuilder sb = new StringBuilder();
            while (true) {
                if (i2 >= objArr.length) {
                    break;
                }
                Object obj2 = objArr[i2];
                if (i2 > 50) {
                    sb.append("... (");
                    sb.append(objArr.length);
                    sb.append(")");
                    break;
                }
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(obj2.toString());
                i2++;
            }
            return sb.toString();
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                if (i2 >= sArr.length) {
                    break;
                }
                short s2 = sArr[i2];
                if (i2 > 50) {
                    sb2.append("... (");
                    sb2.append(sArr.length);
                    sb2.append(")");
                    break;
                }
                if (i2 > 0) {
                    sb2.append(", ");
                }
                sb2.append((int) s2);
                i2++;
            }
            return sb2.toString();
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            StringBuilder sb3 = new StringBuilder();
            while (true) {
                if (i2 >= iArr.length) {
                    break;
                }
                int i3 = iArr[i2];
                if (i2 > 50) {
                    sb3.append("... (");
                    sb3.append(iArr.length);
                    sb3.append(")");
                    break;
                }
                if (i2 > 0) {
                    sb3.append(", ");
                }
                sb3.append(i3);
                i2++;
            }
            return sb3.toString();
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            StringBuilder sb4 = new StringBuilder();
            while (true) {
                if (i2 >= jArr.length) {
                    break;
                }
                long j2 = jArr[i2];
                if (i2 > 50) {
                    sb4.append("... (");
                    sb4.append(jArr.length);
                    sb4.append(")");
                    break;
                }
                if (i2 > 0) {
                    sb4.append(", ");
                }
                sb4.append(j2);
                i2++;
            }
            return sb4.toString();
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            StringBuilder sb5 = new StringBuilder();
            while (true) {
                if (i2 >= dArr.length) {
                    break;
                }
                double d2 = dArr[i2];
                if (i2 > 50) {
                    sb5.append("... (");
                    sb5.append(dArr.length);
                    sb5.append(")");
                    break;
                }
                if (i2 > 0) {
                    sb5.append(", ");
                }
                sb5.append(d2);
                i2++;
            }
            return sb5.toString();
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            StringBuilder sb6 = new StringBuilder();
            while (true) {
                if (i2 >= bArr.length) {
                    break;
                }
                byte b2 = bArr[i2];
                if (i2 > 50) {
                    sb6.append("... (");
                    sb6.append(bArr.length);
                    sb6.append(")");
                    break;
                }
                if (i2 > 0) {
                    sb6.append(", ");
                }
                sb6.append((int) b2);
                i2++;
            }
            return sb6.toString();
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            StringBuilder sb7 = new StringBuilder();
            while (true) {
                if (i2 >= cArr.length) {
                    break;
                }
                char c2 = cArr[i2];
                if (i2 > 50) {
                    sb7.append("... (");
                    sb7.append(cArr.length);
                    sb7.append(")");
                    break;
                }
                if (i2 > 0) {
                    sb7.append(", ");
                }
                sb7.append(c2);
                i2++;
            }
            return sb7.toString();
        }
        if (!(obj instanceof float[])) {
            return "Unknown: " + obj.getClass().getName();
        }
        float[] fArr = (float[]) obj;
        StringBuilder sb8 = new StringBuilder();
        while (true) {
            if (i2 >= fArr.length) {
                break;
            }
            float f2 = fArr[i2];
            if (i2 > 50) {
                sb8.append("... (");
                sb8.append(fArr.length);
                sb8.append(")");
                break;
            }
            if (i2 > 0) {
                sb8.append(", ");
            }
            sb8.append(f2);
            i2++;
        }
        return sb8.toString();
    }

    public byte[] a() {
        return J0.c.g(this.f1073g, c());
    }

    public ByteOrder b() {
        return this.f1074h;
    }

    public int c() {
        return ((int) this.f1071e) * this.f1070d.c();
    }

    public long d() {
        return this.f1071e;
    }

    public String e() {
        return j() + " (0x" + Integer.toHexString(j()) + ": " + k().f4717a + "): ";
    }

    public int f() {
        return this.f1069c;
    }

    public c1.a g() {
        return this.f1070d;
    }

    public int[] h() throws I0.e {
        Object objM = m();
        if (objM instanceof Number) {
            return new int[]{((Number) objM).intValue()};
        }
        int i2 = 0;
        if (objM instanceof Number[]) {
            Number[] numberArr = (Number[]) objM;
            int[] iArr = new int[numberArr.length];
            while (i2 < numberArr.length) {
                iArr[i2] = numberArr[i2].intValue();
                i2++;
            }
            return iArr;
        }
        if (objM instanceof short[]) {
            short[] sArr = (short[]) objM;
            int[] iArr2 = new int[sArr.length];
            while (i2 < sArr.length) {
                iArr2[i2] = 65535 & sArr[i2];
                i2++;
            }
            return iArr2;
        }
        if (objM instanceof int[]) {
            int[] iArr3 = (int[]) objM;
            int[] iArr4 = new int[iArr3.length];
            System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            return iArr4;
        }
        throw new I0.e("Unknown value: " + objM + " for: " + k().a());
    }

    public int i() throws I0.e {
        Object objM = m();
        if (objM != null) {
            return ((Number) objM).intValue();
        }
        throw new I0.e("Missing value: " + k().a());
    }

    public int j() {
        return this.f1068b;
    }

    public AbstractC0194a k() {
        return this.f1067a;
    }

    public String l() {
        if (k() != s.f3988x0) {
            return k().f4717a;
        }
        return k().f4717a + " (0x" + Integer.toHexString(j()) + ")";
    }

    public Object m() {
        return k().b(this);
    }

    public String n() {
        try {
            return o(m());
        } catch (I0.e e2) {
            return "Invalid value: " + e2.getMessage();
        }
    }

    public String toString() {
        return j() + " (0x" + Integer.toHexString(j()) + ": " + k().f4717a + "): " + n() + " (" + d() + " " + g().b() + ")";
    }
}
