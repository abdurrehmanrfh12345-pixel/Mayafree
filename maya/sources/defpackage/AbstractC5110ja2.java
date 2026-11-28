package defpackage;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: ja2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5110ja2 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static C5780mG1 a(String str) {
        return (C5780mG1) a.get(b(str));
    }

    public static String b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }
}
