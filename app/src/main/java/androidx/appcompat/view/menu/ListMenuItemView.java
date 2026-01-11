package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.Z;
import d.AbstractC0189a;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a, reason: collision with root package name */
    private g f1658a;

    /* renamed from: b, reason: collision with root package name */
    private ImageView f1659b;

    /* renamed from: c, reason: collision with root package name */
    private RadioButton f1660c;

    /* renamed from: d, reason: collision with root package name */
    private TextView f1661d;

    /* renamed from: e, reason: collision with root package name */
    private CheckBox f1662e;

    /* renamed from: f, reason: collision with root package name */
    private TextView f1663f;

    /* renamed from: g, reason: collision with root package name */
    private ImageView f1664g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f1665h;

    /* renamed from: i, reason: collision with root package name */
    private LinearLayout f1666i;

    /* renamed from: j, reason: collision with root package name */
    private Drawable f1667j;

    /* renamed from: k, reason: collision with root package name */
    private int f1668k;

    /* renamed from: l, reason: collision with root package name */
    private Context f1669l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1670m;

    /* renamed from: n, reason: collision with root package name */
    private Drawable f1671n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1672o;

    /* renamed from: p, reason: collision with root package name */
    private LayoutInflater f1673p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1674q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0189a.f4448A);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i2) {
        LinearLayout linearLayout = this.f1666i;
        if (linearLayout != null) {
            linearLayout.addView(view, i2);
        } else {
            addView(view, i2);
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(d.g.f4579h, (ViewGroup) this, false);
        this.f1662e = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(d.g.f4580i, (ViewGroup) this, false);
        this.f1659b = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(d.g.f4582k, (ViewGroup) this, false);
        this.f1660c = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f1673p == null) {
            this.f1673p = LayoutInflater.from(getContext());
        }
        return this.f1673p;
    }

    private void setSubMenuArrowVisible(boolean z2) {
        ImageView imageView = this.f1664g;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1665h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1665h.getLayoutParams();
        rect.top += this.f1665h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void d(g gVar, int i2) {
        this.f1658a = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        h(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f1658a;
    }

    public void h(boolean z2, char c2) {
        int i2 = (z2 && this.f1658a.A()) ? 0 : 8;
        if (i2 == 0) {
            this.f1663f.setText(this.f1658a.h());
        }
        if (this.f1663f.getVisibility() != i2) {
            this.f1663f.setVisibility(i2);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f1667j);
        TextView textView = (TextView) findViewById(d.f.f4542B);
        this.f1661d = textView;
        int i2 = this.f1668k;
        if (i2 != -1) {
            textView.setTextAppearance(this.f1669l, i2);
        }
        this.f1663f = (TextView) findViewById(d.f.f4567v);
        ImageView imageView = (ImageView) findViewById(d.f.f4570y);
        this.f1664g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1671n);
        }
        this.f1665h = (ImageView) findViewById(d.f.f4562q);
        this.f1666i = (LinearLayout) findViewById(d.f.f4557l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        if (this.f1659b != null && this.f1670m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1659b.getLayoutParams();
            int i4 = layoutParams.height;
            if (i4 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i4;
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setCheckable(boolean z2) {
        CompoundButton compoundButton;
        View view;
        if (!z2 && this.f1660c == null && this.f1662e == null) {
            return;
        }
        if (this.f1658a.m()) {
            if (this.f1660c == null) {
                g();
            }
            compoundButton = this.f1660c;
            view = this.f1662e;
        } else {
            if (this.f1662e == null) {
                e();
            }
            compoundButton = this.f1662e;
            view = this.f1660c;
        }
        if (z2) {
            compoundButton.setChecked(this.f1658a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f1662e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f1660c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if (this.f1658a.m()) {
            if (this.f1660c == null) {
                g();
            }
            compoundButton = this.f1660c;
        } else {
            if (this.f1662e == null) {
                e();
            }
            compoundButton = this.f1662e;
        }
        compoundButton.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.f1674q = z2;
        this.f1670m = z2;
    }

    public void setGroupDividerEnabled(boolean z2) {
        ImageView imageView = this.f1665h;
        if (imageView != null) {
            imageView.setVisibility((this.f1672o || !z2) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z2 = this.f1658a.z() || this.f1674q;
        if (z2 || this.f1670m) {
            ImageView imageView = this.f1659b;
            if (imageView == null && drawable == null && !this.f1670m) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f1670m) {
                this.f1659b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f1659b;
            if (!z2) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f1659b.getVisibility() != 0) {
                this.f1659b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f1661d.getVisibility() != 8) {
                this.f1661d.setVisibility(8);
            }
        } else {
            this.f1661d.setText(charSequence);
            if (this.f1661d.getVisibility() != 0) {
                this.f1661d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        Z zU = Z.u(getContext(), attributeSet, d.j.T1, i2, 0);
        this.f1667j = zU.f(d.j.V1);
        this.f1668k = zU.m(d.j.U1, -1);
        this.f1670m = zU.a(d.j.W1, false);
        this.f1669l = context;
        this.f1671n = zU.f(d.j.X1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, AbstractC0189a.f4479x, 0);
        this.f1672o = typedArrayObtainStyledAttributes.hasValue(0);
        zU.w();
        typedArrayObtainStyledAttributes.recycle();
    }
}
