package c0;

import a0.AbstractC0102d;
import a0.C0103e;
import a0.InterfaceC0100b;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import b0.C0177i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: n, reason: collision with root package name */
    private static final Map f4013n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final Context f4014a;

    /* renamed from: b, reason: collision with root package name */
    private final i f4015b;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4020g;

    /* renamed from: h, reason: collision with root package name */
    private final Intent f4021h;

    /* renamed from: l, reason: collision with root package name */
    private ServiceConnection f4025l;

    /* renamed from: m, reason: collision with root package name */
    private IInterface f4026m;

    /* renamed from: d, reason: collision with root package name */
    private final List f4017d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final Set f4018e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    private final Object f4019f = new Object();

    /* renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f4023j = new IBinder.DeathRecipient() { // from class: c0.k
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            t.j(this.f4002a);
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private final AtomicInteger f4024k = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    private final String f4016c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* renamed from: i, reason: collision with root package name */
    private final WeakReference f4022i = new WeakReference(null);

    public t(Context context, i iVar, String str, Intent intent, C0177i c0177i, o oVar) {
        this.f4014a = context;
        this.f4015b = iVar;
        this.f4021h = intent;
    }

    public static /* synthetic */ void j(t tVar) {
        tVar.f4015b.c("reportBinderDeath", new Object[0]);
        android.support.v4.media.session.b.a(tVar.f4022i.get());
        tVar.f4015b.c("%s : Binder has died.", tVar.f4016c);
        Iterator it = tVar.f4017d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(tVar.v());
        }
        tVar.f4017d.clear();
        synchronized (tVar.f4019f) {
            tVar.w();
        }
    }

    static /* bridge */ /* synthetic */ void n(final t tVar, final C0103e c0103e) {
        tVar.f4018e.add(c0103e);
        c0103e.a().a(new InterfaceC0100b() { // from class: c0.l
            @Override // a0.InterfaceC0100b
            public final void a(AbstractC0102d abstractC0102d) {
                this.f4003a.t(c0103e, abstractC0102d);
            }
        });
    }

    static /* bridge */ /* synthetic */ void p(t tVar, j jVar) {
        if (tVar.f4026m != null || tVar.f4020g) {
            if (!tVar.f4020g) {
                jVar.run();
                return;
            } else {
                tVar.f4015b.c("Waiting to bind to the service.", new Object[0]);
                tVar.f4017d.add(jVar);
                return;
            }
        }
        tVar.f4015b.c("Initiate binding to the service.", new Object[0]);
        tVar.f4017d.add(jVar);
        r rVar = new r(tVar, null);
        tVar.f4025l = rVar;
        tVar.f4020g = true;
        if (tVar.f4014a.bindService(tVar.f4021h, rVar, 1)) {
            return;
        }
        tVar.f4015b.c("Failed to bind to the service.", new Object[0]);
        tVar.f4020g = false;
        Iterator it = tVar.f4017d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(new u());
        }
        tVar.f4017d.clear();
    }

    static /* bridge */ /* synthetic */ void q(t tVar) throws RemoteException {
        tVar.f4015b.c("linkToDeath", new Object[0]);
        try {
            tVar.f4026m.asBinder().linkToDeath(tVar.f4023j, 0);
        } catch (RemoteException e2) {
            tVar.f4015b.b(e2, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void r(t tVar) {
        tVar.f4015b.c("unlinkToDeath", new Object[0]);
        tVar.f4026m.asBinder().unlinkToDeath(tVar.f4023j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.f4016c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        Iterator it = this.f4018e.iterator();
        while (it.hasNext()) {
            ((C0103e) it.next()).b(v());
        }
        this.f4018e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f4013n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f4016c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f4016c, 10);
                    handlerThread.start();
                    map.put(this.f4016c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f4016c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f4026m;
    }

    public final void s(j jVar, C0103e c0103e) {
        c().post(new m(this, jVar.b(), c0103e, jVar));
    }

    final /* synthetic */ void t(C0103e c0103e, AbstractC0102d abstractC0102d) {
        synchronized (this.f4019f) {
            this.f4018e.remove(c0103e);
        }
    }

    public final void u(C0103e c0103e) {
        synchronized (this.f4019f) {
            this.f4018e.remove(c0103e);
        }
        c().post(new n(this));
    }
}
