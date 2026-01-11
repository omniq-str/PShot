package x;

import android.os.CancellationSignal;

/* renamed from: x.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0670a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f7453a;

    /* renamed from: b, reason: collision with root package name */
    private Object f7454b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7455c;

    public void a() {
        synchronized (this) {
            try {
                if (this.f7453a) {
                    return;
                }
                this.f7453a = true;
                this.f7455c = true;
                Object obj = this.f7454b;
                if (obj != null) {
                    try {
                        ((CancellationSignal) obj).cancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f7455c = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                synchronized (this) {
                    this.f7455c = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
