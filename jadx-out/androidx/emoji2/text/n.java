package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final l0.b f9790a;

    /* renamed from: b, reason: collision with root package name */
    private final char[] f9791b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.emoji2.text.n.a f9792c = new androidx.emoji2.text.n.a(1024);

    /* renamed from: d, reason: collision with root package name */
    private final android.graphics.Typeface f9793d;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final android.util.SparseArray f9794a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.emoji2.text.p f9795b;

        private a() {
            this(1);
        }

        androidx.emoji2.text.n.a a(int i9) {
            android.util.SparseArray sparseArray = this.f9794a;
            if (sparseArray == null) {
                return null;
            }
            return (androidx.emoji2.text.n.a) sparseArray.get(i9);
        }

        final androidx.emoji2.text.p b() {
            return this.f9795b;
        }

        void c(androidx.emoji2.text.p pVar, int i9, int i10) {
            androidx.emoji2.text.n.a a9 = a(pVar.b(i9));
            if (a9 == null) {
                a9 = new androidx.emoji2.text.n.a();
                this.f9794a.put(pVar.b(i9), a9);
            }
            if (i10 > i9) {
                a9.c(pVar, i9 + 1, i10);
            } else {
                a9.f9795b = pVar;
            }
        }

        a(int i9) {
            this.f9794a = new android.util.SparseArray(i9);
        }
    }

    private n(android.graphics.Typeface typeface, l0.b bVar) {
        this.f9793d = typeface;
        this.f9790a = bVar;
        this.f9791b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(l0.b bVar) {
        int k9 = bVar.k();
        for (int i9 = 0; i9 < k9; i9++) {
            androidx.emoji2.text.p pVar = new androidx.emoji2.text.p(this, i9);
            java.lang.Character.toChars(pVar.f(), this.f9791b, i9 * 2);
            h(pVar);
        }
    }

    public static androidx.emoji2.text.n b(android.graphics.Typeface typeface, java.nio.ByteBuffer byteBuffer) {
        try {
            R.u.a("EmojiCompat.MetadataRepo.create");
            return new androidx.emoji2.text.n(typeface, androidx.emoji2.text.m.b(byteBuffer));
        } finally {
            R.u.b();
        }
    }

    public char[] c() {
        return this.f9791b;
    }

    public l0.b d() {
        return this.f9790a;
    }

    int e() {
        return this.f9790a.l();
    }

    androidx.emoji2.text.n.a f() {
        return this.f9792c;
    }

    android.graphics.Typeface g() {
        return this.f9793d;
    }

    void h(androidx.emoji2.text.p pVar) {
        V.g.h(pVar, "emoji metadata cannot be null");
        V.g.b(pVar.c() > 0, "invalid metadata codepoint length");
        this.f9792c.c(pVar, 0, pVar.c() - 1);
    }
}
