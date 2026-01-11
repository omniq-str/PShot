package com.riseupgames.proshot2.activities;

import B.D;
import B.L;
import B.Z;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.riseupgames.proshot2.R;
import java.util.ArrayList;
import n0.C0286o;
import q0.T;
import t.AbstractC0630a;
import t.C0631b;

/* loaded from: classes.dex */
public class CustomizeActivity extends androidx.appcompat.app.c {

    /* renamed from: B, reason: collision with root package name */
    ConstraintLayout f4132B;

    /* renamed from: C, reason: collision with root package name */
    FrameLayout f4133C;

    /* renamed from: D, reason: collision with root package name */
    TextView f4134D;

    /* renamed from: E, reason: collision with root package name */
    TextView f4135E;

    /* renamed from: F, reason: collision with root package name */
    TextView f4136F;

    /* renamed from: G, reason: collision with root package name */
    ScrollView f4137G;

    /* renamed from: H, reason: collision with root package name */
    LinearLayout f4138H;

    /* renamed from: I, reason: collision with root package name */
    LinearLayout f4139I;

    /* renamed from: J, reason: collision with root package name */
    LinearLayout f4140J;

    /* renamed from: K, reason: collision with root package name */
    LinearLayout f4141K;

    /* renamed from: L, reason: collision with root package name */
    LinearLayout f4142L;

    /* renamed from: M, reason: collision with root package name */
    LinearLayout f4143M;

    /* renamed from: N, reason: collision with root package name */
    LinearLayout f4144N;

    /* renamed from: O, reason: collision with root package name */
    TextView f4145O;

    /* renamed from: P, reason: collision with root package name */
    TextView f4146P;

    /* renamed from: Q, reason: collision with root package name */
    LinearLayout f4147Q;

    /* renamed from: R, reason: collision with root package name */
    TextView f4148R;

    /* renamed from: S, reason: collision with root package name */
    EditText f4149S;

    /* renamed from: T, reason: collision with root package name */
    TextView f4150T;

    /* renamed from: k0, reason: collision with root package name */
    private int f4167k0;

    /* renamed from: U, reason: collision with root package name */
    private ArrayList f4151U = new ArrayList();

    /* renamed from: V, reason: collision with root package name */
    private ArrayList f4152V = new ArrayList();

    /* renamed from: W, reason: collision with root package name */
    private ArrayList f4153W = new ArrayList();

    /* renamed from: X, reason: collision with root package name */
    private ArrayList f4154X = new ArrayList();

    /* renamed from: Y, reason: collision with root package name */
    private ArrayList f4155Y = new ArrayList();

    /* renamed from: Z, reason: collision with root package name */
    private ArrayList f4156Z = new ArrayList();

    /* renamed from: a0, reason: collision with root package name */
    private ArrayList f4157a0 = new ArrayList();

    /* renamed from: b0, reason: collision with root package name */
    private ArrayList f4158b0 = new ArrayList();

    /* renamed from: c0, reason: collision with root package name */
    private ArrayList f4159c0 = new ArrayList();

    /* renamed from: d0, reason: collision with root package name */
    private ArrayList f4160d0 = new ArrayList();

    /* renamed from: e0, reason: collision with root package name */
    private ArrayList f4161e0 = new ArrayList();

    /* renamed from: f0, reason: collision with root package name */
    private ArrayList f4162f0 = new ArrayList();

    /* renamed from: g0, reason: collision with root package name */
    private ArrayList f4163g0 = new ArrayList();

    /* renamed from: h0, reason: collision with root package name */
    private ArrayList f4164h0 = new ArrayList();

    /* renamed from: i0, reason: collision with root package name */
    private int f4165i0 = AbstractC0630a.j(C0286o.f5560B, 171);

    /* renamed from: j0, reason: collision with root package name */
    private boolean f4166j0 = false;

    /* renamed from: l0, reason: collision with root package name */
    private int f4168l0 = C0286o.f5642m.e("DEVELOPER_CONTROL_UI_SCALING");

