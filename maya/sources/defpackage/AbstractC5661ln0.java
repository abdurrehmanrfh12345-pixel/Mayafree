package defpackage;

import java.util.Set;

/* renamed from: ln0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5661ln0 {
    public static final Set a = AbstractC7835uU1.h(";", "&&", "||", "|", "&");

    public static String a(String str) {
        return str.length() >= 2 ? ((str.charAt(0) == '\'' || str.charAt(0) == '\"') && AbstractC1564Pa2.N(str) == str.charAt(0)) ? str.substring(1, str.length() - 1) : str : str;
    }
}
