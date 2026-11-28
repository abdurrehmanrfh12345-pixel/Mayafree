package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: zs2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9182zs2 {
    public static final Map a = CP0.f(new C1727Qp1('0', 'o'), new C1727Qp1('1', 'i'), new C1727Qp1('3', 'e'), new C1727Qp1('4', 'a'), new C1727Qp1('5', 's'), new C1727Qp1('7', 't'), new C1727Qp1('8', 'b'), new C1727Qp1('@', 'a'), new C1727Qp1('$', 's'), new C1727Qp1('!', 'i'), new C1727Qp1('|', 'l'));

    public static AbstractC8932ys2 a(String str, boolean z) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        return (!d(obj) || z) ? new C8432ws2(obj) : C8682xs2.a;
    }

    public static String b(String str) {
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        return obj.length() == 0 ? "dost" : obj;
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            Character ch = (Character) a.get(Character.valueOf(charAt));
            if (ch != null) {
                charAt = ch.charValue();
            }
            if ('a' <= charAt && charAt < '{') {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static boolean d(String str) {
        String c = c(str);
        if (c.length() == 0) {
            return false;
        }
        if (AbstractC1564Pa2.x(c, "hunter", false)) {
            return true;
        }
        if (c.length() <= 8 && e(c) <= 1) {
            return true;
        }
        List p = AbstractC8195vw.p("[\\s\\-_.,/]+", 0, str);
        ArrayList arrayList = new ArrayList(UK.t(p, 10));
        Iterator it = p.iterator();
        while (it.hasNext()) {
            arrayList.add(c((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            if (str2.length() >= 5 && e(str2) <= 1) {
                return true;
            }
        }
        return false;
    }

    public static int e(String str) {
        if (str.equals("hunter")) {
            return 0;
        }
        if (str.length() == 0) {
            return 6;
        }
        if ("hunter".length() == 0) {
            return str.length();
        }
        int[] iArr = new int[7];
        for (int i = 0; i < 7; i++) {
            iArr[i] = i;
        }
        int[] iArr2 = new int[7];
        int length = str.length();
        if (1 <= length) {
            int i2 = 1;
            while (true) {
                int[] iArr3 = iArr;
                iArr = iArr2;
                iArr2 = iArr3;
                iArr[0] = i2;
                int i3 = 1;
                while (true) {
                    int i4 = i3 - 1;
                    iArr[i3] = Math.min(iArr[i4] + 1, Math.min(iArr2[i3] + 1, iArr2[i4] + (str.charAt(i2 + (-1)) == "hunter".charAt(i4) ? 0 : 1)));
                    if (i3 == 6) {
                        break;
                    }
                    i3++;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return iArr[6];
    }
}
