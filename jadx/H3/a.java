package H3;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    private final String f886a;

    /* renamed from: b, reason: collision with root package name */
    private final ThreadFactory f887b = Executors.defaultThreadFactory();

    public a(String str) {
        AbstractC2546k.m(str, "Name must not be null");
        this.f886a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f887b.newThread(new b(runnable, 0));
        newThread.setName(this.f886a);
        return newThread;
    }
}
