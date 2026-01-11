package O0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class g implements J0.f {

    /* renamed from: d, reason: collision with root package name */
    private static final String f529d = System.getProperty("line.separator");

    /* renamed from: a, reason: collision with root package name */
    private final int f530a;

    /* renamed from: b, reason: collision with root package name */
    private final int f531b;

    /* renamed from: c, reason: collision with root package name */
    private final List f532c;

    g(int i2, int i3, List list) {
        this.f530a = i2;
        this.f531b = i3;
        this.f532c = Collections.unmodifiableList(new ArrayList(list));
    }
}
