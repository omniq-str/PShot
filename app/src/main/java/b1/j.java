package b1;

import d1.C0196c;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final d1.o f3760a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0196c f3761b;

    /* renamed from: c, reason: collision with root package name */
    public static final d1.o f3762c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0196c f3763d;

    /* renamed from: e, reason: collision with root package name */
    public static final List f3764e;

    static {
        q qVar = q.f3890t;
        d1.o oVar = new d1.o("FaxRecvParams", 34908, qVar);
        f3760a = oVar;
        C0196c c0196c = new C0196c("FaxSubAddress", 34909, -1, qVar);
        f3761b = c0196c;
        d1.o oVar2 = new d1.o("FaxRecvTime", 34910, qVar);
        f3762c = oVar2;
        C0196c c0196c2 = new C0196c("FaxDCS", 34911, -1, qVar);
        f3763d = c0196c2;
        f3764e = Collections.unmodifiableList(Arrays.asList(oVar, c0196c, oVar2, c0196c2));
    }
}
