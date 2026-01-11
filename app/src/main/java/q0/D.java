package q0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.riseupgames.proshot2.R;
import java.util.ArrayList;
import n0.C0286o;
import q0.T;

/* loaded from: classes.dex */
public class D extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    private LayoutInflater f6880a;

    /* renamed from: b, reason: collision with root package name */
    private int f6881b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList f6882c;

    /* renamed from: d, reason: collision with root package name */
    public int f6883d;

    /* renamed from: e, reason: collision with root package name */
    private Context f6884e;

    /* renamed from: f, reason: collision with root package name */
    private String f6885f = "longItemScalerSet";

    /* renamed from: g, reason: collision with root package name */
    private float f6886g = 0.925f;

    /* renamed from: h, reason: collision with root package name */
    private float f6887h = 0.85f;

    /* renamed from: i, reason: collision with root package name */
    boolean f6888i = false;

    /* renamed from: j, reason: collision with root package name */
    float f6889j = 0.0f;

    public D(Context context, int i2, ArrayList arrayList) {
        this.f6884e = context;
        this.f6880a = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f6881b = i2;
        this.f6882c = arrayList;
    }

    public View a(View view, int i2) {
        if (this.f6882c.get(i2) == null) {
            return view;
        }
        String str = (String) this.f6882c.get(i2);
        TextView textView = (TextView) view.findViewById(R.id.rightBarExpandedListItemText);
        textView.setMaxLines(1);
        textView.setText(str);
        textView.setTypeface(C0286o.s1);
        if (!this.f6888i) {
            this.f6888i = true;
            this.f6889j = T.D(textView.getTextSize(), this.f6884e);
        }
        if (str.length() > 6) {
            textView.setTextSize(this.f6889j * this.f6887h);
            textView.setTag(Float.valueOf(this.f6887h));
        } else if (str.length() > 5) {
            textView.setTextSize(this.f6889j * this.f6886g);
            textView.setTag(this.f6885f);
        } else if (str.length() <= 6) {
            textView.setTag("");
            textView.setTextSize(this.f6889j);
        }
        return view;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f6882c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        if (i2 >= this.f6882c.size()) {
            i2 = 0;
        }
        return this.f6882c.get(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f6880a.inflate(this.f6881b, viewGroup, false);
        }
        if (i2 == this.f6883d) {
            T.L1(view, this.f6884e, T.f.SET, !view.isAttachedToWindow());
        } else {
            T.L1(view, this.f6884e, T.f.UNSET, false);
        }
        view.setSoundEffectsEnabled(false);
        return a(view, i2);
    }
}
