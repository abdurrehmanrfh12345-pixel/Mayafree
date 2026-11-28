package defpackage;

import java.util.Set;

/* renamed from: u80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7746u80 {
    public static final Set a = AbstractC7835uU1.h("com.android.phone", "com.android.dialer", "com.google.android.dialer", "com.samsung.android.dialer", "com.android.emergency", "com.google.android.apps.safetyhub", "com.android.server.telecom", "com.coloros.phonemanager", "com.android.incallui");

    public static boolean a(String str, String str2, Set set) {
        return str.equals(str2) || str.equals("android") || str.equals("com.android.systemui") || set.contains(str) || AbstractC1564Pa2.x(str, "inputmethod", true) || AbstractC2396Xa2.m(str, ".ime", false) || AbstractC1564Pa2.x(str, ".ime.", false) || a.contains(str);
    }

    public static long b(long j, long j2, EnumC7496t80 enumC7496t80) {
        if (!(j > j2)) {
            return 0L;
        }
        long j3 = enumC7496t80.O;
        if (j3 <= 0) {
            return 0L;
        }
        return Math.min(j, j2 + j3);
    }
}
