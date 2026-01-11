package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import k.C0253a;

/* loaded from: classes.dex */
class b extends a {

    /* renamed from: d, reason: collision with root package name */
    private final SparseIntArray f3403d;

    /* renamed from: e, reason: collision with root package name */
    private final Parcel f3404e;

    /* renamed from: f, reason: collision with root package name */
    private final int f3405f;

    /* renamed from: g, reason: collision with root package name */
    private final int f3406g;

    /* renamed from: h, reason: collision with root package name */
    private final String f3407h;

    /* renamed from: i, reason: collision with root package name */
    private int f3408i;

    /* renamed from: j, reason: collision with root package name */
    private int f3409j;

    /* renamed from: k, reason: collision with root package name */
    private int f3410k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0253a(), new C0253a(), new C0253a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f3404e.writeInt(-1);
        } else {
            this.f3404e.writeInt(bArr.length);
            this.f3404e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f3404e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i2) {
        this.f3404e.writeInt(i2);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f3404e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f3404e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i2 = this.f3408i;
        if (i2 >= 0) {
            int i3 = this.f3403d.get(i2);
            int iDataPosition = this.f3404e.dataPosition();
            this.f3404e.setDataPosition(i3);
            this.f3404e.writeInt(iDataPosition - i3);
            this.f3404e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f3404e;
        int iDataPosition = parcel.dataPosition();
        int i2 = this.f3409j;
        if (i2 == this.f3405f) {
            i2 = this.f3406g;
        }
        return new b(parcel, iDataPosition, i2, this.f3407h + "  ", this.f3400a, this.f3401b, this.f3402c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f3404e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int i2 = this.f3404e.readInt();
        if (i2 < 0) {
            return null;
        }
        byte[] bArr = new byte[i2];
        this.f3404e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f3404e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i2) {
        while (this.f3409j < this.f3406g) {
            int i3 = this.f3410k;
            if (i3 == i2) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            this.f3404e.setDataPosition(this.f3409j);
            int i4 = this.f3404e.readInt();
            this.f3410k = this.f3404e.readInt();
            this.f3409j += i4;
        }
        return this.f3410k == i2;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f3404e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public Parcelable q() {
        return this.f3404e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f3404e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i2) {
        a();
        this.f3408i = i2;
        this.f3403d.put(i2, this.f3404e.dataPosition());
        E(0);
        E(i2);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z2) {
        this.f3404e.writeInt(z2 ? 1 : 0);
    }

    private b(Parcel parcel, int i2, int i3, String str, C0253a c0253a, C0253a c0253a2, C0253a c0253a3) {
        super(c0253a, c0253a2, c0253a3);
        this.f3403d = new SparseIntArray();
        this.f3408i = -1;
        this.f3410k = -1;
        this.f3404e = parcel;
        this.f3405f = i2;
        this.f3406g = i3;
        this.f3409j = i2;
        this.f3407h = str;
    }
}
