package io.jsonwebtoken.lang;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Strings {
    private static final java.lang.String CURRENT_PATH = ".";
    private static final char EXTENSION_SEPARATOR = '.';
    private static final java.lang.String FOLDER_SEPARATOR = "/";
    private static final java.lang.String TOP_PATH = "..";
    public static final java.nio.charset.Charset UTF_8 = java.nio.charset.Charset.forName("UTF-8");
    private static final java.lang.String WINDOWS_FOLDER_SEPARATOR = "\\";

    private Strings() {
    }

    public static java.lang.String[] addStringToArray(java.lang.String[] strArr, java.lang.String str) {
        if (io.jsonwebtoken.lang.Objects.isEmpty(strArr)) {
            return new java.lang.String[]{str};
        }
        java.lang.String[] strArr2 = new java.lang.String[strArr.length + 1];
        java.lang.System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[strArr.length] = str;
        return strArr2;
    }

    public static java.lang.String applyRelativePath(java.lang.String str, java.lang.String str2) {
        int lastIndexOf = str.lastIndexOf(FOLDER_SEPARATOR);
        if (lastIndexOf == -1) {
            return str2;
        }
        java.lang.String substring = str.substring(0, lastIndexOf);
        if (!str2.startsWith(FOLDER_SEPARATOR)) {
            substring = substring + FOLDER_SEPARATOR;
        }
        return substring + str2;
    }

    public static java.lang.String arrayToCommaDelimitedString(java.lang.Object[] objArr) {
        return arrayToDelimitedString(objArr, ",");
    }

    public static java.lang.String arrayToDelimitedString(java.lang.Object[] objArr, java.lang.String str) {
        if (io.jsonwebtoken.lang.Objects.isEmpty(objArr)) {
            return "";
        }
        if (objArr.length == 1) {
            return io.jsonwebtoken.lang.Objects.nullSafeToString(objArr[0]);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < objArr.length; i9++) {
            if (i9 > 0) {
                sb.append(str);
            }
            sb.append(objArr[i9]);
        }
        return sb.toString();
    }

    public static java.lang.String capitalize(java.lang.String str) {
        return changeFirstCharacterCase(str, true);
    }

    private static java.lang.String changeFirstCharacterCase(java.lang.String str, boolean z9) {
        if (str == null || str.length() == 0) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        if (z9) {
            sb.append(java.lang.Character.toUpperCase(str.charAt(0)));
        } else {
            sb.append(java.lang.Character.toLowerCase(str.charAt(0)));
        }
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static java.lang.String clean(java.lang.String str) {
        java.lang.CharSequence clean = clean((java.lang.CharSequence) str);
        if (clean != null) {
            return clean.toString();
        }
        return null;
    }

    public static java.lang.String cleanPath(java.lang.String str) {
        java.lang.String str2;
        if (str == null) {
            return null;
        }
        java.lang.String replace = replace(str, WINDOWS_FOLDER_SEPARATOR, FOLDER_SEPARATOR);
        int indexOf = replace.indexOf(":");
        if (indexOf != -1) {
            int i9 = indexOf + 1;
            str2 = replace.substring(0, i9);
            replace = replace.substring(i9);
        } else {
            str2 = "";
        }
        if (replace.startsWith(FOLDER_SEPARATOR)) {
            str2 = str2 + FOLDER_SEPARATOR;
            replace = replace.substring(1);
        }
        java.lang.String[] delimitedListToStringArray = delimitedListToStringArray(replace, FOLDER_SEPARATOR);
        java.util.LinkedList linkedList = new java.util.LinkedList();
        int i10 = 0;
        for (int length = delimitedListToStringArray.length - 1; length >= 0; length--) {
            java.lang.String str3 = delimitedListToStringArray[length];
            if (!CURRENT_PATH.equals(str3)) {
                if (TOP_PATH.equals(str3)) {
                    i10++;
                } else if (i10 > 0) {
                    i10--;
                } else {
                    linkedList.add(0, str3);
                }
            }
        }
        for (int i11 = 0; i11 < i10; i11++) {
            linkedList.add(0, TOP_PATH);
        }
        return str2 + collectionToDelimitedString(linkedList, FOLDER_SEPARATOR);
    }

    public static java.lang.String collectionToCommaDelimitedString(java.util.Collection<?> collection) {
        return collectionToDelimitedString(collection, ",");
    }

    public static java.lang.String collectionToDelimitedString(java.util.Collection<?> collection, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        if (io.jsonwebtoken.lang.Collections.isEmpty(collection)) {
            return "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            sb.append(str2);
            sb.append(it.next());
            sb.append(str3);
            if (it.hasNext()) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static java.util.Set<java.lang.String> commaDelimitedListToSet(java.lang.String str) {
        java.util.TreeSet treeSet = new java.util.TreeSet();
        for (java.lang.String str2 : commaDelimitedListToStringArray(str)) {
            treeSet.add(str2);
        }
        return treeSet;
    }

    public static java.lang.String[] commaDelimitedListToStringArray(java.lang.String str) {
        return delimitedListToStringArray(str, ",");
    }

    public static java.lang.String[] concatenateStringArrays(java.lang.String[] strArr, java.lang.String[] strArr2) {
        if (io.jsonwebtoken.lang.Objects.isEmpty(strArr)) {
            return strArr2;
        }
        if (io.jsonwebtoken.lang.Objects.isEmpty(strArr2)) {
            return strArr;
        }
        java.lang.String[] strArr3 = new java.lang.String[strArr.length + strArr2.length];
        java.lang.System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        java.lang.System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }

    public static boolean containsWhitespace(java.lang.CharSequence charSequence) {
        if (!hasLength(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i9 = 0; i9 < length; i9++) {
            if (java.lang.Character.isWhitespace(charSequence.charAt(i9))) {
                return true;
            }
        }
        return false;
    }

    public static int countOccurrencesOf(java.lang.String str, java.lang.String str2) {
        int i9 = 0;
        if (str == null || str2 == null || str.length() == 0 || str2.length() == 0) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            int indexOf = str.indexOf(str2, i9);
            if (indexOf == -1) {
                return i10;
            }
            i10++;
            i9 = indexOf + str2.length();
        }
    }

    public static java.lang.String delete(java.lang.String str, java.lang.String str2) {
        return replace(str, str2, "");
    }

    public static java.lang.String deleteAny(java.lang.String str, java.lang.String str2) {
        if (!hasLength(str) || !hasLength(str2)) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < str.length(); i9++) {
            char charAt = str.charAt(i9);
            if (str2.indexOf(charAt) == -1) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static java.lang.String[] delimitedListToStringArray(java.lang.String str, java.lang.String str2) {
        return delimitedListToStringArray(str, str2, null);
    }

    public static boolean endsWithIgnoreCase(java.lang.String str, java.lang.String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        if (str.endsWith(str2)) {
            return true;
        }
        if (str.length() < str2.length()) {
            return false;
        }
        return str.substring(str.length() - str2.length()).toLowerCase().equals(str2.toLowerCase());
    }

    public static java.lang.String getFilename(java.lang.String str) {
        if (str == null) {
            return null;
        }
        int lastIndexOf = str.lastIndexOf(FOLDER_SEPARATOR);
        return lastIndexOf != -1 ? str.substring(lastIndexOf + 1) : str;
    }

    public static java.lang.String getFilenameExtension(java.lang.String str) {
        int lastIndexOf;
        if (str == null || (lastIndexOf = str.lastIndexOf(46)) == -1 || str.lastIndexOf(FOLDER_SEPARATOR) > lastIndexOf) {
            return null;
        }
        return str.substring(lastIndexOf + 1);
    }

    public static boolean hasLength(java.lang.CharSequence charSequence) {
        return charSequence != null && charSequence.length() > 0;
    }

    public static boolean hasText(java.lang.CharSequence charSequence) {
        if (!hasLength(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i9 = 0; i9 < length; i9++) {
            if (!java.lang.Character.isWhitespace(charSequence.charAt(i9))) {
                return true;
            }
        }
        return false;
    }

    public static java.lang.String[] mergeStringArrays(java.lang.String[] strArr, java.lang.String[] strArr2) {
        if (io.jsonwebtoken.lang.Objects.isEmpty(strArr)) {
            return strArr2;
        }
        if (io.jsonwebtoken.lang.Objects.isEmpty(strArr2)) {
            return strArr;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.addAll(java.util.Arrays.asList(strArr));
        for (java.lang.String str : strArr2) {
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return toStringArray(arrayList);
    }

    public static java.util.Locale parseLocaleString(java.lang.String str) {
        java.lang.String[] strArr = tokenizeToStringArray(str, "_ ", false, false);
        java.lang.String str2 = "";
        java.lang.String str3 = strArr.length > 0 ? strArr[0] : "";
        java.lang.String str4 = strArr.length > 1 ? strArr[1] : "";
        validateLocalePart(str3);
        validateLocalePart(str4);
        if (strArr.length >= 2) {
            str2 = trimLeadingWhitespace(str.substring(str.indexOf(str4) + str4.length()));
            if (str2.startsWith("_")) {
                str2 = trimLeadingCharacter(str2, '_');
            }
        }
        if (str3.length() > 0) {
            return new java.util.Locale(str3, str4, str2);
        }
        return null;
    }

    public static boolean pathEquals(java.lang.String str, java.lang.String str2) {
        return cleanPath(str).equals(cleanPath(str2));
    }

    public static java.lang.String quote(java.lang.String str) {
        if (str == null) {
            return null;
        }
        return "'" + str + "'";
    }

    public static java.lang.Object quoteIfString(java.lang.Object obj) {
        return obj instanceof java.lang.String ? quote((java.lang.String) obj) : obj;
    }

    public static java.lang.String[] removeDuplicateStrings(java.lang.String[] strArr) {
        if (io.jsonwebtoken.lang.Objects.isEmpty(strArr)) {
            return strArr;
        }
        java.util.TreeSet treeSet = new java.util.TreeSet();
        for (java.lang.String str : strArr) {
            treeSet.add(str);
        }
        return toStringArray(treeSet);
    }

    public static java.lang.String replace(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        if (!hasLength(str) || !hasLength(str2) || str3 == null) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int indexOf = str.indexOf(str2);
        int length = str2.length();
        int i9 = 0;
        while (indexOf >= 0) {
            sb.append(str.substring(i9, indexOf));
            sb.append(str3);
            i9 = indexOf + length;
            indexOf = str.indexOf(str2, i9);
        }
        sb.append(str.substring(i9));
        return sb.toString();
    }

    public static java.lang.String[] sortStringArray(java.lang.String[] strArr) {
        if (io.jsonwebtoken.lang.Objects.isEmpty(strArr)) {
            return new java.lang.String[0];
        }
        java.util.Arrays.sort(strArr);
        return strArr;
    }

    public static java.lang.String[] split(java.lang.String str, java.lang.String str2) {
        int indexOf;
        if (hasLength(str) && hasLength(str2) && (indexOf = str.indexOf(str2)) >= 0) {
            return new java.lang.String[]{str.substring(0, indexOf), str.substring(indexOf + str2.length())};
        }
        return null;
    }

    public static java.util.Properties splitArrayElementsIntoProperties(java.lang.String[] strArr, java.lang.String str) {
        return splitArrayElementsIntoProperties(strArr, str, null);
    }

    public static boolean startsWithIgnoreCase(java.lang.String str, java.lang.String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        if (str.startsWith(str2)) {
            return true;
        }
        if (str.length() < str2.length()) {
            return false;
        }
        return str.substring(0, str2.length()).toLowerCase().equals(str2.toLowerCase());
    }

    public static java.lang.String stripFilenameExtension(java.lang.String str) {
        if (str == null) {
            return null;
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf != -1 && str.lastIndexOf(FOLDER_SEPARATOR) <= lastIndexOf) ? str.substring(0, lastIndexOf) : str;
    }

    public static boolean substringMatch(java.lang.CharSequence charSequence, int i9, java.lang.CharSequence charSequence2) {
        for (int i10 = 0; i10 < charSequence2.length(); i10++) {
            int i11 = i9 + i10;
            if (i11 >= charSequence.length() || charSequence.charAt(i11) != charSequence2.charAt(i10)) {
                return false;
            }
        }
        return true;
    }

    public static java.lang.String toLanguageTag(java.util.Locale locale) {
        java.lang.String str;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(locale.getLanguage());
        if (hasText(locale.getCountry())) {
            str = "-" + locale.getCountry();
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    public static java.lang.String[] toStringArray(java.util.Collection<java.lang.String> collection) {
        if (collection == null) {
            return null;
        }
        return (java.lang.String[]) collection.toArray(new java.lang.String[collection.size()]);
    }

    public static java.lang.String[] tokenizeToStringArray(java.lang.String str, java.lang.String str2) {
        return tokenizeToStringArray(str, str2, true, true);
    }

    public static java.lang.String trimAllWhitespace(java.lang.String str) {
        if (!hasLength(str)) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
        int i9 = 0;
        while (sb.length() > i9) {
            if (java.lang.Character.isWhitespace(sb.charAt(i9))) {
                sb.deleteCharAt(i9);
            } else {
                i9++;
            }
        }
        return sb.toString();
    }

    public static java.lang.String[] trimArrayElements(java.lang.String[] strArr) {
        if (io.jsonwebtoken.lang.Objects.isEmpty(strArr)) {
            return new java.lang.String[0];
        }
        java.lang.String[] strArr2 = new java.lang.String[strArr.length];
        for (int i9 = 0; i9 < strArr.length; i9++) {
            java.lang.String str = strArr[i9];
            strArr2[i9] = str != null ? str.trim() : null;
        }
        return strArr2;
    }

    public static java.lang.String trimLeadingCharacter(java.lang.String str, char c9) {
        if (!hasLength(str)) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
        while (sb.length() > 0 && sb.charAt(0) == c9) {
            sb.deleteCharAt(0);
        }
        return sb.toString();
    }

    public static java.lang.String trimLeadingWhitespace(java.lang.String str) {
        if (!hasLength(str)) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
        while (sb.length() > 0 && java.lang.Character.isWhitespace(sb.charAt(0))) {
            sb.deleteCharAt(0);
        }
        return sb.toString();
    }

    public static java.lang.String trimTrailingCharacter(java.lang.String str, char c9) {
        if (!hasLength(str)) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
        while (sb.length() > 0 && sb.charAt(sb.length() - 1) == c9) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public static java.lang.String trimTrailingWhitespace(java.lang.String str) {
        if (!hasLength(str)) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
        while (sb.length() > 0 && java.lang.Character.isWhitespace(sb.charAt(sb.length() - 1))) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public static java.lang.String trimWhitespace(java.lang.String str) {
        return (java.lang.String) trimWhitespace((java.lang.CharSequence) str);
    }

    public static java.lang.String uncapitalize(java.lang.String str) {
        return changeFirstCharacterCase(str, false);
    }

    public static java.lang.String unqualify(java.lang.String str) {
        return unqualify(str, '.');
    }

    private static void validateLocalePart(java.lang.String str) {
        for (int i9 = 0; i9 < str.length(); i9++) {
            char charAt = str.charAt(i9);
            if (charAt != '_' && charAt != ' ' && !java.lang.Character.isLetterOrDigit(charAt)) {
                throw new java.lang.IllegalArgumentException("Locale part \"" + str + "\" contains invalid characters");
            }
        }
    }

    public static java.lang.String[] delimitedListToStringArray(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        int i9 = 0;
        if (str == null) {
            return new java.lang.String[0];
        }
        if (str2 == null) {
            return new java.lang.String[]{str};
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if ("".equals(str2)) {
            while (i9 < str.length()) {
                int i10 = i9 + 1;
                arrayList.add(deleteAny(str.substring(i9, i10), str3));
                i9 = i10;
            }
        } else {
            while (true) {
                int indexOf = str.indexOf(str2, i9);
                if (indexOf == -1) {
                    break;
                }
                arrayList.add(deleteAny(str.substring(i9, indexOf), str3));
                i9 = str2.length() + indexOf;
            }
            if (str.length() > 0 && i9 <= str.length()) {
                arrayList.add(deleteAny(str.substring(i9), str3));
            }
        }
        return toStringArray(arrayList);
    }

    public static boolean hasLength(java.lang.String str) {
        return hasLength((java.lang.CharSequence) str);
    }

    public static java.util.Properties splitArrayElementsIntoProperties(java.lang.String[] strArr, java.lang.String str, java.lang.String str2) {
        if (io.jsonwebtoken.lang.Objects.isEmpty(strArr)) {
            return null;
        }
        java.util.Properties properties = new java.util.Properties();
        for (java.lang.String str3 : strArr) {
            if (str2 != null) {
                str3 = deleteAny(str3, str2);
            }
            java.lang.String[] split = split(str3, str);
            if (split != null) {
                properties.setProperty(split[0].trim(), split[1].trim());
            }
        }
        return properties;
    }

    public static java.lang.String[] toStringArray(java.util.Enumeration<java.lang.String> enumeration) {
        if (enumeration == null) {
            return null;
        }
        java.util.ArrayList list = java.util.Collections.list(enumeration);
        return (java.lang.String[]) list.toArray(new java.lang.String[list.size()]);
    }

    public static java.lang.String[] tokenizeToStringArray(java.lang.String str, java.lang.String str2, boolean z9, boolean z10) {
        if (str == null) {
            return null;
        }
        java.util.StringTokenizer stringTokenizer = new java.util.StringTokenizer(str, str2);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            java.lang.String nextToken = stringTokenizer.nextToken();
            if (z9) {
                nextToken = nextToken.trim();
            }
            if (!z10 || nextToken.length() > 0) {
                arrayList.add(nextToken);
            }
        }
        return toStringArray(arrayList);
    }

    private static java.lang.CharSequence trimWhitespace(java.lang.CharSequence charSequence) {
        if (!hasLength(charSequence)) {
            return charSequence;
        }
        int length = charSequence.length();
        int i9 = 0;
        while (i9 < length && java.lang.Character.isWhitespace(charSequence.charAt(i9))) {
            i9++;
        }
        int i10 = length;
        while (i9 < length && java.lang.Character.isWhitespace(charSequence.charAt(i10 - 1))) {
            i10--;
        }
        return (i9 > 0 || i10 < length) ? charSequence.subSequence(i9, i10) : charSequence;
    }

    public static java.lang.String unqualify(java.lang.String str, char c9) {
        return str.substring(str.lastIndexOf(c9) + 1);
    }

    public static java.lang.CharSequence clean(java.lang.CharSequence charSequence) {
        java.lang.CharSequence trimWhitespace = trimWhitespace(charSequence);
        if (hasLength(trimWhitespace)) {
            return trimWhitespace;
        }
        return null;
    }

    public static boolean containsWhitespace(java.lang.String str) {
        return containsWhitespace((java.lang.CharSequence) str);
    }

    public static boolean hasText(java.lang.String str) {
        return hasText((java.lang.CharSequence) str);
    }

    public static java.lang.String collectionToDelimitedString(java.util.Collection<?> collection, java.lang.String str) {
        return collectionToDelimitedString(collection, str, "", "");
    }
}
