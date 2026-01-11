package e0;

import g0.C0220h;
import java.util.Set;

/* loaded from: classes.dex */
public final class i extends AbstractC0206f {

    /* renamed from: a, reason: collision with root package name */
    private final C0220h f4777a = new C0220h(false);

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof i) && ((i) obj).f4777a.equals(this.f4777a));
    }

    public void h(String str, AbstractC0206f abstractC0206f) {
        C0220h c0220h = this.f4777a;
        if (abstractC0206f == null) {
            abstractC0206f = h.f4776a;
        }
        c0220h.put(str, abstractC0206f);
    }

    public int hashCode() {
        return this.f4777a.hashCode();
    }

    public Set i() {
        return this.f4777a.entrySet();
    }
}
