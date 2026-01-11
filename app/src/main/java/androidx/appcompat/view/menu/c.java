package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c implements j, AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    Context f1722a;

    /* renamed from: b, reason: collision with root package name */
    LayoutInflater f1723b;

    /* renamed from: c, reason: collision with root package name */
    e f1724c;

    /* renamed from: d, reason: collision with root package name */
    ExpandedMenuView f1725d;

    /* renamed from: e, reason: collision with root package name */
    int f1726e;

    /* renamed from: f, reason: collision with root package name */
    int f1727f;

    /* renamed from: g, reason: collision with root package name */
    int f1728g;

    /* renamed from: h, reason: collision with root package name */
    private j.a f1729h;

    /* renamed from: i, reason: collision with root package name */
    a f1730i;

    private class a extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        private int f1731a = -1;

        public a() {
            a();
        }

        void a() {
            g gVarV = c.this.f1724c.v();
            if (gVarV != null) {
                ArrayList arrayListZ = c.this.f1724c.z();
                int size = arrayListZ.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (((g) arrayListZ.get(i2)) == gVarV) {
                        this.f1731a = i2;
                        return;
                    }
                }
            }
            this.f1731a = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i2) {
            ArrayList arrayListZ = c.this.f1724c.z();
            int i3 = i2 + c.this.f1726e;
            int i4 = this.f1731a;
            if (i4 >= 0 && i3 >= i4) {
                i3++;
            }
            return (g) arrayListZ.get(i3);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f1724c.z().size() - c.this.f1726e;
            return this.f1731a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i2) {
            return i2;
        }

        @Override // android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f1723b.inflate(cVar.f1728g, viewGroup, false);
            }
            ((k.a) view).d(getItem(i2), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(Context context, int i2) {
        this(i2, 0);
        this.f1722a = context;
        this.f1723b = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z2) {
        j.a aVar = this.f1729h;
        if (aVar != null) {
            aVar.a(eVar, z2);
        }
    }

    public ListAdapter b() {
        if (this.f1730i == null) {
            this.f1730i = new a();
        }
        return this.f1730i;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void d(Context context, e eVar) {
        if (this.f1727f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f1727f);
            this.f1722a = contextThemeWrapper;
            this.f1723b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f1722a != null) {
            this.f1722a = context;
            if (this.f1723b == null) {
                this.f1723b = LayoutInflater.from(context);
            }
        }
        this.f1724c = eVar;
        a aVar = this.f1730i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(e eVar, g gVar) {
        return false;
    }

    public k f(ViewGroup viewGroup) {
        if (this.f1725d == null) {
            this.f1725d = (ExpandedMenuView) this.f1723b.inflate(d.g.f4578g, viewGroup, false);
            if (this.f1730i == null) {
                this.f1730i = new a();
            }
            this.f1725d.setAdapter((ListAdapter) this.f1730i);
            this.f1725d.setOnItemClickListener(this);
        }
        return this.f1725d;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.f1729h = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).d(null);
        j.a aVar = this.f1729h;
        if (aVar == null) {
            return true;
        }
        aVar.b(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(boolean z2) {
        a aVar = this.f1730i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        this.f1724c.N(this.f1730i.getItem(i2), this, 0);
    }

    public c(int i2, int i3) {
        this.f1728g = i2;
        this.f1727f = i3;
    }
}
