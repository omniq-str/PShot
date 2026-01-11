package T;

import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
class b {

    /* renamed from: k, reason: collision with root package name */
    private static final byte[] f706k = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: l, reason: collision with root package name */
    private static final byte[] f707l = {74, 73, 83, 0, 0, 0, 0, 0};

    /* renamed from: m, reason: collision with root package name */
    private static final byte[] f708m = {85, 78, 73, 67, 79, 68, 69, 0};

    /* renamed from: a, reason: collision with root package name */
    private List f709a;

    /* renamed from: c, reason: collision with root package name */
    private final ByteOrder f711c;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f712d;

    /* renamed from: b, reason: collision with root package name */
    private final i[] f710b = new i[5];

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f713e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private int f714f = 0;

    /* renamed from: g, reason: collision with root package name */
    private int f715g = -1;

    /* renamed from: h, reason: collision with root package name */
    private int f716h = -1;

    /* renamed from: i, reason: collision with root package name */
    private short f717i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f718j = 0;

    b(ByteOrder byteOrder) {
        this.f711c = byteOrder;
    }

    protected void a(i iVar) {
        this.f710b[iVar.b()] = iVar;
    }

    protected h b(h hVar) {
        if (hVar != null) {
            return c(hVar, hVar.p());
        }
        return null;
    }

    protected h c(h hVar, int i2) {
        if (hVar == null || !h.A(i2)) {
            return null;
        }
        return i(i2).i(hVar);
    }

    protected void d() {
        this.f712d = null;
        this.f713e.clear();
    }

    protected List e() {
        h[] hVarArrA;
        ArrayList arrayList = new ArrayList();
        for (i iVar : this.f710b) {
            if (iVar != null && (hVarArrA = iVar.a()) != null) {
                for (h hVar : hVarArrA) {
                    arrayList.add(hVar);
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof b)) {
            b bVar = (b) obj;
            if (bVar.f711c == this.f711c && bVar.f713e.size() == this.f713e.size() && Arrays.equals(bVar.f712d, this.f712d)) {
                for (int i2 = 0; i2 < this.f713e.size(); i2++) {
                    if (!Arrays.equals((byte[]) bVar.f713e.get(i2), (byte[]) this.f713e.get(i2))) {
                        return false;
                    }
                }
                for (int i3 = 0; i3 < 5; i3++) {
                    i iVarH = bVar.h(i3);
                    i iVarH2 = h(i3);
                    if (iVarH != iVarH2 && iVarH != null && !iVarH.equals(iVarH2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    protected ByteOrder f() {
        return this.f711c;
    }

    protected byte[] g() {
        return this.f712d;
    }

    protected i h(int i2) {
        if (h.A(i2)) {
            return this.f710b[i2];
        }
        return null;
    }

    protected i i(int i2) {
        i iVar = this.f710b[i2];
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(i2);
        this.f710b[i2] = iVar2;
        return iVar2;
    }

    public List j() {
        return this.f709a;
    }

    protected byte[] k(int i2) {
        return (byte[]) this.f713e.get(i2);
    }

    protected int l() {
        return this.f713e.size();
    }

    protected h m(short s2, int i2) {
        i iVar = this.f710b[i2];
        if (iVar == null) {
            return null;
        }
        return iVar.e(s2);
    }

    protected boolean n() {
        return this.f712d != null;
    }

    protected boolean o() {
        return this.f713e.size() != 0;
    }

    protected void p(short s2, int i2) {
        i iVar = this.f710b[i2];
        if (iVar == null) {
            return;
        }
        iVar.g(s2);
    }

    protected void q(byte[] bArr) {
        this.f712d = bArr;
    }

    protected void r(int i2, int i3) {
        this.f716h = i2;
        this.f715g = i3;
    }

    public void s(short s2) {
        this.f717i = s2;
    }

    protected void t(int i2) {
        this.f714f = i2;
    }

    public void u(List list) {
        this.f709a = list;
    }

    protected void v(int i2, byte[] bArr) {
        if (i2 < this.f713e.size()) {
            this.f713e.set(i2, bArr);
            return;
        }
        for (int size = this.f713e.size(); size < i2; size++) {
            this.f713e.add(null);
        }
        this.f713e.add(bArr);
    }
}
