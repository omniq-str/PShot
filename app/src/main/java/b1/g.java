package b1;

import d1.C0196c;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final C0196c f3716a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0196c f3717b;

    /* renamed from: c, reason: collision with root package name */
    public static final List f3718c;

    static {
        q qVar = q.f3890t;
        C0196c c0196c = new C0196c("GDALMetadata", 42112, -1, qVar);
        f3716a = c0196c;
        C0196c c0196c2 = new C0196c("GDALNoData", 42113, -1, qVar);
        f3717b = c0196c2;
        f3718c = Collections.unmodifiableList(Arrays.asList(c0196c, c0196c2));
    }
}
