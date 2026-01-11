package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    e f1733a;

    /* renamed from: b, reason: collision with root package name */
    private int f1734b = -1;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1735c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f1736d;

    /* renamed from: e, reason: collision with root package name */
    private final LayoutInflater f1737e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1738f;

    public d(e eVar, LayoutInflater layoutInflater, boolean z2, int i2) {
        this.f1736d = z2;
        this.f1737e = layoutInflater;
        this.f1733a = eVar;
        this.f1738f = i2;
        a();
    }

    void a() {
        g gVarV = this.f1733a.v();
        if (gVarV != null) {
            ArrayList arrayListZ = this.f1733a.z();
            int size = arrayListZ.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((g) arrayListZ.get(i2)) == gVarV) {
                    this.f1734b = i2;
                    return;
                }
            }
        }
        this.f1734b = -1;
    }

    public e b() {
        return this.f1733a;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public g getItem(int i2) {
        ArrayList arrayListZ = this.f1736d ? this.f1733a.z() : this.f1733a.E();
        int i3 = this.f1734b;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return (g) arrayListZ.get(i2);
    }

    public void d(boolean z2) {
        this.f1735c = z2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f1734b < 0 ? (this.f1736d ? this.f1733a.z() : this.f1733a.E()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f1737e.inflate(this.f1738f, viewGroup, false);
        }
        int groupId = getItem(i2).getGroupId();
        int i3 = i2 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f1733a.G() && groupId != (i3 >= 0 ? getItem(i3).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.f1735c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i2), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
