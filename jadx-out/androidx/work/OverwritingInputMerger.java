package androidx.work;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class OverwritingInputMerger extends P0.AbstractC0573l {
    @Override // P0.AbstractC0573l
    public androidx.work.b a(java.util.List inputs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputs, "inputs");
        androidx.work.b.a aVar = new androidx.work.b.a();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.util.Iterator it = inputs.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(((androidx.work.b) it.next()).d());
        }
        aVar.d(linkedHashMap);
        return aVar.a();
    }
}
