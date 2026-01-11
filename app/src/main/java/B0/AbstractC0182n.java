package b0;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* renamed from: b0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0182n {

    /* renamed from: a, reason: collision with root package name */
    private static final Map f3505a;

    static {
        new HashSet(Arrays.asList("native", "unity"));
        f3505a = new HashMap();
        new c0.i("PlayCoreVersion");
    }

    public static synchronized Map a() {
        Map map;
        map = f3505a;
        map.put("java", 20002);
        return map;
    }
}
