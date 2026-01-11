package a;

import a.InterfaceC0097a;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: a.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0098b implements Parcelable {
    public static final Parcelable.Creator<C0098b> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final boolean f1028a = false;

    /* renamed from: b, reason: collision with root package name */
    final Handler f1029b = null;

    /* renamed from: c, reason: collision with root package name */
    InterfaceC0097a f1030c;

    /* renamed from: a.b$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0098b createFromParcel(Parcel parcel) {
            return new C0098b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0098b[] newArray(int i2) {
            return new C0098b[i2];
        }
    }

    /* renamed from: a.b$b, reason: collision with other inner class name */
    class BinderC0016b extends InterfaceC0097a.AbstractBinderC0014a {
        BinderC0016b() {
        }

        @Override // a.InterfaceC0097a
        public void c(int i2, Bundle bundle) {
            C0098b c0098b = C0098b.this;
            Handler handler = c0098b.f1029b;
            if (handler != null) {
                handler.post(c0098b.new c(i2, bundle));
            } else {
                c0098b.a(i2, bundle);
            }
        }
    }

    /* renamed from: a.b$c */
    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final int f1032a;

        /* renamed from: b, reason: collision with root package name */
        final Bundle f1033b;

        c(int i2, Bundle bundle) {
            this.f1032a = i2;
            this.f1033b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0098b.this.a(this.f1032a, this.f1033b);
        }
    }

    C0098b(Parcel parcel) {
        this.f1030c = InterfaceC0097a.AbstractBinderC0014a.d(parcel.readStrongBinder());
    }

    protected void a(int i2, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        synchronized (this) {
            try {
                if (this.f1030c == null) {
                    this.f1030c = new BinderC0016b();
                }
                parcel.writeStrongBinder(this.f1030c.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
