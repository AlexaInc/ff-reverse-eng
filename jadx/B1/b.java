package B1;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final List f109a;

    /* renamed from: b, reason: collision with root package name */
    private final List f110b;

    public b(@NotNull List<Integer> list, @NotNull List<a> list2) {
        Intrinsics.checkNotNullParameter(list, "availablePlatformsToLink");
        Intrinsics.checkNotNullParameter(list2, "profiles");
        this.f109a = list;
        this.f110b = list2;
    }

    public final List a() {
        return this.f109a;
    }

    public final List b() {
        return this.f110b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(@org.jetbrains.annotations.NotNull C1.a r5) {
        /*
            r4 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List r0 = r5.a()
            java.util.List r5 = r5.b()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.v(r5, r2)
            r1.<init>(r2)
            java.util.Iterator r5 = r5.iterator()
        L1c:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L31
            java.lang.Object r2 = r5.next()
            com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse r2 = (com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse) r2
            B1.a r3 = new B1.a
            r3.<init>(r2)
            r1.add(r3)
            goto L1c
        L31:
            r4.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B1.b.<init>(C1.a):void");
    }
}
