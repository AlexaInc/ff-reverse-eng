package C3;

import android.util.Log;
import java.util.Locale;
import z3.C2540e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final String f327a;

    /* renamed from: b, reason: collision with root package name */
    private final String f328b;

    /* renamed from: c, reason: collision with root package name */
    private final C2540e f329c;

    /* renamed from: d, reason: collision with root package name */
    private final int f330d;

    public a(String str, String... strArr) {
        String sb;
        if (strArr.length == 0) {
            sb = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            sb = sb2.toString();
        }
        this.f328b = sb;
        this.f327a = str;
        this.f329c = new C2540e(str);
        int i5 = 2;
        while (i5 <= 7 && !Log.isLoggable(this.f327a, i5)) {
            i5++;
        }
        this.f330d = i5;
    }

    public void a(String str, Object... objArr) {
        if (d(3)) {
            Log.d(this.f327a, c(str, objArr));
        }
    }

    public void b(String str, Object... objArr) {
        Log.e(this.f327a, c(str, objArr));
    }

    protected String c(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f328b.concat(str);
    }

    public boolean d(int i5) {
        return this.f330d <= i5;
    }
}
