package androidx.activity.result;

import androidx.activity.result.d;
import androidx.lifecycle.f;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import c.AbstractC0183a;

/* loaded from: classes.dex */
class ActivityResultRegistry$1 implements i {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1253a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f1254b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0183a f1255c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ d f1256d;

    @Override // androidx.lifecycle.i
    public void d(k kVar, f.a aVar) {
        if (!f.a.ON_START.equals(aVar)) {
            if (f.a.ON_STOP.equals(aVar)) {
                this.f1256d.f1263e.remove(this.f1253a);
                return;
            } else {
                if (f.a.ON_DESTROY.equals(aVar)) {
                    this.f1256d.k(this.f1253a);
                    return;
                }
                return;
            }
        }
        this.f1256d.f1263e.put(this.f1253a, new d.b(this.f1254b, this.f1255c));
        if (this.f1256d.f1264f.containsKey(this.f1253a)) {
            Object obj = this.f1256d.f1264f.get(this.f1253a);
            this.f1256d.f1264f.remove(this.f1253a);
            this.f1254b.a(obj);
        }
        a aVar2 = (a) this.f1256d.f1265g.getParcelable(this.f1253a);
        if (aVar2 != null) {
            this.f1256d.f1265g.remove(this.f1253a);
            this.f1254b.a(this.f1255c.c(aVar2.b(), aVar2.a()));
        }
    }
}
