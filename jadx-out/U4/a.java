package U4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.Map f4962a;

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.Map f4963b;

    static {
        java.util.HashMap hashMap = new java.util.HashMap();
        f4962a = hashMap;
        java.util.HashMap hashMap2 = new java.util.HashMap();
        f4963b = hashMap2;
        hashMap.put(-1, "The Play Store app is either not installed or not the official version.");
        hashMap.put(-2, "Call first requestReviewFlow to get the ReviewInfo.");
        hashMap.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        hashMap2.put(-1, "PLAY_STORE_NOT_FOUND");
        hashMap2.put(-2, "INVALID_REQUEST");
        hashMap2.put(-100, "INTERNAL_ERROR");
    }

    public static java.lang.String a(int i9) {
        java.util.Map map = f4962a;
        java.lang.Integer valueOf = java.lang.Integer.valueOf(i9);
        if (!map.containsKey(valueOf)) {
            return "";
        }
        return ((java.lang.String) map.get(valueOf)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((java.lang.String) f4963b.get(valueOf)) + ")";
    }
}
