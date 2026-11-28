package defpackage;

import java.util.List;

/* renamed from: w8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8245w8 {
    public static final C8245w8 a = new Object();

    public static String a(C8245w8 c8245w8, List list) {
        return SK.R(SK.l0(SK.k0(list, new C6108na(6)), 6), "; ", null, null, G1.i0, 30);
    }

    public static String b(int i) {
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            return "photos ki permission nahi";
        }
        if (C == 1 || C == 2) {
            return "model ya chehra ready nahi";
        }
        if (C == 3) {
            return "battery 20% se kam";
        }
        if (C == 4) {
            return "rok diya gaya";
        }
        if (C == 5) {
            return "folder khali tha";
        }
        throw new RuntimeException();
    }

    public static String c(String str, C4369gd0 c4369gd0, int i, String str2) {
        String v0 = AbstractC1564Pa2.v0(str2, '/');
        StringBuilder sb = new StringBuilder("'");
        AbstractC6454oy.h(i, c4369gd0.b, "' folder ki ", " photos me ", sb);
        AbstractC3637di0.o(sb, str, " ka chehra dhoondhna shuru kar diya — har match ", v0, " me copy hogi. Lagbhag ");
        return AbstractC5894mj.m(sb, (i / 240) + 1, " minute. Ho jaane pe main khud bata dungi aur album screen pe khol dungi. Abhi 'mil gayi' ya 'copy ho gayi' MAT bolna.");
    }
}
