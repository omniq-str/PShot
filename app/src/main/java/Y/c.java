package Y;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class c {
    public static int a(Parcel parcel) {
        return f(parcel, 20293);
    }

    public static void b(Parcel parcel, int i2) {
        g(parcel, i2);
    }

    public static void c(Parcel parcel, int i2, int i3) {
        h(parcel, i2, 4);
        parcel.writeInt(i3);
    }

    public static void d(Parcel parcel, int i2, Parcelable parcelable, int i3, boolean z2) {
        if (parcelable == null) {
            if (z2) {
                h(parcel, i2, 0);
            }
        } else {
            int iF = f(parcel, i2);
            parcelable.writeToParcel(parcel, i3);
            g(parcel, iF);
        }
    }

    public static void e(Parcel parcel, int i2, String str, boolean z2) {
        if (str == null) {
            if (z2) {
                h(parcel, i2, 0);
            }
        } else {
            int iF = f(parcel, i2);
            parcel.writeString(str);
            g(parcel, iF);
        }
    }

    private static int f(Parcel parcel, int i2) {
        parcel.writeInt(i2 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void g(Parcel parcel, int i2) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i2 - 4);
        parcel.writeInt(iDataPosition - i2);
        parcel.setDataPosition(iDataPosition);
    }

    private static void h(Parcel parcel, int i2, int i3) {
        parcel.writeInt(i2 | (i3 << 16));
    }
}
