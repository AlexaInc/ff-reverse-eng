package t3;

/* renamed from: t3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2376a {

    /* renamed from: a, reason: collision with root package name */
    private int f23088a = 1;

    public C2376a a(Object obj) {
        this.f23088a = (this.f23088a * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    public int b() {
        return this.f23088a;
    }

    public final C2376a c(boolean z5) {
        this.f23088a = (this.f23088a * 31) + (z5 ? 1 : 0);
        return this;
    }
}
