package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.emoji2.text.f.j f9754a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.emoji2.text.n f9755b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.emoji2.text.f.e f9756c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f9757d;

    /* renamed from: e, reason: collision with root package name */
    private final int[] f9758e;

    private static final class a {
        static int a(java.lang.CharSequence charSequence, int i9, int i10) {
            int length = charSequence.length();
            if (i9 < 0 || length < i9 || i10 < 0) {
                return -1;
            }
            while (true) {
                boolean z9 = false;
                while (i10 != 0) {
                    i9--;
                    if (i9 < 0) {
                        return z9 ? -1 : 0;
                    }
                    char charAt = charSequence.charAt(i9);
                    if (z9) {
                        if (!java.lang.Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        i10--;
                    } else if (!java.lang.Character.isSurrogate(charAt)) {
                        i10--;
                    } else {
                        if (java.lang.Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        z9 = true;
                    }
                }
                return i9;
            }
        }

        static int b(java.lang.CharSequence charSequence, int i9, int i10) {
            int length = charSequence.length();
            if (i9 < 0 || length < i9 || i10 < 0) {
                return -1;
            }
            while (true) {
                boolean z9 = false;
                while (i10 != 0) {
                    if (i9 >= length) {
                        if (z9) {
                            return -1;
                        }
                        return length;
                    }
                    char charAt = charSequence.charAt(i9);
                    if (z9) {
                        if (!java.lang.Character.isLowSurrogate(charAt)) {
                            return -1;
                        }
                        i10--;
                        i9++;
                    } else if (!java.lang.Character.isSurrogate(charAt)) {
                        i10--;
                        i9++;
                    } else {
                        if (java.lang.Character.isLowSurrogate(charAt)) {
                            return -1;
                        }
                        i9++;
                        z9 = true;
                    }
                }
                return i9;
            }
        }
    }

    private static class b implements androidx.emoji2.text.i.c {

        /* renamed from: a, reason: collision with root package name */
        public androidx.emoji2.text.t f9759a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.emoji2.text.f.j f9760b;

        b(androidx.emoji2.text.t tVar, androidx.emoji2.text.f.j jVar) {
            this.f9759a = tVar;
            this.f9760b = jVar;
        }

        @Override // androidx.emoji2.text.i.c
        public boolean b(java.lang.CharSequence charSequence, int i9, int i10, androidx.emoji2.text.p pVar) {
            if (pVar.k()) {
                return true;
            }
            if (this.f9759a == null) {
                this.f9759a = new androidx.emoji2.text.t(charSequence instanceof android.text.Spannable ? (android.text.Spannable) charSequence : new android.text.SpannableString(charSequence));
            }
            this.f9759a.setSpan(this.f9760b.a(pVar), i9, i10, 33);
            return true;
        }

        @Override // androidx.emoji2.text.i.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.emoji2.text.t a() {
            return this.f9759a;
        }
    }

    private interface c {
        java.lang.Object a();

        boolean b(java.lang.CharSequence charSequence, int i9, int i10, androidx.emoji2.text.p pVar);
    }

    private static class d implements androidx.emoji2.text.i.c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f9761a;

        d(java.lang.String str) {
            this.f9761a = str;
        }

        @Override // androidx.emoji2.text.i.c
        public boolean b(java.lang.CharSequence charSequence, int i9, int i10, androidx.emoji2.text.p pVar) {
            if (!android.text.TextUtils.equals(charSequence.subSequence(i9, i10), this.f9761a)) {
                return true;
            }
            pVar.l(true);
            return false;
        }

        @Override // androidx.emoji2.text.i.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.emoji2.text.i.d a() {
            return this;
        }
    }

    static final class e {

        /* renamed from: a, reason: collision with root package name */
        private int f9762a = 1;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.emoji2.text.n.a f9763b;

        /* renamed from: c, reason: collision with root package name */
        private androidx.emoji2.text.n.a f9764c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.emoji2.text.n.a f9765d;

        /* renamed from: e, reason: collision with root package name */
        private int f9766e;

        /* renamed from: f, reason: collision with root package name */
        private int f9767f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean f9768g;

        /* renamed from: h, reason: collision with root package name */
        private final int[] f9769h;

        e(androidx.emoji2.text.n.a aVar, boolean z9, int[] iArr) {
            this.f9763b = aVar;
            this.f9764c = aVar;
            this.f9768g = z9;
            this.f9769h = iArr;
        }

        private static boolean d(int i9) {
            return i9 == 65039;
        }

        private static boolean f(int i9) {
            return i9 == 65038;
        }

        private int g() {
            this.f9762a = 1;
            this.f9764c = this.f9763b;
            this.f9767f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f9764c.b().j() || d(this.f9766e)) {
                return true;
            }
            if (this.f9768g) {
                if (this.f9769h == null) {
                    return true;
                }
                if (java.util.Arrays.binarySearch(this.f9769h, this.f9764c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i9) {
            androidx.emoji2.text.n.a a9 = this.f9764c.a(i9);
            int i10 = 2;
            if (this.f9762a != 2) {
                if (a9 == null) {
                    i10 = g();
                } else {
                    this.f9762a = 2;
                    this.f9764c = a9;
                    this.f9767f = 1;
                }
            } else if (a9 != null) {
                this.f9764c = a9;
                this.f9767f++;
            } else if (f(i9)) {
                i10 = g();
            } else if (!d(i9)) {
                if (this.f9764c.b() != null) {
                    i10 = 3;
                    if (this.f9767f != 1) {
                        this.f9765d = this.f9764c;
                        g();
                    } else if (h()) {
                        this.f9765d = this.f9764c;
                        g();
                    } else {
                        i10 = g();
                    }
                } else {
                    i10 = g();
                }
            }
            this.f9766e = i9;
            return i10;
        }

        androidx.emoji2.text.p b() {
            return this.f9764c.b();
        }

        androidx.emoji2.text.p c() {
            return this.f9765d.b();
        }

        boolean e() {
            if (this.f9762a != 2 || this.f9764c.b() == null) {
                return false;
            }
            return this.f9767f > 1 || h();
        }
    }

    i(androidx.emoji2.text.n nVar, androidx.emoji2.text.f.j jVar, androidx.emoji2.text.f.e eVar, boolean z9, int[] iArr, java.util.Set set) {
        this.f9754a = jVar;
        this.f9755b = nVar;
        this.f9756c = eVar;
        this.f9757d = z9;
        this.f9758e = iArr;
        g(set);
    }

    private static boolean a(android.text.Editable editable, android.view.KeyEvent keyEvent, boolean z9) {
        androidx.emoji2.text.j[] jVarArr;
        if (f(keyEvent)) {
            return false;
        }
        int selectionStart = android.text.Selection.getSelectionStart(editable);
        int selectionEnd = android.text.Selection.getSelectionEnd(editable);
        if (!e(selectionStart, selectionEnd) && (jVarArr = (androidx.emoji2.text.j[]) editable.getSpans(selectionStart, selectionEnd, androidx.emoji2.text.j.class)) != null && jVarArr.length > 0) {
            for (androidx.emoji2.text.j jVar : jVarArr) {
                int spanStart = editable.getSpanStart(jVar);
                int spanEnd = editable.getSpanEnd(jVar);
                if ((z9 && spanStart == selectionStart) || ((!z9 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean b(android.view.inputmethod.InputConnection inputConnection, android.text.Editable editable, int i9, int i10, boolean z9) {
        int max;
        int min;
        if (editable != null && inputConnection != null && i9 >= 0 && i10 >= 0) {
            int selectionStart = android.text.Selection.getSelectionStart(editable);
            int selectionEnd = android.text.Selection.getSelectionEnd(editable);
            if (e(selectionStart, selectionEnd)) {
                return false;
            }
            if (z9) {
                max = androidx.emoji2.text.i.a.a(editable, selectionStart, java.lang.Math.max(i9, 0));
                min = androidx.emoji2.text.i.a.b(editable, selectionEnd, java.lang.Math.max(i10, 0));
                if (max == -1 || min == -1) {
                    return false;
                }
            } else {
                max = java.lang.Math.max(selectionStart - i9, 0);
                min = java.lang.Math.min(selectionEnd + i10, editable.length());
            }
            androidx.emoji2.text.j[] jVarArr = (androidx.emoji2.text.j[]) editable.getSpans(max, min, androidx.emoji2.text.j.class);
            if (jVarArr != null && jVarArr.length > 0) {
                for (androidx.emoji2.text.j jVar : jVarArr) {
                    int spanStart = editable.getSpanStart(jVar);
                    int spanEnd = editable.getSpanEnd(jVar);
                    max = java.lang.Math.min(spanStart, max);
                    min = java.lang.Math.max(spanEnd, min);
                }
                int max2 = java.lang.Math.max(max, 0);
                int min2 = java.lang.Math.min(min, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(max2, min2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean c(android.text.Editable editable, int i9, android.view.KeyEvent keyEvent) {
        if (!(i9 != 67 ? i9 != 112 ? false : a(editable, keyEvent, true) : a(editable, keyEvent, false))) {
            return false;
        }
        android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean d(java.lang.CharSequence charSequence, int i9, int i10, androidx.emoji2.text.p pVar) {
        if (pVar.d() == 0) {
            pVar.m(this.f9756c.a(charSequence, i9, i10, pVar.h()));
        }
        return pVar.d() == 2;
    }

    private static boolean e(int i9, int i10) {
        return i9 == -1 || i10 == -1 || i9 != i10;
    }

    private static boolean f(android.view.KeyEvent keyEvent) {
        return !android.view.KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    private void g(java.util.Set set) {
        if (set.isEmpty()) {
            return;
        }
        java.util.Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            java.lang.String str = new java.lang.String(iArr, 0, iArr.length);
            i(str, 0, str.length(), 1, true, new androidx.emoji2.text.i.d(str));
        }
    }

    private java.lang.Object i(java.lang.CharSequence charSequence, int i9, int i10, int i11, boolean z9, androidx.emoji2.text.i.c cVar) {
        int i12;
        androidx.emoji2.text.i.e eVar = new androidx.emoji2.text.i.e(this.f9755b.f(), this.f9757d, this.f9758e);
        int codePointAt = java.lang.Character.codePointAt(charSequence, i9);
        int i13 = 0;
        boolean z10 = true;
        loop0: while (true) {
            i12 = i9;
            while (i9 < i10 && i13 < i11 && z10) {
                int a9 = eVar.a(codePointAt);
                if (a9 == 1) {
                    i12 += java.lang.Character.charCount(java.lang.Character.codePointAt(charSequence, i12));
                    if (i12 < i10) {
                        codePointAt = java.lang.Character.codePointAt(charSequence, i12);
                    }
                    i9 = i12;
                } else if (a9 == 2) {
                    i9 += java.lang.Character.charCount(codePointAt);
                    if (i9 < i10) {
                        codePointAt = java.lang.Character.codePointAt(charSequence, i9);
                    }
                } else if (a9 == 3) {
                    if (z9 || !d(charSequence, i12, i9, eVar.c())) {
                        z10 = cVar.b(charSequence, i12, i9, eVar.c());
                        i13++;
                    }
                }
            }
        }
        if (eVar.e() && i13 < i11 && z10 && (z9 || !d(charSequence, i12, i9, eVar.b()))) {
            cVar.b(charSequence, i12, i9, eVar.b());
        }
        return cVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a7, code lost:
    
        if (r1 != false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:62:0x000e, B:65:0x0013, B:67:0x0017, B:69:0x0024, B:10:0x003c, B:12:0x0044, B:14:0x0047, B:16:0x004b, B:18:0x0057, B:19:0x005a, B:29:0x0078), top: B:61:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.CharSequence h(java.lang.CharSequence r11, int r12, int r13, int r14, boolean r15) {
        /*
            r10 = this;
            boolean r1 = r11 instanceof androidx.emoji2.text.o
            if (r1 == 0) goto La
            r0 = r11
            androidx.emoji2.text.o r0 = (androidx.emoji2.text.o) r0
            r0.a()
        La:
            java.lang.Class<androidx.emoji2.text.j> r0 = androidx.emoji2.text.j.class
            if (r1 != 0) goto L31
            boolean r2 = r11 instanceof android.text.Spannable     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L13
            goto L31
        L13:
            boolean r2 = r11 instanceof android.text.Spanned     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L2f
            r2 = r11
            android.text.Spanned r2 = (android.text.Spanned) r2     // Catch: java.lang.Throwable -> L2a
            int r3 = r12 + (-1)
            int r4 = r13 + 1
            int r2 = r2.nextSpanTransition(r3, r4, r0)     // Catch: java.lang.Throwable -> L2a
            if (r2 > r13) goto L2f
            androidx.emoji2.text.t r2 = new androidx.emoji2.text.t     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r11)     // Catch: java.lang.Throwable -> L2a
            goto L39
        L2a:
            r0 = move-exception
            r12 = r0
            r3 = r11
            goto Lb7
        L2f:
            r2 = 0
            goto L39
        L31:
            androidx.emoji2.text.t r2 = new androidx.emoji2.text.t     // Catch: java.lang.Throwable -> Lb0
            r3 = r11
            android.text.Spannable r3 = (android.text.Spannable) r3     // Catch: java.lang.Throwable -> Lb0
            r2.<init>(r3)     // Catch: java.lang.Throwable -> Lb0
        L39:
            r3 = 0
            if (r2 == 0) goto L65
            java.lang.Object[] r4 = r2.getSpans(r12, r13, r0)     // Catch: java.lang.Throwable -> L2a
            androidx.emoji2.text.j[] r4 = (androidx.emoji2.text.j[]) r4     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L65
            int r5 = r4.length     // Catch: java.lang.Throwable -> L2a
            if (r5 <= 0) goto L65
            int r5 = r4.length     // Catch: java.lang.Throwable -> L2a
            r6 = 0
        L49:
            if (r6 >= r5) goto L65
            r7 = r4[r6]     // Catch: java.lang.Throwable -> L2a
            int r8 = r2.getSpanStart(r7)     // Catch: java.lang.Throwable -> L2a
            int r9 = r2.getSpanEnd(r7)     // Catch: java.lang.Throwable -> L2a
            if (r8 == r13) goto L5a
            r2.removeSpan(r7)     // Catch: java.lang.Throwable -> L2a
        L5a:
            int r12 = java.lang.Math.min(r8, r12)     // Catch: java.lang.Throwable -> L2a
            int r13 = java.lang.Math.max(r9, r13)     // Catch: java.lang.Throwable -> L2a
            int r6 = r6 + 1
            goto L49
        L65:
            r4 = r12
            r5 = r13
            if (r4 == r5) goto L6f
            int r12 = r11.length()     // Catch: java.lang.Throwable -> Lb0
            if (r4 < r12) goto L71
        L6f:
            r3 = r11
            goto Lb3
        L71:
            r12 = 2147483647(0x7fffffff, float:NaN)
            if (r14 == r12) goto L84
            if (r2 == 0) goto L84
            int r12 = r2.length()     // Catch: java.lang.Throwable -> L2a
            java.lang.Object[] r12 = r2.getSpans(r3, r12, r0)     // Catch: java.lang.Throwable -> L2a
            androidx.emoji2.text.j[] r12 = (androidx.emoji2.text.j[]) r12     // Catch: java.lang.Throwable -> L2a
            int r12 = r12.length     // Catch: java.lang.Throwable -> L2a
            int r14 = r14 - r12
        L84:
            r6 = r14
            androidx.emoji2.text.i$b r8 = new androidx.emoji2.text.i$b     // Catch: java.lang.Throwable -> Lb0
            androidx.emoji2.text.f$j r12 = r10.f9754a     // Catch: java.lang.Throwable -> Lb0
            r8.<init>(r2, r12)     // Catch: java.lang.Throwable -> Lb0
            r2 = r10
            r3 = r11
            r7 = r15
            java.lang.Object r11 = r2.i(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> La4
            androidx.emoji2.text.t r11 = (androidx.emoji2.text.t) r11     // Catch: java.lang.Throwable -> La4
            if (r11 == 0) goto La7
            android.text.Spannable r11 = r11.b()     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto La3
            r12 = r3
            androidx.emoji2.text.o r12 = (androidx.emoji2.text.o) r12
            r12.d()
        La3:
            return r11
        La4:
            r0 = move-exception
        La5:
            r12 = r0
            goto Lb7
        La7:
            if (r1 == 0) goto Laf
        La9:
            r11 = r3
            androidx.emoji2.text.o r11 = (androidx.emoji2.text.o) r11
            r11.d()
        Laf:
            return r3
        Lb0:
            r0 = move-exception
            r3 = r11
            goto La5
        Lb3:
            if (r1 == 0) goto Lb6
            goto La9
        Lb6:
            return r3
        Lb7:
            if (r1 == 0) goto Lbf
            r11 = r3
            androidx.emoji2.text.o r11 = (androidx.emoji2.text.o) r11
            r11.d()
        Lbf:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.i.h(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }
}
