package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.T;
import androidx.lifecycle.f;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0139b implements Parcelable {
    public static final Parcelable.Creator<C0139b> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int[] f3036a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f3037b;

    /* renamed from: c, reason: collision with root package name */
    final int[] f3038c;

    /* renamed from: d, reason: collision with root package name */
    final int[] f3039d;

    /* renamed from: e, reason: collision with root package name */
    final int f3040e;

    /* renamed from: f, reason: collision with root package name */
    final String f3041f;

    /* renamed from: g, reason: collision with root package name */
    final int f3042g;

    /* renamed from: h, reason: collision with root package name */
    final int f3043h;

    /* renamed from: i, reason: collision with root package name */
    final CharSequence f3044i;

    /* renamed from: j, reason: collision with root package name */
    final int f3045j;

    /* renamed from: k, reason: collision with root package name */
    final CharSequence f3046k;

    /* renamed from: l, reason: collision with root package name */
    final ArrayList f3047l;

    /* renamed from: m, reason: collision with root package name */
    final ArrayList f3048m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f3049n;

    /* renamed from: androidx.fragment.app.b$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0139b createFromParcel(Parcel parcel) {
            return new C0139b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0139b[] newArray(int i2) {
            return new C0139b[i2];
        }
    }

    C0139b(C0138a c0138a) {
        int size = c0138a.f2970c.size();
        this.f3036a = new int[size * 6];
        if (!c0138a.f2976i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f3037b = new ArrayList(size);
        this.f3038c = new int[size];
        this.f3039d = new int[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            T.a aVar = (T.a) c0138a.f2970c.get(i3);
            int i4 = i2 + 1;
            this.f3036a[i2] = aVar.f2987a;
            ArrayList arrayList = this.f3037b;
            Fragment fragment = aVar.f2988b;
            arrayList.add(fragment != null ? fragment.f2798f : null);
            int[] iArr = this.f3036a;
            iArr[i4] = aVar.f2989c ? 1 : 0;
            iArr[i2 + 2] = aVar.f2990d;
            iArr[i2 + 3] = aVar.f2991e;
            int i5 = i2 + 5;
            iArr[i2 + 4] = aVar.f2992f;
            i2 += 6;
            iArr[i5] = aVar.f2993g;
            this.f3038c[i3] = aVar.f2994h.ordinal();
            this.f3039d[i3] = aVar.f2995i.ordinal();
        }
        this.f3040e = c0138a.f2975h;
        this.f3041f = c0138a.f2978k;
        this.f3042g = c0138a.f3032v;
        this.f3043h = c0138a.f2979l;
        this.f3044i = c0138a.f2980m;
        this.f3045j = c0138a.f2981n;
        this.f3046k = c0138a.f2982o;
        this.f3047l = c0138a.f2983p;
        this.f3048m = c0138a.f2984q;
        this.f3049n = c0138a.f2985r;
    }

    private void a(C0138a c0138a) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= this.f3036a.length) {
                c0138a.f2975h = this.f3040e;
                c0138a.f2978k = this.f3041f;
                c0138a.f2976i = true;
                c0138a.f2979l = this.f3043h;
                c0138a.f2980m = this.f3044i;
                c0138a.f2981n = this.f3045j;
                c0138a.f2982o = this.f3046k;
                c0138a.f2983p = this.f3047l;
                c0138a.f2984q = this.f3048m;
                c0138a.f2985r = this.f3049n;
                return;
            }
            T.a aVar = new T.a();
            int i4 = i2 + 1;
            aVar.f2987a = this.f3036a[i2];
            if (J.N0(2)) {
                Log.v("FragmentManager", "Instantiate " + c0138a + " op #" + i3 + " base fragment #" + this.f3036a[i4]);
            }
            aVar.f2994h = f.b.values()[this.f3038c[i3]];
            aVar.f2995i = f.b.values()[this.f3039d[i3]];
            int[] iArr = this.f3036a;
            int i5 = i2 + 2;
            if (iArr[i4] == 0) {
                z2 = false;
            }
            aVar.f2989c = z2;
            int i6 = iArr[i5];
            aVar.f2990d = i6;
            int i7 = iArr[i2 + 3];
            aVar.f2991e = i7;
            int i8 = i2 + 5;
            int i9 = iArr[i2 + 4];
            aVar.f2992f = i9;
            i2 += 6;
            int i10 = iArr[i8];
            aVar.f2993g = i10;
            c0138a.f2971d = i6;
            c0138a.f2972e = i7;
            c0138a.f2973f = i9;
            c0138a.f2974g = i10;
            c0138a.f(aVar);
            i3++;
        }
    }

    public C0138a b(J j2) {
        C0138a c0138a = new C0138a(j2);
        a(c0138a);
        c0138a.f3032v = this.f3042g;
        for (int i2 = 0; i2 < this.f3037b.size(); i2++) {
            String str = (String) this.f3037b.get(i2);
            if (str != null) {
                ((T.a) c0138a.f2970c.get(i2)).f2988b = j2.j0(str);
            }
        }
        c0138a.q(1);
        return c0138a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeIntArray(this.f3036a);
        parcel.writeStringList(this.f3037b);
        parcel.writeIntArray(this.f3038c);
        parcel.writeIntArray(this.f3039d);
        parcel.writeInt(this.f3040e);
        parcel.writeString(this.f3041f);
        parcel.writeInt(this.f3042g);
        parcel.writeInt(this.f3043h);
        TextUtils.writeToParcel(this.f3044i, parcel, 0);
        parcel.writeInt(this.f3045j);
        TextUtils.writeToParcel(this.f3046k, parcel, 0);
        parcel.writeStringList(this.f3047l);
        parcel.writeStringList(this.f3048m);
        parcel.writeInt(this.f3049n ? 1 : 0);
    }

    C0139b(Parcel parcel) {
        this.f3036a = parcel.createIntArray();
        this.f3037b = parcel.createStringArrayList();
        this.f3038c = parcel.createIntArray();
        this.f3039d = parcel.createIntArray();
        this.f3040e = parcel.readInt();
        this.f3041f = parcel.readString();
        this.f3042g = parcel.readInt();
        this.f3043h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f3044i = (CharSequence) creator.createFromParcel(parcel);
        this.f3045j = parcel.readInt();
        this.f3046k = (CharSequence) creator.createFromParcel(parcel);
        this.f3047l = parcel.createStringArrayList();
        this.f3048m = parcel.createStringArrayList();
        this.f3049n = parcel.readInt() != 0;
    }
}
