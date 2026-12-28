package androidx.emoji2.text;

import R.u;
import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final l0.b f6824a;

    /* renamed from: b, reason: collision with root package name */
    private final char[] f6825b;

    /* renamed from: c, reason: collision with root package name */
    private final a f6826c = new a(1024);

    /* renamed from: d, reason: collision with root package name */
    private final Typeface f6827d;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final SparseArray f6828a;

        /* renamed from: b, reason: collision with root package name */
        private p f6829b;

        private a() {
            this(1);
        }

        a a(int i5) {
            SparseArray sparseArray = this.f6828a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i5);
        }

        final p b() {
            return this.f6829b;
        }

        void c(p pVar, int i5, int i6) {
            a a5 = a(pVar.b(i5));
            if (a5 == null) {
                a5 = new a();
                this.f6828a.put(pVar.b(i5), a5);
            }
            if (i6 > i5) {
                a5.c(pVar, i5 + 1, i6);
            } else {
                a5.f6829b = pVar;
            }
        }

        a(int i5) {
            this.f6828a = new SparseArray(i5);
        }
    }

    private n(Typeface typeface, l0.b bVar) {
        this.f6827d = typeface;
        this.f6824a = bVar;
        this.f6825b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(l0.b bVar) {
        int k5 = bVar.k();
        for (int i5 = 0; i5 < k5; i5++) {
            p pVar = new p(this, i5);
            Character.toChars(pVar.f(), this.f6825b, i5 * 2);
            h(pVar);
        }
    }

    public static n b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            u.a("EmojiCompat.MetadataRepo.create");
            return new n(typeface, m.b(byteBuffer));
        } finally {
            u.b();
        }
    }

    public char[] c() {
        return this.f6825b;
    }

    public l0.b d() {
        return this.f6824a;
    }

    int e() {
        return this.f6824a.l();
    }

    a f() {
        return this.f6826c;
    }

    Typeface g() {
        return this.f6827d;
    }

    void h(p pVar) {
        V.g.h(pVar, "emoji metadata cannot be null");
        V.g.b(pVar.c() > 0, "invalid metadata codepoint length");
        this.f6826c.c(pVar, 0, pVar.c() - 1);
    }
}