    /* renamed from: m0, reason: collision with root package name */
    private boolean f4169m0 = false;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            C0286o.f5642m.n("", charSequence.toString());
            CustomizeActivity.this.f4148R.setText(CustomizeActivity.this.getResources().getString(R.string.file_name_format_desc) + " " + T.G0(".jpg"));
        }
    }

    class b implements T.n.a {
        b() {
        }

        @Override // q0.T.n.a
        public void b() {
            CustomizeActivity.this.startActivity(Intent.makeRestartActivityTask(CustomizeActivity.this.getPackageManager().getLaunchIntentForPackage(CustomizeActivity.this.getPackageName()).getComponent()));
            Runtime.getRuntime().exit(0);
        }

        @Override // q0.T.n.a
        public void c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean A3(View view, MotionEvent motionEvent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean B3(View view, MotionEvent motionEvent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean C3(View view, MotionEvent motionEvent) {
        return false;
    }

    private void D3() {
        this.f4132B = (ConstraintLayout) findViewById(R.id.container);
        this.f4133C = (FrameLayout) findViewById(R.id.topArea);
        this.f4134D = (TextView) findViewById(R.id.title);
        this.f4135E = (TextView) findViewById(R.id.subtitle);
        this.f4136F = (TextView) findViewById(R.id.closeButton);
        this.f4137G = (ScrollView) findViewById(R.id.customizeItemsScrollView);
        this.f4138H = (LinearLayout) findViewById(R.id.customizeItemsContainer);
        this.f4139I = (LinearLayout) findViewById(R.id.customizeItemsContainer2);
        this.f4140J = (LinearLayout) findViewById(R.id.microphoneOptionsContainer);
        this.f4141K = (LinearLayout) findViewById(R.id.volumeButtonsContainer);
        this.f4142L = (LinearLayout) findViewById(R.id.developerButtonsContainer);
        this.f4143M = (LinearLayout) findViewById(R.id.troubleshootingButtonsContainer);
        this.f4144N = (LinearLayout) findViewById(R.id.versionNumberContainer);
        this.f4145O = (TextView) findViewById(R.id.versionNumber);
        this.f4147Q = (LinearLayout) findViewById(R.id.fileNameContainer);
        this.f4148R = (TextView) findViewById(R.id.fileNameDescription);
        this.f4149S = (EditText) findViewById(R.id.fileNamePrefixEditText);
        this.f4150T = (TextView) findViewById(R.id.fileNameFormatText);
        this.f4146P = (TextView) findViewById(R.id.showChangelogHintText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E3, reason: merged with bridge method [inline-methods] */
    public void R2() {
        getWindow().addFlags(1024);
        getWindow().setNavigationBarColor(-16777216);
    }

    private void F3() {
        T.n.H2(getResources().getString(R.string.restart_required), getResources().getString(R.string.restart_for_changes), false, false, new b()).x2(G1(), "dialog");
    }

    private boolean G3() {
        return this.f4168l0 != C0286o.f5642m.e("DEVELOPER_CONTROL_UI_SCALING");
    }

    private void H3() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0afc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03ab  */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void I3() {
        /*
            Method dump skipped, instructions count: 2944
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.riseupgames.proshot2.activities.CustomizeActivity.I3():void");
    }

    private void O2() {
        this.f4138H.removeAllViews();
        this.f4139I.removeAllViews();
        this.f4134D.setTextColor(C0286o.f5562C);
        this.f4135E.setTextColor(C0286o.f5562C);
        for (int i2 = 0; i2 < this.f4151U.size(); i2++) {
            View viewInflate = getLayoutInflater().inflate(R.layout.customize_screen_item, (ViewGroup) findViewById(android.R.id.content).getRootView(), false);
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            T.L1(viewGroup.getChildAt(0), getApplicationContext(), T.f.PARTIAL_SET_THEMED, true);
            LinearLayout linearLayout = (LinearLayout) ((ViewGroup) viewGroup.getChildAt(0)).getChildAt(0);
            TextView textView = (TextView) ((LinearLayout) linearLayout.getChildAt(0)).getChildAt(1);
            TextView textView2 = (TextView) linearLayout.getChildAt(1);
            LinearLayout linearLayout2 = (LinearLayout) ((ViewGroup) viewGroup.getChildAt(0)).getChildAt(1);
            LinearLayout linearLayout3 = (LinearLayout) linearLayout2.getChildAt(0);
            linearLayout3.removeAllViews();
            boolean z2 = ((String[]) this.f4154X.get(i2)).length > 2;
            if (((String) this.f4151U.get(i2)).equals(getResources().getString(R.string.lens_mode))) {
                z2 = true;
            }
            textView.setText((CharSequence) this.f4151U.get(i2));
            textView.setTextColor(C0286o.f5650q);
            textView2.setText((CharSequence) this.f4152V.get(i2));
            textView2.setTextColor(this.f4165i0);
            textView2.setTypeface(Typeface.MONOSPACE);
            ImageView imageView = (ImageView) ((LinearLayout) linearLayout.getChildAt(0)).getChildAt(0);
            imageView.setImageDrawable((Drawable) this.f4153W.get(i2));
            imageView.setColorFilter(C0286o.f5650q);
            ((TextView) linearLayout2.getChildAt(1)).setOnClickListener((View.OnClickListener) this.f4155Y.get(i2));
            if (z2) {
                linearLayout3.setVisibility(0);
                for (int i3 = 0; i3 < ((String[]) this.f4154X.get(i2)).length; i3++) {
                    View view = new View(getApplicationContext());
                    linearLayout3.addView(view);
                    view.getLayoutParams().width = (int) (C0286o.f5578K * 6.0f);
                    view.getLayoutParams().height = -1;
                    view.setBackground(getDrawable(R.drawable.onscreenbutton));
                }
            } else {
                linearLayout3.setVisibility(8);
            }
            if (i2 < this.f4167k0) {
                this.f4138H.addView(viewInflate);
            } else {
                this.f4139I.addView(viewInflate);
            }
        }
        T.L1(this.f4140J, getApplicationContext(), T.f.UNSET_THEMED, true);
        ((ImageView) ((ViewGroup) ((ViewGroup) this.f4140J.getChildAt(0)).getChildAt(0)).getChildAt(0)).setColorFilter(C0286o.f5650q);
        ((TextView) ((ViewGroup) ((ViewGroup) this.f4140J.getChildAt(0)).getChildAt(0)).getChildAt(1)).setTextColor(C0286o.f5650q);
        LinearLayout linearLayout4 = (LinearLayout) this.f4140J.getChildAt(1);
        LinearLayout linearLayout5 = (LinearLayout) this.f4140J.getChildAt(2);
        Context applicationContext = getApplicationContext();
        T.f fVar = T.f.PARTIAL_SET_THEMED;
        T.L1(linearLayout4, applicationContext, fVar, true);
        T.L1(linearLayout5, getApplicationContext(), fVar, true);
        TextView textView3 = (TextView) ((LinearLayout) linearLayout4.getChildAt(0)).getChildAt(0);
        TextView textView4 = (TextView) ((LinearLayout) linearLayout5.getChildAt(0)).getChildAt(0);
        TextView textView5 = (TextView) ((LinearLayout) linearLayout4.getChildAt(0)).getChildAt(1);
        TextView textView6 = (TextView) ((LinearLayout) linearLayout5.getChildAt(0)).getChildAt(1);
        LinearLayout linearLayout6 = (LinearLayout) linearLayout4.getChildAt(1);
        LinearLayout linearLayout7 = (LinearLayout) linearLayout5.getChildAt(1);
        TextView textView7 = (TextView) linearLayout6.getChildAt(1);
        TextView textView8 = (TextView) linearLayout7.getChildAt(1);
        Context applicationContext2 = getApplicationContext();
        T.f fVar2 = T.f.CLEAR_SET_THEMED;
        T.L1(textView7, applicationContext2, fVar2, false);
        T.L1(textView8, getApplicationContext(), fVar2, false);
        Typeface typeface = Typeface.MONOSPACE;
        textView7.setTypeface(typeface);
        textView8.setTypeface(typeface);
        textView3.setText(">> " + getString(R.string.audio_routing));
        textView4.setText("⠤⠿ " + getString(R.string.audio_meter));
        textView3.setTypeface(typeface);
        textView4.setTypeface(typeface);
        textView5.setTextColor(this.f4165i0);
        textView6.setTextColor(this.f4165i0);
        textView5.setTypeface(typeface);
        textView6.setTypeface(typeface);
        TextView[] textViewArr = {textView7, textView8};
        for (int i4 = 0; i4 < 2; i4++) {
            textViewArr[i4].setOnClickListener((View.OnClickListener) this.f4158b0.get(i4));
        }
        LinearLayout[] linearLayoutArr = {(LinearLayout) linearLayout6.getChildAt(0)};
        linearLayoutArr[0].removeAllViews();
        linearLayoutArr[0].setVisibility(0);
        for (int i5 = 0; i5 < this.f4156Z.size(); i5++) {
            View view2 = new View(getApplicationContext());
            linearLayoutArr[0].addView(view2);
            view2.getLayoutParams().width = (int) (C0286o.f5578K * 6.0f);
            view2.getLayoutParams().height = -1;
            view2.setBackground(getDrawable(R.drawable.onscreenbutton));
        }
        linearLayout7.getChildAt(0).setVisibility(8);
        T.L1(this.f4141K, getApplicationContext(), T.f.UNSET_THEMED, true);
        ((ImageView) ((ViewGroup) ((ViewGroup) this.f4141K.getChildAt(0)).getChildAt(0)).getChildAt(0)).setColorFilter(C0286o.f5650q);
        ((TextView) ((ViewGroup) ((ViewGroup) this.f4141K.getChildAt(0)).getChildAt(0)).getChildAt(1)).setTextColor(C0286o.f5650q);
        TextView textView9 = (TextView) ((ViewGroup) this.f4141K.getChildAt(0)).getChildAt(1);
        textView9.setTextColor(this.f4165i0);
        Typeface typeface2 = Typeface.MONOSPACE;
        textView9.setTypeface(typeface2);
        LinearLayout linearLayout8 = (LinearLayout) this.f4141K.getChildAt(1);
        LinearLayout linearLayout9 = (LinearLayout) this.f4141K.getChildAt(2);
        Context applicationContext3 = getApplicationContext();
        T.f fVar3 = T.f.PARTIAL_SET_THEMED;
        T.L1(linearLayout8, applicationContext3, fVar3, true);
        T.L1(linearLayout9, getApplicationContext(), fVar3, true);
        TextView textView10 = (TextView) linearLayout8.getChildAt(0);
        TextView textView11 = (TextView) linearLayout9.getChildAt(0);
        LinearLayout linearLayout10 = (LinearLayout) linearLayout8.getChildAt(1);
        LinearLayout linearLayout11 = (LinearLayout) linearLayout9.getChildAt(1);
        TextView textView12 = (TextView) linearLayout10.getChildAt(1);
        TextView textView13 = (TextView) linearLayout11.getChildAt(1);
        Context applicationContext4 = getApplicationContext();
        T.f fVar4 = T.f.CLEAR_SET_THEMED;
        T.L1(textView12, applicationContext4, fVar4, false);
        T.L1(textView13, getApplicationContext(), fVar4, false);
        textView12.setTypeface(typeface2);
        textView13.setTypeface(typeface2);
        textView10.setText("+ " + getString(R.string.button));
        textView11.setText("- " + getString(R.string.button));
        textView10.setTypeface(typeface2);
        textView11.setTypeface(typeface2);
        TextView[] textViewArr2 = {textView12, textView13};
        for (int i6 = 0; i6 < 2; i6++) {
            textViewArr2[i6].setOnClickListener((View.OnClickListener) this.f4160d0.get(i6));
        }
        LinearLayout[] linearLayoutArr2 = {(LinearLayout) linearLayout10.getChildAt(0), (LinearLayout) linearLayout11.getChildAt(0)};
        for (int i7 = 0; i7 < 2; i7++) {
            linearLayoutArr2[i7].removeAllViews();
            linearLayoutArr2[i7].setVisibility(0);
            for (int i8 = 0; i8 < this.f4159c0.size(); i8++) {
                View view3 = new View(getApplicationContext());
                linearLayoutArr2[i7].addView(view3);
                view3.getLayoutParams().width = (int) (C0286o.f5578K * 6.0f);
                view3.getLayoutParams().height = -1;
                view3.setBackground(getDrawable(R.drawable.onscreenbutton));
            }
        }
        T.L1(this.f4142L, getApplicationContext(), T.f.UNSET, true);
        this.f4142L.setBackground(null);
        ((TextView) ((ViewGroup) this.f4142L.getChildAt(0)).getChildAt(0)).setTextColor(C0286o.f5650q);
        ((TextView) ((ViewGroup) this.f4142L.getChildAt(0)).getChildAt(1)).setTextColor(this.f4165i0);
        LinearLayout linearLayout12 = (LinearLayout) this.f4142L.getChildAt(1);
        LinearLayout linearLayout13 = (LinearLayout) this.f4142L.getChildAt(2);
        LinearLayout linearLayout14 = (LinearLayout) this.f4142L.getChildAt(3);
        LinearLayout linearLayout15 = (LinearLayout) this.f4142L.getChildAt(4);
        Context applicationContext5 = getApplicationContext();
        T.f fVar5 = T.f.PARTIAL_SET_THEMED;
        T.L1(linearLayout12, applicationContext5, fVar5, true);
        T.L1(linearLayout13, getApplicationContext(), fVar5, true);
        T.L1(linearLayout14, getApplicationContext(), fVar5, true);
        T.L1(linearLayout15, getApplicationContext(), fVar5, true);
        TextView textView14 = (TextView) ((LinearLayout) linearLayout12.getChildAt(0)).getChildAt(0);
        TextView textView15 = (TextView) ((LinearLayout) linearLayout13.getChildAt(0)).getChildAt(0);
        TextView textView16 = (TextView) ((LinearLayout) linearLayout14.getChildAt(0)).getChildAt(0);
        TextView textView17 = (TextView) ((LinearLayout) linearLayout15.getChildAt(0)).getChildAt(0);
        TextView textView18 = (TextView) ((LinearLayout) linearLayout12.getChildAt(0)).getChildAt(1);
        TextView textView19 = (TextView) ((LinearLayout) linearLayout13.getChildAt(0)).getChildAt(1);
        TextView textView20 = (TextView) ((LinearLayout) linearLayout14.getChildAt(0)).getChildAt(1);
        TextView textView21 = (TextView) ((LinearLayout) linearLayout15.getChildAt(0)).getChildAt(1);
        LinearLayout linearLayout16 = (LinearLayout) linearLayout12.getChildAt(1);
        LinearLayout linearLayout17 = (LinearLayout) linearLayout13.getChildAt(1);
        LinearLayout linearLayout18 = (LinearLayout) linearLayout14.getChildAt(1);
        LinearLayout linearLayout19 = (LinearLayout) linearLayout15.getChildAt(1);
        TextView textView22 = (TextView) linearLayout16.getChildAt(1);
        TextView textView23 = (TextView) linearLayout17.getChildAt(1);
        TextView textView24 = (TextView) linearLayout18.getChildAt(1);
        TextView textView25 = (TextView) linearLayout19.getChildAt(1);
        Context applicationContext6 = getApplicationContext();
        T.f fVar6 = T.f.CLEAR_SET_THEMED;
        T.L1(textView22, applicationContext6, fVar6, false);
        T.L1(textView23, getApplicationContext(), fVar6, false);
        T.L1(textView24, getApplicationContext(), fVar6, false);
        T.L1(textView25, getApplicationContext(), fVar6, false);
        Typeface typeface3 = Typeface.MONOSPACE;
        textView22.setTypeface(typeface3);
        textView23.setTypeface(typeface3);
        textView24.setTypeface(typeface3);
        textView25.setTypeface(typeface3);
        textView14.setTypeface(typeface3);
        textView15.setTypeface(typeface3);
        textView16.setTypeface(typeface3);
        textView17.setTypeface(typeface3);
        textView18.setTextColor(this.f4165i0);
        textView19.setTextColor(this.f4165i0);
        textView20.setTextColor(this.f4165i0);
        textView21.setTextColor(this.f4165i0);
        textView18.setTypeface(typeface3);
        textView19.setTypeface(typeface3);
        textView20.setTypeface(typeface3);
        textView21.setTypeface(typeface3);
        TextView[] textViewArr3 = {textView22, textView23, textView24, textView25};
        for (int i9 = 0; i9 < 4; i9++) {
            textViewArr3[i9].setOnClickListener((View.OnClickListener) this.f4162f0.get(i9));
        }
        int i10 = 0;
        LinearLayout[] linearLayoutArr3 = {(LinearLayout) linearLayout16.getChildAt(0), (LinearLayout) linearLayout17.getChildAt(0), (LinearLayout) linearLayout18.getChildAt(0), (LinearLayout) linearLayout19.getChildAt(0)};
        int i11 = 0;
        while (i11 < 4) {
            linearLayoutArr3[i11].removeAllViews();
            linearLayoutArr3[i11].setVisibility(i10);
            if (((String[]) this.f4161e0.get(i11)).length > 2) {
                linearLayoutArr3[i11].setVisibility(i10);
                for (int i12 = 0; i12 < ((String[]) this.f4161e0.get(i11)).length; i12++) {
                    View view4 = new View(getApplicationContext());
                    linearLayoutArr3[i11].addView(view4);
                    view4.getLayoutParams().width = (int) (C0286o.f5578K * 6.0f);
                    view4.getLayoutParams().height = -1;
                    view4.setBackground(getDrawable(R.drawable.onscreenbutton));
                }
            } else {
                linearLayoutArr3[i11].setVisibility(8);
            }
            i11++;
            i10 = 0;
        }
        this.f4143M.setBackground(null);
        ((TextView) ((ViewGroup) this.f4143M.getChildAt(0)).getChildAt(0)).setTextColor(C0286o.f5650q);
        ((TextView) ((ViewGroup) this.f4143M.getChildAt(0)).getChildAt(1)).setTextColor(this.f4165i0);
        LinearLayout linearLayout20 = (LinearLayout) this.f4143M.getChildAt(1);
        Context applicationContext7 = getApplicationContext();
        T.f fVar7 = T.f.PARTIAL_SET_THEMED;
        T.L1(linearLayout20, applicationContext7, fVar7, true);
        TextView textView26 = (TextView) ((LinearLayout) linearLayout20.getChildAt(0)).getChildAt(0);
        TextView textView27 = (TextView) ((LinearLayout) linearLayout20.getChildAt(0)).getChildAt(1);
        LinearLayout linearLayout21 = (LinearLayout) linearLayout20.getChildAt(1);
        TextView textView28 = (TextView) linearLayout21.getChildAt(1);
        Context applicationContext8 = getApplicationContext();
        T.f fVar8 = T.f.CLEAR_SET_THEMED;
        T.L1(textView28, applicationContext8, fVar8, false);
        Typeface typeface4 = Typeface.MONOSPACE;
        textView28.setTypeface(typeface4);
        textView26.setTypeface(typeface4);
        textView27.setTextColor(this.f4165i0);
        textView27.setTypeface(typeface4);
        LinearLayout linearLayout22 = (LinearLayout) this.f4143M.getChildAt(2);
        T.L1(linearLayout22, getApplicationContext(), fVar7, true);
        TextView textView29 = (TextView) ((LinearLayout) linearLayout22.getChildAt(0)).getChildAt(0);
        TextView textView30 = (TextView) ((LinearLayout) linearLayout22.getChildAt(0)).getChildAt(1);
        LinearLayout linearLayout23 = (LinearLayout) linearLayout22.getChildAt(1);
        TextView textView31 = (TextView) linearLayout23.getChildAt(1);
        T.L1(textView31, getApplicationContext(), fVar8, false);
        textView31.setTypeface(typeface4);
        textView29.setTypeface(typeface4);
        textView30.setTextColor(this.f4165i0);
        textView30.setTypeface(typeface4);
        LinearLayout linearLayout24 = (LinearLayout) this.f4143M.getChildAt(3);
        T.L1(linearLayout24, getApplicationContext(), fVar7, true);
        TextView textView32 = (TextView) ((LinearLayout) linearLayout24.getChildAt(0)).getChildAt(0);
        TextView textView33 = (TextView) ((LinearLayout) linearLayout24.getChildAt(0)).getChildAt(1);
        LinearLayout linearLayout25 = (LinearLayout) linearLayout24.getChildAt(1);
        TextView textView34 = (TextView) linearLayout25.getChildAt(1);
        T.L1(textView34, getApplicationContext(), fVar8, false);
        textView34.setTypeface(typeface4);
        textView32.setTypeface(typeface4);
        textView33.setTextColor(this.f4165i0);
        textView33.setTypeface(typeface4);
        LinearLayout linearLayout26 = (LinearLayout) this.f4143M.getChildAt(4);
        T.L1(linearLayout26, getApplicationContext(), fVar7, true);
        TextView textView35 = (TextView) ((LinearLayout) linearLayout26.getChildAt(0)).getChildAt(0);
        TextView textView36 = (TextView) ((LinearLayout) linearLayout26.getChildAt(0)).getChildAt(1);
        LinearLayout linearLayout27 = (LinearLayout) linearLayout26.getChildAt(1);
        TextView textView37 = (TextView) linearLayout27.getChildAt(1);
        T.L1(textView37, getApplicationContext(), fVar8, false);
        textView37.setTypeface(typeface4);
        textView35.setTypeface(typeface4);
        textView36.setTextColor(this.f4165i0);
        textView36.setTypeface(typeface4);
        TextView[] textViewArr4 = {textView28, textView31, textView34, textView37};
        for (int i13 = 0; i13 < 4; i13++) {
            textViewArr4[i13].setOnClickListener((View.OnClickListener) this.f4164h0.get(i13));
        }
        int i14 = 0;
        LinearLayout[] linearLayoutArr4 = {(LinearLayout) linearLayout21.getChildAt(0), (LinearLayout) linearLayout23.getChildAt(0), (LinearLayout) linearLayout25.getChildAt(0), (LinearLayout) linearLayout27.getChildAt(0)};
        int i15 = 0;
        while (i15 < 4) {
            linearLayoutArr4[i15].removeAllViews();
            linearLayoutArr4[i15].setVisibility(i14);
            if (((String[]) this.f4163g0.get(i15)).length > 2) {
                linearLayoutArr4[i15].setVisibility(i14);
                for (int i16 = 0; i16 < ((String[]) this.f4163g0.get(i15)).length; i16++) {
                    View view5 = new View(getApplicationContext());
                    linearLayoutArr4[i15].addView(view5);
                    view5.getLayoutParams().width = (int) (C0286o.f5578K * 6.0f);
                    view5.getLayoutParams().height = -1;
                    view5.setBackground(getDrawable(R.drawable.onscreenbutton));
                }
            } else {
                linearLayoutArr4[i15].setVisibility(8);
            }
            i15++;
            i14 = 0;
        }
        T.L1(this.f4147Q, getApplicationContext(), T.f.UNSET_THEMED, true);
        ((ImageView) ((ViewGroup) ((ViewGroup) this.f4147Q.getChildAt(0)).getChildAt(0)).getChildAt(0)).setColorFilter(C0286o.f5650q);
        ((TextView) ((ViewGroup) ((ViewGroup) this.f4147Q.getChildAt(0)).getChildAt(0)).getChildAt(1)).setTextColor(C0286o.f5650q);
        this.f4148R.setTextColor(this.f4165i0);
        TextView textView38 = this.f4148R;
        Typeface typeface5 = Typeface.MONOSPACE;
        textView38.setTypeface(typeface5);
        LinearLayout linearLayout28 = (LinearLayout) this.f4147Q.getChildAt(1);
        LinearLayout linearLayout29 = (LinearLayout) this.f4147Q.getChildAt(2);
        Context applicationContext9 = getApplicationContext();
        T.f fVar9 = T.f.PARTIAL_SET_THEMED;
        T.L1(linearLayout28, applicationContext9, fVar9, true);
        T.L1(linearLayout29, getApplicationContext(), fVar9, true);
        TextView textView39 = (TextView) linearLayout28.getChildAt(0);
        TextView textView40 = (TextView) linearLayout29.getChildAt(0);
        EditText editText = this.f4149S;
        Context applicationContext10 = getApplicationContext();
        T.f fVar10 = T.f.CLEAR_SET_THEMED;
        T.L1(editText, applicationContext10, fVar10, false);
        T.L1(this.f4150T, getApplicationContext(), fVar10, false);
        this.f4149S.setTextColor(C0286o.f5650q);
        this.f4149S.setHintTextColor(C0286o.f5650q);
        this.f4149S.setTypeface(typeface5);
        this.f4150T.setTypeface(typeface5);
        textView39.setTypeface(typeface5);
        textView40.setTypeface(typeface5);
        this.f4149S.setHint("[" + getResources().getString(R.string.none) + "]");
        this.f4149S.addTextChangedListener(new a());
    }

    private void P2() {
        try {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.f4132B.getWindowToken(), 0);
        } catch (Exception unused) {
        }
        this.f4149S.clearFocus();
    }

    private boolean Q2() throws CameraAccessException {
        if (this.f4169m0) {
            C0286o.l1 = true;
            if (getApplicationContext() != null) {
                T.p((CameraManager) getApplicationContext().getSystemService("camera"));
            }
        }
        if (!G3()) {
            return false;
        }
        F3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S2(int i2) {
        new Handler().postDelayed(new Runnable() { // from class: o0.T
            @Override // java.lang.Runnable
            public final void run() {
                this.f5979a.R2();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        C0286o.f5642m.i("MIRROR_SELFIE", !C0286o.f5642m.b("MIRROR_SELFIE"));
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (T.f6907a.f7101u) {
            return;
        }
        int iE = C0286o.f5642m.e("USER_PREFS_PLAY_SHUTTER_NOISE") + 1;
        if (iE > 2) {
            iE = 0;
        }
        C0286o.f5642m.l("USER_PREFS_PLAY_SHUTTER_NOISE", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        int iE = C0286o.f5642m.e("USER_PREFS_APP_SOUNDS_VIBRATE_SILENT") + 1;
        if (iE > 2) {
            iE = 0;
        }
        C0286o.f5642m.l("USER_PREFS_APP_SOUNDS_VIBRATE_SILENT", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        int iE = C0286o.f5642m.e("TAP_SCREEN_MODE") + 1;
        if (iE > 4) {
            iE = 0;
        }
        C0286o.f5642m.l("TAP_SCREEN_MODE", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        int iE = C0286o.f5642m.e("LONG_PRESS_SCREEN_MODE") + 1;
        if (iE > 4) {
            iE = 0;
        }
        C0286o.f5642m.l("LONG_PRESS_SCREEN_MODE", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void Y2(android.view.View r8) {
        /*
            r7 = this;
            n0.T r0 = n0.C0286o.f5642m
            java.lang.String r1 = "ANTI_BANDING_MODE"
            int r0 = r0.e(r1)
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L6d
            if (r0 == r4) goto L52
            if (r0 == r3) goto L36
            if (r0 == r2) goto L16
            goto L88
        L16:
            int[] r2 = n0.C0286o.x1
            boolean r2 = q0.T.m(r2, r4)
            if (r2 == 0) goto L21
        L1e:
            r0 = r4
            goto L88
        L21:
            int[] r2 = n0.C0286o.x1
            boolean r2 = q0.T.m(r2, r3)
            if (r2 == 0) goto L2c
        L29:
            r0 = r3
            goto L88
        L2c:
            int[] r2 = n0.C0286o.x1
            boolean r2 = q0.T.m(r2, r5)
            if (r2 == 0) goto L88
        L34:
            r0 = r5
            goto L88
        L36:
            int[] r3 = n0.C0286o.x1
            boolean r3 = q0.T.m(r3, r5)
            if (r3 == 0) goto L3f
            goto L34
        L3f:
            int[] r3 = n0.C0286o.x1
            boolean r3 = q0.T.m(r3, r2)
            if (r3 == 0) goto L49
        L47:
            r0 = r2
            goto L88
        L49:
            int[] r2 = n0.C0286o.x1
            boolean r2 = q0.T.m(r2, r4)
            if (r2 == 0) goto L88
            goto L1e
        L52:
            int[] r4 = n0.C0286o.x1
            boolean r4 = q0.T.m(r4, r3)
            if (r4 == 0) goto L5b
            goto L29
        L5b:
            int[] r3 = n0.C0286o.x1
            boolean r3 = q0.T.m(r3, r5)
            if (r3 == 0) goto L64
            goto L34
        L64:
            int[] r3 = n0.C0286o.x1
            boolean r3 = q0.T.m(r3, r2)
            if (r3 == 0) goto L88
            goto L47
        L6d:
            int[] r6 = n0.C0286o.x1
            boolean r6 = q0.T.m(r6, r2)
            if (r6 == 0) goto L76
            goto L47
        L76:
            int[] r2 = n0.C0286o.x1
            boolean r2 = q0.T.m(r2, r4)
            if (r2 == 0) goto L7f
            goto L1e
        L7f:
            int[] r2 = n0.C0286o.x1
            boolean r2 = q0.T.m(r2, r3)
            if (r2 == 0) goto L88
            goto L29
        L88:
            n0.T r2 = n0.C0286o.f5642m
            r2.l(r1, r0)
            android.content.Context r0 = r7.getApplicationContext()
            q0.T.e2(r8, r0, r5, r5)
            r7.I3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.riseupgames.proshot2.activities.CustomizeActivity.Y2(android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        int iE = C0286o.f5642m.e("LOW_POWER_MODE") + 1;
        if (iE > 1) {
            iE = 0;
        }
        C0286o.f5642m.l("LOW_POWER_MODE", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        C0286o.f5642m.i("ENABLE_CHANGELOG", !C0286o.f5642m.b("ENABLE_CHANGELOG"));
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        int iE = C0286o.f5642m.e("AUDIO_ROUTING_MODE") + 1;
        if (iE >= 4) {
            iE = 0;
        }
        C0286o.f5642m.l("AUDIO_ROUTING_MODE", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        int iE = C0286o.f5642m.e("AUDIO_METER_MODE") + 1;
        if (iE >= 2) {
            iE = 0;
        }
        C0286o.f5642m.l("AUDIO_METER_MODE", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Z d3(View view, Z z2) {
        C0631b c0631bF = z2.f(Z.m.d() | Z.m.a());
        int i2 = getResources().getConfiguration().orientation;
        int iY = (int) T.y(20.0f);
        if (i2 == 2) {
            view.setPadding(c0631bF.f7426a + iY, (int) T.y(17.0f), c0631bF.f7428c + iY, (int) T.y(17.0f));
        } else {
            view.setPadding(iY, Math.max(c0631bF.f7427b, (int) T.y(17.0f)), iY, (int) T.y(17.0f));
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        int iE = C0286o.f5642m.e("VOLUME_PLUS_BUTTON_MODE") + 1;
        if (iE >= this.f4159c0.size()) {
            iE = 0;
        }
        C0286o.f5642m.l("VOLUME_PLUS_BUTTON_MODE", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f3(View view) {
        int iE = C0286o.f5642m.e("VOLUME_MINUS_BUTTON_MODE") + 1;
        if (iE >= this.f4159c0.size()) {
            iE = 0;
        }
        C0286o.f5642m.l("VOLUME_MINUS_BUTTON_MODE", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        int iE = C0286o.f5642m.e("DEVELOPER_CONTROL_MAX_SHUTTER_SPEED") + 1;
        if (iE >= ((String[]) this.f4161e0.get(0)).length) {
            iE = 0;
        }
        C0286o.f5642m.l("DEVELOPER_CONTROL_MAX_SHUTTER_SPEED", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        C0286o.f5642m.i("VIGNETTE_CORRECTION", !C0286o.f5642m.b("VIGNETTE_CORRECTION"));
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        C0286o.f5642m.i("LENS_SHADING_MAP", !C0286o.f5642m.b("LENS_SHADING_MAP"));
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j3(View view) {
        int iE = C0286o.f5642m.e("DEVELOPER_CONTROL_UI_SCALING") + 1;
        if (iE >= ((String[]) this.f4161e0.get(3)).length) {
            iE = 0;
        }
        C0286o.f5642m.l("DEVELOPER_CONTROL_UI_SCALING", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k3(View view) {
        int iE = C0286o.f5642m.e("DEVELOPER_CONTROL_VFP") + 1;
        if (iE >= ((String[]) this.f4163g0.get(0)).length) {
            iE = 0;
        }
        C0286o.f5642m.l("DEVELOPER_CONTROL_VFP", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        this.f4169m0 = true;
        int iE = C0286o.f5642m.e("LENS_MODE") + 1;
        if (iE != C0286o.f.MANUAL_ZOOM.d() && iE != C0286o.f.MANUAL_ZOOM_SAFE_MODE.d()) {
            C0286o.y1 = "";
            C0286o.f5594S = -1;
        }
        if (iE > C0286o.f.LEGACY.d()) {
            iE = C0286o.f.AUTO_SWITCH.d();
        }
        C0286o.f5642m.l("LENS_MODE", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        C0286o.f5642m.i("DEVELOPER_CONTROL_LENS_HACK", !C0286o.f5642m.b("DEVELOPER_CONTROL_LENS_HACK"));
        T.e2(view, getApplicationContext(), false, false);
        C0286o.l1 = true;
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        C0286o.f5642m.i("BRACKETING_PATCH", !C0286o.f5642m.b("BRACKETING_PATCH"));
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Z o3(View view, Z z2) {
        C0631b c0631bF = z2.f(Z.m.d() | Z.m.a());
        int i2 = getResources().getConfiguration().orientation;
        int iY = (int) T.y(20.0f);
        if (i2 == 2) {
            view.setPadding(c0631bF.f7426a + iY, 0, c0631bF.f7428c + iY, (int) T.y(20.0f));
        } else {
            view.setPadding(iY, 0, iY, c0631bF.f7429d);
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p3(View view) {
        if (Q2()) {
            return;
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q3(View view) {
        P2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0012 A[PHI: r3
  0x0012: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v1 java.lang.String), (r3v2 java.lang.String) binds: [B:3:0x0010, B:6:0x001a, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void r3(android.view.View r5) {
        /*
            r4 = this;
            n0.T r5 = n0.C0286o.f5642m
            java.lang.String r0 = "FILENAME_FORMAT"
            java.lang.String r5 = r5.g(r0)
            java.lang.String r1 = "yyyyMMdd_HHmmss"
            boolean r2 = r5.equals(r1)
            java.lang.String r3 = "yyyy_MM_dd_HH_mm_ss"
            if (r2 == 0) goto L14
        L12:
            r5 = r3
            goto L2d
        L14:
            boolean r2 = r5.equals(r3)
            java.lang.String r3 = "ddMMyyyy_HHmmss"
            if (r2 == 0) goto L1d
            goto L12
        L1d:
            boolean r2 = r5.equals(r3)
            java.lang.String r3 = "dd_MM_yyyy_HH_mm_ss"
            if (r2 == 0) goto L26
            goto L12
        L26:
            boolean r2 = r5.equals(r3)
            if (r2 == 0) goto L2d
            r5 = r1
        L2d:
            n0.T r1 = n0.C0286o.f5642m
            r1.n(r0, r5)
            r4.I3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.riseupgames.proshot2.activities.CustomizeActivity.r3(android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s3(View view) {
        T.U1(getApplicationContext(), G1(), true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t3() {
        ScrollView scrollView = this.f4137G;
        ObjectAnimator.ofInt(scrollView, "scrollY", scrollView.getScrollY(), this.f4137G.getScrollY() + ((int) T.y(140.0f))).setDuration(C0286o.f5602W).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u3() {
        this.f4132B.getWindowVisibleDisplayFrame(new Rect());
        if (r1 - r0.bottom > this.f4132B.getRootView().getHeight() * 0.15d) {
            if (this.f4166j0) {
                return;
            }
            this.f4166j0 = true;
            this.f4149S.setHint("");
            new Handler().postDelayed(new Runnable() { // from class: o0.S
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5977a.t3();
                }
            }, 400L);
            return;
        }
        if (this.f4166j0) {
            this.f4166j0 = false;
            this.f4149S.setHint("[" + getResources().getString(R.string.none) + "]");
            this.f4149S.clearFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3(View view) {
        if (this.f4166j0) {
            P2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean w3(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0 || i2 != 66) {
            return false;
        }
        P2();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        int iE = C0286o.f5642m.e("STARTUP_MODE") + 1;
        if (iE > 4) {
            iE = 0;
        }
        C0286o.f5642m.l("STARTUP_MODE", iE);
        T.e2(view, getApplicationContext(), false, false);
        I3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0023 A[PHI: r2
  0x0023: PHI (r2v1 int) = (r2v0 int), (r2v3 int), (r2v4 int) binds: [B:3:0x000c, B:7:0x0014, B:11:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025 A[PHI: r4
  0x0025: PHI (r4v1 int) = (r4v0 int), (r4v2 int) binds: [B:5:0x0010, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void y3(android.view.View r6) {
        /*
            r5 = this;
            n0.T r0 = n0.C0286o.f5642m
            java.lang.String r1 = "USER_PREFS_JPEG_QUALITY"
            int r0 = r0.e(r1)
            r2 = 75
            r3 = 50
            if (r0 == r3) goto L23
            r4 = 90
            if (r0 == r2) goto L25
            r2 = 95
            if (r0 == r4) goto L23
            r4 = 99
            if (r0 == r2) goto L25
            r2 = 100
            if (r0 == r4) goto L23
            if (r0 == r2) goto L21
            goto L26
        L21:
            r0 = r3
            goto L26
        L23:
            r0 = r2
            goto L26
        L25:
            r0 = r4
        L26:
            n0.T r2 = n0.C0286o.f5642m
            r2.l(r1, r0)
            android.content.Context r0 = r5.getApplicationContext()
            r1 = 0
            q0.T.e2(r6, r0, r1, r1)
            r5.I3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.riseupgames.proshot2.activities.CustomizeActivity.y3(android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean z3(View view, MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (Q2()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.c, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        L.E(findViewById(R.id.topArea));
        L.E(findViewById(R.id.customizeItemsScrollView));
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, q.e, android.app.Activity
    protected void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R.layout.activity_customize_screen);
        D3();
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: o0.o
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i2) {
                this.f6044a.S2(i2);
            }
        });
        R2();
        this.f4137G.setVerticalScrollBarEnabled(false);
        L.O(findViewById(R.id.topArea), new D() { // from class: o0.q
            @Override // B.D
            public final B.Z a(View view, B.Z z2) {
                return this.f6052a.d3(view, z2);
            }
        });
        L.O(findViewById(R.id.customizeItemsScrollView), new D() { // from class: o0.C
            @Override // B.D
            public final B.Z a(View view, B.Z z2) {
                return this.f5915a.o3(view, z2);
            }
        });
        L.E(findViewById(R.id.topArea));
        L.E(findViewById(R.id.customizeItemsScrollView));
        this.f4151U.add(getResources().getString(R.string.startup));
        this.f4151U.add(getResources().getString(R.string.jpeg_compression));
        this.f4151U.add(getResources().getString(R.string.mirror_selfie));
        this.f4151U.add(getResources().getString(R.string.camera_sound));
        this.f4151U.add(getResources().getString(R.string.ui_sound));
        this.f4151U.add(getResources().getString(R.string.screen_tap));
        this.f4151U.add(getResources().getString(R.string.screen_long_press));
        this.f4167k0 = this.f4151U.size();
        this.f4151U.add(getResources().getString(R.string.anti_banding));
        this.f4151U.add(getResources().getString(R.string.low_power_mode));
        this.f4151U.add(getResources().getString(R.string.changelogLabel));
        this.f4152V.add(getResources().getString(R.string.startup_desc));
        this.f4152V.add(getResources().getString(R.string.jpeg_compression_desc));
        this.f4152V.add(getResources().getString(R.string.mirror_selfie_desc));
        this.f4152V.add(getResources().getString(R.string.camera_shutter_sound_desc));
        this.f4152V.add(getResources().getString(R.string.ui_sound_desc));
        this.f4152V.add(getResources().getString(R.string.screen_tap_desc));
        this.f4152V.add(getResources().getString(R.string.screen_long_press_desc));
        this.f4152V.add(getResources().getString(R.string.anti_banding_desc));
        this.f4152V.add(getResources().getString(R.string.low_power_mode_desc));
        this.f4152V.add(getResources().getString(R.string.changelogSettingDesc));
        this.f4153W.add(getResources().getDrawable(R.drawable.power_icon2, null));
        this.f4153W.add(getResources().getDrawable(R.drawable.compression2, null));
        this.f4153W.add(getResources().getDrawable(R.drawable.mirror_selfie2, null));
        this.f4153W.add(getResources().getDrawable(R.drawable.camera_icon, null));
        this.f4153W.add(getResources().getDrawable(R.drawable.sounds_on_icon, null));
        this.f4153W.add(getResources().getDrawable(R.drawable.tap_icon, null));
        this.f4153W.add(getResources().getDrawable(R.drawable.long_press_icon, null));
        this.f4153W.add(getResources().getDrawable(R.drawable.anti_banding, null));
        this.f4153W.add(getResources().getDrawable(R.drawable.low_power, null));
        this.f4153W.add(getResources().getDrawable(R.drawable.changelog_icon, null));
        this.f4154X.add(new String[]{getResources().getString(R.string.auto), getResources().getString(R.string.photo_mode), getResources().getString(R.string.video_mode), getResources().getString(R.string.light_painting), getResources().getString(R.string.timelapse_mode)});
        this.f4154X.add(new String[]{"50", "75", "90", "95", "99", "100"});
        this.f4154X.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.on)});
        this.f4154X.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.on), getResources().getString(R.string.vibrate)});
        this.f4154X.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.default_string), getResources().getString(R.string.vibrate)});
        this.f4154X.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.focus), "AE [•]", getResources().getString(R.string.camera_button), getResources().getString(R.string.display)});
        this.f4154X.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.focus), "AE [•]", getResources().getString(R.string.camera_button), getResources().getString(R.string.display)});
        this.f4154X.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.auto), "50Hz", "60Hz"});
        this.f4154X.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.on)});
        this.f4154X.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.on)});
        this.f4156Z.add(getResources().getString(R.string.auto));
        this.f4156Z.add(getResources().getString(R.string.default_string));
        this.f4156Z.add(getResources().getString(R.string.unprocessed));
        this.f4156Z.add(getResources().getString(R.string.voice));
        this.f4157a0.add(getResources().getString(R.string.off));
        this.f4157a0.add(getResources().getString(R.string.on));
        this.f4159c0.add(getResources().getString(R.string.off));
        this.f4159c0.add(getResources().getString(R.string.default_string));
        this.f4159c0.add(getResources().getString(R.string.record_video));
        this.f4159c0.add("AE-" + getResources().getString(R.string.lock));
        this.f4159c0.add(getResources().getString(R.string.display));
        this.f4159c0.add("EV");
        this.f4161e0.add(new String[]{getResources().getString(R.string.auto), "4" + getResources().getString(R.string.seconds_abbrev), "8" + getResources().getString(R.string.seconds_abbrev), "10" + getResources().getString(R.string.seconds_abbrev), "15" + getResources().getString(R.string.seconds_abbrev), "30" + getResources().getString(R.string.seconds_abbrev), "50" + getResources().getString(R.string.seconds_abbrev), "60" + getResources().getString(R.string.seconds_abbrev), "90" + getResources().getString(R.string.seconds_abbrev), "120" + getResources().getString(R.string.seconds_abbrev), "300" + getResources().getString(R.string.seconds_abbrev)});
        this.f4161e0.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.on)});
        this.f4161e0.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.on)});
        this.f4161e0.add(new String[]{getResources().getString(R.string.default_string), getResources().getString(R.string.auto), getResources().getString(R.string.smaller), getResources().getString(R.string.bigger)});
        this.f4163g0.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.on), getResources().getString(R.string.photo_mode_only), getResources().getString(R.string.video_mode_only), getResources().getString(R.string.raw_dng_off)});
        this.f4163g0.add(new String[]{getResources().getString(R.string.auto_switch), getResources().getString(R.string.manual_mode), getResources().getString(R.string.manual_safe_mode), getResources().getString(R.string.legacy_mode)});
        this.f4163g0.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.on)});
        this.f4163g0.add(new String[]{getResources().getString(R.string.off), getResources().getString(R.string.on)});
        this.f4132B.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: o0.F
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f5928a.u3();
            }
        });
        this.f4132B.setOnClickListener(new View.OnClickListener() { // from class: o0.G
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5932a.v3(view);
            }
        });
        this.f4149S.setOnKeyListener(new View.OnKeyListener() { // from class: o0.H
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return this.f5935a.w3(view, i2, keyEvent);
            }
        });
        this.f4155Y.add(new View.OnClickListener() { // from class: o0.I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5938a.x3(view);
            }
        });
        this.f4155Y.add(new View.OnClickListener() { // from class: o0.J
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5943a.y3(view);
            }
        });
        this.f4155Y.add(new View.OnClickListener() { // from class: o0.L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5957a.T2(view);
            }
        });
        this.f4155Y.add(new View.OnClickListener() { // from class: o0.M
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5962a.U2(view);
            }
        });
        this.f4155Y.add(new View.OnClickListener() { // from class: o0.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6082a.V2(view);
            }
        });
        this.f4155Y.add(new View.OnClickListener() { // from class: o0.K
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5946a.W2(view);
            }
        });
        this.f4155Y.add(new View.OnClickListener() { // from class: o0.U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5981a.X2(view);
            }
        });
        this.f4155Y.add(new View.OnClickListener() { // from class: o0.V
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5983a.Y2(view);
            }
        });
        this.f4155Y.add(new View.OnClickListener() { // from class: o0.W
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5986a.Z2(view);
            }
        });
        this.f4155Y.add(new View.OnClickListener() { // from class: o0.X
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5988a.a3(view);
            }
        });
        this.f4158b0.add(new View.OnClickListener() { // from class: o0.Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5990a.b3(view);
            }
        });
        this.f4158b0.add(new View.OnClickListener() { // from class: o0.Z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5992a.c3(view);
            }
        });
        this.f4160d0.add(new View.OnClickListener() { // from class: o0.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5995a.e3(view);
            }
        });
        this.f4160d0.add(new View.OnClickListener() { // from class: o0.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6048a.f3(view);
            }
        });
        this.f4162f0.add(new View.OnClickListener() { // from class: o0.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6055a.g3(view);
            }
        });
        this.f4162f0.add(new View.OnClickListener() { // from class: o0.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6058a.h3(view);
            }
        });
        this.f4162f0.add(new View.OnClickListener() { // from class: o0.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6062a.i3(view);
            }
        });
        this.f4162f0.add(new View.OnClickListener() { // from class: o0.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6065a.j3(view);
            }
        });
        this.f4164h0.add(new View.OnClickListener() { // from class: o0.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6069a.k3(view);
            }
        });
        this.f4164h0.add(new View.OnClickListener() { // from class: o0.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6072a.l3(view);
            }
        });
        this.f4164h0.add(new View.OnClickListener() { // from class: o0.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6076a.m3(view);
            }
        });
        this.f4164h0.add(new View.OnClickListener() { // from class: o0.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6079a.n3(view);
            }
        });
        this.f4136F.setOnClickListener(new View.OnClickListener() { // from class: o0.A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5909a.p3(view);
            }
        });
        this.f4147Q.setOnClickListener(new View.OnClickListener() { // from class: o0.B
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5912a.q3(view);
            }
        });
        this.f4150T.setOnClickListener(new View.OnClickListener() { // from class: o0.D
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5921a.r3(view);
            }
        });
        this.f4144N.setOnClickListener(new View.OnClickListener() { // from class: o0.E
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5925a.s3(view);
            }
        });
        this.f4136F.setText(" X " + getResources().getString(R.string.close).toUpperCase() + " ");
        TextView textView = this.f4136F;
        Context applicationContext = getApplicationContext();
        T.f fVar = T.f.UNSET_THEMED;
        T.L1(textView, applicationContext, fVar, false);
        TextView textView2 = this.f4136F;
        Typeface typeface = Typeface.MONOSPACE;
        textView2.setTypeface(typeface);
        this.f4132B.setBackgroundColor(C0286o.f5650q);
        T.L1(this.f4145O, getApplicationContext(), fVar, false);
        this.f4145O.setText("v" + T.b0(getApplicationContext()));
        this.f4145O.setTypeface(typeface);
        this.f4146P.setTextColor(this.f4165i0);
        O2();
        I3();
        H3();
    }
}
