package o3;

import android.net.Uri;
import java.util.Map;

/* renamed from: o3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2258b extends Thread {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f22714a;

    C2258b(C2257a c2257a, Map map) {
        this.f22714a = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map map = this.f22714a;
        Uri.Builder buildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str : map.keySet()) {
            buildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        AbstractC2260d.a(buildUpon.build().toString());
    }
}
