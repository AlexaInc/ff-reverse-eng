package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class h {

    private static class a {
        @androidx.annotation.NonNull
        static java.util.Set<int[]> a() {
            return androidx.emoji2.text.h.b.a();
        }
    }

    private static class b {
        static java.util.Set a() {
            try {
                java.lang.Object invoke = java.lang.Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
                if (invoke == null) {
                    return java.util.Collections.EMPTY_SET;
                }
                java.util.Set set = (java.util.Set) invoke;
                java.util.Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof int[])) {
                        return java.util.Collections.EMPTY_SET;
                    }
                }
                return set;
            } catch (java.lang.Throwable unused) {
                return java.util.Collections.EMPTY_SET;
            }
        }
    }

    static java.util.Set a() {
        return android.os.Build.VERSION.SDK_INT >= 34 ? androidx.emoji2.text.h.a.a() : androidx.emoji2.text.h.b.a();
    }
}
