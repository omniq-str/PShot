package S0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final List f700a;

    /* renamed from: b, reason: collision with root package name */
    private final List f701b;

    public h(List list, List list2) {
        this.f701b = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.f700a = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
    }

    public List a() {
        return new ArrayList(this.f700a);
    }
}
