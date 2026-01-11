package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.f;

/* loaded from: classes.dex */
final class O implements Parcelable {
    public static final Parcelable.Creator<O> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final String f2934a;

    /* renamed from: b, reason: collision with root package name */
    final String f2935b;

    /* renamed from: c, reason: collision with root package name */
    final boolean f2936c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f2937d;

    /* renamed from: e, reason: collision with root package name */
    final int f2938e;

    /* renamed from: f, reason: collision with root package name */
    final int f2939f;

    /* renamed from: g, reason: collision with root package name */
    final String f2940g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f2941h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f2942i;

    /* renamed from: j, reason: collision with root package name */
    final boolean f2943j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f2944k;

    /* renamed from: l, reason: collision with root package name */
    final int f2945l;

    /* renamed from: m, reason: collision with root package name */
    final String f2946m;

    /* renamed from: n, reason: collision with root package name */
    final int f2947n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f2948o;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public O createFromParcel(Parcel parcel) {
            return new O(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public O[] newArray(int i2) {
            return new O[i2];
        }
    }

    O(Fragment fragment) {
        this.f2934a = fragment.getClass().getName();
        this.f2935b = fragment.f2798f;
        this.f2936c = fragment.f2808p;
        this.f2937d = fragment.f2810r;
        this.f2938e = fragment.f2818z;
        this.f2939f = fragment.f2763A;
        this.f2940g = fragment.f2764B;
        this.f2941h = fragment.f2767E;
        this.f2942i = fragment.f2805m;
        this.f2943j = fragment.f2766D;
        this.f2944k = fragment.f2765C;
        this.f2945l = fragment.f2783U.ordinal();
        this.f2946m = fragment.f2801i;
        this.f2947n = fragment.f2802j;
        this.f2948o = fragment.f2775M;
    }

    Fragment a(AbstractC0162z abstractC0162z, ClassLoader classLoader) {
        Fragment fragmentA = abstractC0162z.a(classLoader, this.f2934a);
        fragmentA.f2798f = this.f2935b;
        fragmentA.f2808p = this.f2936c;
        fragmentA.f2810r = this.f2937d;
        fragmentA.f2811s = true;
        fragmentA.f2818z = this.f2938e;
        fragmentA.f2763A = this.f2939f;
        fragmentA.f2764B = this.f2940g;
        fragmentA.f2767E = this.f2941h;
        fragmentA.f2805m = this.f2942i;
        fragmentA.f2766D = this.f2943j;
        fragmentA.f2765C = this.f2944k;
        fragmentA.f2783U = f.b.values()[this.f2945l];
        fragmentA.f2801i = this.f2946m;
        fragmentA.f2802j = this.f2947n;
        fragmentA.f2775M = this.f2948o;
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f2934a);
        sb.append(" (");
        sb.append(this.f2935b);
        sb.append(")}:");
        if (this.f2936c) {
            sb.append(" fromLayout");
        }
        if (this.f2937d) {
            sb.append(" dynamicContainer");
        }
        if (this.f2939f != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f2939f));
        }
        String str = this.f2940g;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f2940g);
        }
        if (this.f2941h) {
            sb.append(" retainInstance");
        }
        if (this.f2942i) {
            sb.append(" removing");
        }
        if (this.f2943j) {
            sb.append(" detached");
        }
        if (this.f2944k) {
            sb.append(" hidden");
        }
        if (this.f2946m != null) {
            sb.append(" targetWho=");
            sb.append(this.f2946m);
            sb.append(" targetRequestCode=");
            sb.append(this.f2947n);
        }
        if (this.f2948o) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2934a);
        parcel.writeString(this.f2935b);
        parcel.writeInt(this.f2936c ? 1 : 0);
        parcel.writeInt(this.f2937d ? 1 : 0);
        parcel.writeInt(this.f2938e);
        parcel.writeInt(this.f2939f);
        parcel.writeString(this.f2940g);
        parcel.writeInt(this.f2941h ? 1 : 0);
        parcel.writeInt(this.f2942i ? 1 : 0);
        parcel.writeInt(this.f2943j ? 1 : 0);
        parcel.writeInt(this.f2944k ? 1 : 0);
        parcel.writeInt(this.f2945l);
        parcel.writeString(this.f2946m);
        parcel.writeInt(this.f2947n);
        parcel.writeInt(this.f2948o ? 1 : 0);
    }

    O(Parcel parcel) {
        this.f2934a = parcel.readString();
        this.f2935b = parcel.readString();
        this.f2936c = parcel.readInt() != 0;
        this.f2937d = parcel.readInt() != 0;
        this.f2938e = parcel.readInt();
        this.f2939f = parcel.readInt();
        this.f2940g = parcel.readString();
        this.f2941h = parcel.readInt() != 0;
        this.f2942i = parcel.readInt() != 0;
        this.f2943j = parcel.readInt() != 0;
        this.f2944k = parcel.readInt() != 0;
        this.f2945l = parcel.readInt();
        this.f2946m = parcel.readString();
        this.f2947n = parcel.readInt();
        this.f2948o = parcel.readInt() != 0;
    }
}
