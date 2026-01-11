package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f2571k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    Object f2573b;

    /* renamed from: j, reason: collision with root package name */
    public String f2581j;

    /* renamed from: a, reason: collision with root package name */
    public int f2572a = -1;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f2574c = null;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f2575d = null;

    /* renamed from: e, reason: collision with root package name */
    public int f2576e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f2577f = 0;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f2578g = null;

    /* renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f2579h = f2571k;

    /* renamed from: i, reason: collision with root package name */
    public String f2580i = null;

    static class a {
        static int a(Object obj) {
            return b.a(obj);
        }
    }

    static class b {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }
    }

    private static String d(int i2) {
        switch (i2) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public int a() {
        int i2 = this.f2572a;
        if (i2 == -1) {
            return a.a(this.f2573b);
        }
        if (i2 == 2) {
            return this.f2576e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public void b() {
        this.f2579h = PorterDuff.Mode.valueOf(this.f2580i);
        switch (this.f2572a) {
            case -1:
                Parcelable parcelable = this.f2575d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f2573b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f2575d;
                if (parcelable2 != null) {
                    this.f2573b = parcelable2;
                    return;
                }
                byte[] bArr = this.f2574c;
                this.f2573b = bArr;
                this.f2572a = 3;
                this.f2576e = 0;
                this.f2577f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f2574c, Charset.forName("UTF-16"));
                this.f2573b = str;
                if (this.f2572a == 2 && this.f2581j == null) {
                    this.f2581j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f2573b = this.f2574c;
                return;
        }
    }

    public void c(boolean z2) {
        this.f2580i = this.f2579h.name();
        switch (this.f2572a) {
            case -1:
                if (z2) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f2575d = (Parcelable) this.f2573b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z2) {
                    this.f2575d = (Parcelable) this.f2573b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f2573b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f2574c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f2574c = ((String) this.f2573b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f2574c = (byte[]) this.f2573b;
                return;
            case 4:
            case 6:
                this.f2574c = this.f2573b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public String toString() {
        if (this.f2572a == -1) {
            return String.valueOf(this.f2573b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(d(this.f2572a));
        switch (this.f2572a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f2573b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f2573b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f2581j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(a())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f2576e);
                if (this.f2577f != 0) {
                    sb.append(" off=");
                    sb.append(this.f2577f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f2573b);
                break;
        }
        if (this.f2578g != null) {
            sb.append(" tint=");
            sb.append(this.f2578g);
        }
        if (this.f2579h != f2571k) {
            sb.append(" mode=");
            sb.append(this.f2579h);
        }
        sb.append(")");
        return sb.toString();
    }
}
