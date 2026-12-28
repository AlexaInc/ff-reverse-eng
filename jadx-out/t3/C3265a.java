package t3;

/* renamed from: t3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3265a {

    /* renamed from: a, reason: collision with root package name */
    private int f30797a = 1;

    public t3.C3265a a(java.lang.Object obj) {
        this.f30797a = (this.f30797a * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    public int b() {
        return this.f30797a;
    }

    public final t3.C3265a c(boolean z9) {
        this.f30797a = (this.f30797a * 31) + (z9 ? 1 : 0);
        return this;
    }
}
