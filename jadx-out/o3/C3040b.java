package o3;

/* renamed from: o3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C3040b extends java.lang.Thread {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.util.Map f29746a;

    C3040b(o3.C3039a c3039a, java.util.Map map) {
        this.f29746a = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        java.util.Map map = this.f29746a;
        android.net.Uri.Builder buildUpon = android.net.Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (java.lang.String str : map.keySet()) {
            buildUpon.appendQueryParameter(str, (java.lang.String) map.get(str));
        }
        o3.AbstractC3042d.a(buildUpon.build().toString());
    }
}
