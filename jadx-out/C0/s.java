package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final C0.s f359a = new C0.s();

    private s() {
    }

    public static final java.lang.String a(java.lang.String hash) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hash, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')";
    }
}
