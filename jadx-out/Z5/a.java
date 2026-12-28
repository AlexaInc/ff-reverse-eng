package Z5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a extends java.lang.Exception {

    /* renamed from: a, reason: collision with root package name */
    private final int f6020a;

    public a(java.lang.String str, int i9) {
        super(z3.AbstractC3519k.g(str, "Provided message must not be empty."));
        this.f6020a = i9;
    }

    public int a() {
        return this.f6020a;
    }

    public a(java.lang.String str, int i9, java.lang.Throwable th) {
        super(z3.AbstractC3519k.g(str, "Provided message must not be empty."), th);
        this.f6020a = i9;
    }
}
