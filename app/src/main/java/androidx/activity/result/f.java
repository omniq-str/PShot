package androidx.activity.result;

import B0.i;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class f implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final IntentSender f1272a;

    /* renamed from: b, reason: collision with root package name */
    private final Intent f1273b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1274c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1275d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f1271e = new c(null);
    public static final Parcelable.Creator<f> CREATOR = new b();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final IntentSender f1276a;

        /* renamed from: b, reason: collision with root package name */
        private Intent f1277b;

        /* renamed from: c, reason: collision with root package name */
        private int f1278c;

        /* renamed from: d, reason: collision with root package name */
        private int f1279d;

        public a(IntentSender intentSender) {
            i.e(intentSender, "intentSender");
            this.f1276a = intentSender;
        }

        public final f a() {
            return new f(this.f1276a, this.f1277b, this.f1278c, this.f1279d);
        }

        public final a b(Intent intent) {
            this.f1277b = intent;
            return this;
        }

        public final a c(int i2, int i3) {
            this.f1279d = i2;
            this.f1278c = i3;
            return this;
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            i.e(parcel, "inParcel");
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i2) {
            return new f[i2];
        }
    }

    public static final class c {
        public /* synthetic */ c(B0.e eVar) {
            this();
        }

        private c() {
        }
    }

    public f(IntentSender intentSender, Intent intent, int i2, int i3) {
        i.e(intentSender, "intentSender");
        this.f1272a = intentSender;
        this.f1273b = intent;
        this.f1274c = i2;
        this.f1275d = i3;
    }

    public final Intent a() {
        return this.f1273b;
    }

    public final int b() {
        return this.f1274c;
    }

    public final int c() {
        return this.f1275d;
    }

    public final IntentSender d() {
        return this.f1272a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        i.e(parcel, "dest");
        parcel.writeParcelable(this.f1272a, i2);
        parcel.writeParcelable(this.f1273b, i2);
        parcel.writeInt(this.f1274c);
        parcel.writeInt(this.f1275d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(Parcel parcel) {
        i.e(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        i.b(parcelable);
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
