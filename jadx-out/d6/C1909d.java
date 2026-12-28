package d6;

/* renamed from: d6.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C1909d {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.inject.Provider f23331a;

    public C1909d(com.google.firebase.inject.Provider provider) {
        this.f23331a = provider;
    }

    public java.util.concurrent.Executor a(java.util.concurrent.Executor executor) {
        return executor != null ? executor : (java.util.concurrent.Executor) this.f23331a.get();
    }
}
