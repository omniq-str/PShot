package a0;

import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: a0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0109k {

    /* renamed from: a, reason: collision with root package name */
    private final Object f1043a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private Queue f1044b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1045c;

    C0109k() {
    }

    public final void a(InterfaceC0108j interfaceC0108j) {
        synchronized (this.f1043a) {
            try {
                if (this.f1044b == null) {
                    this.f1044b = new ArrayDeque();
                }
                this.f1044b.add(interfaceC0108j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(AbstractC0102d abstractC0102d) {
        InterfaceC0108j interfaceC0108j;
        synchronized (this.f1043a) {
            if (this.f1044b != null && !this.f1045c) {
                this.f1045c = true;
                while (true) {
                    synchronized (this.f1043a) {
                        try {
                            interfaceC0108j = (InterfaceC0108j) this.f1044b.poll();
                            if (interfaceC0108j == null) {
                                this.f1045c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    interfaceC0108j.a(abstractC0102d);
                }
            }
        }
    }
}
