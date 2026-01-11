package u0;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: u0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0656d extends AbstractC0655c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f7443d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final Object[] f7444e = new Object[0];

    /* renamed from: a, reason: collision with root package name */
    private int f7445a;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f7446b = f7444e;

    /* renamed from: c, reason: collision with root package name */
    private int f7447c;

    /* renamed from: u0.d$a */
    public static final class a {
        public /* synthetic */ a(B0.e eVar) {
            this();
        }

        private a() {
        }
    }

    private final void c(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f7446b.length;
        while (i2 < length && it.hasNext()) {
            this.f7446b[i2] = it.next();
            i2++;
        }
        int i3 = this.f7445a;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.f7446b[i4] = it.next();
        }
        this.f7447c = size() + collection.size();
    }

    private final void d(int i2) {
        Object[] objArr = new Object[i2];
        Object[] objArr2 = this.f7446b;
        AbstractC0657e.f(objArr2, objArr, 0, this.f7445a, objArr2.length);
        Object[] objArr3 = this.f7446b;
        int length = objArr3.length;
        int i3 = this.f7445a;
        AbstractC0657e.f(objArr3, objArr, length - i3, 0, i3);
        this.f7445a = 0;
        this.f7446b = objArr;
    }

    private final int e(int i2) {
        return i2 == 0 ? AbstractC0661i.m(this.f7446b) : i2 - 1;
    }

    private final void f(int i2) {
        if (i2 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f7446b;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == f7444e) {
            this.f7446b = new Object[E0.d.a(i2, 10)];
        } else {
            d(AbstractC0654b.f7442a.c(objArr.length, i2));
        }
    }

    private final int g(int i2) {
        if (i2 == AbstractC0661i.m(this.f7446b)) {
            return 0;
        }
        return i2 + 1;
    }

    private final int h(int i2) {
        return i2 < 0 ? i2 + this.f7446b.length : i2;
    }

    private final int i(int i2) {
        Object[] objArr = this.f7446b;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    @Override // u0.AbstractC0655c
    public int a() {
        return this.f7447c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        B0.i.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        f(size() + collection.size());
        c(i(this.f7445a + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        f(size() + 1);
        int iE = e(this.f7445a);
        this.f7445a = iE;
        this.f7446b[iE] = obj;
        this.f7447c = size() + 1;
    }

    public final void addLast(Object obj) {
        f(size() + 1);
        this.f7446b[i(this.f7445a + size())] = obj;
        this.f7447c = size() + 1;
    }

    @Override // u0.AbstractC0655c
    public Object b(int i2) {
        AbstractC0654b.f7442a.a(i2, size());
        if (i2 == m.d(this)) {
            return removeLast();
        }
        if (i2 == 0) {
            return removeFirst();
        }
        int i3 = i(this.f7445a + i2);
        Object obj = this.f7446b[i3];
        if (i2 < (size() >> 1)) {
            int i4 = this.f7445a;
            if (i3 >= i4) {
                Object[] objArr = this.f7446b;
                AbstractC0657e.f(objArr, objArr, i4 + 1, i4, i3);
            } else {
                Object[] objArr2 = this.f7446b;
                AbstractC0657e.f(objArr2, objArr2, 1, 0, i3);
                Object[] objArr3 = this.f7446b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i5 = this.f7445a;
                AbstractC0657e.f(objArr3, objArr3, i5 + 1, i5, objArr3.length - 1);
            }
            Object[] objArr4 = this.f7446b;
            int i6 = this.f7445a;
            objArr4[i6] = null;
            this.f7445a = g(i6);
        } else {
            int i7 = i(this.f7445a + m.d(this));
            if (i3 <= i7) {
                Object[] objArr5 = this.f7446b;
                AbstractC0657e.f(objArr5, objArr5, i3, i3 + 1, i7 + 1);
            } else {
                Object[] objArr6 = this.f7446b;
                AbstractC0657e.f(objArr6, objArr6, i3, i3 + 1, objArr6.length);
                Object[] objArr7 = this.f7446b;
                objArr7[objArr7.length - 1] = objArr7[0];
                AbstractC0657e.f(objArr7, objArr7, 0, 1, i7 + 1);
            }
            this.f7446b[i7] = null;
        }
        this.f7447c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int i2 = i(this.f7445a + size());
        int i3 = this.f7445a;
        if (i3 < i2) {
            AbstractC0660h.j(this.f7446b, null, i3, i2);
        } else if (!isEmpty()) {
            Object[] objArr = this.f7446b;
            AbstractC0660h.j(objArr, null, this.f7445a, objArr.length);
            AbstractC0660h.j(this.f7446b, null, 0, i2);
        }
        this.f7445a = 0;
        this.f7447c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i2) {
        AbstractC0654b.f7442a.a(i2, size());
        return this.f7446b[i(this.f7445a + i2)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i2;
        int i3 = i(this.f7445a + size());
        int length = this.f7445a;
        if (length < i3) {
            while (length < i3) {
                if (B0.i.a(obj, this.f7446b[length])) {
                    i2 = this.f7445a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < i3) {
            return -1;
        }
        int length2 = this.f7446b.length;
        while (true) {
            if (length >= length2) {
                for (int i4 = 0; i4 < i3; i4++) {
                    if (B0.i.a(obj, this.f7446b[i4])) {
                        length = i4 + this.f7446b.length;
                        i2 = this.f7445a;
                    }
                }
                return -1;
            }
            if (B0.i.a(obj, this.f7446b[length])) {
                i2 = this.f7445a;
                break;
            }
            length++;
        }
        return length - i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iM;
        int i2;
        int i3 = i(this.f7445a + size());
        int i4 = this.f7445a;
        if (i4 < i3) {
            iM = i3 - 1;
            if (i4 <= iM) {
                while (!B0.i.a(obj, this.f7446b[iM])) {
                    if (iM != i4) {
                        iM--;
                    }
                }
                i2 = this.f7445a;
                return iM - i2;
            }
            return -1;
        }
        if (i4 > i3) {
            int i5 = i3 - 1;
            while (true) {
                if (-1 >= i5) {
                    iM = AbstractC0661i.m(this.f7446b);
                    int i6 = this.f7445a;
                    if (i6 <= iM) {
                        while (!B0.i.a(obj, this.f7446b[iM])) {
                            if (iM != i6) {
                                iM--;
                            }
                        }
                        i2 = this.f7445a;
                    }
                } else {
                    if (B0.i.a(obj, this.f7446b[i5])) {
                        iM = i5 + this.f7446b.length;
                        i2 = this.f7445a;
                        break;
                    }
                    i5--;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int i2;
        B0.i.e(collection, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f7446b.length != 0) {
            int i3 = i(this.f7445a + size());
            int i4 = this.f7445a;
            if (i4 < i3) {
                i2 = i4;
                while (i4 < i3) {
                    Object obj = this.f7446b[i4];
                    if (collection.contains(obj)) {
                        z2 = true;
                    } else {
                        this.f7446b[i2] = obj;
                        i2++;
                    }
                    i4++;
                }
                AbstractC0660h.j(this.f7446b, null, i2, i3);
            } else {
                int length = this.f7446b.length;
                boolean z3 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr = this.f7446b;
                    Object obj2 = objArr[i4];
                    objArr[i4] = null;
                    if (collection.contains(obj2)) {
                        z3 = true;
                    } else {
                        this.f7446b[i5] = obj2;
                        i5++;
                    }
                    i4++;
                }
                i2 = i(i5);
                for (int i6 = 0; i6 < i3; i6++) {
                    Object[] objArr2 = this.f7446b;
                    Object obj3 = objArr2[i6];
                    objArr2[i6] = null;
                    if (collection.contains(obj3)) {
                        z3 = true;
                    } else {
                        this.f7446b[i2] = obj3;
                        i2 = g(i2);
                    }
                }
                z2 = z3;
            }
            if (z2) {
                this.f7447c = h(i2 - this.f7445a);
            }
        }
        return z2;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f7446b;
        int i2 = this.f7445a;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f7445a = g(i2);
        this.f7447c = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int i2 = i(this.f7445a + m.d(this));
        Object[] objArr = this.f7446b;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f7447c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int i2;
        B0.i.e(collection, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f7446b.length != 0) {
            int i3 = i(this.f7445a + size());
            int i4 = this.f7445a;
            if (i4 < i3) {
                i2 = i4;
                while (i4 < i3) {
                    Object obj = this.f7446b[i4];
                    if (collection.contains(obj)) {
                        this.f7446b[i2] = obj;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i4++;
                }
                AbstractC0660h.j(this.f7446b, null, i2, i3);
            } else {
                int length = this.f7446b.length;
                boolean z3 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr = this.f7446b;
                    Object obj2 = objArr[i4];
                    objArr[i4] = null;
                    if (collection.contains(obj2)) {
                        this.f7446b[i5] = obj2;
                        i5++;
                    } else {
                        z3 = true;
                    }
                    i4++;
                }
                i2 = i(i5);
                for (int i6 = 0; i6 < i3; i6++) {
                    Object[] objArr2 = this.f7446b;
                    Object obj3 = objArr2[i6];
                    objArr2[i6] = null;
                    if (collection.contains(obj3)) {
                        this.f7446b[i2] = obj3;
                        i2 = g(i2);
                    } else {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                this.f7447c = h(i2 - this.f7445a);
            }
        }
        return z2;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i2, Object obj) {
        AbstractC0654b.f7442a.a(i2, size());
        int i3 = i(this.f7445a + i2);
        Object[] objArr = this.f7446b;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) throws NegativeArraySizeException {
        B0.i.e(objArr, "array");
        if (objArr.length < size()) {
            objArr = AbstractC0658f.a(objArr, size());
        }
        int i2 = i(this.f7445a + size());
        int i3 = this.f7445a;
        if (i3 < i2) {
            AbstractC0657e.h(this.f7446b, objArr, 0, i3, i2, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f7446b;
            AbstractC0657e.f(objArr2, objArr, 0, this.f7445a, objArr2.length);
            Object[] objArr3 = this.f7446b;
            AbstractC0657e.f(objArr3, objArr, objArr3.length - this.f7445a, 0, i2);
        }
        return l.b(size(), objArr);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, Object obj) {
        AbstractC0654b.f7442a.b(i2, size());
        if (i2 == size()) {
            addLast(obj);
            return;
        }
        if (i2 == 0) {
            addFirst(obj);
            return;
        }
        f(size() + 1);
        int i3 = i(this.f7445a + i2);
        if (i2 < ((size() + 1) >> 1)) {
            int iE = e(i3);
            int iE2 = e(this.f7445a);
            int i4 = this.f7445a;
            if (iE >= i4) {
                Object[] objArr = this.f7446b;
                objArr[iE2] = objArr[i4];
                AbstractC0657e.f(objArr, objArr, i4, i4 + 1, iE + 1);
            } else {
                Object[] objArr2 = this.f7446b;
                AbstractC0657e.f(objArr2, objArr2, i4 - 1, i4, objArr2.length);
                Object[] objArr3 = this.f7446b;
                objArr3[objArr3.length - 1] = objArr3[0];
                AbstractC0657e.f(objArr3, objArr3, 0, 1, iE + 1);
            }
            this.f7446b[iE] = obj;
            this.f7445a = iE2;
        } else {
            int i5 = i(this.f7445a + size());
            if (i3 < i5) {
                Object[] objArr4 = this.f7446b;
                AbstractC0657e.f(objArr4, objArr4, i3 + 1, i3, i5);
            } else {
                Object[] objArr5 = this.f7446b;
                AbstractC0657e.f(objArr5, objArr5, 1, 0, i5);
                Object[] objArr6 = this.f7446b;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC0657e.f(objArr6, objArr6, i3 + 1, i3, objArr6.length - 1);
            }
            this.f7446b[i3] = obj;
        }
        this.f7447c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i2, Collection collection) {
        B0.i.e(collection, "elements");
        AbstractC0654b.f7442a.b(i2, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i2 == size()) {
            return addAll(collection);
        }
        f(size() + collection.size());
        int i3 = i(this.f7445a + size());
        int i4 = i(this.f7445a + i2);
        int size = collection.size();
        if (i2 < ((size() + 1) >> 1)) {
            int i5 = this.f7445a;
            int length = i5 - size;
            if (i4 < i5) {
                Object[] objArr = this.f7446b;
                AbstractC0657e.f(objArr, objArr, length, i5, objArr.length);
                if (size >= i4) {
                    Object[] objArr2 = this.f7446b;
                    AbstractC0657e.f(objArr2, objArr2, objArr2.length - size, 0, i4);
                } else {
                    Object[] objArr3 = this.f7446b;
                    AbstractC0657e.f(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f7446b;
                    AbstractC0657e.f(objArr4, objArr4, 0, size, i4);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f7446b;
                AbstractC0657e.f(objArr5, objArr5, length, i5, i4);
            } else {
                Object[] objArr6 = this.f7446b;
                length += objArr6.length;
                int i6 = i4 - i5;
                int length2 = objArr6.length - length;
                if (length2 >= i6) {
                    AbstractC0657e.f(objArr6, objArr6, length, i5, i4);
                } else {
                    AbstractC0657e.f(objArr6, objArr6, length, i5, i5 + length2);
                    Object[] objArr7 = this.f7446b;
                    AbstractC0657e.f(objArr7, objArr7, 0, this.f7445a + length2, i4);
                }
            }
            this.f7445a = length;
            c(h(i4 - size), collection);
        } else {
            int i7 = i4 + size;
            if (i4 < i3) {
                int i8 = size + i3;
                Object[] objArr8 = this.f7446b;
                if (i8 <= objArr8.length) {
                    AbstractC0657e.f(objArr8, objArr8, i7, i4, i3);
                } else if (i7 >= objArr8.length) {
                    AbstractC0657e.f(objArr8, objArr8, i7 - objArr8.length, i4, i3);
                } else {
                    int length3 = i3 - (i8 - objArr8.length);
                    AbstractC0657e.f(objArr8, objArr8, 0, length3, i3);
                    Object[] objArr9 = this.f7446b;
                    AbstractC0657e.f(objArr9, objArr9, i7, i4, length3);
                }
            } else {
                Object[] objArr10 = this.f7446b;
                AbstractC0657e.f(objArr10, objArr10, size, 0, i3);
                Object[] objArr11 = this.f7446b;
                if (i7 >= objArr11.length) {
                    AbstractC0657e.f(objArr11, objArr11, i7 - objArr11.length, i4, objArr11.length);
                } else {
                    AbstractC0657e.f(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f7446b;
                    AbstractC0657e.f(objArr12, objArr12, i7, i4, objArr12.length - size);
                }
            }
            c(i4, collection);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
