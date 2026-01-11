package U;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int i2 = Y.b.i(parcel);
        PendingIntent pendingIntent = null;
        int iF = 0;
        int iF2 = 0;
        String strB = null;
        while (parcel.dataPosition() < i2) {
            int iE = Y.b.e(parcel);
            int iD = Y.b.d(iE);
            if (iD == 1) {
                iF = Y.b.f(parcel, iE);
            } else if (iD == 2) {
                iF2 = Y.b.f(parcel, iE);
            } else if (iD == 3) {
                pendingIntent = (PendingIntent) Y.b.a(parcel, iE, PendingIntent.CREATOR);
            } else if (iD != 4) {
                Y.b.h(parcel, iE);
            } else {
                strB = Y.b.b(parcel, iE);
            }
        }
        Y.b.c(parcel, i2);
        return new a(iF, iF2, pendingIntent, strB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new a[i2];
    }
}
