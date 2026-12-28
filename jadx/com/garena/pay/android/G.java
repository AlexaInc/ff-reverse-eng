package com.garena.pay.android;

import com.android.billingclient.api.C0656p;
import com.garena.pay.android.C0799a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class G extends E {

    /* renamed from: g, reason: collision with root package name */
    private final List f11945g;

    /* renamed from: h, reason: collision with root package name */
    private final s7.i f11946h;

    @Metadata
    static final class a extends G7.n implements Function0<C0799a.C0179a> {
        a() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final C0799a.C0179a invoke() {
            List g5 = G.this.g();
            ArrayList arrayList = new ArrayList();
            Iterator it = g5.iterator();
            while (it.hasNext()) {
                CollectionsKt.z(arrayList, ((C0799a) it.next()).b());
            }
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                C0799a.C0179a c0179a = (C0799a.C0179a) obj;
                if (c0179a.b() == null) {
                    return c0179a;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(@NotNull C0656p c0656p, @NotNull List<C0656p.e> list) {
        super(c0656p, null);
        Intrinsics.checkNotNullParameter(c0656p, "productDetails");
        Intrinsics.checkNotNullParameter(list, "subscriptionDetails");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String a5 = ((C0656p.e) obj).a();
            Object obj2 = linkedHashMap.get(a5);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(a5, obj2);
            }
            ((List) obj2).add(obj);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            C0799a c0799a = new C0799a((String) key, (List) entry.getValue(), c0656p);
            c0799a = c0799a.b().isEmpty() ? null : c0799a;
            if (c0799a != null) {
                arrayList.add(c0799a);
            }
        }
        this.f11945g = arrayList;
        this.f11946h = s7.j.a(new a());
    }

    public final List g() {
        return this.f11945g;
    }

    public final C0799a.C0179a h() {
        return (C0799a.C0179a) this.f11946h.getValue();
    }
}
