package W2;

import androidx.annotation.NonNull;
import com.garena.pay.android.l;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b extends Exception {

    /* renamed from: a, reason: collision with root package name */
    private final l f3275a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3276b;

    /* renamed from: c, reason: collision with root package name */
    private final String f3277c;

    public b(@NonNull l lVar, @NonNull String str, @NonNull String str2) {
        this.f3275a = lVar;
        this.f3276b = str;
        this.f3277c = str2;
    }

    public l a() {
        return this.f3275a;
    }

    public String b() {
        return this.f3277c;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f3276b;
    }

    public b(@NotNull l lVar, @NotNull String str) {
        this.f3275a = lVar;
        this.f3276b = str;
        this.f3277c = "";
    }

    public b(@NotNull l lVar) {
        this.f3275a = lVar;
        this.f3276b = lVar.d();
        this.f3277c = "";
    }
}
