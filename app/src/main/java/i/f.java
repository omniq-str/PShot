package I;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final b f251a;

    private static class a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final TextView f252a;

        /* renamed from: b, reason: collision with root package name */
        private final d f253b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f254c = true;

        a(TextView textView) {
            this.f252a = textView;
            this.f253b = new d(textView);
        }

        private InputFilter[] d(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f253b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f253b;
            return inputFilterArr2;
        }

        private SparseArray e(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i2 = 0; i2 < inputFilterArr.length; i2++) {
                InputFilter inputFilter = inputFilterArr[i2];
                if (inputFilter instanceof d) {
                    sparseArray.put(i2, inputFilter);
                }
            }
            return sparseArray;
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            SparseArray sparseArrayE = e(inputFilterArr);
            if (sparseArrayE.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayE.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArrayE.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod h(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void i() {
            this.f252a.setFilters(a(this.f252a.getFilters()));
        }

        private TransformationMethod k(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // I.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f254c ? f(inputFilterArr) : d(inputFilterArr);
        }

        @Override // I.f.b
        void b(boolean z2) {
            if (z2) {
                j();
            }
        }

        @Override // I.f.b
        void c(boolean z2) {
            this.f254c = z2;
            j();
            i();
        }

        void g(boolean z2) {
            this.f254c = z2;
        }

        void j() {
            this.f252a.setTransformationMethod(l(this.f252a.getTransformationMethod()));
        }

        TransformationMethod l(TransformationMethod transformationMethod) {
            return this.f254c ? k(transformationMethod) : h(transformationMethod);
        }
    }

    static class b {
        b() {
        }

        abstract InputFilter[] a(InputFilter[] inputFilterArr);

        abstract void b(boolean z2);

        abstract void c(boolean z2);
    }

    private static class c extends b {

        /* renamed from: a, reason: collision with root package name */
        private final a f255a;

        c(TextView textView) {
            this.f255a = new a(textView);
        }

        private boolean d() {
            return !androidx.emoji2.text.e.i();
        }

        @Override // I.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return d() ? inputFilterArr : this.f255a.a(inputFilterArr);
        }

        @Override // I.f.b
        void b(boolean z2) {
            if (d()) {
                return;
            }
            this.f255a.b(z2);
        }

        @Override // I.f.b
        void c(boolean z2) {
            if (d()) {
                this.f255a.g(z2);
            } else {
                this.f255a.c(z2);
            }
        }
    }

    public f(TextView textView, boolean z2) {
        A.e.g(textView, "textView cannot be null");
        if (z2) {
            this.f251a = new a(textView);
        } else {
            this.f251a = new c(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f251a.a(inputFilterArr);
    }

    public void b(boolean z2) {
        this.f251a.b(z2);
    }

    public void c(boolean z2) {
        this.f251a.c(z2);
    }
}
