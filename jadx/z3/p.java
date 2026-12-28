package z3;

import android.os.Bundle;
import com.google.android.gms.common.api.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class p implements a.d {

    /* renamed from: b, reason: collision with root package name */
    public static final p f24164b = a().a();

    /* renamed from: a, reason: collision with root package name */
    private final String f24165a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f24166a;

        /* synthetic */ a(s sVar) {
        }

        public p a() {
            return new p(this.f24166a, null);
        }

        public a b(String str) {
            this.f24166a = str;
            return this;
        }
    }

    /* synthetic */ p(String str, s sVar) {
        this.f24165a = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f24165a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            return AbstractC2544i.a(this.f24165a, ((p) obj).f24165a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f24165a);
    }
}
