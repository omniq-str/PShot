package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
class B implements LayoutInflater.Factory2 {

    /* renamed from: a, reason: collision with root package name */
    final J f2754a;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ P f2755a;

        a(P p2) {
            this.f2755a = p2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.f2755a.k();
            this.f2755a.m();
            b0.u((ViewGroup) fragmentK.f2773K.getParent(), B.this.f2754a).q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    B(J j2) {
        this.f2754a = j2;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        P pZ;
        if (C0160x.class.getName().equals(str)) {
            return new C0160x(context, attributeSet, this.f2754a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, K.c.f429a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(K.c.f430b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(K.c.f431c, -1);
        String string = typedArrayObtainStyledAttributes.getString(K.c.f432d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !AbstractC0162z.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentL0 = resourceId != -1 ? this.f2754a.l0(resourceId) : null;
        if (fragmentL0 == null && string != null) {
            fragmentL0 = this.f2754a.m0(string);
        }
        if (fragmentL0 == null && id != -1) {
            fragmentL0 = this.f2754a.l0(id);
        }
        if (fragmentL0 == null) {
            fragmentL0 = this.f2754a.y0().a(context.getClassLoader(), attributeValue);
            fragmentL0.f2808p = true;
            fragmentL0.f2818z = resourceId != 0 ? resourceId : id;
            fragmentL0.f2763A = id;
            fragmentL0.f2764B = string;
            fragmentL0.f2809q = true;
            J j2 = this.f2754a;
            fragmentL0.f2814v = j2;
            fragmentL0.f2815w = j2.A0();
            fragmentL0.Z0(this.f2754a.A0().f(), attributeSet, fragmentL0.f2791b);
            pZ = this.f2754a.l(fragmentL0);
            if (J.N0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentL0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentL0.f2809q) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentL0.f2809q = true;
            J j3 = this.f2754a;
            fragmentL0.f2814v = j3;
            fragmentL0.f2815w = j3.A0();
            fragmentL0.Z0(this.f2754a.A0().f(), attributeSet, fragmentL0.f2791b);
            pZ = this.f2754a.z(fragmentL0);
            if (J.N0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentL0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        L.c.g(fragmentL0, viewGroup);
        fragmentL0.f2772J = viewGroup;
        pZ.m();
        pZ.j();
        View view2 = fragmentL0.f2773K;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentL0.f2773K.getTag() == null) {
            fragmentL0.f2773K.setTag(string);
        }
        fragmentL0.f2773K.addOnAttachStateChangeListener(new a(pZ));
        return fragmentL0.f2773K;
    }
}
