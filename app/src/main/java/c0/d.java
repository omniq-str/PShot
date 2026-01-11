package c0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class d extends AbstractC0186a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c0.f
    public final void a(String str, Bundle bundle, h hVar) {
        Parcel parcelD = d();
        parcelD.writeString(str);
        int i2 = AbstractC0188c.f3999a;
        parcelD.writeInt(1);
        bundle.writeToParcel(parcelD, 0);
        parcelD.writeStrongBinder(hVar);
        e(2, parcelD);
    }
}
