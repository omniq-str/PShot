package S0;

import java.util.Comparator;
import java.util.function.ToIntFunction;

/* loaded from: classes.dex */
public class d {

    /* renamed from: c, reason: collision with root package name */
    public static final Comparator f635c = Comparator.comparingInt(new ToIntFunction() { // from class: S0.c
        @Override // java.util.function.ToIntFunction
        public final int applyAsInt(Object obj) {
            return d.d((d) obj);
        }
    });

    /* renamed from: a, reason: collision with root package name */
    public final e f636a;

    /* renamed from: b, reason: collision with root package name */
    private final String f637b;

    public d(e eVar, String str) {
        this.f636a = eVar;
        this.f637b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int d(d dVar) {
        return dVar.f636a.a();
    }

    public String b() {
        return this.f636a.d();
    }

    public String c() {
        return this.f637b;
    }
}
