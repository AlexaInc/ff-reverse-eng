package kotlin.text;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class c implements java.util.Iterator, H7.a {

    /* renamed from: f, reason: collision with root package name */
    private static final kotlin.text.c.a f27419f = new kotlin.text.c.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.CharSequence f27420a;

    /* renamed from: b, reason: collision with root package name */
    private int f27421b;

    /* renamed from: c, reason: collision with root package name */
    private int f27422c;

    /* renamed from: d, reason: collision with root package name */
    private int f27423d;

    /* renamed from: e, reason: collision with root package name */
    private int f27424e;

    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(java.lang.CharSequence string) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
        this.f27420a = string;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public java.lang.String next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        this.f27421b = 0;
        int i9 = this.f27423d;
        int i10 = this.f27422c;
        this.f27422c = this.f27424e + i9;
        return this.f27420a.subSequence(i10, i9).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i9;
        int i10;
        int i11 = this.f27421b;
        if (i11 != 0) {
            return i11 == 1;
        }
        if (this.f27424e < 0) {
            this.f27421b = 2;
            return false;
        }
        int length = this.f27420a.length();
        int length2 = this.f27420a.length();
        for (int i12 = this.f27422c; i12 < length2; i12++) {
            char charAt = this.f27420a.charAt(i12);
            if (charAt == '\n' || charAt == '\r') {
                i9 = (charAt == '\r' && (i10 = i12 + 1) < this.f27420a.length() && this.f27420a.charAt(i10) == '\n') ? 2 : 1;
                length = i12;
                this.f27421b = 1;
                this.f27424e = i9;
                this.f27423d = length;
                return true;
            }
        }
        i9 = -1;
        this.f27421b = 1;
        this.f27424e = i9;
        this.f27423d = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
