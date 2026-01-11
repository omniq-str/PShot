package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;

/* renamed from: androidx.fragment.app.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0158v {
    private static int a(Fragment fragment, boolean z2, boolean z3) {
        return z3 ? z2 ? fragment.g0() : fragment.h0() : z2 ? fragment.R() : fragment.U();
    }

    static a b(Context context, Fragment fragment, boolean z2, boolean z3) throws Resources.NotFoundException {
        int iC0 = fragment.c0();
        int iA = a(fragment, z2, z3);
        fragment.U1(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.f2772J;
        if (viewGroup != null) {
            int i2 = K.b.f428c;
            if (viewGroup.getTag(i2) != null) {
                fragment.f2772J.setTag(i2, null);
            }
        }
        ViewGroup viewGroup2 = fragment.f2772J;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationN0 = fragment.N0(iC0, z2, iA);
        if (animationN0 != null) {
            return new a(animationN0);
        }
        Animator animatorO0 = fragment.O0(iC0, z2, iA);
        if (animatorO0 != null) {
            return new a(animatorO0);
        }
        if (iA == 0 && iC0 != 0) {
            iA = d(context, iC0, z2);
        }
        if (iA != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iA));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e2) {
                    throw e2;
                } catch (RuntimeException unused) {
                }
            } else {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                    if (animatorLoadAnimator != null) {
                        return new a(animatorLoadAnimator);
                    }
                } catch (RuntimeException e3) {
                    if (zEquals) {
                        throw e3;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation2 != null) {
                        return new a(animationLoadAnimation2);
                    }
                }
            }
        }
        return null;
    }

    private static int c(Context context, int i2) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i2});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i2, boolean z2) {
        if (i2 == 4097) {
            return z2 ? K.a.f424e : K.a.f425f;
        }
        if (i2 == 8194) {
            return z2 ? K.a.f420a : K.a.f421b;
        }
        if (i2 == 8197) {
            return z2 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i2 == 4099) {
            return z2 ? K.a.f422c : K.a.f423d;
        }
        if (i2 != 4100) {
            return -1;
        }
        return z2 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    /* renamed from: androidx.fragment.app.v$a */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Animation f3188a;

        /* renamed from: b, reason: collision with root package name */
        public final AnimatorSet f3189b;

        a(Animation animation) {
            this.f3188a = animation;
            this.f3189b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f3188a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.f3189b = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* renamed from: androidx.fragment.app.v$b */
    static class b extends AnimationSet implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final ViewGroup f3190a;

        /* renamed from: b, reason: collision with root package name */
        private final View f3191b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3192c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f3193d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f3194e;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f3194e = true;
            this.f3190a = viewGroup;
            this.f3191b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j2, Transformation transformation) {
            this.f3194e = true;
            if (this.f3192c) {
                return !this.f3193d;
            }
            if (!super.getTransformation(j2, transformation)) {
                this.f3192c = true;
                B.G.a(this.f3190a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3192c || !this.f3194e) {
                this.f3190a.endViewTransition(this.f3191b);
                this.f3193d = true;
            } else {
                this.f3194e = false;
                this.f3190a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j2, Transformation transformation, float f2) {
            this.f3194e = true;
            if (this.f3192c) {
                return !this.f3193d;
            }
            if (!super.getTransformation(j2, transformation, f2)) {
                this.f3192c = true;
                B.G.a(this.f3190a, this);
            }
            return true;
        }
    }
}
