package C;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    private final int f128a;

    /* renamed from: b, reason: collision with root package name */
    private final h f129b;

    /* renamed from: c, reason: collision with root package name */
    private final int f130c;

    public a(int i2, h hVar, int i3) {
        this.f128a = i2;
        this.f129b = hVar;
        this.f130c = i3;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f128a);
        this.f129b.P(this.f130c, bundle);
    }
}
