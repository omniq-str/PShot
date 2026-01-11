package u0;

import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class I extends H {
    public static Set b() {
        return y.f7451a;
    }

    public static final Set c(Set set) {
        B0.i.e(set, "<this>");
        int size = set.size();
        return size != 0 ? size != 1 ? set : H.a(set.iterator().next()) : G.b();
    }
}
