package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class j {

    /* renamed from: X, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4840X;

    /* renamed from: b, reason: collision with root package name */
    public static final U1.j f4841b = new U1.j("UNLOCKED_ACHIEVEMENT", 0, "AchievementUnlocked");

    /* renamed from: c, reason: collision with root package name */
    public static final U1.j f4842c = new U1.j("ACTIVATED_APP", 1, "ActivateApp");

    /* renamed from: d, reason: collision with root package name */
    public static final U1.j f4843d = new U1.j("ADDED_PAYMENT_INFO", 2, "AddPaymentInfo");

    /* renamed from: e, reason: collision with root package name */
    public static final U1.j f4844e = new U1.j("ADDED_TO_CART", 3, "AddToCart");

    /* renamed from: f, reason: collision with root package name */
    public static final U1.j f4845f = new U1.j("ADDED_TO_WISHLIST", 4, "AddToWishlist");

    /* renamed from: g, reason: collision with root package name */
    public static final U1.j f4846g = new U1.j("COMPLETED_REGISTRATION", 5, "CompleteRegistration");

    /* renamed from: h, reason: collision with root package name */
    public static final U1.j f4847h = new U1.j("VIEWED_CONTENT", 6, "ViewContent");

    /* renamed from: i, reason: collision with root package name */
    public static final U1.j f4848i = new U1.j("INITIATED_CHECKOUT", 7, "InitiateCheckout");

    /* renamed from: j, reason: collision with root package name */
    public static final U1.j f4849j = new U1.j("ACHIEVED_LEVEL", 8, "LevelAchieved");

    /* renamed from: k, reason: collision with root package name */
    public static final U1.j f4850k = new U1.j("PURCHASED", 9, "Purchase");

    /* renamed from: l, reason: collision with root package name */
    public static final U1.j f4851l = new U1.j("RATED", 10, "Rate");

    /* renamed from: v, reason: collision with root package name */
    public static final U1.j f4852v = new U1.j("SEARCHED", 11, "Search");

    /* renamed from: w, reason: collision with root package name */
    public static final U1.j f4853w = new U1.j("SPENT_CREDITS", 12, "SpentCredits");

    /* renamed from: x, reason: collision with root package name */
    public static final U1.j f4854x = new U1.j("COMPLETED_TUTORIAL", 13, "TutorialCompletion");

    /* renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ U1.j[] f4855y;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4856a;

    static {
        U1.j[] a9 = a();
        f4855y = a9;
        f4840X = y7.AbstractC3489b.a(a9);
    }

    private j(java.lang.String str, int i9, java.lang.String str2) {
        this.f4856a = str2;
    }

    private static final /* synthetic */ U1.j[] a() {
        return new U1.j[]{f4841b, f4842c, f4843d, f4844e, f4845f, f4846g, f4847h, f4848i, f4849j, f4850k, f4851l, f4852v, f4853w, f4854x};
    }

    public static U1.j valueOf(java.lang.String str) {
        return (U1.j) java.lang.Enum.valueOf(U1.j.class, str);
    }

    public static U1.j[] values() {
        return (U1.j[]) f4855y.clone();
    }

    public final java.lang.String b() {
        return this.f4856a;
    }
}
