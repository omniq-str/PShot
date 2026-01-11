package R0;

import S0.g;
import S0.h;
import java.util.List;

/* loaded from: classes.dex */
public class e extends J0.e {

    /* renamed from: c, reason: collision with root package name */
    public final h f626c;

    public e(h hVar) {
        this.f626c = hVar;
        List<S0.d> listA = hVar.a();
        listA.sort(S0.d.f635c);
        for (S0.d dVar : listA) {
            if (dVar.f636a != g.RECORD_VERSION) {
                c(dVar.b(), dVar.c());
            }
        }
    }
}
