package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class r {
    public static final java.util.List a(java.util.List list) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            V4.t tVar = (V4.t) it.next();
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putInt("event_type", tVar.a());
            bundle.putLong("event_timestamp", tVar.b());
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static final void b(int i9, java.util.List list) {
        list.add(V4.t.c(i9, java.lang.System.currentTimeMillis()));
    }
}
