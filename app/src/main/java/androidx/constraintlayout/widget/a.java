package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import n.j;
import o.AbstractC0295b;
import o.AbstractC0296c;

/* loaded from: classes.dex */
public abstract class a extends View {

    /* renamed from: a, reason: collision with root package name */
    protected int[] f2473a;

    /* renamed from: b, reason: collision with root package name */
    protected int f2474b;

    /* renamed from: c, reason: collision with root package name */
    protected Context f2475c;

    /* renamed from: d, reason: collision with root package name */
    protected j f2476d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f2477e;

    /* renamed from: f, reason: collision with root package name */
    private String f2478f;

    public a(Context context) throws IllegalAccessException, IllegalArgumentException {
        super(context);
        this.f2473a = new int[32];
        this.f2477e = false;
        this.f2475c = context;
        b(null);
    }

    private void a(String str) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        Object objC;
        if (str == null || this.f2475c == null) {
            return;
        }
        String strTrim = str.trim();
        try {
            iIntValue = AbstractC0295b.class.getField(strTrim).getInt(null);
        } catch (Exception unused) {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            iIntValue = this.f2475c.getResources().getIdentifier(strTrim, "id", this.f2475c.getPackageName());
        }
        if (iIntValue == 0 && isInEditMode() && (getParent() instanceof ConstraintLayout) && (objC = ((ConstraintLayout) getParent()).c(0, strTrim)) != null && (objC instanceof Integer)) {
            iIntValue = ((Integer) objC).intValue();
        }
        if (iIntValue != 0) {
            setTag(iIntValue, null);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void setIds(String str) throws IllegalAccessException, IllegalArgumentException {
        if (str == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i2);
            if (iIndexOf == -1) {
                a(str.substring(i2));
                return;
            } else {
                a(str.substring(i2, iIndexOf));
                i2 = iIndexOf + 1;
            }
        }
    }

    protected void b(AttributeSet attributeSet) throws IllegalAccessException, IllegalArgumentException {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0296c.f5849a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == AbstractC0296c.f5875j) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f2478f = string;
                    setIds(string);
                }
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
    }

    public void d(ConstraintLayout constraintLayout) {
    }

    public void e(ConstraintLayout constraintLayout) throws IllegalAccessException, IllegalArgumentException {
        if (isInEditMode()) {
            setIds(this.f2478f);
        }
        j jVar = this.f2476d;
        if (jVar == null) {
            return;
        }
        jVar.J0();
        for (int i2 = 0; i2 < this.f2474b; i2++) {
            View viewE = constraintLayout.e(this.f2473a[i2]);
            if (viewE != null) {
                this.f2476d.I0(constraintLayout.f(viewE));
            }
        }
    }

    public void f() {
        if (this.f2476d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.a) {
            ((ConstraintLayout.a) layoutParams).f2456l0 = this.f2476d;
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f2473a, this.f2474b);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        if (this.f2477e) {
            super.onMeasure(i2, i3);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f2474b = 0;
        for (int i2 : iArr) {
            setTag(i2, null);
        }
    }

    @Override // android.view.View
    public void setTag(int i2, Object obj) {
        int i3 = this.f2474b + 1;
        int[] iArr = this.f2473a;
        if (i3 > iArr.length) {
            this.f2473a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f2473a;
        int i4 = this.f2474b;
        iArr2[i4] = i2;
        this.f2474b = i4 + 1;
    }
}
