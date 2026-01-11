package com.riseupgames.proshot2.activities;

import B.D;
import B.L;
import B.Z;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.riseupgames.proshot2.R;
import java.util.ArrayList;
import java.util.Arrays;
import n0.C0286o;
import n0.C0287p;
import n0.C0288q;
import q0.T;
import r.AbstractC0588a;
import t.AbstractC0630a;
import t.C0631b;

/* loaded from: classes.dex */
public class OnBoardingActivity extends androidx.appcompat.app.c {

    /* renamed from: B, reason: collision with root package name */
    private RelativeLayout f4239B;

    /* renamed from: C, reason: collision with root package name */
    private View f4240C;

    /* renamed from: D, reason: collision with root package name */
    private LinearLayout f4241D;

    /* renamed from: E, reason: collision with root package name */
    private int f4242E;

    /* renamed from: F, reason: collision with root package name */
    private ImageView[] f4243F;

    /* renamed from: G, reason: collision with root package name */
    private C0288q f4244G;

    /* renamed from: H, reason: collision with root package name */
    private Button f4245H;

    /* renamed from: I, reason: collision with root package name */
    int f4246I = 0;

    /* renamed from: J, reason: collision with root package name */
    boolean f4247J = false;

    /* renamed from: K, reason: collision with root package name */
    ArrayList f4248K = new ArrayList();

