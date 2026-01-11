package n;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public List f5379a;

    /* renamed from: b, reason: collision with root package name */
    int f5380b;

    /* renamed from: c, reason: collision with root package name */
    int f5381c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5382d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f5383e;

    /* renamed from: f, reason: collision with root package name */
    List f5384f;

    /* renamed from: g, reason: collision with root package name */
    List f5385g;

    /* renamed from: h, reason: collision with root package name */
    HashSet f5386h;

    /* renamed from: i, reason: collision with root package name */
    HashSet f5387i;

    /* renamed from: j, reason: collision with root package name */
    List f5388j;

    /* renamed from: k, reason: collision with root package name */
    List f5389k;

    h(List list) {
        this.f5380b = -1;
        this.f5381c = -1;
        this.f5382d = false;
        this.f5383e = new int[]{-1, -1};
        this.f5384f = new ArrayList();
        this.f5385g = new ArrayList();
        this.f5386h = new HashSet();
        this.f5387i = new HashSet();
        this.f5388j = new ArrayList();
        this.f5389k = new ArrayList();
        this.f5379a = list;
    }

    private void e(ArrayList arrayList, C0270f c0270f) {
        C0270f c0270f2;
        if (c0270f.f5325k0) {
            return;
        }
        arrayList.add(c0270f);
        c0270f.f5325k0 = true;
        if (c0270f.L()) {
            return;
        }
        if (c0270f instanceof j) {
            j jVar = (j) c0270f;
            int i2 = jVar.f5401w0;
            for (int i3 = 0; i3 < i2; i3++) {
                e(arrayList, jVar.f5400v0[i3]);
            }
        }
        int length = c0270f.f5280C.length;
        for (int i4 = 0; i4 < length; i4++) {
            C0269e c0269e = c0270f.f5280C[i4].f5252d;
            if (c0269e != null && (c0270f2 = c0269e.f5250b) != c0270f.u()) {
                e(arrayList, c0270f2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void f(n.C0270f r7) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n.h.f(n.f):void");
    }

    void a(C0270f c0270f, int i2) {
        if (i2 == 0) {
            this.f5386h.add(c0270f);
        } else if (i2 == 1) {
            this.f5387i.add(c0270f);
        }
    }

    public List b(int i2) {
        if (i2 == 0) {
            return this.f5384f;
        }
        if (i2 == 1) {
            return this.f5385g;
        }
        return null;
    }

    Set c(int i2) {
        if (i2 == 0) {
            return this.f5386h;
        }
        if (i2 == 1) {
            return this.f5387i;
        }
        return null;
    }

    List d() {
        if (!this.f5388j.isEmpty()) {
            return this.f5388j;
        }
        int size = this.f5379a.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0270f c0270f = (C0270f) this.f5379a.get(i2);
            if (!c0270f.f5321i0) {
                e((ArrayList) this.f5388j, c0270f);
            }
        }
        this.f5389k.clear();
        this.f5389k.addAll(this.f5379a);
        this.f5389k.removeAll(this.f5388j);
        return this.f5388j;
    }

    void g() {
        int size = this.f5389k.size();
        for (int i2 = 0; i2 < size; i2++) {
            f((C0270f) this.f5389k.get(i2));
        }
    }

    h(List list, boolean z2) {
        this.f5380b = -1;
        this.f5381c = -1;
        this.f5382d = false;
        this.f5383e = new int[]{-1, -1};
        this.f5384f = new ArrayList();
        this.f5385g = new ArrayList();
        this.f5386h = new HashSet();
        this.f5387i = new HashSet();
        this.f5388j = new ArrayList();
        this.f5389k = new ArrayList();
        this.f5379a = list;
        this.f5382d = z2;
    }
}
