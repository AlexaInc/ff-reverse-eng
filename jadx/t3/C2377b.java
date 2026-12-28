package t3;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import z3.AbstractC2546k;

/* renamed from: t3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2377b {

    /* renamed from: c, reason: collision with root package name */
    private static final Lock f23089c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    private static C2377b f23090d;

    /* renamed from: a, reason: collision with root package name */
    private final Lock f23091a = new ReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    private final SharedPreferences f23092b;

    C2377b(Context context) {
        this.f23092b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static C2377b b(Context context) {
        AbstractC2546k.l(context);
        Lock lock = f23089c;
        lock.lock();
        try {
            if (f23090d == null) {
                f23090d = new C2377b(context.getApplicationContext());
            }
            C2377b c2377b = f23090d;
            lock.unlock();
            return c2377b;
        } catch (Throwable th) {
            f23089c.unlock();
            throw th;
        }
    }

    private static final String i(String str, String str2) {
        return str + ":" + str2;
    }

    public void a() {
        this.f23091a.lock();
        try {
            this.f23092b.edit().clear().apply();
        } finally {
            this.f23091a.unlock();
        }
    }

    public GoogleSignInAccount c() {
        String g5;
        String g6 = g("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(g6) && (g5 = g(i("googleSignInAccount", g6))) != null) {
            try {
                return GoogleSignInAccount.U2(g5);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public GoogleSignInOptions d() {
        String g5;
        String g6 = g("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(g6) && (g5 = g(i("googleSignInOptions", g6))) != null) {
            try {
                return GoogleSignInOptions.R2(g5);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public String e() {
        return g("refreshToken");
    }

    public void f(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        AbstractC2546k.l(googleSignInAccount);
        AbstractC2546k.l(googleSignInOptions);
        h("defaultGoogleSignInAccount", googleSignInAccount.V2());
        AbstractC2546k.l(googleSignInAccount);
        AbstractC2546k.l(googleSignInOptions);
        String V22 = googleSignInAccount.V2();
        h(i("googleSignInAccount", V22), googleSignInAccount.W2());
        h(i("googleSignInOptions", V22), googleSignInOptions.V2());
    }

    protected final String g(String str) {
        this.f23091a.lock();
        try {
            return this.f23092b.getString(str, null);
        } finally {
            this.f23091a.unlock();
        }
    }

    protected final void h(String str, String str2) {
        this.f23091a.lock();
        try {
            this.f23092b.edit().putString(str, str2).apply();
        } finally {
            this.f23091a.unlock();
        }
    }
}
