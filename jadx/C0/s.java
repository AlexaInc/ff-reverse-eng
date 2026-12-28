package C0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f284a = new s();

    private s() {
    }

    public static final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')";
    }
}
