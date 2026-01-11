package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0140c implements Parcelable {
    public static final Parcelable.Creator<C0140c> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final List f3085a;

    /* renamed from: b, reason: collision with root package name */
    final List f3086b;

    /* renamed from: androidx.fragment.app.c$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0140c createFromParcel(Parcel parcel) {
            return new C0140c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0140c[] newArray(int i2) {
            return new C0140c[i2];
        }
    }

    C0140c(Parcel parcel) {
        this.f3085a = parcel.createStringArrayList();
        this.f3086b = parcel.createTypedArrayList(C0139b.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f3085a);
        parcel.writeTypedList(this.f3086b);
    }
}
