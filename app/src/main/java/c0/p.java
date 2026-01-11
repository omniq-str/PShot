package c0;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;

/* loaded from: classes.dex */
final class p extends j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f4009b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ r f4010c;

    p(r rVar, IBinder iBinder) {
        this.f4009b = iBinder;
        this.f4010c = rVar;
    }

    @Override // c0.j
    public final void a() throws RemoteException {
        this.f4010c.f4012a.f4026m = e.e(this.f4009b);
        t.q(this.f4010c.f4012a);
        this.f4010c.f4012a.f4020g = false;
        Iterator it = this.f4010c.f4012a.f4017d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f4010c.f4012a.f4017d.clear();
    }
}
