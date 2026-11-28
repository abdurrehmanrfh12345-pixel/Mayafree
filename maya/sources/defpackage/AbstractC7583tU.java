package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;

/* renamed from: tU, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC7583tU {
    public static final CS[] a = new CS[0];

    public static final long a(float f, float f2) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = AbstractC4579hT.b;
        return floatToRawIntBits;
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static C5744m71 c(String str) {
        Matcher matcher = C5744m71.d.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
        }
        String group = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = group.toLowerCase(locale);
        matcher.group(2).toLowerCase(locale);
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = C5744m71.e.matcher(str);
        int end = matcher.end();
        while (end < str.length()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(end) + "\" for: \"" + str + '\"').toString());
            }
            String group2 = matcher2.group(1);
            if (group2 == null) {
                end = matcher2.end();
            } else {
                String group3 = matcher2.group(2);
                if (group3 == null) {
                    group3 = matcher2.group(3);
                } else if (AbstractC2396Xa2.u(group3, "'", false) && AbstractC2396Xa2.m(group3, "'", false) && group3.length() > 2) {
                    group3 = group3.substring(1, group3.length() - 1);
                }
                arrayList.add(group2);
                arrayList.add(group3);
                end = matcher2.end();
            }
        }
        return new C5744m71(str, lowerCase, (String[]) arrayList.toArray(new String[0]));
    }

    public static C5744m71 d(String str) {
        try {
            return c(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
