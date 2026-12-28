package kotlin.text;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.text.MatchResult e(java.util.regex.Matcher matcher, int i9, java.lang.CharSequence charSequence) {
        if (matcher.find(i9)) {
            return new kotlin.text.e(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.text.MatchResult f(java.util.regex.Matcher matcher, java.lang.CharSequence charSequence) {
        if (matcher.matches()) {
            return new kotlin.text.e(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.ranges.IntRange g(java.util.regex.MatchResult matchResult) {
        return kotlin.ranges.d.k(matchResult.start(), matchResult.end());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.ranges.IntRange h(java.util.regex.MatchResult matchResult, int i9) {
        return kotlin.ranges.d.k(matchResult.start(i9), matchResult.end(i9));
    }
}
