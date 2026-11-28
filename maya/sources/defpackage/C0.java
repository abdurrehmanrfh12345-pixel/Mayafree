package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class C0 {
    public static final char a = (char) 8377;
    public static final List b = TK.m("Unlimited talk. No daily limit.", "Every tool Maya has.", "More characters.");

    public static boolean a(C8962z0 c8962z0, boolean z) {
        switch (c8962z0.a.ordinal()) {
            case 1:
            case 2:
                if (!c8962z0.c && z) {
                    return true;
                }
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return false;
            default:
                throw new RuntimeException();
        }
    }

    public static List b(EnumC2202Ve0 enumC2202Ve0, boolean z) {
        boolean z2;
        if (enumC2202Ve0 == EnumC2202Ve0.N) {
            return H30.N;
        }
        switch (enumC2202Ve0.ordinal()) {
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                z2 = false;
                break;
            case 1:
            case 2:
                z2 = true;
                break;
            default:
                throw new RuntimeException();
        }
        A0 a0 = A0.Q;
        A0 a02 = A0.P;
        return (!z2 || z) ? TK.m(a02, a0) : TK.m(A0.N, A0.O, a02, a0);
    }
}
