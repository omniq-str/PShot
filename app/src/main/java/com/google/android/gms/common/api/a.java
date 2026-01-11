package com.google.android.gms.common.api;

import Y.b;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int i2 = b.i(parcel);
        String strB = null;
        U.a aVar = null;
        int iF = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < i2) {
            int iE = b.e(parcel);
            int iD = b.d(iE);
            if (iD == 1) {
                iF = b.f(parcel, iE);
            } else if (iD == 2) {
                strB = b.b(parcel, iE);
            } else if (iD == 3) {
                pendingIntent = (PendingIntent) b.a(parcel, iE, PendingIntent.CREATOR);
            } else if (iD != 4) {
                b.h(parcel, iE);
            } else {
                aVar = (U.a) b.a(parcel, iE, U.a.CREATOR);
            }
        }
        b.c(parcel, i2);
        return new Status(iF, strB, pendingIntent, aVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new Status[i2];
    }
}
