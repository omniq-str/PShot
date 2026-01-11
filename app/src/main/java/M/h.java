package m;

/* loaded from: classes.dex */
class h implements g {

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f5172a;

    /* renamed from: b, reason: collision with root package name */
    private int f5173b;

    h(int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f5172a = new Object[i2];
    }

    @Override // m.g
    public void a(Object[] objArr, int i2) {
        if (i2 > objArr.length) {
            i2 = objArr.length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            int i4 = this.f5173b;
            Object[] objArr2 = this.f5172a;
            if (i4 < objArr2.length) {
                objArr2[i4] = obj;
                this.f5173b = i4 + 1;
            }
        }
    }

    @Override // m.g
    public boolean b(Object obj) {
        int i2 = this.f5173b;
        Object[] objArr = this.f5172a;
        if (i2 >= objArr.length) {
            return false;
        }
        objArr[i2] = obj;
        this.f5173b = i2 + 1;
        return true;
    }

    @Override // m.g
    public Object c() {
        int i2 = this.f5173b;
        if (i2 <= 0) {
            return null;
        }
        int i3 = i2 - 1;
        Object[] objArr = this.f5172a;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.f5173b = i2 - 1;
        return obj;
    }
}
