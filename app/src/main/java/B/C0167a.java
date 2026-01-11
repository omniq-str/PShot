package b;

import B0.i;
import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: b.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0167a {

    /* renamed from: a, reason: collision with root package name */
    private final Set f3490a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    private volatile Context f3491b;

    public final void a(InterfaceC0168b interfaceC0168b) {
        i.e(interfaceC0168b, "listener");
        Context context = this.f3491b;
        if (context != null) {
            interfaceC0168b.a(context);
        }
        this.f3490a.add(interfaceC0168b);
    }

    public final void b() {
        this.f3491b = null;
    }

    public final void c(Context context) {
        i.e(context, "context");
        this.f3491b = context;
        Iterator it = this.f3490a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0168b) it.next()).a(context);
        }
    }
}
