package K7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a extends kotlin.collections.p {

    /* renamed from: a, reason: collision with root package name */
    private final int f1997a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1998b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1999c;

    /* renamed from: d, reason: collision with root package name */
    private int f2000d;

    public a(char c9, char c10, int i9) {
        this.f1997a = i9;
        this.f1998b = c10;
        boolean z9 = false;
        if (i9 <= 0 ? kotlin.jvm.internal.Intrinsics.f(c9, c10) >= 0 : kotlin.jvm.internal.Intrinsics.f(c9, c10) <= 0) {
            z9 = true;
        }
        this.f1999c = z9;
        this.f2000d = z9 ? c9 : c10;
    }

    @Override // kotlin.collections.p
    public char a() {
        int i9 = this.f2000d;
        if (i9 != this.f1998b) {
            this.f2000d = this.f1997a + i9;
        } else {
            if (!this.f1999c) {
                throw new java.util.NoSuchElementException();
            }
            this.f1999c = false;
        }
        return (char) i9;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1999c;
    }
}
