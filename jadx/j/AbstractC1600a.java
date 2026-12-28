package j;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: j.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1600a {

    /* renamed from: j.a$a, reason: collision with other inner class name */
    public static final class C0225a {

        /* renamed from: a, reason: collision with root package name */
        private final Object f19375a;

        public C0225a(Object obj) {
            this.f19375a = obj;
        }

        public final Object a() {
            return this.f19375a;
        }
    }

    public abstract Intent a(Context context, Object obj);

    public C0225a b(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public abstract Object c(int i5, Intent intent);
}
