package c0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes.dex */
final class r implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f4012a;

    /* synthetic */ r(t tVar, s sVar) {
        this.f4012a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f4012a.f4015b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f4012a.c().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f4012a.f4015b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f4012a.c().post(new q(this));
    }
}
