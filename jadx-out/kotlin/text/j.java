package kotlin.text;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class j {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.text.j f27446a = new kotlin.text.j();

    /* renamed from: b, reason: collision with root package name */
    public static final kotlin.text.Regex f27447b;

    static {
        java.lang.String str = "[eE][+-]?(\\p{Digit}+)";
        f27447b = new kotlin.text.Regex("[\\x00-\\x20]*[+-]?(NaN|Infinity|((" + ("((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)(" + str + ")?)|(\\.((\\p{Digit}+))(" + str + ")?)|((" + ("(0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+))") + ")[pP][+-]?(\\p{Digit}+))") + ")[fFdD]?))[\\x00-\\x20]*");
    }

    private j() {
    }
}
