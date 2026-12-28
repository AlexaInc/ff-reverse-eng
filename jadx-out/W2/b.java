package W2;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b extends java.lang.Exception {

    /* renamed from: a, reason: collision with root package name */
    private final com.garena.pay.android.l f5419a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f5420b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f5421c;

    public b(@androidx.annotation.NonNull com.garena.pay.android.l lVar, @androidx.annotation.NonNull java.lang.String str, @androidx.annotation.NonNull java.lang.String str2) {
        this.f5419a = lVar;
        this.f5420b = str;
        this.f5421c = str2;
    }

    public com.garena.pay.android.l a() {
        return this.f5419a;
    }

    public java.lang.String b() {
        return this.f5421c;
    }

    @Override // java.lang.Throwable
    public java.lang.String getMessage() {
        return this.f5420b;
    }

    public b(@org.jetbrains.annotations.NotNull com.garena.pay.android.l lVar, @org.jetbrains.annotations.NotNull java.lang.String str) {
        this.f5419a = lVar;
        this.f5420b = str;
        this.f5421c = "";
    }

    public b(@org.jetbrains.annotations.NotNull com.garena.pay.android.l lVar) {
        this.f5419a = lVar;
        this.f5420b = lVar.d();
        this.f5421c = "";
    }
}
