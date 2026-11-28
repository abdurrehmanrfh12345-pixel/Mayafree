package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class JY2 {
    public static final int a(AbstractC8052vM0 abstractC8052vM0, C0683Go0 c0683Go0) {
        AbstractC8052vM0 E0 = abstractC8052vM0.E0();
        if (E0 == null) {
            EX2.e("Child of " + abstractC8052vM0 + " cannot be null when calculating alignment line");
            throw null;
        }
        if (abstractC8052vM0.I0().c().containsKey(c0683Go0)) {
            Integer num = (Integer) abstractC8052vM0.I0().c().get(c0683Go0);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int j0 = E0.j0(c0683Go0);
        if (j0 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        E0.T = true;
        abstractC8052vM0.U = true;
        abstractC8052vM0.M0();
        E0.T = false;
        abstractC8052vM0.U = false;
        return j0 + ((int) (c0683Go0 instanceof C0683Go0 ? E0.K0() & 4294967295L : E0.K0() >> 32));
    }

    public static List b(String str, C8655xm c8655xm) {
        if (str.length() == 0) {
            return H30.N;
        }
        if (c8655xm.a) {
            if (C6824qR1.n.a(str)) {
                c8655xm.a = false;
            }
            return Collections.singletonList(new C6074nR1(0, "[private key hidden]", str.length()));
        }
        if (C6824qR1.m.a(str)) {
            c8655xm.a = !C6824qR1.n.a(str);
            return Collections.singletonList(new C6074nR1(0, "[private key hidden]", str.length()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = C6824qR1.l.iterator();
        while (it.hasNext()) {
            YK.w((Iterable) ((InterfaceC0543Ff0) it.next()).l(str), arrayList);
        }
        if (arrayList.size() > 1) {
            List<C6074nR1> k0 = SK.k0(arrayList, new C6324oR1(new C8403wl1(22), 0));
            arrayList = new ArrayList(k0.size());
            for (C6074nR1 c6074nR1 : k0) {
                C6074nR1 c6074nR12 = (C6074nR1) SK.T(arrayList);
                if (c6074nR12 != null) {
                    int i = c6074nR1.a;
                    int i2 = c6074nR12.b;
                    if (i < i2) {
                        int i3 = c6074nR1.b;
                        if (i3 > i2) {
                            arrayList.set(arrayList.size() - 1, new C6074nR1(c6074nR12.a, c6074nR12.c, i3));
                        }
                    }
                }
                arrayList.add(c6074nR1);
            }
        }
        return arrayList;
    }

    public static String c(int i, String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        ArrayList arrayList = new ArrayList(lowerCase.length());
        int i2 = 0;
        while (true) {
            char c = '-';
            if (i2 >= lowerCase.length()) {
                break;
            }
            char charAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(charAt)) {
                c = charAt;
            }
            arrayList.add(Character.valueOf(c));
            i2++;
        }
        List d0 = AbstractC1564Pa2.d0(SK.R(arrayList, "", null, null, null, 62), new char[]{'-'}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String p0 = AbstractC1564Pa2.p0(40, SK.R(arrayList2, "-", null, null, null, 62));
        if (p0.length() == 0) {
            p0 = "carousel";
        }
        return AbstractC4244g8.k(p0, i + 1, "-");
    }

    public static String d(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        return (obj.length() == 0 || AbstractC2396Xa2.u(obj, "@", false)) ? obj : "@".concat(obj);
    }
}
