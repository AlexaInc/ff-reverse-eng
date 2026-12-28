package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j {

    /* renamed from: X, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2779X;

    /* renamed from: b, reason: collision with root package name */
    public static final j f2780b = new j("UNLOCKED_ACHIEVEMENT", 0, "AchievementUnlocked");

    /* renamed from: c, reason: collision with root package name */
    public static final j f2781c = new j("ACTIVATED_APP", 1, "ActivateApp");

    /* renamed from: d, reason: collision with root package name */
    public static final j f2782d = new j("ADDED_PAYMENT_INFO", 2, "AddPaymentInfo");

    /* renamed from: e, reason: collision with root package name */
    public static final j f2783e = new j("ADDED_TO_CART", 3, "AddToCart");

    /* renamed from: f, reason: collision with root package name */
    public static final j f2784f = new j("ADDED_TO_WISHLIST", 4, "AddToWishlist");

    /* renamed from: g, reason: collision with root package name */
    public static final j f2785g = new j("COMPLETED_REGISTRATION", 5, "CompleteRegistration");

    /* renamed from: h, reason: collision with root package name */
    public static final j f2786h = new j("VIEWED_CONTENT", 6, "ViewContent");

    /* renamed from: i, reason: collision with root package name */
    public static final j f2787i = new j("INITIATED_CHECKOUT", 7, "InitiateCheckout");

    /* renamed from: j, reason: collision with root package name */
    public static final j f2788j = new j("ACHIEVED_LEVEL", 8, "LevelAchieved");

    /* renamed from: k, reason: collision with root package name */
    public static final j f2789k = new j("PURCHASED", 9, "Purchase");

    /* renamed from: l, reason: collision with root package name */
    public static final j f2790l = new j("RATED", 10, "Rate");

    /* renamed from: v, reason: collision with root package name */
    public static final j f2791v = new j("SEARCHED", 11, "Search");

    /* renamed from: w, reason: collision with root package name */
    public static final j f2792w = new j("SPENT_CREDITS", 12, "SpentCredits");

    /* renamed from: x, reason: collision with root package name */
    public static final j f2793x = new j("COMPLETED_TUTORIAL", 13, "TutorialCompletion");

    /* renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ j[] f2794y;

    /* renamed from: a, reason: collision with root package name */
    private final String f2795a;

    static {
        j[] a5 = a();
        f2794y = a5;
        f2779X = y7.b.a(a5);
    }

    private j(String str, int i5, String str2) {
        this.f2795a = str2;
    }

    private static final /* synthetic */ j[] a() {
        return new j[]{f2780b, f2781c, f2782d, f2783e, f2784f, f2785g, f2786h, f2787i, f2788j, f2789k, f2790l, f2791v, f2792w, f2793x};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f2794y.clone();
    }

    public final String b() {
        return this.f2795a;
    }
}
