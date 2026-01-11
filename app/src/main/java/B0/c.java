package B0;

import A0.o;
import A0.p;
import A0.q;
import A0.r;
import A0.s;
import A0.t;
import A0.u;
import A0.v;
import A0.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import t0.AbstractC0646g;
import t0.C0644e;
import u0.AbstractC0651A;
import z0.AbstractC0679a;

/* loaded from: classes.dex */
public final class c implements F0.b, b {

    /* renamed from: b, reason: collision with root package name */
    public static final a f112b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final Map f113c;

    /* renamed from: d, reason: collision with root package name */
    private static final HashMap f114d;

    /* renamed from: e, reason: collision with root package name */
    private static final HashMap f115e;

    /* renamed from: f, reason: collision with root package name */
    private static final HashMap f116f;

    /* renamed from: g, reason: collision with root package name */
    private static final Map f117g;

    /* renamed from: a, reason: collision with root package name */
    private final Class f118a;

    public static final class a {
        public /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
        }
    }

    static {
        List listE = u0.k.e(A0.a.class, A0.l.class, p.class, q.class, r.class, s.class, t.class, u.class, v.class, w.class, A0.b.class, A0.c.class, A0.d.class, A0.e.class, A0.f.class, A0.g.class, A0.h.class, A0.i.class, A0.j.class, A0.k.class, A0.m.class, A0.n.class, o.class);
        ArrayList arrayList = new ArrayList(u0.k.h(listE, 10));
        int i2 = 0;
        for (Object obj : listE) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                u0.k.g();
            }
            arrayList.add(AbstractC0646g.a((Class) obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        f113c = AbstractC0651A.g(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        f114d = map;
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f115e = map2;
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        i.d(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            i.b(str);
            sb.append(G0.c.m(str, '.', null, 2, null));
            sb.append("CompanionObject");
            C0644e c0644eA = AbstractC0646g.a(sb.toString(), str + ".Companion");
            map3.put(c0644eA.e(), c0644eA.f());
        }
        for (Map.Entry entry : f113c.entrySet()) {
            map3.put(((Class) entry.getKey()).getName(), "kotlin.Function" + ((Number) entry.getValue()).intValue());
        }
        f116f = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC0651A.a(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), G0.c.m((String) entry2.getValue(), '.', null, 2, null));
        }
        f117g = linkedHashMap;
    }

    public c(Class cls) {
        i.e(cls, "jClass");
        this.f118a = cls;
    }

    @Override // B0.b
    public Class a() {
        return this.f118a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && i.a(AbstractC0679a.b(this), AbstractC0679a.b((F0.b) obj));
    }

    public int hashCode() {
        return AbstractC0679a.b(this).hashCode();
    }

    public String toString() {
        return a().toString() + " (Kotlin reflection is not available)";
    }
}
