package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: iD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4767iD0 {
    public static final Set a = AbstractC7835uU1.h("on", "off", "the", "a", "an", "to", "of", "in", "and", "or", "tap", "click", "press", "button", "icon", "here", "now", "me", "pe", "par", "ko", "ka", "ki", "ke", "se", "karo", "kar", "do", "wala", "wali", "option", "menu", "item", "link", "tab");

    public static double a(String str, String str2) {
        int i;
        String p0 = AbstractC1564Pa2.p0(80, str);
        String p02 = AbstractC1564Pa2.p0(80, str2);
        int max = Math.max(p0.length(), p02.length());
        if (max == 0) {
            return 0.0d;
        }
        if (p0.length() == 0) {
            i = p02.length();
        } else if (p02.length() == 0) {
            i = p0.length();
        } else {
            int length = p02.length() + 1;
            int[] iArr = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                iArr[i2] = i2;
            }
            int[] iArr2 = new int[p02.length() + 1];
            int length2 = p0.length();
            if (1 <= length2) {
                int i3 = 1;
                while (true) {
                    iArr2[0] = i3;
                    int length3 = p02.length();
                    if (1 <= length3) {
                        int i4 = 1;
                        while (true) {
                            int i5 = i4 - 1;
                            iArr2[i4] = Math.min(iArr2[i5] + 1, Math.min(iArr[i4] + 1, iArr[i5] + (p0.charAt(i3 + (-1)) == p02.charAt(i5) ? 0 : 1)));
                            if (i4 == length3) {
                                break;
                            }
                            i4++;
                        }
                    }
                    AbstractC6140ni.j(0, 0, 14, iArr2, iArr);
                    if (i3 == length2) {
                        break;
                    }
                    i3++;
                }
            }
            i = iArr[p02.length()];
        }
        return 1.0d - (i / max);
    }

    public static C2177Uy b(List list) {
        if (list.isEmpty()) {
            return null;
        }
        C2177Uy c2177Uy = (C2177Uy) list.get(0);
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((C2177Uy) it.next()).e.h(c2177Uy.e)) {
                    return null;
                }
            }
        }
        return (C2177Uy) SK.K(SK.k0(list, AbstractC6467p03.a(C0619Fy0.f0, C0619Fy0.g0)));
    }

    public static String c(String str) {
        int type;
        String c = AbstractC5543lJ2.c(str);
        StringBuilder sb = new StringBuilder(c.length());
        int length = c.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char charAt = c.charAt(i);
            if (Character.isLetterOrDigit(charAt) || (type = Character.getType(charAt)) == 6 || type == 8) {
                sb.append(charAt);
                z = false;
            } else if (!z) {
                sb.append(' ');
                z = true;
            }
        }
        return AbstractC4244g8.l(sb);
    }
}
