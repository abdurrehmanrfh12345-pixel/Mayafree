package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: Bi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0141Bi2 {
    public static final C6534pH1 a = new C6534pH1("\u001b\\[[0-9;?]*[ -/]*[@-~]|\u001b\\][^\u0007]*(?:\u0007|\u001b\\\\)|\u001b[@-Z\\\\-_]");
    public static final List b = TK.m("npm ERR!", "E: ", "error:", "fatal:", "Traceback", "command not found", "No such file", "Permission denied", "cannot find", "Segmentation fault", "Killed", "Unable to locate");

    public static List a(String str) {
        List e0 = AbstractC1564Pa2.e0(str, new String[]{"\n"});
        ArrayList arrayList = new ArrayList(UK.t(e0, 10));
        Iterator it = e0.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String str2 = (String) next;
            if (str2.length() > 0) {
                List list = b;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        if (AbstractC1564Pa2.x(str2, (String) it3.next(), true)) {
                            arrayList2.add(next);
                            break;
                        }
                    }
                }
            }
        }
        return SK.l0(SK.E(arrayList2), 4);
    }

    public static String b(int i, String str) {
        C0037Ai2 c0037Ai2;
        if (str.length() <= i || (c0037Ai2 = (C0037Ai2) SK.N(0, c(i, str))) == null) {
            return str;
        }
        StringBuilder h = AbstractC1815Rl1.h("…(", c0037Ai2.d - 1, " line pehle hain, 'aur padho' bolo)\n");
        h.append(c0037Ai2.a);
        return h.toString();
    }

    public static List c(int i, String str) {
        int i2;
        if (str.length() == 0) {
            return H30.N;
        }
        List e0 = AbstractC1564Pa2.e0(str, new String[]{"\n"});
        ArrayList arrayList = new ArrayList();
        int size = e0.size();
        while (true) {
            i2 = 0;
            if (size <= 0) {
                break;
            }
            int i3 = size;
            while (i3 > 0) {
                int length = ((String) e0.get(i3 - 1)).length() + 1;
                if (i2 > 0 && i2 + length > i) {
                    break;
                }
                i2 += length;
                i3--;
            }
            int i4 = i3 == size ? size - 1 : i3;
            arrayList.add(new C1727Qp1(Integer.valueOf(i4), Integer.valueOf(size)));
            size = i4;
        }
        int size2 = arrayList.size();
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i5 = i2 + 1;
            if (i2 < 0) {
                TK.s();
                throw null;
            }
            C1727Qp1 c1727Qp1 = (C1727Qp1) next;
            int intValue = ((Number) c1727Qp1.N).intValue();
            int intValue2 = ((Number) c1727Qp1.O).intValue();
            arrayList2.add(new C0037Ai2(i5, size2, SK.R(e0.subList(intValue, intValue2), "\n", null, null, null, 62), intValue + 1, intValue2, e0.size()));
            i2 = i5;
        }
        return arrayList2;
    }

    public static String d(String str) {
        String obj;
        if (str.length() == 0) {
            return "";
        }
        String g = a.g(str, "");
        StringBuilder sb = new StringBuilder(g.length());
        while (true) {
            int i = 0;
            for (String str2 : AbstractC1564Pa2.e0(g, new String[]{"\n"})) {
                if (AbstractC1564Pa2.K(str2, '\r', 0, false, 6) >= 0) {
                    str2 = AbstractC1564Pa2.j0(str2, '\r', str2);
                }
                StringBuilder sb2 = new StringBuilder();
                int length = str2.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char charAt = str2.charAt(i2);
                    if (charAt == '\t' || ((' ' <= charAt && charAt < 127) || charAt > 159)) {
                        sb2.append(charAt);
                    }
                }
                obj = AbstractC1564Pa2.u0(sb2.toString()).toString();
                if (AbstractC2396Xa2.p(obj)) {
                    i++;
                    if (i <= 1) {
                        sb.append('\n');
                    }
                }
            }
            return AbstractC1564Pa2.t0(sb.toString(), '\n');
            sb.append(obj);
            sb.append('\n');
        }
    }
}
