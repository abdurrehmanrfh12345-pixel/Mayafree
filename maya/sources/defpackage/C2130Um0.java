package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* renamed from: Um0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2130Um0 {
    public final int a;
    public final EnumC2234Vm0 b;
    public final float c;
    public final int d;
    public final boolean e;
    public final int f;
    public final float g;

    public C2130Um0(int i, EnumC2234Vm0 enumC2234Vm0, float f, int i2, boolean z, int i3, float f2, int i4) {
        z = (i4 & 16) != 0 ? false : z;
        i3 = (i4 & 32) != 0 ? 0 : i3;
        f2 = (i4 & 64) != 0 ? Float.NaN : f2;
        this.a = i;
        this.b = enumC2234Vm0;
        this.c = f;
        this.d = i2;
        this.e = z;
        this.f = i3;
        this.g = f2;
    }

    public final String a() {
        InterfaceC0543Ff0 interfaceC0543Ff0 = AbstractC2442Xm0.a;
        int C = AbstractC8195vw.C(this.a);
        EnumC2234Vm0 enumC2234Vm0 = this.b;
        if (C != 0) {
            if (C == 1) {
                return enumC2234Vm0 == EnumC2234Vm0.Q ? "[user ro raha lagta hai, kuch bola nahi]" : "[user ro raha lagta hai]";
            }
            throw new RuntimeException();
        }
        int ordinal = enumC2234Vm0.ordinal();
        if (ordinal == 0) {
            return "[user hansa: baat se pehle]";
        }
        if (ordinal == 1) {
            return "[user hansa: baat ke beech]";
        }
        if (ordinal == 2) {
            return "[user hansa: baat ke baad]";
        }
        if (ordinal == 3) {
            return "[user hansa, kuch bola nahi]";
        }
        if (ordinal == 4) {
            return "[user hansa jab tum bol rahi thi]";
        }
        throw new RuntimeException();
    }

    public final String toString() {
        String str;
        String sb;
        int i = this.a;
        if (i == 1) {
            str = "LAUGH";
        } else {
            if (i != 2) {
                throw null;
            }
            str = "CRY";
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        String lowerCase2 = this.b.name().toLowerCase(locale);
        String format = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.c)}, 1));
        float f = this.g;
        if (Float.isNaN(f)) {
            sb = "";
        } else {
            StringBuilder g = AbstractC8232w42.g(" head=", String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1)), " by_head=");
            g.append(this.f);
            sb = g.toString();
        }
        String str2 = this.e ? " by=syllables" : "";
        StringBuilder h = AbstractC8232w42.h(lowerCase, "/", lowerCase2, " peak=", format);
        h.append(" n=");
        h.append(this.d);
        h.append(sb);
        h.append(str2);
        return h.toString();
    }
}
