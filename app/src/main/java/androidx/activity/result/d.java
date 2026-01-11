package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import c.AbstractC0183a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import q.AbstractC0560b;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private final Map f1259a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    final Map f1260b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Map f1261c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    ArrayList f1262d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    final transient Map f1263e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    final Map f1264f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    final Bundle f1265g = new Bundle();

    class a extends c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1266a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC0183a f1267b;

        a(String str, AbstractC0183a abstractC0183a) {
            this.f1266a = str;
            this.f1267b = abstractC0183a;
        }

        @Override // androidx.activity.result.c
        public void b(Object obj, AbstractC0560b abstractC0560b) throws Exception {
            Integer num = (Integer) d.this.f1260b.get(this.f1266a);
            if (num != null) {
                d.this.f1262d.add(this.f1266a);
                try {
                    d.this.f(num.intValue(), this.f1267b, obj, abstractC0560b);
                    return;
                } catch (Exception e2) {
                    d.this.f1262d.remove(this.f1266a);
                    throw e2;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f1267b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.c
        public void c() {
            d.this.k(this.f1266a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        final androidx.activity.result.b f1269a;

        /* renamed from: b, reason: collision with root package name */
        final AbstractC0183a f1270b;

        b(androidx.activity.result.b bVar, AbstractC0183a abstractC0183a) {
            this.f1269a = bVar;
            this.f1270b = abstractC0183a;
        }
    }

    private void a(int i2, String str) {
        this.f1259a.put(Integer.valueOf(i2), str);
        this.f1260b.put(str, Integer.valueOf(i2));
    }

    private void d(String str, int i2, Intent intent, b bVar) {
        if (bVar == null || bVar.f1269a == null || !this.f1262d.contains(str)) {
            this.f1264f.remove(str);
            this.f1265g.putParcelable(str, new androidx.activity.result.a(i2, intent));
        } else {
            bVar.f1269a.a(bVar.f1270b.c(i2, intent));
            this.f1262d.remove(str);
        }
    }

    private int e() {
        int iD = C0.c.f183a.d(2147418112);
        while (true) {
            int i2 = iD + 65536;
            if (!this.f1259a.containsKey(Integer.valueOf(i2))) {
                return i2;
            }
            iD = C0.c.f183a.d(2147418112);
        }
    }

    private void j(String str) {
        if (((Integer) this.f1260b.get(str)) != null) {
            return;
        }
        a(e(), str);
    }

    public final boolean b(int i2, int i3, Intent intent) {
        String str = (String) this.f1259a.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        d(str, i3, intent, (b) this.f1263e.get(str));
        return true;
    }

    public final boolean c(int i2, Object obj) {
        androidx.activity.result.b bVar;
        String str = (String) this.f1259a.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        b bVar2 = (b) this.f1263e.get(str);
        if (bVar2 == null || (bVar = bVar2.f1269a) == null) {
            this.f1265g.remove(str);
            this.f1264f.put(str, obj);
            return true;
        }
        if (!this.f1262d.remove(str)) {
            return true;
        }
        bVar.a(obj);
        return true;
    }

    public abstract void f(int i2, AbstractC0183a abstractC0183a, Object obj, AbstractC0560b abstractC0560b);

    public final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f1262d = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f1265g.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i2 = 0; i2 < stringArrayList.size(); i2++) {
            String str = stringArrayList.get(i2);
            if (this.f1260b.containsKey(str)) {
                Integer num = (Integer) this.f1260b.remove(str);
                if (!this.f1265g.containsKey(str)) {
                    this.f1259a.remove(num);
                }
            }
            a(integerArrayList.get(i2).intValue(), stringArrayList.get(i2));
        }
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f1260b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f1260b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f1262d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f1265g.clone());
    }

    public final c i(String str, AbstractC0183a abstractC0183a, androidx.activity.result.b bVar) {
        j(str);
        this.f1263e.put(str, new b(bVar, abstractC0183a));
        if (this.f1264f.containsKey(str)) {
            Object obj = this.f1264f.get(str);
            this.f1264f.remove(str);
            bVar.a(obj);
        }
        androidx.activity.result.a aVar = (androidx.activity.result.a) this.f1265g.getParcelable(str);
        if (aVar != null) {
            this.f1265g.remove(str);
            bVar.a(abstractC0183a.c(aVar.b(), aVar.a()));
        }
        return new a(str, abstractC0183a);
    }

    final void k(String str) {
        Integer num;
        if (!this.f1262d.contains(str) && (num = (Integer) this.f1260b.remove(str)) != null) {
            this.f1259a.remove(num);
        }
        this.f1263e.remove(str);
        if (this.f1264f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f1264f.get(str));
            this.f1264f.remove(str);
        }
        if (this.f1265g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f1265g.getParcelable(str));
            this.f1265g.remove(str);
        }
        android.support.v4.media.session.b.a(this.f1261c.get(str));
    }
}
