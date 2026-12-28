package W2;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private final String f3278a;

    public c(String str) {
        super(str);
        this.f3278a = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f3278a;
    }
}
