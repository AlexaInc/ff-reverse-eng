package c3;

import c3.f;
import java.util.Arrays;

/* renamed from: c3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0631a extends f {

    /* renamed from: a, reason: collision with root package name */
    private final Iterable f9362a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f9363b;

    /* renamed from: c3.a$b */
    static final class b extends f.a {

        /* renamed from: a, reason: collision with root package name */
        private Iterable f9364a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f9365b;

        b() {
        }

        @Override // c3.f.a
        public f a() {
            String str = "";
            if (this.f9364a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new C0631a(this.f9364a, this.f9365b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // c3.f.a
        public f.a b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f9364a = iterable;
            return this;
        }

        @Override // c3.f.a
        public f.a c(byte[] bArr) {
            this.f9365b = bArr;
            return this;
        }
    }

    @Override // c3.f
    public Iterable b() {
        return this.f9362a;
    }

    @Override // c3.f
    public byte[] c() {
        return this.f9363b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f9362a.equals(fVar.b())) {
                if (Arrays.equals(this.f9363b, fVar instanceof C0631a ? ((C0631a) fVar).f9363b : fVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f9362a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f9363b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f9362a + ", extras=" + Arrays.toString(this.f9363b) + "}";
    }

    private C0631a(Iterable iterable, byte[] bArr) {
        this.f9362a = iterable;
        this.f9363b = bArr;
    }
}