    class a implements ViewPager.i {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(int i2, float f2, int i3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void b(int i2) {
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
        @Override // androidx.viewpager.widget.ViewPager.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void c(int r5) {
            /*
                r4 = this;
                r0 = 0
            L1:
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                int r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.j2(r1)
                if (r0 >= r1) goto L20
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                android.widget.ImageView[] r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.i2(r1)
                r1 = r1[r0]
                com.riseupgames.proshot2.activities.OnBoardingActivity r2 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                r3 = 2131165365(0x7f0700b5, float:1.7944945E38)
                android.graphics.drawable.Drawable r2 = r.AbstractC0588a.d(r2, r3)
                r1.setImageDrawable(r2)
                int r0 = r0 + 1
                goto L1
            L20:
                com.riseupgames.proshot2.activities.OnBoardingActivity r0 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                android.widget.ImageView[] r0 = com.riseupgames.proshot2.activities.OnBoardingActivity.i2(r0)
                r0 = r0[r5]
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                r2 = 2131165437(0x7f0700fd, float:1.7945091E38)
                android.graphics.drawable.Drawable r1 = r.AbstractC0588a.d(r1, r2)
                r0.setImageDrawable(r1)
                int r0 = r5 + 1
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                int r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.j2(r1)
                if (r0 != r1) goto L50
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                int r2 = r1.f4246I
                int r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.j2(r1)
                int r1 = r1 + (-1)
                if (r2 != r1) goto L50
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                r1.t2()
                goto L69
            L50:
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                int r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.j2(r1)
                int r1 = r1 + (-1)
                if (r0 != r1) goto L69
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                int r2 = r1.f4246I
                int r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.j2(r1)
                if (r2 != r1) goto L69
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                r1.k2()
            L69:
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                int r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.j2(r1)
                if (r0 != r1) goto L84
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                android.widget.Button r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.h2(r1)
                com.riseupgames.proshot2.activities.OnBoardingActivity r2 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                r3 = 2131624023(0x7f0e0057, float:1.8875214E38)
                java.lang.String r2 = r2.getString(r3)
                r1.setText(r2)
                goto L96
            L84:
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                android.widget.Button r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.h2(r1)
                com.riseupgames.proshot2.activities.OnBoardingActivity r2 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                r3 = 2131624088(0x7f0e0098, float:1.8875346E38)
                java.lang.String r2 = r2.getString(r3)
                r1.setText(r2)
            L96:
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                java.util.ArrayList r1 = r1.f4248K
                java.lang.Object r1 = r1.get(r5)
                n0.p r1 = (n0.C0287p) r1
                android.graphics.drawable.AnimationDrawable r1 = r1.a()
                boolean r1 = r1.isRunning()
                if (r1 == 0) goto Lbb
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                java.util.ArrayList r1 = r1.f4248K
                java.lang.Object r1 = r1.get(r5)
                n0.p r1 = (n0.C0287p) r1
                android.graphics.drawable.AnimationDrawable r1 = r1.a()
                r1.stop()
            Lbb:
                com.riseupgames.proshot2.activities.OnBoardingActivity r1 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                java.util.ArrayList r1 = r1.f4248K
                java.lang.Object r5 = r1.get(r5)
                n0.p r5 = (n0.C0287p) r5
                android.graphics.drawable.AnimationDrawable r5 = r5.a()
                r5.start()
                com.riseupgames.proshot2.activities.OnBoardingActivity r4 = com.riseupgames.proshot2.activities.OnBoardingActivity.this
                r4.f4246I = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.riseupgames.proshot2.activities.OnBoardingActivity.a.c(int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m2(int i2) {
        new Handler().postDelayed(new Runnable() { // from class: o0.n1
            @Override // java.lang.Runnable
            public final void run() {
                this.f6043a.l2();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Z n2(View view, Z z2) {
        C0631b c0631bF = z2.f(Z.m.d() | Z.m.a());
        view.setPadding(view.getPaddingLeft(), (int) Math.max(T.y(70.0f), c0631bF.f7427b + ((int) T.y(35.0f))), view.getPaddingRight(), c0631bF.f7429d + ((int) T.y(17.0f)));
        this.f4240C.setTranslationY(-r1);
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void o2() {
        /*
            r4 = this;
            boolean r0 = r4.isTaskRoot()
            if (r0 == 0) goto L49
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r4.getApplicationContext()
            java.lang.Class<com.riseupgames.proshot2.activities.MainActivity> r2 = com.riseupgames.proshot2.activities.MainActivity.class
            r0.<init>(r1, r2)
            n0.T r1 = n0.C0286o.f5642m
            java.lang.String r2 = "USER_PREFS_CUSTOM_SAVE_LOCATION_URI"
            java.lang.String r1 = r1.g(r2)
            n0.T r2 = n0.C0286o.f5642m
            java.lang.String r3 = "USER_PREFS_SAVE_TO_CUSTOM_FOLDER"
            boolean r2 = r2.b(r3)
            if (r2 == 0) goto L3a
            if (r1 == 0) goto L3a
            java.lang.String r2 = ""
            if (r1 == r2) goto L3a
            android.net.Uri r1 = q0.AbstractC0578o.l(r4)     // Catch: java.lang.Exception -> L3a
            G.a r1 = G.a.g(r4, r1)     // Catch: java.lang.Exception -> L3a
            if (r1 == 0) goto L3a
            boolean r1 = r1.d()     // Catch: java.lang.Exception -> L3a
            if (r1 == 0) goto L3a
            goto L41
        L3a:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.riseupgames.proshot2.activities.SelectSaveLocationActivity> r1 = com.riseupgames.proshot2.activities.SelectSaveLocationActivity.class
            r0.<init>(r4, r1)
        L41:
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            r0.addFlags(r1)
            r4.startActivity(r0)
        L49:
            r4.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.riseupgames.proshot2.activities.OnBoardingActivity.o2():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p2(ViewPager viewPager, View view) throws Resources.NotFoundException {
        if (this.f4247J) {
            return;
        }
        if (viewPager.getCurrentItem() != this.f4242E - 1) {
            viewPager.J(viewPager.getCurrentItem() + 1, true);
            return;
        }
        this.f4247J = true;
        C0286o.f5642m.i("SHOWN_USER_ONBOARDING", true);
        this.f4239B.animate().alpha(0.0f).scaleX(1.1f).scaleY(1.1f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(2.0f)).withEndAction(new Runnable() { // from class: o0.m1
            @Override // java.lang.Runnable
            public final void run() {
                this.f6037a.o2();
            }
        });
    }

    private void r2() {
        int iD = this.f4244G.d();
        this.f4242E = iD;
        this.f4243F = new ImageView[iD];
        for (int i2 = 0; i2 < this.f4242E; i2++) {
            this.f4243F[i2] = new ImageView(this);
            this.f4243F[i2].setImageDrawable(AbstractC0588a.d(this, R.drawable.non_selected_item_dot));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(7, 0, 7, 0);
            this.f4241D.addView(this.f4243F[i2], layoutParams);
        }
        this.f4243F[0].setImageDrawable(AbstractC0588a.d(this, R.drawable.selected_item_dot));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s2, reason: merged with bridge method [inline-methods] */
    public void l2() {
        getWindow().addFlags(1026);
        getWindow().setNavigationBarColor(-16777216);
    }

    public void k2() {
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, q.e, android.app.Activity
    protected void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R.layout.activity_onboarding);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: o0.j1
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i2) {
                this.f6027a.m2(i2);
            }
        });
        l2();
        this.f4239B = (RelativeLayout) findViewById(R.id.onBoardingContainer);
        this.f4240C = findViewById(R.id.topLine);
        this.f4245H = (Button) findViewById(R.id.onBoardingDoneButton);
        final ViewPager viewPager = (ViewPager) findViewById(R.id.onBoardingPager);
        this.f4241D = (LinearLayout) findViewById(R.id.onBoardingCountDots);
        L.O(this.f4239B, new D() { // from class: o0.k1
            @Override // B.D
            public final B.Z a(View view, B.Z z2) {
                return this.f6030a.n2(view, z2);
            }
        });
        L.E(this.f4239B);
        this.f4245H.setTypeface(Typeface.MONOSPACE);
        this.f4239B.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{AbstractC0630a.j(-1, 128), AbstractC0630a.j(-1, 85), AbstractC0630a.j(-1, 25), AbstractC0630a.j(-1, 13), AbstractC0630a.j(-1, 7), -16777216, -16777216}));
        this.f4240C.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{AbstractC0630a.j(-1, 10), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 255), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 10)}));
        q2();
        C0288q c0288q = new C0288q(this, this.f4248K);
        this.f4244G = c0288q;
        viewPager.setAdapter(c0288q);
        viewPager.setCurrentItem(0);
        viewPager.b(new a());
        this.f4245H.setOnClickListener(new View.OnClickListener() { // from class: o0.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6033a.p2(viewPager, view);
            }
        });
        getWindow().setNavigationBarColor(Color.parseColor("#01000000"));
        r2();
    }

    public void q2() {
        int[] iArr = {R.string.onboarding_header_page2, R.string.onboarding_header_page1, R.string.onboarding_header_page3, R.string.onboarding_header_page4, R.string.onboarding_header_page5};
        int[] iArr2 = {R.string.onboarding_desc_page2, R.string.onboarding_desc_page1, R.string.onboarding_desc_page3, R.string.onboarding_desc_page4, R.string.onboarding_desc_page5};
        ArrayList arrayList = new ArrayList(Arrays.asList(new int[]{R.drawable.ob_2_1, R.drawable.ob_2_2, R.drawable.ob_2_3, R.drawable.ob_2_4, R.drawable.ob_2_5, R.drawable.ob_2_6}, new int[]{R.drawable.ob_1_1, R.drawable.ob_1_2, R.drawable.ob_1_3, R.drawable.ob_1_4, R.drawable.ob_1_5, R.drawable.ob_1_6}, new int[]{R.drawable.ob_3_1, R.drawable.ob_3_2, R.drawable.ob_3_3, R.drawable.ob_3_4}, new int[]{R.drawable.ob_4_1, R.drawable.ob_4_2, R.drawable.ob_4_3, R.drawable.ob_4_4, R.drawable.ob_4_5, R.drawable.ob_4_6, R.drawable.ob_4_7, R.drawable.ob_4_6, R.drawable.ob_4_5, R.drawable.ob_4_8, R.drawable.ob_4_3, R.drawable.ob_4_2}, new int[]{R.drawable.ob_5_1, R.drawable.ob_5_2, R.drawable.ob_5_3, R.drawable.ob_5_4, R.drawable.ob_5_5, R.drawable.ob_5_6, R.drawable.ob_5_7, R.drawable.ob_5_8, R.drawable.ob_5_9, R.drawable.ob_5_10, R.drawable.ob_5_11, R.drawable.ob_5_12, R.drawable.ob_5_11, R.drawable.ob_5_10, R.drawable.ob_5_9, R.drawable.ob_5_13}));
        ArrayList arrayList2 = new ArrayList(Arrays.asList(new int[]{1000, 150, 150, 1500, 1500, 1500}, new int[]{1000, 150, 150, 1500, 1500, 1500}, new int[]{1000, 1500, 1500, 1500}, new int[]{1500, 150, 150, 2000, 150, 150, 2000, 150, 150, 2000, 150, 150}, new int[]{500, 150, 150, 1500, 500, 150, 150, 2000, 100, 100, 100, 2000, 100, 100, 100, 1500}));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            C0287p c0287p = new C0287p();
            c0287p.h((int[]) arrayList.get(i2));
            c0287p.i((int[]) arrayList2.get(i2));
            c0287p.j(getResources().getString(iArr[i2]));
            c0287p.g(getResources().getString(iArr2[i2]));
            this.f4248K.add(c0287p);
        }
    }

    public void t2() {
    }
}
