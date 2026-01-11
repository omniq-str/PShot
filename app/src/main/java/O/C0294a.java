package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import n.C0266b;

/* renamed from: o.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0294a extends androidx.constraintlayout.widget.a {

    /* renamed from: g, reason: collision with root package name */
    private int f5794g;

    /* renamed from: h, reason: collision with root package name */
    private int f5795h;

    /* renamed from: i, reason: collision with root package name */
    private C0266b f5796i;

    public C0294a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.a
    protected void b(AttributeSet attributeSet) throws IllegalAccessException, IllegalArgumentException {
        super.b(attributeSet);
        this.f5796i = new C0266b();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0296c.f5849a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == AbstractC0296c.f5870h) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC0296c.f5867g) {
                    this.f5796i.K0(typedArrayObtainStyledAttributes.getBoolean(index, true));
                }
            }
        }
        this.f2476d = this.f5796i;
        f();
    }

    public int getType() {
        return this.f5794g;
    }

    public void setAllowsGoneWidget(boolean z2) {
        this.f5796i.K0(z2);
    }

    public void setType(int i2) {
        this.f5794g = i2;
        this.f5795h = i2;
        if (1 == getResources().getConfiguration().getLayoutDirection()) {
            int i3 = this.f5794g;
            if (i3 == 5) {
                this.f5795h = 1;
            } else if (i3 == 6) {
                this.f5795h = 0;
            }
        } else {
            int i4 = this.f5794g;
            if (i4 == 5) {
                this.f5795h = 0;
            } else if (i4 == 6) {
                this.f5795h = 1;
            }
        }
        this.f5796i.L0(this.f5795h);
    }
}
