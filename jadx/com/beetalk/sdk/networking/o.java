package com.beetalk.sdk.networking;

import Z7.B;
import Z7.C;
import Z7.D;
import Z7.E;
import Z7.x;
import android.net.Uri;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o {
    public static final String a(B b5) {
        C a5;
        if (b5 == null || !f8.f.b(b5.h()) || (a5 = b5.a()) == null) {
            return "";
        }
        try {
            o8.e eVar = new o8.e();
            try {
                a5.i(eVar);
                String L12 = eVar.L1();
                C7.b.a(eVar, (Throwable) null);
                return L12;
            } finally {
            }
        } catch (IOException unused) {
            return "";
        }
    }

    public static final String b(D d5) {
        E a5;
        Charset charset;
        if (d5 == null || !f8.e.b(d5) || (a5 = d5.a()) == null) {
            return "";
        }
        o8.g h5 = a5.h();
        h5.s1(Long.MAX_VALUE);
        o8.e p5 = h5.p();
        if (StringsKt.y("gzip", d5.k().b("Content-Encoding"), true)) {
            o8.o oVar = new o8.o(p5.b());
            try {
                p5 = new o8.e();
                p5.j2(oVar);
                C7.b.a(oVar, (Throwable) null);
            } finally {
            }
        }
        x f5 = a5.f();
        if (f5 == null || (charset = f5.c(Charsets.UTF_8)) == null) {
            charset = Charsets.UTF_8;
        }
        if (Intrinsics.a(p5, h5.p())) {
            p5 = p5.b();
        }
        try {
            String Y02 = p5.Y0(charset);
            C7.b.a(p5, (Throwable) null);
            return Y02;
        } finally {
        }
    }

    public static final Map c(B b5, boolean z5) {
        if (b5 == null) {
            return F.i();
        }
        if (!f8.f.b(b5.h())) {
            Set<String> r5 = b5.k().r();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : r5) {
                String p5 = b5.k().p(str);
                if (p5 == null) {
                    p5 = "";
                }
                linkedHashMap.put(str, p5);
            }
            return linkedHashMap;
        }
        String a5 = a(b5);
        if (a5.length() == 0) {
            return F.i();
        }
        List split$default = StringsKt.split$default(a5, new String[]{"&"}, false, 0, 6, (Object) null);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = split$default.iterator();
        while (it.hasNext()) {
            List split$default2 = StringsKt.split$default((String) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
            if (split$default2.size() > 1) {
                Object obj = split$default2.get(0);
                String str2 = (String) split$default2.get(1);
                if (z5) {
                    str2 = Uri.decode(str2);
                }
                Intrinsics.c(str2);
                linkedHashMap2.put(obj, str2);
            }
        }
        return linkedHashMap2;
    }

    public static final String d(B b5, boolean z5) {
        Set entrySet = F.h(c(b5, z5)).entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        for (Object obj : entrySet) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.u();
            }
            Map.Entry entry = (Map.Entry) obj;
            Pair a5 = s7.u.a(entry.getKey(), entry.getValue());
            if (i5 > 0) {
                sb.append('&');
            }
            sb.append((String) a5.c());
            sb.append('=');
            String str = (String) a5.d();
            if (str == null) {
                str = "";
            }
            sb.append(str);
            i5 = i6;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static /* synthetic */ String e(B b5, boolean z5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z5 = true;
        }
        return d(b5, z5);
    }

    public static final String f(B b5) {
        if (b5 == null) {
            return "";
        }
        if (f8.f.b(b5.h())) {
            return a(b5);
        }
        Set r5 = b5.k().r();
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        for (Object obj : r5) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.u();
            }
            String str = (String) obj;
            Pair a5 = s7.u.a(str, b5.k().p(str));
            if (i5 > 0) {
                sb.append('&');
            }
            sb.append((String) a5.c());
            sb.append('=');
            String str2 = (String) a5.d();
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            i5 = i6;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
