package androidx.work;

import P0.AbstractC0291l;
import androidx.work.b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class OverwritingInputMerger extends AbstractC0291l {
    @Override // P0.AbstractC0291l
    public b a(List list) {
        Intrinsics.checkNotNullParameter(list, "inputs");
        b.a aVar = new b.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(((b) it.next()).d());
        }
        aVar.d(linkedHashMap);
        return aVar.a();
    }
}
