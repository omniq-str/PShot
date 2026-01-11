package androidx.appcompat.app;

import B.L;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.M;
import androidx.core.widget.NestedScrollView;
import d.AbstractC0189a;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class AlertController {

    /* renamed from: A, reason: collision with root package name */
    NestedScrollView f1280A;

    /* renamed from: C, reason: collision with root package name */
    private Drawable f1282C;

    /* renamed from: D, reason: collision with root package name */
    private ImageView f1283D;

    /* renamed from: E, reason: collision with root package name */
    private TextView f1284E;

    /* renamed from: F, reason: collision with root package name */
    private TextView f1285F;

    /* renamed from: G, reason: collision with root package name */
    private View f1286G;

    /* renamed from: H, reason: collision with root package name */
    ListAdapter f1287H;

    /* renamed from: J, reason: collision with root package name */
    private int f1289J;

    /* renamed from: K, reason: collision with root package name */
    private int f1290K;

    /* renamed from: L, reason: collision with root package name */
    int f1291L;

    /* renamed from: M, reason: collision with root package name */
    int f1292M;

    /* renamed from: N, reason: collision with root package name */
    int f1293N;

    /* renamed from: O, reason: collision with root package name */
    int f1294O;

    /* renamed from: P, reason: collision with root package name */
    private boolean f1295P;

    /* renamed from: R, reason: collision with root package name */
    Handler f1297R;

    /* renamed from: a, reason: collision with root package name */
    private final Context f1299a;

    /* renamed from: b, reason: collision with root package name */
    final p f1300b;

    /* renamed from: c, reason: collision with root package name */
    private final Window f1301c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1302d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f1303e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f1304f;

    /* renamed from: g, reason: collision with root package name */
    ListView f1305g;

    /* renamed from: h, reason: collision with root package name */
    private View f1306h;

    /* renamed from: i, reason: collision with root package name */
    private int f1307i;

    /* renamed from: j, reason: collision with root package name */
    private int f1308j;

    /* renamed from: k, reason: collision with root package name */
    private int f1309k;

    /* renamed from: l, reason: collision with root package name */
    private int f1310l;

    /* renamed from: m, reason: collision with root package name */
    private int f1311m;

    /* renamed from: o, reason: collision with root package name */
    Button f1313o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f1314p;

    /* renamed from: q, reason: collision with root package name */
    Message f1315q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f1316r;

    /* renamed from: s, reason: collision with root package name */
    Button f1317s;

    /* renamed from: t, reason: collision with root package name */
    private CharSequence f1318t;

    /* renamed from: u, reason: collision with root package name */
    Message f1319u;

    /* renamed from: v, reason: collision with root package name */
    private Drawable f1320v;

    /* renamed from: w, reason: collision with root package name */
    Button f1321w;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f1322x;

    /* renamed from: y, reason: collision with root package name */
    Message f1323y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f1324z;

    /* renamed from: n, reason: collision with root package name */
    private boolean f1312n = false;

    /* renamed from: B, reason: collision with root package name */
    private int f1281B = 0;

    /* renamed from: I, reason: collision with root package name */
    int f1288I = -1;

    /* renamed from: Q, reason: collision with root package name */
    private int f1296Q = 0;

    /* renamed from: S, reason: collision with root package name */
    private final View.OnClickListener f1298S = new a();

    public static class RecycleListView extends ListView {

        /* renamed from: a, reason: collision with root package name */
        private final int f1325a;

        /* renamed from: b, reason: collision with root package name */
        private final int f1326b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.j.c2);
            this.f1326b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.j.d2, -1);
            this.f1325a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.j.e2, -1);
        }

        public void a(boolean z2, boolean z3) {
            if (z3 && z2) {
                return;
            }
            setPadding(getPaddingLeft(), z2 ? getPaddingTop() : this.f1325a, getPaddingRight(), z3 ? getPaddingBottom() : this.f1326b);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            Message messageObtain = (view != alertController.f1313o || (message3 = alertController.f1315q) == null) ? (view != alertController.f1317s || (message2 = alertController.f1319u) == null) ? (view != alertController.f1321w || (message = alertController.f1323y) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f1297R.obtainMessage(1, alertController2.f1300b).sendToTarget();
        }
    }

    public static class b {

        /* renamed from: A, reason: collision with root package name */
        public int f1328A;

        /* renamed from: B, reason: collision with root package name */
        public int f1329B;

        /* renamed from: C, reason: collision with root package name */
        public int f1330C;

        /* renamed from: D, reason: collision with root package name */
        public int f1331D;

        /* renamed from: F, reason: collision with root package name */
        public boolean[] f1333F;

        /* renamed from: G, reason: collision with root package name */
        public boolean f1334G;

        /* renamed from: H, reason: collision with root package name */
        public boolean f1335H;

        /* renamed from: J, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f1337J;

        /* renamed from: K, reason: collision with root package name */
        public Cursor f1338K;

        /* renamed from: L, reason: collision with root package name */
        public String f1339L;

        /* renamed from: M, reason: collision with root package name */
        public String f1340M;

        /* renamed from: N, reason: collision with root package name */
        public AdapterView.OnItemSelectedListener f1341N;

        /* renamed from: a, reason: collision with root package name */
        public final Context f1343a;

        /* renamed from: b, reason: collision with root package name */
        public final LayoutInflater f1344b;

        /* renamed from: d, reason: collision with root package name */
        public Drawable f1346d;

        /* renamed from: f, reason: collision with root package name */
        public CharSequence f1348f;

        /* renamed from: g, reason: collision with root package name */
        public View f1349g;

        /* renamed from: h, reason: collision with root package name */
        public CharSequence f1350h;

        /* renamed from: i, reason: collision with root package name */
        public CharSequence f1351i;

        /* renamed from: j, reason: collision with root package name */
        public Drawable f1352j;

        /* renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f1353k;

        /* renamed from: l, reason: collision with root package name */
        public CharSequence f1354l;

        /* renamed from: m, reason: collision with root package name */
        public Drawable f1355m;

        /* renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f1356n;

        /* renamed from: o, reason: collision with root package name */
        public CharSequence f1357o;

        /* renamed from: p, reason: collision with root package name */
        public Drawable f1358p;

        /* renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f1359q;

        /* renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f1361s;

        /* renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f1362t;

        /* renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f1363u;

        /* renamed from: v, reason: collision with root package name */
        public CharSequence[] f1364v;

        /* renamed from: w, reason: collision with root package name */
        public ListAdapter f1365w;

        /* renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f1366x;

        /* renamed from: y, reason: collision with root package name */
        public int f1367y;

        /* renamed from: z, reason: collision with root package name */
        public View f1368z;

        /* renamed from: c, reason: collision with root package name */
        public int f1345c = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f1347e = 0;

        /* renamed from: E, reason: collision with root package name */
        public boolean f1332E = false;

        /* renamed from: I, reason: collision with root package name */
        public int f1336I = -1;

        /* renamed from: O, reason: collision with root package name */
        public boolean f1342O = true;

        /* renamed from: r, reason: collision with root package name */
        public boolean f1360r = true;

        class a extends ArrayAdapter {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f1369a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i2, int i3, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i2, i3, charSequenceArr);
                this.f1369a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i2, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i2, view, viewGroup);
                boolean[] zArr = b.this.f1333F;
                if (zArr != null && zArr[i2]) {
                    this.f1369a.setItemChecked(i2, true);
                }
                return view2;
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        class C0020b extends CursorAdapter {

            /* renamed from: a, reason: collision with root package name */
            private final int f1371a;

            /* renamed from: b, reason: collision with root package name */
            private final int f1372b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ RecycleListView f1373c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ AlertController f1374d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0020b(Context context, Cursor cursor, boolean z2, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z2);
                this.f1373c = recycleListView;
                this.f1374d = alertController;
                Cursor cursor2 = getCursor();
                this.f1371a = cursor2.getColumnIndexOrThrow(b.this.f1339L);
                this.f1372b = cursor2.getColumnIndexOrThrow(b.this.f1340M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f1371a));
                this.f1373c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f1372b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f1344b.inflate(this.f1374d.f1292M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ AlertController f1376a;

            c(AlertController alertController) {
                this.f1376a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
                b.this.f1366x.onClick(this.f1376a.f1300b, i2);
                if (b.this.f1335H) {
                    return;
                }
                this.f1376a.f1300b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f1378a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AlertController f1379b;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f1378a = recycleListView;
                this.f1379b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
                boolean[] zArr = b.this.f1333F;
                if (zArr != null) {
                    zArr[i2] = this.f1378a.isItemChecked(i2);
                }
                b.this.f1337J.onClick(this.f1379b.f1300b, i2, this.f1378a.isItemChecked(i2));
            }
        }

        public b(Context context) {
            this.f1343a = context;
            this.f1344b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            ListAdapter dVar;
            RecycleListView recycleListView = (RecycleListView) this.f1344b.inflate(alertController.f1291L, (ViewGroup) null);
            if (this.f1334G) {
                dVar = this.f1338K == null ? new a(this.f1343a, alertController.f1292M, R.id.text1, this.f1364v, recycleListView) : new C0020b(this.f1343a, this.f1338K, false, recycleListView, alertController);
            } else {
                int i2 = this.f1335H ? alertController.f1293N : alertController.f1294O;
                if (this.f1338K != null) {
                    dVar = new SimpleCursorAdapter(this.f1343a, i2, this.f1338K, new String[]{this.f1339L}, new int[]{R.id.text1});
                } else {
                    dVar = this.f1365w;
                    if (dVar == null) {
                        dVar = new d(this.f1343a, i2, R.id.text1, this.f1364v);
                    }
                }
            }
            alertController.f1287H = dVar;
            alertController.f1288I = this.f1336I;
            if (this.f1366x != null) {
                recycleListView.setOnItemClickListener(new c(alertController));
            } else if (this.f1337J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1341N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.f1335H) {
                recycleListView.setChoiceMode(1);
            } else if (this.f1334G) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f1305g = recycleListView;
        }

        public void a(AlertController alertController) {
            View view = this.f1349g;
            if (view != null) {
                alertController.k(view);
            } else {
                CharSequence charSequence = this.f1348f;
                if (charSequence != null) {
                    alertController.p(charSequence);
                }
                Drawable drawable = this.f1346d;
                if (drawable != null) {
                    alertController.m(drawable);
                }
                int i2 = this.f1345c;
                if (i2 != 0) {
                    alertController.l(i2);
                }
                int i3 = this.f1347e;
                if (i3 != 0) {
                    alertController.l(alertController.c(i3));
                }
            }
            CharSequence charSequence2 = this.f1350h;
            if (charSequence2 != null) {
                alertController.n(charSequence2);
            }
            CharSequence charSequence3 = this.f1351i;
            if (charSequence3 != null || this.f1352j != null) {
                alertController.j(-1, charSequence3, this.f1353k, null, this.f1352j);
            }
            CharSequence charSequence4 = this.f1354l;
            if (charSequence4 != null || this.f1355m != null) {
                alertController.j(-2, charSequence4, this.f1356n, null, this.f1355m);
            }
            CharSequence charSequence5 = this.f1357o;
            if (charSequence5 != null || this.f1358p != null) {
                alertController.j(-3, charSequence5, this.f1359q, null, this.f1358p);
            }
            if (this.f1364v != null || this.f1338K != null || this.f1365w != null) {
                b(alertController);
            }
            View view2 = this.f1368z;
            if (view2 != null) {
                if (this.f1332E) {
                    alertController.s(view2, this.f1328A, this.f1329B, this.f1330C, this.f1331D);
                    return;
                } else {
                    alertController.r(view2);
                    return;
                }
            }
            int i4 = this.f1367y;
            if (i4 != 0) {
                alertController.q(i4);
            }
        }
    }

    private static final class c extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference f1381a;

        public c(DialogInterface dialogInterface) {
            this.f1381a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == -3 || i2 == -2 || i2 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f1381a.get(), message.what);
            } else {
                if (i2 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class d extends ArrayAdapter {
        public d(Context context, int i2, int i3, CharSequence[] charSequenceArr) {
            super(context, i2, i3, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i2) {
            return i2;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, p pVar, Window window) {
        this.f1299a = context;
        this.f1300b = pVar;
        this.f1301c = window;
        this.f1297R = new c(pVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, d.j.f4613F, AbstractC0189a.f4466k, 0);
        this.f1289J = typedArrayObtainStyledAttributes.getResourceId(d.j.f4615G, 0);
        this.f1290K = typedArrayObtainStyledAttributes.getResourceId(d.j.f4619I, 0);
        this.f1291L = typedArrayObtainStyledAttributes.getResourceId(d.j.f4623K, 0);
        this.f1292M = typedArrayObtainStyledAttributes.getResourceId(d.j.f4625L, 0);
        this.f1293N = typedArrayObtainStyledAttributes.getResourceId(d.j.f4629N, 0);
        this.f1294O = typedArrayObtainStyledAttributes.getResourceId(d.j.f4621J, 0);
        this.f1295P = typedArrayObtainStyledAttributes.getBoolean(d.j.f4627M, true);
        this.f1302d = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.j.f4617H, 0);
        typedArrayObtainStyledAttributes.recycle();
        pVar.h(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    private ViewGroup h(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int i() {
        int i2 = this.f1290K;
        return (i2 != 0 && this.f1296Q == 1) ? i2 : this.f1289J;
    }

    private void o(ViewGroup viewGroup, View view, int i2, int i3) {
        View viewFindViewById = this.f1301c.findViewById(d.f.f4565t);
        View viewFindViewById2 = this.f1301c.findViewById(d.f.f4564s);
        L.P(view, i2, i3);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void t(ViewGroup viewGroup) {
        int i2;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f1313o = button;
        button.setOnClickListener(this.f1298S);
        if (TextUtils.isEmpty(this.f1314p) && this.f1316r == null) {
            this.f1313o.setVisibility(8);
            i2 = 0;
        } else {
            this.f1313o.setText(this.f1314p);
            Drawable drawable = this.f1316r;
            if (drawable != null) {
                int i3 = this.f1302d;
                drawable.setBounds(0, 0, i3, i3);
                this.f1313o.setCompoundDrawables(this.f1316r, null, null, null);
            }
            this.f1313o.setVisibility(0);
            i2 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f1317s = button2;
        button2.setOnClickListener(this.f1298S);
        if (TextUtils.isEmpty(this.f1318t) && this.f1320v == null) {
            this.f1317s.setVisibility(8);
        } else {
            this.f1317s.setText(this.f1318t);
            Drawable drawable2 = this.f1320v;
            if (drawable2 != null) {
                int i4 = this.f1302d;
                drawable2.setBounds(0, 0, i4, i4);
                this.f1317s.setCompoundDrawables(this.f1320v, null, null, null);
            }
            this.f1317s.setVisibility(0);
            i2 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f1321w = button3;
        button3.setOnClickListener(this.f1298S);
        if (TextUtils.isEmpty(this.f1322x) && this.f1324z == null) {
            this.f1321w.setVisibility(8);
        } else {
            this.f1321w.setText(this.f1322x);
            Drawable drawable3 = this.f1324z;
            if (drawable3 != null) {
                int i5 = this.f1302d;
                drawable3.setBounds(0, 0, i5, i5);
                this.f1321w.setCompoundDrawables(this.f1324z, null, null, null);
            }
            this.f1321w.setVisibility(0);
            i2 |= 4;
        }
        if (y(this.f1299a)) {
            if (i2 == 1) {
                b(this.f1313o);
            } else if (i2 == 2) {
                b(this.f1317s);
            } else if (i2 == 4) {
                b(this.f1321w);
            }
        }
        if (i2 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f1301c.findViewById(d.f.f4566u);
        this.f1280A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f1280A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f1285F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f1304f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f1280A.removeView(this.f1285F);
        if (this.f1305g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f1280A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f1280A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f1305g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void v(ViewGroup viewGroup) {
        View viewInflate = this.f1306h;
        if (viewInflate == null) {
            viewInflate = this.f1307i != 0 ? LayoutInflater.from(this.f1299a).inflate(this.f1307i, viewGroup, false) : null;
        }
        boolean z2 = viewInflate != null;
        if (!z2 || !a(viewInflate)) {
            this.f1301c.setFlags(131072, 131072);
        }
        if (!z2) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f1301c.findViewById(d.f.f4559n);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f1312n) {
            frameLayout.setPadding(this.f1308j, this.f1309k, this.f1310l, this.f1311m);
        }
        if (this.f1305g != null) {
            ((LinearLayout.LayoutParams) ((M.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void w(ViewGroup viewGroup) {
        if (this.f1286G != null) {
            viewGroup.addView(this.f1286G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f1301c.findViewById(d.f.f4544D).setVisibility(8);
            return;
        }
        this.f1283D = (ImageView) this.f1301c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f1303e) || !this.f1295P) {
            this.f1301c.findViewById(d.f.f4544D).setVisibility(8);
            this.f1283D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f1301c.findViewById(d.f.f4555j);
        this.f1284E = textView;
        textView.setText(this.f1303e);
        int i2 = this.f1281B;
        if (i2 != 0) {
            this.f1283D.setImageResource(i2);
            return;
        }
        Drawable drawable = this.f1282C;
        if (drawable != null) {
            this.f1283D.setImageDrawable(drawable);
        } else {
            this.f1284E.setPadding(this.f1283D.getPaddingLeft(), this.f1283D.getPaddingTop(), this.f1283D.getPaddingRight(), this.f1283D.getPaddingBottom());
            this.f1283D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f1301c.findViewById(d.f.f4563r);
        int i2 = d.f.f4545E;
        View viewFindViewById4 = viewFindViewById3.findViewById(i2);
        int i3 = d.f.f4558m;
        View viewFindViewById5 = viewFindViewById3.findViewById(i3);
        int i4 = d.f.f4556k;
        View viewFindViewById6 = viewFindViewById3.findViewById(i4);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(d.f.f4560o);
        v(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(i2);
        View viewFindViewById8 = viewGroup.findViewById(i3);
        View viewFindViewById9 = viewGroup.findViewById(i4);
        ViewGroup viewGroupH = h(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupH2 = h(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupH3 = h(viewFindViewById9, viewFindViewById6);
        u(viewGroupH2);
        t(viewGroupH3);
        w(viewGroupH);
        boolean z2 = viewGroup.getVisibility() != 8;
        boolean z3 = (viewGroupH == null || viewGroupH.getVisibility() == 8) ? 0 : 1;
        boolean z4 = (viewGroupH3 == null || viewGroupH3.getVisibility() == 8) ? false : true;
        if (!z4 && viewGroupH2 != null && (viewFindViewById2 = viewGroupH2.findViewById(d.f.f4571z)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z3 != 0) {
            NestedScrollView nestedScrollView = this.f1280A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f1304f == null && this.f1305g == null) ? null : viewGroupH.findViewById(d.f.f4543C);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupH2 != null && (viewFindViewById = viewGroupH2.findViewById(d.f.f4541A)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f1305g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z3, z4);
        }
        if (!z2) {
            View view = this.f1305g;
            if (view == null) {
                view = this.f1280A;
            }
            if (view != null) {
                o(viewGroupH2, view, z3 | (z4 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f1305g;
        if (listView2 == null || (listAdapter = this.f1287H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i5 = this.f1288I;
        if (i5 > -1) {
            listView2.setItemChecked(i5, true);
            listView2.setSelection(i5);
        }
    }

    private static boolean y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC0189a.f4465j, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i2) {
        TypedValue typedValue = new TypedValue();
        this.f1299a.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f1305g;
    }

    public void e() {
        this.f1300b.setContentView(i());
        x();
    }

    public boolean f(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1280A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public boolean g(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1280A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public void j(int i2, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f1297R.obtainMessage(i2, onClickListener);
        }
        if (i2 == -3) {
            this.f1322x = charSequence;
            this.f1323y = message;
            this.f1324z = drawable;
        } else if (i2 == -2) {
            this.f1318t = charSequence;
            this.f1319u = message;
            this.f1320v = drawable;
        } else {
            if (i2 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f1314p = charSequence;
            this.f1315q = message;
            this.f1316r = drawable;
        }
    }

    public void k(View view) {
        this.f1286G = view;
    }

    public void l(int i2) {
        this.f1282C = null;
        this.f1281B = i2;
        ImageView imageView = this.f1283D;
        if (imageView != null) {
            if (i2 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f1283D.setImageResource(this.f1281B);
            }
        }
    }

    public void m(Drawable drawable) {
        this.f1282C = drawable;
        this.f1281B = 0;
        ImageView imageView = this.f1283D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f1283D.setImageDrawable(drawable);
            }
        }
    }

    public void n(CharSequence charSequence) {
        this.f1304f = charSequence;
        TextView textView = this.f1285F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void p(CharSequence charSequence) {
        this.f1303e = charSequence;
        TextView textView = this.f1284E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(int i2) {
        this.f1306h = null;
        this.f1307i = i2;
        this.f1312n = false;
    }

    public void r(View view) {
        this.f1306h = view;
        this.f1307i = 0;
        this.f1312n = false;
    }

    public void s(View view, int i2, int i3, int i4, int i5) {
        this.f1306h = view;
        this.f1307i = 0;
        this.f1312n = true;
        this.f1308j = i2;
        this.f1309k = i3;
        this.f1310l = i4;
        this.f1311m = i5;
    }
}
