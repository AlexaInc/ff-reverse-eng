package com.beetalk.sdk.networking.interceptor;

import com.beetalk.sdk.X;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import s7.u;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final Map f10369a = F.l(new Pair[]{u.a("connect.garena.com", new C0154b("connect.gopapi.io")), u.a("msdk.garena.com", new C0154b("msdk.gopapi.io")), u.a("shop.garena.com", new c("shop.gopapi.io"))});

    @Metadata
    private interface a {
        String build();
    }

    @Metadata
    /* renamed from: com.beetalk.sdk.networking.interceptor.b$b, reason: collision with other inner class name */
    private static final class C0154b implements a {

        /* renamed from: a, reason: collision with root package name */
        private final String f10370a;

        public C0154b(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "backupHost");
            this.f10370a = str;
        }

        @Override // com.beetalk.sdk.networking.interceptor.b.a
        public String build() {
            String J5 = X.J();
            Intrinsics.c(J5);
            if (J5.length() == 0) {
                return this.f10370a;
            }
            return J5 + "." + this.f10370a;
        }
    }

    @Metadata
    private static final class c implements a {

        /* renamed from: a, reason: collision with root package name */
        private final String f10371a;

        public c(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "backupHost");
            this.f10371a = str;
        }

        @Override // com.beetalk.sdk.networking.interceptor.b.a
        public String build() {
            return this.f10371a;
        }
    }

    public final String a(String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "host");
        Iterator it = this.f10369a.entrySet().iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (StringsKt.P(str, (CharSequence) entry.getKey(), false, 2, (Object) null)) {
                str2 = ((a) entry.getValue()).build();
            }
        } while (str2 == null);
        return str2;
    }
}
