package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.J;
import androidx.fragment.app.T;
import androidx.lifecycle.f;
import java.io.PrintWriter;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0138a extends T implements J.l {

    /* renamed from: t, reason: collision with root package name */
    final J f3030t;

    /* renamed from: u, reason: collision with root package name */
    boolean f3031u;

    /* renamed from: v, reason: collision with root package name */
    int f3032v;

    /* renamed from: w, reason: collision with root package name */
    boolean f3033w;

    C0138a(J j2) {
        super(j2.y0(), j2.A0() != null ? j2.A0().f().getClassLoader() : null);
        this.f3032v = -1;
        this.f3033w = false;
        this.f3030t = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.fragment.app.Fragment A(java.util.ArrayList r6, androidx.fragment.app.Fragment r7) {
        /*
            r5 = this;
            java.util.ArrayList r0 = r5.f2970c
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
        L8:
            if (r0 < 0) goto L35
            java.util.ArrayList r2 = r5.f2970c
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.T$a r2 = (androidx.fragment.app.T.a) r2
            int r3 = r2.f2987a
            if (r3 == r1) goto L2d
            r4 = 3
            if (r3 == r4) goto L27
            switch(r3) {
                case 6: goto L27;
                case 7: goto L2d;
                case 8: goto L25;
                case 9: goto L22;
                case 10: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L32
        L1d:
            androidx.lifecycle.f$b r3 = r2.f2994h
            r2.f2995i = r3
            goto L32
        L22:
            androidx.fragment.app.Fragment r7 = r2.f2988b
            goto L32
        L25:
            r7 = 0
            goto L32
        L27:
            androidx.fragment.app.Fragment r2 = r2.f2988b
            r6.add(r2)
            goto L32
        L2d:
            androidx.fragment.app.Fragment r2 = r2.f2988b
            r6.remove(r2)
        L32:
            int r0 = r0 + (-1)
            goto L8
        L35:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0138a.A(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    @Override // androidx.fragment.app.J.l
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (J.N0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f2976i) {
            return true;
        }
        this.f3030t.k(this);
        return true;
    }

    @Override // androidx.fragment.app.T
    public int g() {
        return s(false, true);
    }

    @Override // androidx.fragment.app.T
    public int h() {
        return s(true, true);
    }

    @Override // androidx.fragment.app.T
    public void i() {
        k();
        this.f3030t.f0(this, false);
    }

    @Override // androidx.fragment.app.T
    public void j() {
        k();
        this.f3030t.f0(this, true);
    }

    @Override // androidx.fragment.app.T
    void l(int i2, Fragment fragment, String str, int i3) {
        super.l(i2, fragment, str, i3);
        fragment.f2814v = this.f3030t;
    }

    @Override // androidx.fragment.app.T
    public T m(Fragment fragment) {
        J j2 = fragment.f2814v;
        if (j2 == null || j2 == this.f3030t) {
            return super.m(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.T
    public T o(Fragment fragment, f.b bVar) {
        if (fragment.f2814v != this.f3030t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f3030t);
        }
        if (bVar == f.b.INITIALIZED && fragment.f2789a > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
        }
        if (bVar != f.b.DESTROYED) {
            return super.o(fragment, bVar);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    void q(int i2) {
        if (this.f2976i) {
            if (J.N0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i2);
            }
            int size = this.f2970c.size();
            for (int i3 = 0; i3 < size; i3++) {
                T.a aVar = (T.a) this.f2970c.get(i3);
                Fragment fragment = aVar.f2988b;
                if (fragment != null) {
                    fragment.f2813u += i2;
                    if (J.N0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f2988b + " to " + aVar.f2988b.f2813u);
                    }
                }
            }
        }
    }

    void r() {
        int size = this.f2970c.size() - 1;
        while (size >= 0) {
            T.a aVar = (T.a) this.f2970c.get(size);
            if (aVar.f2989c) {
                if (aVar.f2987a == 8) {
                    aVar.f2989c = false;
                    this.f2970c.remove(size - 1);
                    size--;
                } else {
                    int i2 = aVar.f2988b.f2763A;
                    aVar.f2987a = 2;
                    aVar.f2989c = false;
                    for (int i3 = size - 1; i3 >= 0; i3--) {
                        T.a aVar2 = (T.a) this.f2970c.get(i3);
                        if (aVar2.f2989c && aVar2.f2988b.f2763A == i2) {
                            this.f2970c.remove(i3);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    int s(boolean z2, boolean z3) {
        if (this.f3031u) {
            throw new IllegalStateException("commit already called");
        }
        if (J.N0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new Y("FragmentManager"));
            t("  ", printWriter);
            printWriter.close();
        }
        this.f3031u = true;
        if (this.f2976i) {
            this.f3032v = this.f3030t.o();
        } else {
            this.f3032v = -1;
        }
        if (z3) {
            this.f3030t.c0(this, z2);
        }
        return this.f3032v;
    }

    public void t(String str, PrintWriter printWriter) {
        u(str, printWriter, true);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3032v >= 0) {
            sb.append(" #");
            sb.append(this.f3032v);
        }
        if (this.f2978k != null) {
            sb.append(" ");
            sb.append(this.f2978k);
        }
        sb.append("}");
        return sb.toString();
    }

    public void u(String str, PrintWriter printWriter, boolean z2) {
        String str2;
        if (z2) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f2978k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3032v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3031u);
            if (this.f2975h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f2975h));
            }
            if (this.f2971d != 0 || this.f2972e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2971d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2972e));
            }
            if (this.f2973f != 0 || this.f2974g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f2973f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f2974g));
            }
            if (this.f2979l != 0 || this.f2980m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f2979l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f2980m);
            }
            if (this.f2981n != 0 || this.f2982o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f2981n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f2982o);
            }
        }
        if (this.f2970c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f2970c.size();
        for (int i2 = 0; i2 < size; i2++) {
            T.a aVar = (T.a) this.f2970c.get(i2);
            switch (aVar.f2987a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f2987a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i2);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f2988b);
            if (z2) {
                if (aVar.f2990d != 0 || aVar.f2991e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f2990d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f2991e));
                }
                if (aVar.f2992f != 0 || aVar.f2993g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f2992f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f2993g));
                }
            }
        }
    }

    void v() {
        int size = this.f2970c.size();
        for (int i2 = 0; i2 < size; i2++) {
            T.a aVar = (T.a) this.f2970c.get(i2);
            Fragment fragment = aVar.f2988b;
            if (fragment != null) {
                fragment.f2807o = this.f3033w;
                fragment.a2(false);
                fragment.Z1(this.f2975h);
                fragment.d2(this.f2983p, this.f2984q);
            }
            switch (aVar.f2987a) {
                case 1:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.z1(fragment, false);
                    this.f3030t.l(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f2987a);
                case 3:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.q1(fragment);
                    break;
                case 4:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.K0(fragment);
                    break;
                case 5:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.z1(fragment, false);
                    this.f3030t.D1(fragment);
                    break;
                case 6:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.A(fragment);
                    break;
                case 7:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.z1(fragment, false);
                    this.f3030t.q(fragment);
                    break;
                case 8:
                    this.f3030t.B1(fragment);
                    break;
                case 9:
                    this.f3030t.B1(null);
                    break;
                case 10:
                    aVar.f2994h = fragment.f2783U;
                    this.f3030t.A1(fragment, aVar.f2995i);
                    break;
            }
        }
    }

    void w() {
        for (int size = this.f2970c.size() - 1; size >= 0; size--) {
            T.a aVar = (T.a) this.f2970c.get(size);
            Fragment fragment = aVar.f2988b;
            if (fragment != null) {
                fragment.f2807o = this.f3033w;
                fragment.a2(true);
                fragment.Z1(J.v1(this.f2975h));
                fragment.d2(this.f2984q, this.f2983p);
            }
            switch (aVar.f2987a) {
                case 1:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.z1(fragment, true);
                    this.f3030t.q1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f2987a);
                case 3:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.l(fragment);
                    break;
                case 4:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.D1(fragment);
                    break;
                case 5:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.z1(fragment, true);
                    this.f3030t.K0(fragment);
                    break;
                case 6:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.q(fragment);
                    break;
                case 7:
                    fragment.U1(aVar.f2990d, aVar.f2991e, aVar.f2992f, aVar.f2993g);
                    this.f3030t.z1(fragment, true);
                    this.f3030t.A(fragment);
                    break;
                case 8:
                    this.f3030t.B1(null);
                    break;
                case 9:
                    this.f3030t.B1(fragment);
                    break;
                case 10:
                    aVar.f2995i = fragment.f2783U;
                    this.f3030t.A1(fragment, aVar.f2994h);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.fragment.app.Fragment x(java.util.ArrayList r17, androidx.fragment.app.Fragment r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = 0
        L7:
            java.util.ArrayList r5 = r0.f2970c
            int r5 = r5.size()
            if (r4 >= r5) goto Lbe
            java.util.ArrayList r5 = r0.f2970c
            java.lang.Object r5 = r5.get(r4)
            androidx.fragment.app.T$a r5 = (androidx.fragment.app.T.a) r5
            int r6 = r5.f2987a
            r7 = 1
            if (r6 == r7) goto Lb6
            r8 = 2
            r9 = 0
            r10 = 3
            r11 = 9
            if (r6 == r8) goto L5a
            if (r6 == r10) goto L43
            r8 = 6
            if (r6 == r8) goto L43
            r8 = 7
            if (r6 == r8) goto Lb6
            r8 = 8
            if (r6 == r8) goto L31
            goto Lbb
        L31:
            java.util.ArrayList r6 = r0.f2970c
            androidx.fragment.app.T$a r8 = new androidx.fragment.app.T$a
            r8.<init>(r11, r3, r7)
            r6.add(r4, r8)
            r5.f2989c = r7
            int r4 = r4 + 1
            androidx.fragment.app.Fragment r3 = r5.f2988b
            goto Lbb
        L43:
            androidx.fragment.app.Fragment r6 = r5.f2988b
            r1.remove(r6)
            androidx.fragment.app.Fragment r5 = r5.f2988b
            if (r5 != r3) goto Lbb
            java.util.ArrayList r3 = r0.f2970c
            androidx.fragment.app.T$a r6 = new androidx.fragment.app.T$a
            r6.<init>(r11, r5)
            r3.add(r4, r6)
            int r4 = r4 + 1
            r3 = r9
            goto Lbb
        L5a:
            androidx.fragment.app.Fragment r6 = r5.f2988b
            int r8 = r6.f2763A
            int r12 = r17.size()
            int r12 = r12 - r7
            r13 = 0
        L64:
            if (r12 < 0) goto La4
            java.lang.Object r14 = r1.get(r12)
            androidx.fragment.app.Fragment r14 = (androidx.fragment.app.Fragment) r14
            int r15 = r14.f2763A
            if (r15 != r8) goto La1
            if (r14 != r6) goto L74
            r13 = r7
            goto La1
        L74:
            if (r14 != r3) goto L83
            java.util.ArrayList r3 = r0.f2970c
            androidx.fragment.app.T$a r15 = new androidx.fragment.app.T$a
            r15.<init>(r11, r14, r7)
            r3.add(r4, r15)
            int r4 = r4 + 1
            r3 = r9
        L83:
            androidx.fragment.app.T$a r15 = new androidx.fragment.app.T$a
            r15.<init>(r10, r14, r7)
            int r2 = r5.f2990d
            r15.f2990d = r2
            int r2 = r5.f2992f
            r15.f2992f = r2
            int r2 = r5.f2991e
            r15.f2991e = r2
            int r2 = r5.f2993g
            r15.f2993g = r2
            java.util.ArrayList r2 = r0.f2970c
            r2.add(r4, r15)
            r1.remove(r14)
            int r4 = r4 + r7
        La1:
            int r12 = r12 + (-1)
            goto L64
        La4:
            if (r13 == 0) goto Lae
            java.util.ArrayList r2 = r0.f2970c
            r2.remove(r4)
            int r4 = r4 + (-1)
            goto Lbb
        Lae:
            r5.f2987a = r7
            r5.f2989c = r7
            r1.add(r6)
            goto Lbb
        Lb6:
            androidx.fragment.app.Fragment r2 = r5.f2988b
            r1.add(r2)
        Lbb:
            int r4 = r4 + r7
            goto L7
        Lbe:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0138a.x(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    public String y() {
        return this.f2978k;
    }

    public void z() {
        if (this.f2986s != null) {
            for (int i2 = 0; i2 < this.f2986s.size(); i2++) {
                ((Runnable) this.f2986s.get(i2)).run();
            }
            this.f2986s = null;
        }
    }
}
