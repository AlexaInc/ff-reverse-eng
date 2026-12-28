package M;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class g {
    public static /* synthetic */ java.util.List a(java.lang.Object[] objArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList(objArr.length);
        for (java.lang.Object obj : objArr) {
            j$.util.Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return j$.util.DesugarCollections.unmodifiableList(arrayList);
    }
}
