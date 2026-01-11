package E;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes.dex */
public class d extends c {

    /* renamed from: m, reason: collision with root package name */
    protected int[] f205m;

    /* renamed from: n, reason: collision with root package name */
    protected int[] f206n;

    /* renamed from: o, reason: collision with root package name */
    private int f207o;

    /* renamed from: p, reason: collision with root package name */
    String[] f208p;

    public d(Context context, int i2, Cursor cursor, String[] strArr, int[] iArr, int i3) {
        super(context, i2, cursor, i3);
        this.f207o = -1;
        this.f206n = iArr;
        this.f208p = strArr;
        k(cursor, strArr);
    }

    private void k(Cursor cursor, String[] strArr) {
        if (cursor == null) {
            this.f205m = null;
            return;
        }
        int length = strArr.length;
        int[] iArr = this.f205m;
        if (iArr == null || iArr.length != length) {
            this.f205m = new int[length];
        }
        for (int i2 = 0; i2 < length; i2++) {
            this.f205m[i2] = cursor.getColumnIndexOrThrow(strArr[i2]);
        }
    }

    @Override // E.a, E.b.a
    public CharSequence a(Cursor cursor) {
        int i2 = this.f207o;
        return i2 > -1 ? cursor.getString(i2) : super.a(cursor);
    }

    @Override // E.a
    public void e(View view, Context context, Cursor cursor) {
        int[] iArr = this.f206n;
        int length = iArr.length;
        int[] iArr2 = this.f205m;
        for (int i2 = 0; i2 < length; i2++) {
            View viewFindViewById = view.findViewById(iArr[i2]);
            if (viewFindViewById != null) {
                String string = cursor.getString(iArr2[i2]);
                if (string == null) {
                    string = "";
                }
                if (viewFindViewById instanceof TextView) {
                    m((TextView) viewFindViewById, string);
                } else {
                    if (!(viewFindViewById instanceof ImageView)) {
                        throw new IllegalStateException(viewFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                    }
                    l((ImageView) viewFindViewById, string);
                }
            }
        }
    }

    @Override // E.a
    public Cursor j(Cursor cursor) {
        k(cursor, this.f208p);
        return super.j(cursor);
    }

    public void l(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    public void m(TextView textView, String str) {
        textView.setText(str);
    }
}
