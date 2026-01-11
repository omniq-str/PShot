package c0;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: c0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0186a implements IInterface {

    /* renamed from: b, reason: collision with root package name */
    private final IBinder f3997b;

    /* renamed from: c, reason: collision with root package name */
    private final String f3998c = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    protected AbstractC0186a(IBinder iBinder, String str) {
        this.f3997b = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3997b;
    }

    protected final Parcel d() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f3998c);
        return parcelObtain;
    }

    protected final void e(int i2, Parcel parcel) {
        try {
            this.f3997b.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
