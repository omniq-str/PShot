package B;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: B.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0092v {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f96a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f97b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final Map f98c = new HashMap();

    public C0092v(Runnable runnable) {
        this.f96a = runnable;
    }

    public void a(InterfaceC0094x interfaceC0094x) {
        this.f97b.add(interfaceC0094x);
        this.f96a.run();
    }

    public void b(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f97b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0094x) it.next()).a(menu, menuInflater);
        }
    }

    public void c(Menu menu) {
        Iterator it = this.f97b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0094x) it.next()).d(menu);
        }
    }

    public boolean d(MenuItem menuItem) {
        Iterator it = this.f97b.iterator();
        while (it.hasNext()) {
            if (((InterfaceC0094x) it.next()).c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void e(Menu menu) {
        Iterator it = this.f97b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0094x) it.next()).b(menu);
        }
    }

    public void f(InterfaceC0094x interfaceC0094x) {
        this.f97b.remove(interfaceC0094x);
        android.support.v4.media.session.b.a(this.f98c.remove(interfaceC0094x));
        this.f96a.run();
    }
}
