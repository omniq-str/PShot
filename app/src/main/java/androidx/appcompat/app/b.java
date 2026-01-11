package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
import d.AbstractC0189a;

/* loaded from: classes.dex */
public class b extends p implements DialogInterface {

    /* renamed from: f, reason: collision with root package name */
    final AlertController f1383f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final AlertController.b f1384a;

        /* renamed from: b, reason: collision with root package name */
        private final int f1385b;

        public a(Context context) {
            this(context, b.j(context, 0));
        }

        public b a() {
            b bVar = new b(this.f1384a.f1343a, this.f1385b);
            this.f1384a.a(bVar.f1383f);
            bVar.setCancelable(this.f1384a.f1360r);
            if (this.f1384a.f1360r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f1384a.f1361s);
            bVar.setOnDismissListener(this.f1384a.f1362t);
            DialogInterface.OnKeyListener onKeyListener = this.f1384a.f1363u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public Context b() {
            return this.f1384a.f1343a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1384a;
            bVar.f1365w = listAdapter;
            bVar.f1366x = onClickListener;
            return this;
        }

        public a d(View view) {
            this.f1384a.f1349g = view;
            return this;
        }

        public a e(Drawable drawable) {
            this.f1384a.f1346d = drawable;
            return this;
        }

        public a f(DialogInterface.OnKeyListener onKeyListener) {
            this.f1384a.f1363u = onKeyListener;
            return this;
        }

        public a g(ListAdapter listAdapter, int i2, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f1384a;
            bVar.f1365w = listAdapter;
            bVar.f1366x = onClickListener;
            bVar.f1336I = i2;
            bVar.f1335H = true;
            return this;
        }

        public a h(CharSequence charSequence) {
            this.f1384a.f1348f = charSequence;
            return this;
        }

        public a(Context context, int i2) {
            this.f1384a = new AlertController.b(new ContextThemeWrapper(context, b.j(context, i2)));
            this.f1385b = i2;
        }
    }

    protected b(Context context, int i2) {
        super(context, j(context, i2));
        this.f1383f = new AlertController(getContext(), this, getWindow());
    }

    static int j(Context context, int i2) {
        if (((i2 >>> 24) & 255) >= 1) {
            return i2;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC0189a.f4467l, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView i() {
        return this.f1383f.d();
    }

    @Override // androidx.appcompat.app.p, androidx.activity.k, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1383f.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (this.f1383f.f(i2, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (this.f1383f.g(i2, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i2, keyEvent);
    }

    @Override // androidx.appcompat.app.p, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f1383f.p(charSequence);
    }
}
