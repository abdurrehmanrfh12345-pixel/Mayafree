package defpackage;

import java.util.List;

/* renamed from: Tu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2059Tu1 {
    public static final List a = TK.m("com.android.systemui:id/key_enter", "id/key_enter");
    public static final List b = TK.m("enter", "ok", "done", "submit", "confirm", "unlock");

    public static String a(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return "Enter a PIN.";
        }
        for (int i = 0; i < obj.length(); i++) {
            if (Character.digit(obj.charAt(i), 10) < 0) {
                return "A PIN is digits only.";
            }
        }
        if (obj.length() < 4) {
            return "A PIN is at least 4 digits.";
        }
        if (obj.length() > 16) {
            return "A PIN is at most 16 digits.";
        }
        return null;
    }
}
