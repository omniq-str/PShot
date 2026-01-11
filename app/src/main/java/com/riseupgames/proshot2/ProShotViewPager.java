package com.riseupgames.proshot2;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;
import n0.C0280i;

/* loaded from: classes.dex */
public class ProShotViewPager extends ViewPager {

    /* renamed from: j0, reason: collision with root package name */
    private a f4066j0;

    /* renamed from: k0, reason: collision with root package name */
    private b f4067k0;

    /* renamed from: l0, reason: collision with root package name */
    private float f4068l0;

    /* renamed from: m0, reason: collision with root package name */
    private float f4069m0;

    /* renamed from: n0, reason: collision with root package name */
    private c f4070n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f4071o0;

    /* renamed from: p0, reason: collision with root package name */
    private boolean f4072p0;

    private class a extends Scroller {

        /* renamed from: a, reason: collision with root package name */
        private int f4073a;

        public a(Context context, Interpolator interpolator) {
            super(context, interpolator);
            this.f4073a = 500;
        }

        @Override // android.widget.Scroller
        public void startScroll(int i2, int i3, int i4, int i5, int i6) {
            super.startScroll(i2, i3, i4, i5, this.f4073a);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i2, int i3, int i4, int i5) {
            super.startScroll(i2, i3, i4, i5, this.f4073a);
        }
    }

    public interface b {
        boolean r(MotionEvent motionEvent, Point point, boolean z2);
    }

    public enum c {
        all,
        left,
        right,
        none
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProShotViewPager(Context context, AttributeSet attributeSet) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, attributeSet);
        this.f4066j0 = null;
        this.f4071o0 = false;
        this.f4072p0 = false;
        this.f4070n0 = c.all;
        if (context instanceof b) {
            this.f4067k0 = (b) context;
            P();
        } else {
            throw new RuntimeException(context.toString() + " must implement OnFragmentInteractionListener");
        }
    }

    private boolean O(MotionEvent motionEvent) {
        c cVar = this.f4070n0;
        if (cVar == c.all) {
            return true;
        }
        if (cVar == c.none) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            this.f4068l0 = motionEvent.getX();
            this.f4069m0 = motionEvent.getY();
            return true;
        }
        if (motionEvent.getAction() == 2) {
            try {
                float x2 = motionEvent.getX() - this.f4068l0;
                if (x2 > 0.0f && this.f4070n0 == c.right) {
                    return false;
                }
                if (x2 < 0.0f) {
                    if (this.f4070n0 == c.left) {
                        return false;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return true;
    }

    private void P() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("j");
            declaredField.setAccessible(true);
            a aVar = new a(getContext(), new DecelerateInterpolator(2.5f));
            this.f4066j0 = aVar;
            declaredField.set(this, aVar);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (getAdapter() != null && motionEvent != null) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                this.f4072p0 = false;
            }
            if (motionEvent.getAction() == 0) {
                this.f4068l0 = motionEvent.getX();
                this.f4069m0 = motionEvent.getY();
            }
            if (motionEvent.getAction() == 2) {
                this.f4071o0 = this.f4068l0 - motionEvent.getX() < 0.0f;
            }
            if (!O(motionEvent)) {
                if (this.f4070n0 == c.right) {
                    this.f4067k0.r(motionEvent, new Point((int) this.f4068l0, (int) this.f4069m0), this.f4072p0);
                }
                return false;
            }
            if (this.f4067k0.r(motionEvent, new Point((int) this.f4068l0, (int) this.f4069m0), this.f4072p0)) {
                if (motionEvent.getAction() == 0) {
                    this.f4072p0 = true;
                }
                return false;
            }
            if (motionEvent.getAction() == 0) {
                this.f4072p0 = false;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i2, int i3, int i4, int i5) {
        int i6;
        super.onScrollChanged(i2, i3, i4, i5);
        int iO = C0280i.l().o();
        int iJ = C0280i.j();
        int iMax = Math.max(0, (iJ - iO) - 2);
        int currentItem = getCurrentItem();
        int iMin = Math.min(iO + 1, iJ - 1);
        int scrollX = getScrollX();
        int width = getWidth();
        if ((currentItem <= 0 || currentItem <= iMax) && scrollX < (i6 = iMin * (-1) * width)) {
            setScrollX(i6);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return true;
        }
        try {
            if (motionEvent.getAction() == 0) {
                this.f4068l0 = motionEvent.getX();
                this.f4069m0 = motionEvent.getY();
            }
            if (this.f4070n0 == c.right) {
                this.f4067k0.r(motionEvent, new Point((int) this.f4068l0, (int) this.f4069m0), this.f4072p0);
                return true;
            }
            if (!O(motionEvent) || this.f4067k0.r(motionEvent, new Point((int) this.f4068l0, (int) this.f4069m0), this.f4072p0)) {
                return false;
            }
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public void setAllowedSwipeDirection(c cVar) {
        this.f4070n0 = cVar;
    }
}
