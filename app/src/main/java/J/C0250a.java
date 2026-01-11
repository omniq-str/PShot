package j;

import j.C0251b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: j.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0250a extends C0251b {

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f5056e = new HashMap();

    @Override // j.C0251b
    protected C0251b.c c(Object obj) {
        return (C0251b.c) this.f5056e.get(obj);
    }

    public boolean contains(Object obj) {
        return this.f5056e.containsKey(obj);
    }

    @Override // j.C0251b
    public Object g(Object obj, Object obj2) {
        C0251b.c cVarC = c(obj);
        if (cVarC != null) {
            return cVarC.f5062b;
        }
        this.f5056e.put(obj, f(obj, obj2));
        return null;
    }

    @Override // j.C0251b
    public Object h(Object obj) {
        Object objH = super.h(obj);
        this.f5056e.remove(obj);
        return objH;
    }

    public Map.Entry i(Object obj) {
        if (contains(obj)) {
            return ((C0251b.c) this.f5056e.get(obj)).f5064d;
        }
        return null;
    }
}
