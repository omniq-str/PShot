package n;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    HashSet f5417a = new HashSet(2);

    /* renamed from: b, reason: collision with root package name */
    int f5418b = 0;

    public void a(o oVar) {
        this.f5417a.add(oVar);
    }

    public void b() {
        this.f5418b = 1;
        Iterator it = this.f5417a.iterator();
        while (it.hasNext()) {
            ((o) it.next()).f();
        }
    }

    public void c() {
        this.f5418b = 0;
        Iterator it = this.f5417a.iterator();
        while (it.hasNext()) {
            ((o) it.next()).c();
        }
    }

    public boolean d() {
        return this.f5418b == 1;
    }

    public void e() {
        this.f5418b = 0;
        this.f5417a.clear();
    }

    public void f() {
    }
}
