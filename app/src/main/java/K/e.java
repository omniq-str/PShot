package k;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class e implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f5091a;

    /* renamed from: b, reason: collision with root package name */
    private int f5092b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5093c;

    public e(int i2) {
        this.f5091a = i2;
    }

    protected abstract Object a(int i2);

    protected abstract void b(int i2);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f5092b < this.f5091a;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a(this.f5092b);
        this.f5092b++;
        this.f5093c = true;
        return objA;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f5093c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i2 = this.f5092b - 1;
        this.f5092b = i2;
        b(i2);
        this.f5091a--;
        this.f5093c = false;
    }
}
