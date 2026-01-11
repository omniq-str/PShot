package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2572a = aVar.p(iconCompat.f2572a, 1);
        iconCompat.f2574c = aVar.j(iconCompat.f2574c, 2);
        iconCompat.f2575d = aVar.r(iconCompat.f2575d, 3);
        iconCompat.f2576e = aVar.p(iconCompat.f2576e, 4);
        iconCompat.f2577f = aVar.p(iconCompat.f2577f, 5);
        iconCompat.f2578g = (ColorStateList) aVar.r(iconCompat.f2578g, 6);
        iconCompat.f2580i = aVar.t(iconCompat.f2580i, 7);
        iconCompat.f2581j = aVar.t(iconCompat.f2581j, 8);
        iconCompat.b();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.c(aVar.f());
        int i2 = iconCompat.f2572a;
        if (-1 != i2) {
            aVar.F(i2, 1);
        }
        byte[] bArr = iconCompat.f2574c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f2575d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i3 = iconCompat.f2576e;
        if (i3 != 0) {
            aVar.F(i3, 4);
        }
        int i4 = iconCompat.f2577f;
        if (i4 != 0) {
            aVar.F(i4, 5);
        }
        ColorStateList colorStateList = iconCompat.f2578g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f2580i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f2581j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
