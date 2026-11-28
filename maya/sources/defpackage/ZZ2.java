package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ZZ2 {
    public static boolean a(int i, String str) {
        char charAt = str.charAt(i);
        if (charAt != '\n' && !AbstractC1564Pa2.y(".?!।", charAt)) {
            return false;
        }
        int i2 = i + 1;
        if (i2 >= str.length() || !AbstractC5857mZ2.c(str.charAt(i2))) {
            return charAt == '\n';
        }
        if (charAt == '.' && i > 0) {
            int i3 = i - 1;
            if (Character.isDigit(str.charAt(i3)) || str.charAt(i3) == '.') {
                return false;
            }
        }
        return true;
    }

    public static String b(String str, String str2) {
        List e0 = AbstractC1564Pa2.e0(AbstractC1564Pa2.Z(str, "\n"), new String[]{"\n"});
        List e02 = AbstractC1564Pa2.e0(AbstractC1564Pa2.X("\n", str2), new String[]{"\n"});
        int min = Math.min(30, Math.min(e0.size(), e02.size()));
        while (true) {
            if (min <= 0) {
                min = 0;
                break;
            }
            List subList = e0.subList(e0.size() - min, e0.size());
            ArrayList arrayList = new ArrayList(UK.t(subList, 10));
            Iterator it = subList.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC1564Pa2.u0((String) it.next()).toString());
            }
            List subList2 = e02.subList(0, min);
            ArrayList arrayList2 = new ArrayList(UK.t(subList2, 10));
            Iterator it2 = subList2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(AbstractC1564Pa2.u0((String) it2.next()).toString());
            }
            if (arrayList.equals(arrayList2) && (min >= 2 || AbstractC1564Pa2.s0((String) arrayList2.get(0)).toString().length() >= 20)) {
                break;
            }
            min--;
        }
        String R = SK.R(SK.F(e02, min), "\n", null, null, null, 62);
        if (!AbstractC2396Xa2.m(str, "\n", false) && str.length() != 0) {
            str = str.concat("\n");
        }
        return AbstractC5894mj.j(str, R);
    }

    public static AI c(C8035vI c8035vI, C7293sK c7293sK) {
        String str = c7293sK.a;
        if (c8035vI != null) {
            String str2 = c8035vI.a;
            if (TX2.b(str2, str)) {
                return new C9035zI(str2, c8035vI.c + 1, b(c8035vI.b, c7293sK.b));
            }
        }
        return new C8785yI(str);
    }

    public static AI d(C8035vI c8035vI, C6794qK c6794qK) {
        String str = c6794qK.a;
        boolean z = c8035vI != null && TX2.b(c8035vI.a, str);
        boolean z2 = c6794qK.c;
        if (z2 && !z) {
            return new C8785yI(str);
        }
        String str2 = c6794qK.b;
        if (!z) {
            return new C8285wI(new C8035vI(1, 0, str, str2), str2.length());
        }
        String str3 = c8035vI.b;
        if (z2) {
            str2 = b(str3, str2);
        } else if (str2.length() <= str3.length()) {
            str2 = str3;
        }
        int length = str2.length() - str3.length();
        int i = c8035vI.c + 1;
        int i2 = length < 200 ? c8035vI.d + 1 : 0;
        String str4 = c8035vI.a;
        return i2 >= 2 ? new C8535xI(1, i, str2.length(), str4) : i > 8 ? new C8535xI(2, i, str2.length(), str4) : new C8285wI(new C8035vI(i, i2, str4, str2), length);
    }

    public static List e(int i, String str) {
        int i2;
        int i3;
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (i <= 0 || obj.length() <= i) {
            return Collections.singletonList(obj);
        }
        int min = Math.min(i, obj.length() - 1);
        int i4 = 12;
        while (true) {
            if (i4 >= min) {
                i2 = -1;
                break;
            }
            if (a(i4, obj)) {
                i2 = i4 + 1;
                break;
            }
            i4++;
        }
        if (i2 <= 0 || i2 >= obj.length()) {
            return Collections.singletonList(obj);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(AbstractC1564Pa2.s0(obj.substring(0, i2)).toString());
        String obj2 = AbstractC1564Pa2.s0(obj.substring(i2)).toString();
        while (obj2.length() > i) {
            int min2 = Math.min(i, obj2.length() - 1) - 1;
            while (true) {
                if (min2 < 12) {
                    i3 = -1;
                    break;
                }
                if (a(min2, obj2)) {
                    i3 = min2 + 1;
                    break;
                }
                min2--;
            }
            if (i3 <= 0 || i3 >= obj2.length()) {
                break;
            }
            arrayList.add(AbstractC1564Pa2.s0(obj2.substring(0, i3)).toString());
            obj2 = AbstractC1564Pa2.s0(obj2.substring(i3)).toString();
        }
        if (obj2.length() > 0) {
            arrayList.add(obj2);
        }
        return arrayList;
    }
}
