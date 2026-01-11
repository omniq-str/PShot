package E0;

import java.util.NoSuchElementException;
import u0.z;

/* loaded from: classes.dex */
public final class b extends z {

    /* renamed from: a, reason: collision with root package name */
    private final int f213a;

    /* renamed from: b, reason: collision with root package name */
    private final int f214b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f215c;

    /* renamed from: d, reason: collision with root package name */
    private int f216d;

    public b(int i2, int i3, int i4) {
        this.f213a = i4;
        this.f214b = i3;
        boolean z2 = false;
        if (i4 <= 0 ? i2 >= i3 : i2 <= i3) {
            z2 = true;
        }
        this.f215c = z2;
        this.f216d = z2 ? i2 : i3;
    }

    @Override // u0.z
    public int a() {
        int i2 = this.f216d;
        if (i2 != this.f214b) {
            this.f216d = this.f213a + i2;
        } else {
            if (!this.f215c) {
                throw new NoSuchElementException();
            }
            this.f215c = false;
        }
        return i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f215c;
    }
}
