package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class JX2 {
    public static char m(char c) {
        char c2 = 'a';
        if ('a' > c || c >= '{') {
            c2 = 'A';
            if ('A' > c || c >= '[') {
                if ('0' <= c && c < ':') {
                    return '#';
                }
                if (c == '.' || c == '_' || c == '-') {
                    return c;
                }
                return '?';
            }
        }
        return c2;
    }

    public static ArrayList n(String str) {
        char charAt;
        char charAt2;
        ArrayList arrayList = new ArrayList(2);
        int i = 0;
        while (i < str.length()) {
            if (str.charAt(i) == '[') {
                int i2 = i + 1;
                int i3 = i2;
                while (i3 < str.length() && (('a' <= (charAt = str.charAt(i3)) && charAt < '{') || (('A' <= (charAt2 = str.charAt(i3)) && charAt2 < '[') || str.charAt(i3) == '_'))) {
                    i3++;
                }
                if (i3 > i2 && i3 < str.length() && str.charAt(i3) == ']') {
                    int i4 = i3 + 1;
                    arrayList.add(str.substring(i, i4));
                    i = i4;
                }
            }
            i++;
        }
        return arrayList;
    }
}
