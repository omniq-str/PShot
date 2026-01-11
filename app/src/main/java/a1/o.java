package a1;

import b1.p;
import b1.q;
import b1.r;
import b1.s;
import b1.t;
import d1.AbstractC0194a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

/* loaded from: classes.dex */
abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static final List f1101a;

    /* renamed from: b, reason: collision with root package name */
    private static final Map f1102b;

    /* renamed from: c, reason: collision with root package name */
    private static final Map f1103c;

    static {
        List listG = g();
        f1101a = listG;
        f1102b = h(listG);
        f1103c = b(listG);
    }

    private static Map b(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            map.merge(Integer.valueOf(((AbstractC0194a) it.next()).f4718b), 1, new BiFunction() { // from class: a1.m
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return Integer.valueOf(Integer.sum(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
                }
            });
        }
        return map;
    }

    static AbstractC0194a c(int i2, int i3) {
        List list = (List) f1102b.get(Integer.valueOf(i3));
        return list == null ? s.f3988x0 : d(i2, list);
    }

    private static AbstractC0194a d(int i2, List list) {
        if (list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0194a abstractC0194a = (AbstractC0194a) it.next();
            q qVar = abstractC0194a.f4721e;
            if (qVar != q.f3890t && i2 == qVar.f3893b) {
                return abstractC0194a;
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AbstractC0194a abstractC0194a2 = (AbstractC0194a) it2.next();
            q qVar2 = abstractC0194a2.f4721e;
            if (qVar2 != q.f3890t) {
                if (i2 >= 0 && qVar2.a()) {
                    return abstractC0194a2;
                }
                if (i2 < 0 && !abstractC0194a2.f4721e.a()) {
                    return abstractC0194a2;
                }
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            AbstractC0194a abstractC0194a3 = (AbstractC0194a) it3.next();
            if (abstractC0194a3.f4721e == q.f3890t) {
                return abstractC0194a3;
            }
        }
        return s.f3988x0;
    }

    static Integer e(int i2) {
        return (Integer) f1103c.get(Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List f(Integer num) {
        return new ArrayList();
    }

    private static List g() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(b1.a.f3513h);
        arrayList.addAll(b1.b.f3516c);
        arrayList.addAll(b1.c.f3518b);
        arrayList.addAll(b1.d.f3523e);
        arrayList.addAll(b1.e.f3527B0);
        arrayList.addAll(b1.f.F1);
        arrayList.addAll(b1.h.f3726h);
        arrayList.addAll(b1.g.f3718c);
        arrayList.addAll(b1.i.f3733G);
        arrayList.addAll(b1.j.f3764e);
        arrayList.addAll(b1.l.f3843h);
        arrayList.addAll(b1.k.f3828s0);
        arrayList.addAll(b1.m.f3852i);
        arrayList.addAll(b1.n.f3857e);
        arrayList.addAll(b1.o.f3871n);
        arrayList.addAll(p.f3873b);
        arrayList.addAll(r.f3914t);
        arrayList.addAll(s.f3990y0);
        arrayList.addAll(t.f3993b);
        return Collections.unmodifiableList(arrayList);
    }

    private static Map h(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0194a abstractC0194a = (AbstractC0194a) it.next();
            ((List) map.computeIfAbsent(Integer.valueOf(abstractC0194a.f4718b), new Function() { // from class: a1.n
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return o.f((Integer) obj);
                }
            })).add(abstractC0194a);
        }
        return map;
    }
}
