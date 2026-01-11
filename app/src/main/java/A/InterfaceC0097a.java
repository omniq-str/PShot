package a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: a.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0097a extends IInterface {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1026a = "android$support$v4$os$IResultReceiver".replace('$', '.');

    /* renamed from: a.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0014a extends Binder implements InterfaceC0097a {

        /* renamed from: a.a$a$a, reason: collision with other inner class name */
        private static class C0015a implements InterfaceC0097a {

            /* renamed from: b, reason: collision with root package name */
            private IBinder f1027b;

            C0015a(IBinder iBinder) {
                this.f1027b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1027b;
            }
        }

        public AbstractBinderC0014a() {
            attachInterface(this, InterfaceC0097a.f1026a);
        }

        public static InterfaceC0097a d(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC0097a.f1026a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0097a)) ? new C0015a(iBinder) : (InterfaceC0097a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            String str = InterfaceC0097a.f1026a;
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i2 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i2 != 1) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            c(parcel.readInt(), (Bundle) b.b(parcel, Bundle.CREATOR));
            return true;
        }
    }

    /* renamed from: a.a$b */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static Object b(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    void c(int i2, Bundle bundle);
}
