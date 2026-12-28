package C;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {
    private static final void a(java.lang.Appendable appendable, java.lang.Object obj, kotlin.jvm.functions.Function1 function1) {
        if (function1 != null) {
            appendable.append((java.lang.CharSequence) function1.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof java.lang.CharSequence) {
            appendable.append((java.lang.CharSequence) obj);
        } else if (obj instanceof java.lang.Character) {
            appendable.append(((java.lang.Character) obj).charValue());
        } else {
            appendable.append(java.lang.String.valueOf(obj));
        }
    }

    private static final java.lang.Appendable b(java.util.List list, java.lang.Appendable appendable, java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, java.lang.CharSequence charSequence3, int i9, java.lang.CharSequence charSequence4, kotlin.jvm.functions.Function1 function1) {
        appendable.append(charSequence2);
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            java.lang.Object obj = list.get(i11);
            i10++;
            if (i10 > 1) {
                appendable.append(charSequence);
            }
            if (i9 >= 0 && i10 > i9) {
                break;
            }
            a(appendable, obj, function1);
        }
        if (i9 >= 0 && i10 > i9) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final java.lang.String c(java.util.List list, java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, java.lang.CharSequence charSequence3, int i9, java.lang.CharSequence charSequence4, kotlin.jvm.functions.Function1 function1) {
        return ((java.lang.StringBuilder) b(list, new java.lang.StringBuilder(), charSequence, charSequence2, charSequence3, i9, charSequence4, function1)).toString();
    }

    public static /* synthetic */ java.lang.String d(java.util.List list, java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, java.lang.CharSequence charSequence3, int i9, java.lang.CharSequence charSequence4, kotlin.jvm.functions.Function1 function1, int i10, java.lang.Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i10 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i10 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i10 & 8) != 0) {
            i9 = -1;
        }
        if ((i10 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i10 & 32) != 0) {
            function1 = null;
        }
        java.lang.CharSequence charSequence5 = charSequence4;
        kotlin.jvm.functions.Function1 function12 = function1;
        return c(list, charSequence, charSequence2, charSequence3, i9, charSequence5, function12);
    }
}
