package u0;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
abstract class H {
    public static final Set a(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        B0.i.d(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
