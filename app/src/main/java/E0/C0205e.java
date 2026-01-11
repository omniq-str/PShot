package e0;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: e0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0205e extends AbstractC0206f implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f4775a = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C0205e) && ((C0205e) obj).f4775a.equals(this.f4775a));
    }

    public void h(AbstractC0206f abstractC0206f) {
        if (abstractC0206f == null) {
            abstractC0206f = h.f4776a;
        }
        this.f4775a.add(abstractC0206f);
    }

    public int hashCode() {
        return this.f4775a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f4775a.iterator();
    }
}
