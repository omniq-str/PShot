package com.riseupgames.proshot2.activities;

import B.D;
import B.L;
import B.Z;
import android.R;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import n0.C0286o;
import q0.T;
import r.AbstractC0588a;
import t.AbstractC0630a;
import t.C0631b;

/* loaded from: classes.dex */
public class SpecialMessageActivity extends androidx.appcompat.app.c {

    /* renamed from: B, reason: collision with root package name */
    FrameLayout f4274B;

    /* renamed from: C, reason: collision with root package name */
    View f4275C;

    /* renamed from: D, reason: collision with root package name */
    ImageView f4276D;

    /* renamed from: E, reason: collision with root package name */
    ImageView f4277E;

    /* renamed from: F, reason: collision with root package name */
    View f4278F;

    /* renamed from: G, reason: collision with root package name */
    TextView f4279G;

    /* renamed from: H, reason: collision with root package name */
    TextView f4280H;

    /* renamed from: I, reason: collision with root package name */
    ImageButton f4281I;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4282a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4283b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ SpannableStringBuilder f4284c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4285d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f4286e;

        a(int i2, int i3, SpannableStringBuilder spannableStringBuilder, int i4, int i5) {
            this.f4282a = i2;
            this.f4283b = i3;
            this.f4284c = spannableStringBuilder;
            this.f4285d = i4;
            this.f4286e = i5;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f4284c.setSpan(new ForegroundColorSpan(SpecialMessageActivity.this.o2(this.f4282a, this.f4283b, ((Float) valueAnimator.getAnimatedValue()).floatValue())), this.f4285d, this.f4286e, 33);
            SpecialMessageActivity.this.f4280H.setText(this.f4284c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A2, reason: merged with bridge method [inline-methods] */
    public void q2() {
        getWindow().addFlags(1026);
        getWindow().setNavigationBarColor(Color.parseColor("#01000000"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n2, reason: merged with bridge method [inline-methods] */
    public void w2() {
        final String string = this.f4280H.getText().toString();
        String[] strArrSplit = string.split("\n");
        String str = strArrSplit[strArrSplit.length - 3] + strArrSplit[strArrSplit.length - 2] + strArrSplit[strArrSplit.length - 1];
        strArrSplit[strArrSplit.length - 3] = str + "  ";
        final String[] strArr = (String[]) Arrays.copyOf(strArrSplit, strArrSplit.length - 2);
        final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        this.f4280H.setText(spannableStringBuilder);
        final List<View> listAsList = Arrays.asList(this.f4276D, this.f4279G, this.f4280H, this.f4281I);
        for (View view : listAsList) {
            if (view != this.f4276D) {
                view.setTranslationY(-100.0f);
            }
        }
        final long j2 = 100;
        new Handler().post(new Runnable() { // from class: o0.O1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5968a.p2(listAsList, strArr, j2, spannableStringBuilder, string);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int o2(int i2, int i3, float f2) {
        return (((int) (((i2 >> 24) & 255) + ((((i3 >> 24) & 255) - r6) * f2))) << 24) | (((int) (((i2 >> 16) & 255) + ((((i3 >> 16) & 255) - r0) * f2))) << 16) | (((int) (((i2 >> 8) & 255) + ((((i3 >> 8) & 255) - r1) * f2))) << 8) | ((int) ((i2 & 255) + (((i3 & 255) - r7) * f2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p2(List list, String[] strArr, long j2, SpannableStringBuilder spannableStringBuilder, String str) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            View view = (View) list.get(i2);
            view.animate().alpha(1.0f).translationY(0.0f).setDuration(C0286o.f5606Y).setStartDelay((view == this.f4281I ? (strArr.length + i2) - 3 : i2) * j2).setInterpolator(new DecelerateInterpolator(1.0f)).start();
        }
        int iB = AbstractC0588a.b(this, R.color.transparent);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iB), 0, str.length(), 33);
        int i3 = 0;
        int i4 = 0;
        while (i4 < strArr.length) {
            int length = strArr[i4].length() + i3;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(C0286o.f5606Y);
            valueAnimatorOfFloat.setStartDelay(i4 * j2);
            valueAnimatorOfFloat.addUpdateListener(new a(iB, -1, spannableStringBuilder, i3, Math.min(length, str.length())));
            valueAnimatorOfFloat.start();
            i4++;
            i3 = length + 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r2(int i2) {
        new Handler().postDelayed(new Runnable() { // from class: o0.J1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5945a.q2();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Z s2(View view, Z z2) {
        C0631b c0631bF = z2.f(Z.m.d() | Z.m.a());
        view.setPadding(view.getPaddingLeft(), (int) Math.max(T.y(70.0f), c0631bF.f7427b + ((int) T.y(35.0f))), view.getPaddingRight(), c0631bF.f7429d + ((int) T.y(17.0f)));
        this.f4275C.setTranslationY(-r1);
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (isTaskRoot()) {
            Intent intent = new Intent(getApplicationContext(), (Class<?>) PermissionsActivity.class);
            intent.addFlags(67108864);
            startActivity(intent);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u2(PathMeasure pathMeasure, ValueAnimator valueAnimator) {
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength() * valueAnimator.getAnimatedFraction(), fArr, null);
        this.f4277E.setTranslationX(fArr[0]);
        this.f4277E.setTranslationY(fArr[1]);
        this.f4278F.setTranslationX(fArr[0]);
        this.f4278F.setTranslationY(fArr[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v2() {
        this.f4277E.animate().setDuration(C0286o.f5602W).scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(3.0f));
        this.f4278F.setAlpha(1.0f);
        this.f4278F.animate().setDuration(C0286o.f5606Y * 2).alpha(0.0f).scaleX(2.0f).scaleY(2.0f).setStartDelay(500L).setInterpolator(new DecelerateInterpolator(2.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x2(float f2, float f3, float f4, float f5, float f6, int i2, int i3) {
        Path path = new Path();
        path.moveTo(f2, f3);
        path.quadTo(f2, ((f3 + f4) + f4) / 3.0f, f5, f6);
        final PathMeasure pathMeasure = new PathMeasure(path, false);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f4277E, "alpha", 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(i2);
        objectAnimatorOfFloat.setStartDelay(i3);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o0.L1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f5960a.u2(pathMeasure, valueAnimator);
            }
        });
        objectAnimatorOfFloat.start();
        new Handler().postDelayed(new Runnable() { // from class: o0.M1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5964a.v2();
            }
        }, i2 - (C0286o.f5602W / 2));
        new Handler().postDelayed(new Runnable() { // from class: o0.N1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5966a.w2();
            }
        }, i2 + i3 + 100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y2(final int i2) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        this.f4276D.getLocationOnScreen(iArr);
        this.f4277E.getLocationOnScreen(iArr2);
        float f2 = iArr[0] - iArr2[0];
        final float f3 = iArr[1] - iArr2[1];
        final float width = f2 + ((this.f4276D.getWidth() - this.f4277E.getWidth()) / 2.0f);
        final float height = f3 + ((this.f4276D.getHeight() - this.f4277E.getHeight()) / 2.0f);
        int i3 = C0286o.f5606Y;
        this.f4277E.setScaleX(0.1f);
        this.f4277E.setScaleY(0.1f);
        final float f4 = 0.0f;
        final float f5 = 0.0f;
        final int i4 = 300;
        this.f4277E.animate().setDuration(i3).alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setStartDelay(500L).setInterpolator(new OvershootInterpolator(3.0f)).withEndAction(new Runnable() { // from class: o0.K1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5949a.x2(f4, f5, f3, width, height, i2, i4);
            }
        });
    }

    private void z2() {
        Iterator it = Arrays.asList(this.f4276D, this.f4277E, this.f4279G, this.f4278F, this.f4280H, this.f4281I).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(0.0f);
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, q.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.riseupgames.proshot2.R.layout.activity_special_message);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: o0.F1
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i2) {
                this.f5931a.r2(i2);
            }
        });
        q2();
        C0286o.f5642m.i("HAS_SHOWN_THANK_YOU_MESSAGE", true);
        this.f4274B = (FrameLayout) findViewById(com.riseupgames.proshot2.R.id.container);
        this.f4275C = findViewById(com.riseupgames.proshot2.R.id.topLine);
        this.f4276D = (ImageView) findViewById(com.riseupgames.proshot2.R.id.logo);
        this.f4277E = (ImageView) findViewById(com.riseupgames.proshot2.R.id.logoMovable);
        this.f4278F = findViewById(com.riseupgames.proshot2.R.id.shockwave);
        this.f4279G = (TextView) findViewById(com.riseupgames.proshot2.R.id.title);
        this.f4280H = (TextView) findViewById(com.riseupgames.proshot2.R.id.message);
        this.f4281I = (ImageButton) findViewById(com.riseupgames.proshot2.R.id.okButton);
        L.O(this.f4274B, new D() { // from class: o0.G1
            @Override // B.D
            public final B.Z a(View view, B.Z z2) {
                return this.f5934a.s2(view, z2);
            }
        });
        L.E(this.f4274B);
        this.f4274B.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{AbstractC0630a.j(-1, 128), AbstractC0630a.j(-1, 85), AbstractC0630a.j(-1, 25), AbstractC0630a.j(-1, 13), AbstractC0630a.j(-1, 7), -16777216, -16777216}));
        this.f4275C.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{AbstractC0630a.j(-1, 10), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 255), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 10)}));
        this.f4281I.setOnClickListener(new View.OnClickListener() { // from class: o0.H1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5937a.t2(view);
            }
        });
        z2();
        final int i2 = 1000;
        this.f4277E.post(new Runnable() { // from class: o0.I1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5941a.y2(i2);
            }
        });
    }
}
