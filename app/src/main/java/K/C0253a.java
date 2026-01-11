package k;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import l.AbstractC0258a;

/* renamed from: k.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0253a extends i implements Map {

    /* renamed from: d, reason: collision with root package name */
    C0056a f5075d;

    /* renamed from: e, reason: collision with root package name */
    c f5076e;

    /* renamed from: f, reason: collision with root package name */
    e f5077f;

    /* renamed from: k.a$a, reason: collision with other inner class name */
    final class C0056a extends AbstractSet {
        C0056a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C0253a.this.new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C0253a.this.size();
        }
    }

    /* renamed from: k.a$b */
    final class b extends k.e {
        b() {
            super(C0253a.this.size());
        }

        @Override // k.e
        protected Object a(int i2) {
            return C0253a.this.f(i2);
        }

        @Override // k.e
        protected void b(int i2) {
            C0253a.this.g(i2);
        }
    }

    /* renamed from: k.a$d */
    final class d implements Iterator, Map.Entry {

        /* renamed from: a, reason: collision with root package name */
        int f5081a;

        /* renamed from: b, reason: collision with root package name */
        int f5082b = -1;

        /* renamed from: c, reason: collision with root package name */
        boolean f5083c;

        d() {
            this.f5081a = C0253a.this.size() - 1;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f5082b++;
            this.f5083c = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f5083c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return AbstractC0258a.c(entry.getKey(), C0253a.this.f(this.f5082b)) && AbstractC0258a.c(entry.getValue(), C0253a.this.i(this.f5082b));
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            if (this.f5083c) {
                return C0253a.this.f(this.f5082b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            if (this.f5083c) {
                return C0253a.this.i(this.f5082b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5082b < this.f5081a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f5083c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objF = C0253a.this.f(this.f5082b);
            Object objI = C0253a.this.i(this.f5082b);
            return (objF == null ? 0 : objF.hashCode()) ^ (objI != null ? objI.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f5083c) {
                throw new IllegalStateException();
            }
            C0253a.this.g(this.f5082b);
            this.f5082b--;
            this.f5081a--;
            this.f5083c = false;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (this.f5083c) {
                return C0253a.this.h(this.f5082b, obj);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* renamed from: k.a$f */
    final class f extends k.e {
        f() {
            super(C0253a.this.size());
        }

        @Override // k.e
        protected Object a(int i2) {
            return C0253a.this.i(i2);
        }

        @Override // k.e
        protected void b(int i2) {
            C0253a.this.g(i2);
        }
    }

    static boolean k(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // k.i, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // k.i, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        C0056a c0056a = this.f5075d;
        if (c0056a != null) {
            return c0056a;
        }
        C0056a c0056a2 = new C0056a();
        this.f5075d = c0056a2;
        return c0056a2;
    }

    @Override // k.i, java.util.Map
    public Object get(Object obj) {
        return super.get(obj);
    }

    public boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public Set keySet() {
        c cVar = this.f5076e;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f5076e = cVar2;
        return cVar2;
    }

    public boolean l(Collection collection) {
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    public boolean m(Collection collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(f(size2))) {
                g(size2);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        b(size() + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // k.i, java.util.Map
    public Object remove(Object obj) {
        return super.remove(obj);
    }

    @Override // java.util.Map
    public Collection values() {
        e eVar = this.f5077f;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        this.f5077f = eVar2;
        return eVar2;
    }

    /* renamed from: k.a$c */
    final class c implements Set {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C0253a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return C0253a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection collection) {
            return C0253a.this.j(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return C0253a.k(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = C0253a.this.size() - 1; size >= 0; size--) {
                Object objF = C0253a.this.f(size);
                iHashCode += objF == null ? 0 : objF.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return C0253a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C0253a.this.new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iD = C0253a.this.d(obj);
            if (iD < 0) {
                return false;
            }
            C0253a.this.g(iD);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection collection) {
            return C0253a.this.l(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection collection) {
            return C0253a.this.m(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return C0253a.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int size = C0253a.this.size();
            Object[] objArr = new Object[size];
            for (int i2 = 0; i2 < size; i2++) {
                objArr[i2] = C0253a.this.f(i2);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i2 = 0; i2 < size; i2++) {
                objArr[i2] = C0253a.this.f(i2);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    /* renamed from: k.a$e */
    final class e implements Collection {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            C0253a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return C0253a.this.a(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return C0253a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C0253a.this.new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iA = C0253a.this.a(obj);
            if (iA < 0) {
                return false;
            }
            C0253a.this.g(iA);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            int size = C0253a.this.size();
            int i2 = 0;
            boolean z2 = false;
            while (i2 < size) {
                if (collection.contains(C0253a.this.i(i2))) {
                    C0253a.this.g(i2);
                    i2--;
                    size--;
                    z2 = true;
                }
                i2++;
            }
            return z2;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection collection) {
            int size = C0253a.this.size();
            int i2 = 0;
            boolean z2 = false;
            while (i2 < size) {
                if (!collection.contains(C0253a.this.i(i2))) {
                    C0253a.this.g(i2);
                    i2--;
                    size--;
                    z2 = true;
                }
                i2++;
            }
            return z2;
        }

        @Override // java.util.Collection
        public int size() {
            return C0253a.this.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int size = C0253a.this.size();
            Object[] objArr = new Object[size];
            for (int i2 = 0; i2 < size; i2++) {
                objArr[i2] = C0253a.this.i(i2);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i2 = 0; i2 < size; i2++) {
                objArr[i2] = C0253a.this.i(i2);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }
}
