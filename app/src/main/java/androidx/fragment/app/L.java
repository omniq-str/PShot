package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.J;
import java.util.ArrayList;

/* loaded from: classes.dex */
final class L implements Parcelable {
    public static final Parcelable.Creator<L> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    ArrayList f2918a;

    /* renamed from: b, reason: collision with root package name */
    ArrayList f2919b;

    /* renamed from: c, reason: collision with root package name */
    C0139b[] f2920c;

    /* renamed from: d, reason: collision with root package name */
    int f2921d;

    /* renamed from: e, reason: collision with root package name */
    String f2922e;

    /* renamed from: f, reason: collision with root package name */
    ArrayList f2923f;

    /* renamed from: g, reason: collision with root package name */
    ArrayList f2924g;

    /* renamed from: h, reason: collision with root package name */
    ArrayList f2925h;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public L createFromParcel(Parcel parcel) {
            return new L(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public L[] newArray(int i2) {
            return new L[i2];
        }
    }

    public L() {
        this.f2922e = null;
        this.f2923f = new ArrayList();
        this.f2924g = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f2918a);
        parcel.writeStringList(this.f2919b);
        parcel.writeTypedArray(this.f2920c, i2);
        parcel.writeInt(this.f2921d);
        parcel.writeString(this.f2922e);
        parcel.writeStringList(this.f2923f);
        parcel.writeTypedList(this.f2924g);
        parcel.writeTypedList(this.f2925h);
    }

    public L(Parcel parcel) {
        this.f2922e = null;
        this.f2923f = new ArrayList();
        this.f2924g = new ArrayList();
        this.f2918a = parcel.createStringArrayList();
        this.f2919b = parcel.createStringArrayList();
        this.f2920c = (C0139b[]) parcel.createTypedArray(C0139b.CREATOR);
        this.f2921d = parcel.readInt();
        this.f2922e = parcel.readString();
        this.f2923f = parcel.createStringArrayList();
        this.f2924g = parcel.createTypedArrayList(C0140c.CREATOR);
        this.f2925h = parcel.createTypedArrayList(J.k.CREATOR);
    }
}
