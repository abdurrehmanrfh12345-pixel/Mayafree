package defpackage;

import java.util.Set;

/* renamed from: rD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7016rD0 {
    public static final Set a = AbstractC7835uU1.h("hinglish", "hi", "bho", "bgc", "raj");

    public static String a(String str, C6767qD0 c6767qD0) {
        return (c6767qD0 == null || AbstractC2396Xa2.p(str) || AbstractC2396Xa2.u(str, "[USER]", false) || AbstractC2396Xa2.u(str, "[LANGUAGE REMINDER", false)) ? str : AbstractC2628Zg2.l(str, " [Reply only in ", c6767qD0.a(), ".]");
    }

    public static C6767qD0 b(String str, String str2) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0 || obj.equalsIgnoreCase("Hinglish") || obj.equalsIgnoreCase("Hindi")) {
            return null;
        }
        return new C6767qD0(obj, AbstractC1564Pa2.s0(str2).toString());
    }
}
