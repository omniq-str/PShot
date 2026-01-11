package n0;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.riseupgames.proshot2.R;
import java.util.ArrayList;
import n0.C0286o;

/* renamed from: n0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0288q extends androidx.viewpager.widget.a {

    /* renamed from: c, reason: collision with root package name */
    private Context f5710c;

    /* renamed from: d, reason: collision with root package name */
    ArrayList f5711d;

    public C0288q(Context context, ArrayList arrayList) {
        this.f5710c = context;
        this.f5711d = arrayList;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup viewGroup, int i2, Object obj) {
        viewGroup.removeView((LinearLayout) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int d() {
        return this.f5711d.size();
    }

    @Override // androidx.viewpager.widget.a
    public Object g(ViewGroup viewGroup, int i2) {
        View viewInflate = LayoutInflater.from(this.f5710c).inflate(R.layout.onboard_item, viewGroup, false);
        C0287p c0287p = (C0287p) this.f5711d.get(i2);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.onBoardingImageView);
        AnimationDrawable animationDrawable = new AnimationDrawable();
        for (int i3 = 0; i3 < c0287p.c().length; i3++) {
            if (C0286o.f5649p0 == C0286o.d.HIGH) {
                animationDrawable.addFrame(this.f5710c.getDrawable(c0287p.c()[i3]), c0287p.d()[i3]);
            } else {
                animationDrawable.addFrame(q0.T.R0(this.f5710c.getResources(), c0287p.c()[i3], 300, 300), c0287p.d()[i3]);
            }
        }
        c0287p.f(animationDrawable);
        imageView.setImageDrawable(c0287p.a());
        c0287p.a().setOneShot(false);
        if (i2 == 0) {
            c0287p.a().start();
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.onBoardingItemHeader);
        textView.setText(c0287p.e());
        textView.setTypeface(Typeface.MONOSPACE);
        ((TextView) viewInflate.findViewById(R.id.onBoardingItemDesc)).setText(c0287p.b());
        viewGroup.addView(viewInflate);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.a
    public boolean h(View view, Object obj) {
        return view == obj;
    }
}
