package C;

import G7.n;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a extends c {

    /* renamed from: C.a$a, reason: collision with other inner class name */
    static final class C0008a extends n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f118b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0008a(List list) {
            super(1);
            this.f118b = list;
        }

        public final void a(Object obj) {
            List list = this.f118b;
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((Function1) list.get(i5)).invoke(obj);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(int r4, C.f r5) {
        /*
            r3 = this;
            java.lang.Object r0 = C.h.e()
            monitor-enter(r0)
            java.util.List r1 = C.h.a()     // Catch: java.lang.Throwable -> L17
            java.lang.Object r2 = kotlin.collections.CollectionsKt.f0(r1)     // Catch: java.lang.Throwable -> L17
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.lang.Throwable -> L17
            if (r2 != 0) goto L19
            C.a$a r2 = new C.a$a     // Catch: java.lang.Throwable -> L17
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r4 = move-exception
            goto L1f
        L19:
            monitor-exit(r0)
            r0 = 0
            r3.<init>(r4, r5, r0, r2)
            return
        L1f:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: C.a.<init>(int, C.f):void");
    }
}
