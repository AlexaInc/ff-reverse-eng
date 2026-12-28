package c1;

import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final f f9272a;

    d(f fVar) {
        this.f9272a = fVar;
    }

    public boolean a() {
        return this.f9272a.d();
    }

    public e b(Runnable runnable) {
        return this.f9272a.f(runnable);
    }

    public String toString() {
        return String.format(Locale.US, "%s@%s[cancellationRequested=%s]", getClass().getName(), Integer.toHexString(hashCode()), Boolean.toString(this.f9272a.d()));
    }
}
