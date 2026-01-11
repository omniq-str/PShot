package B;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import android.view.View;

/* loaded from: classes.dex */
public class H {

    /* renamed from: a, reason: collision with root package name */
    private final d f7a;

    private static class b implements d {

        /* renamed from: a, reason: collision with root package name */
        private final ScrollFeedbackProvider f8a;

        b(View view) {
            this.f8a = ScrollFeedbackProvider.createProvider(view);
        }

        @Override // B.H.d
        public void a(int i2, int i3, int i4, boolean z2) {
            this.f8a.onScrollLimit(i2, i3, i4, z2);
        }

        @Override // B.H.d
        public void b(int i2, int i3, int i4, int i5) {
            this.f8a.onScrollProgress(i2, i3, i4, i5);
        }
    }

    private static class c implements d {
        private c() {
        }

        @Override // B.H.d
        public void a(int i2, int i3, int i4, boolean z2) {
        }

        @Override // B.H.d
        public void b(int i2, int i3, int i4, int i5) {
        }
    }

    private interface d {
        void a(int i2, int i3, int i4, boolean z2);

        void b(int i2, int i3, int i4, int i5);
    }

    private H(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f7a = new b(view);
        } else {
            this.f7a = new c();
        }
    }

    public static H a(View view) {
        return new H(view);
    }

    public void b(int i2, int i3, int i4, boolean z2) {
        this.f7a.a(i2, i3, i4, z2);
    }

    public void c(int i2, int i3, int i4, int i5) {
        this.f7a.b(i2, i3, i4, i5);
    }
}
