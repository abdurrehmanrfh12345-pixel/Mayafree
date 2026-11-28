package defpackage;

import java.util.Locale;

/* renamed from: Rb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1775Rb1 {
    public static final C1671Qb1 a;

    /* JADX WARN: Type inference failed for: r0v0, types: [Qb1, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.b = -1073741824;
        obj.c = 1;
        a = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0883Im0 a(String str, int i, String str2) {
        boolean z;
        C0883Im0 c0883Im0;
        boolean z2 = false;
        if (str != null) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = AbstractC2442Xm0.a;
            if (AbstractC1564Pa2.x(str, "[user hansa", false)) {
                z = true;
                if (str != null) {
                    InterfaceC0543Ff0 interfaceC0543Ff02 = AbstractC2442Xm0.a;
                    if (AbstractC1564Pa2.x(str, "[user ro raha", false)) {
                        z2 = true;
                    }
                }
                KM1 a2 = MM1.a(str2);
                if (!z2) {
                    return new C0883Im0(4, "cry");
                }
                if (a2 != null) {
                    c0883Im0 = new C0883Im0(4, (z ? "laugh_sad_words:" : "sad_words:").concat(a2.name().toLowerCase(Locale.ROOT)));
                } else {
                    if (z && i >= 3) {
                        return new C0883Im0(2, "laugh");
                    }
                    if (!z) {
                        return new C0883Im0(1, "-");
                    }
                    c0883Im0 = new C0883Im0(3, "laugh_cooldown");
                }
                return c0883Im0;
            }
        }
        z = false;
        if (str != null) {
        }
        KM1 a22 = MM1.a(str2);
        if (!z2) {
        }
    }
}
