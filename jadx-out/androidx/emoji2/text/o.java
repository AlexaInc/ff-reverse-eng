package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class o extends android.text.SpannableStringBuilder {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f9796a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f9797b;

    private static class a implements android.text.SpanWatcher, android.text.TextWatcher {

        /* renamed from: a, reason: collision with root package name */
        final java.lang.Object f9798a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.concurrent.atomic.AtomicInteger f9799b = new java.util.concurrent.atomic.AtomicInteger(0);

        a(java.lang.Object obj) {
            this.f9798a = obj;
        }

        private boolean b(java.lang.Object obj) {
            return obj instanceof androidx.emoji2.text.j;
        }

        final void a() {
            this.f9799b.incrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(android.text.Editable editable) {
            ((android.text.TextWatcher) this.f9798a).afterTextChanged(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
            ((android.text.TextWatcher) this.f9798a).beforeTextChanged(charSequence, i9, i10, i11);
        }

        final void c() {
            this.f9799b.decrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(android.text.Spannable spannable, java.lang.Object obj, int i9, int i10) {
            if (this.f9799b.get() <= 0 || !b(obj)) {
                ((android.text.SpanWatcher) this.f9798a).onSpanAdded(spannable, obj, i9, i10);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanChanged(android.text.Spannable spannable, java.lang.Object obj, int i9, int i10, int i11, int i12) {
            int i13;
            int i14;
            if (this.f9799b.get() <= 0 || !b(obj)) {
                if (android.os.Build.VERSION.SDK_INT < 28) {
                    if (i9 > i10) {
                        i9 = 0;
                    }
                    if (i11 > i12) {
                        i13 = i9;
                        i14 = 0;
                        ((android.text.SpanWatcher) this.f9798a).onSpanChanged(spannable, obj, i13, i10, i14, i12);
                    }
                }
                i13 = i9;
                i14 = i11;
                ((android.text.SpanWatcher) this.f9798a).onSpanChanged(spannable, obj, i13, i10, i14, i12);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(android.text.Spannable spannable, java.lang.Object obj, int i9, int i10) {
            if (this.f9799b.get() <= 0 || !b(obj)) {
                ((android.text.SpanWatcher) this.f9798a).onSpanRemoved(spannable, obj, i9, i10);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
            ((android.text.TextWatcher) this.f9798a).onTextChanged(charSequence, i9, i10, i11);
        }
    }

    o(java.lang.Class cls, java.lang.CharSequence charSequence) {
        super(charSequence);
        this.f9797b = new java.util.ArrayList();
        V.g.h(cls, "watcherClass cannot be null");
        this.f9796a = cls;
    }

    private void b() {
        for (int i9 = 0; i9 < this.f9797b.size(); i9++) {
            ((androidx.emoji2.text.o.a) this.f9797b.get(i9)).a();
        }
    }

    public static androidx.emoji2.text.o c(java.lang.Class cls, java.lang.CharSequence charSequence) {
        return new androidx.emoji2.text.o(cls, charSequence);
    }

    private void e() {
        for (int i9 = 0; i9 < this.f9797b.size(); i9++) {
            ((androidx.emoji2.text.o.a) this.f9797b.get(i9)).onTextChanged(this, 0, length(), length());
        }
    }

    private androidx.emoji2.text.o.a f(java.lang.Object obj) {
        for (int i9 = 0; i9 < this.f9797b.size(); i9++) {
            androidx.emoji2.text.o.a aVar = (androidx.emoji2.text.o.a) this.f9797b.get(i9);
            if (aVar.f9798a == obj) {
                return aVar;
            }
        }
        return null;
    }

    private boolean g(java.lang.Class cls) {
        return this.f9796a == cls;
    }

    private boolean h(java.lang.Object obj) {
        return obj != null && g(obj.getClass());
    }

    private void i() {
        for (int i9 = 0; i9 < this.f9797b.size(); i9++) {
            ((androidx.emoji2.text.o.a) this.f9797b.get(i9)).c();
        }
    }

    public void a() {
        b();
    }

    public void d() {
        i();
        e();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(java.lang.Object obj) {
        androidx.emoji2.text.o.a f9;
        if (h(obj) && (f9 = f(obj)) != null) {
            obj = f9;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(java.lang.Object obj) {
        androidx.emoji2.text.o.a f9;
        if (h(obj) && (f9 = f(obj)) != null) {
            obj = f9;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(java.lang.Object obj) {
        androidx.emoji2.text.o.a f9;
        if (h(obj) && (f9 = f(obj)) != null) {
            obj = f9;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public java.lang.Object[] getSpans(int i9, int i10, java.lang.Class cls) {
        if (!g(cls)) {
            return super.getSpans(i9, i10, cls);
        }
        androidx.emoji2.text.o.a[] aVarArr = (androidx.emoji2.text.o.a[]) super.getSpans(i9, i10, androidx.emoji2.text.o.a.class);
        java.lang.Object[] objArr = (java.lang.Object[]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) cls, aVarArr.length);
        for (int i11 = 0; i11 < aVarArr.length; i11++) {
            objArr[i11] = aVarArr[i11].f9798a;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i9, int i10, java.lang.Class cls) {
        if (cls == null || g(cls)) {
            cls = androidx.emoji2.text.o.a.class;
        }
        return super.nextSpanTransition(i9, i10, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(java.lang.Object obj) {
        androidx.emoji2.text.o.a aVar;
        if (h(obj)) {
            aVar = f(obj);
            if (aVar != null) {
                obj = aVar;
            }
        } else {
            aVar = null;
        }
        super.removeSpan(obj);
        if (aVar != null) {
            this.f9797b.remove(aVar);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(java.lang.Object obj, int i9, int i10, int i11) {
        if (h(obj)) {
            androidx.emoji2.text.o.a aVar = new androidx.emoji2.text.o.a(obj);
            this.f9797b.add(aVar);
            obj = aVar;
        }
        super.setSpan(obj, i9, i10, i11);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public java.lang.CharSequence subSequence(int i9, int i10) {
        return new androidx.emoji2.text.o(this.f9796a, this, i9, i10);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public android.text.SpannableStringBuilder delete(int i9, int i10) {
        super.delete(i9, i10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public android.text.SpannableStringBuilder insert(int i9, java.lang.CharSequence charSequence) {
        super.insert(i9, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public android.text.SpannableStringBuilder replace(int i9, int i10, java.lang.CharSequence charSequence) {
        b();
        super.replace(i9, i10, charSequence);
        i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public android.text.SpannableStringBuilder insert(int i9, java.lang.CharSequence charSequence, int i10, int i11) {
        super.insert(i9, charSequence, i10, i11);
        return this;
    }

    o(java.lang.Class cls, java.lang.CharSequence charSequence, int i9, int i10) {
        super(charSequence, i9, i10);
        this.f9797b = new java.util.ArrayList();
        V.g.h(cls, "watcherClass cannot be null");
        this.f9796a = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public android.text.SpannableStringBuilder replace(int i9, int i10, java.lang.CharSequence charSequence, int i11, int i12) {
        b();
        super.replace(i9, i10, charSequence, i11, i12);
        i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public android.text.SpannableStringBuilder append(java.lang.CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public android.text.SpannableStringBuilder append(char c9) {
        super.append(c9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public android.text.SpannableStringBuilder append(java.lang.CharSequence charSequence, int i9, int i10) {
        super.append(charSequence, i9, i10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public android.text.SpannableStringBuilder append(java.lang.CharSequence charSequence, java.lang.Object obj, int i9) {
        super.append(charSequence, obj, i9);
        return this;
    }
}
