package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class LC {
    public static final List a = TK.m("👍", "😂", "😮", "😢", "😡", "❤️", "🔥", "👏", "🤔", "😎", "🙏", "🎉");
    public static final List b = TK.m("good_move", "nice_try", "oops", "your_turn", "thinking", "hurry_up", "well_played", "good_game", "rematch", "thanks", "sorry", "hello");

    public static int a(String str, C3299cM1 c3299cM1, boolean z, boolean z2) {
        if (c3299cM1 == null) {
            return 10;
        }
        if (c3299cM1.b()) {
            if (c3299cM1.c()) {
                return 11;
            }
            return b(str);
        }
        if (z2) {
            return 6;
        }
        if (z || c3299cM1.k) {
            return b(str);
        }
        int C = AbstractC8195vw.C(c3299cM1.n);
        if (C != 0) {
            if (C == 1) {
                return 8;
            }
            if (C != 2) {
                if (C == 3) {
                    return 9;
                }
                throw new RuntimeException();
            }
        }
        return 7;
    }

    public static int b(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return 2;
        }
        if (obj.length() > 500) {
            return 3;
        }
        for (int i = 0; i < obj.length(); i++) {
            char charAt = obj.charAt(i);
            if (charAt != '\n' && (Character.isISOControl(charAt) || charAt == 8232 || charAt == 8233)) {
                return 4;
            }
        }
        return 1;
    }
}
