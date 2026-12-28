package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class k {
    public static void a(java.lang.Appendable appendable, java.lang.Object obj, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appendable, "<this>");
        if (function1 != null) {
            appendable.append((java.lang.CharSequence) function1.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof java.lang.CharSequence) {
            appendable.append((java.lang.CharSequence) obj);
        } else if (obj instanceof java.lang.Character) {
            appendable.append(((java.lang.Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }
}
