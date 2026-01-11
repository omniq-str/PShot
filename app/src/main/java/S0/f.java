package S0;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final Map f638a = new HashMap();

    static {
        for (g gVar : g.values()) {
            f638a.put(Integer.valueOf(gVar.a()), gVar);
        }
    }

    public static e a(int i2) {
        Map map = f638a;
        return !map.containsKey(Integer.valueOf(i2)) ? g.e(i2) : (e) map.get(Integer.valueOf(i2));
    }
}
