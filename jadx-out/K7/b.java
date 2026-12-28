package K7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b extends kotlin.collections.E {

    /* renamed from: a, reason: collision with root package name */
    private final int f2001a;

    /* renamed from: b, reason: collision with root package name */
    private final int f2002b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2003c;

    /* renamed from: d, reason: collision with root package name */
    private int f2004d;

    public b(int i9, int i10, int i11) {
        this.f2001a = i11;
        this.f2002b = i10;
        boolean z9 = false;
        if (i11 <= 0 ? i9 >= i10 : i9 <= i10) {
            z9 = true;
        }
        this.f2003c = z9;
        this.f2004d = z9 ? i9 : i10;
    }

    @Override // kotlin.collections.E
    public int a() {
        int i9 = this.f2004d;
        if (i9 != this.f2002b) {
            this.f2004d = this.f2001a + i9;
            return i9;
        }
        if (!this.f2003c) {
            throw new java.util.NoSuchElementException();
        }
        this.f2003c = false;
        return i9;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f2003c;
    }
}
