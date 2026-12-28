package m0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final m0.f.b f28771a;

    private static class a extends m0.f.b {

        /* renamed from: a, reason: collision with root package name */
        private final android.widget.TextView f28772a;

        /* renamed from: b, reason: collision with root package name */
        private final m0.d f28773b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f28774c = true;

        a(android.widget.TextView textView) {
            this.f28772a = textView;
            this.f28773b = new m0.d(textView);
        }

        private android.text.InputFilter[] f(android.text.InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (android.text.InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f28773b) {
                    return inputFilterArr;
                }
            }
            android.text.InputFilter[] inputFilterArr2 = new android.text.InputFilter[inputFilterArr.length + 1];
            java.lang.System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f28773b;
            return inputFilterArr2;
        }

        private android.util.SparseArray g(android.text.InputFilter[] inputFilterArr) {
            android.util.SparseArray sparseArray = new android.util.SparseArray(1);
            for (int i9 = 0; i9 < inputFilterArr.length; i9++) {
                android.text.InputFilter inputFilter = inputFilterArr[i9];
                if (inputFilter instanceof m0.d) {
                    sparseArray.put(i9, inputFilter);
                }
            }
            return sparseArray;
        }

        private android.text.InputFilter[] h(android.text.InputFilter[] inputFilterArr) {
            android.util.SparseArray g9 = g(inputFilterArr);
            if (g9.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            android.text.InputFilter[] inputFilterArr2 = new android.text.InputFilter[inputFilterArr.length - g9.size()];
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                if (g9.indexOfKey(i10) < 0) {
                    inputFilterArr2[i9] = inputFilterArr[i10];
                    i9++;
                }
            }
            return inputFilterArr2;
        }

        private android.text.method.TransformationMethod j(android.text.method.TransformationMethod transformationMethod) {
            return transformationMethod instanceof m0.h ? ((m0.h) transformationMethod).a() : transformationMethod;
        }

        private void k() {
            this.f28772a.setFilters(a(this.f28772a.getFilters()));
        }

        private android.text.method.TransformationMethod m(android.text.method.TransformationMethod transformationMethod) {
            return transformationMethod instanceof m0.h ? transformationMethod : transformationMethod instanceof android.text.method.PasswordTransformationMethod ? transformationMethod : new m0.h(transformationMethod);
        }

        @Override // m0.f.b
        android.text.InputFilter[] a(android.text.InputFilter[] inputFilterArr) {
            return !this.f28774c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // m0.f.b
        public boolean b() {
            return this.f28774c;
        }

        @Override // m0.f.b
        void c(boolean z9) {
            if (z9) {
                l();
            }
        }

        @Override // m0.f.b
        void d(boolean z9) {
            this.f28774c = z9;
            l();
            k();
        }

        @Override // m0.f.b
        android.text.method.TransformationMethod e(android.text.method.TransformationMethod transformationMethod) {
            return this.f28774c ? m(transformationMethod) : j(transformationMethod);
        }

        void i(boolean z9) {
            this.f28774c = z9;
        }

        void l() {
            this.f28772a.setTransformationMethod(e(this.f28772a.getTransformationMethod()));
        }
    }

    static class b {
        b() {
        }

        abstract android.text.InputFilter[] a(android.text.InputFilter[] inputFilterArr);

        public abstract boolean b();

        abstract void c(boolean z9);

        abstract void d(boolean z9);

        abstract android.text.method.TransformationMethod e(android.text.method.TransformationMethod transformationMethod);
    }

    private static class c extends m0.f.b {

        /* renamed from: a, reason: collision with root package name */
        private final m0.f.a f28775a;

        c(android.widget.TextView textView) {
            this.f28775a = new m0.f.a(textView);
        }

        private boolean f() {
            return !androidx.emoji2.text.f.i();
        }

        @Override // m0.f.b
        android.text.InputFilter[] a(android.text.InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.f28775a.a(inputFilterArr);
        }

        @Override // m0.f.b
        public boolean b() {
            return this.f28775a.b();
        }

        @Override // m0.f.b
        void c(boolean z9) {
            if (f()) {
                return;
            }
            this.f28775a.c(z9);
        }

        @Override // m0.f.b
        void d(boolean z9) {
            if (f()) {
                this.f28775a.i(z9);
            } else {
                this.f28775a.d(z9);
            }
        }

        @Override // m0.f.b
        android.text.method.TransformationMethod e(android.text.method.TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.f28775a.e(transformationMethod);
        }
    }

    public f(android.widget.TextView textView, boolean z9) {
        V.g.h(textView, "textView cannot be null");
        if (z9) {
            this.f28771a = new m0.f.a(textView);
        } else {
            this.f28771a = new m0.f.c(textView);
        }
    }

    public android.text.InputFilter[] a(android.text.InputFilter[] inputFilterArr) {
        return this.f28771a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f28771a.b();
    }

    public void c(boolean z9) {
        this.f28771a.c(z9);
    }

    public void d(boolean z9) {
        this.f28771a.d(z9);
    }

    public android.text.method.TransformationMethod e(android.text.method.TransformationMethod transformationMethod) {
        return this.f28771a.e(transformationMethod);
    }
}
