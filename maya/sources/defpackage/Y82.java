package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Y82 {
    public static final C8502x92 a = C8502x92.a;
    public static final List b = TK.m(100, 10, 20, 15, 5);

    public static W82 a(String str, String str2, String str3, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (str2.length() > 0) {
            C8252w92 c8252w92 = W82.c;
            W82 s = L03.s(str, (List) interfaceC0543Ff0.l(new C4720i12(str2)));
            if (s.a()) {
                return s;
            }
        }
        C8252w92 c8252w922 = W82.c;
        return L03.s(str, (List) interfaceC0543Ff0.l(new C5471l12(str3)));
    }

    public static W82 b(String str) {
        C0161Bn2 c0161Bn2 = C0161Bn2.a;
        String d = C0161Bn2.d(str);
        if (AbstractC2396Xa2.p(d)) {
            d = "Boss";
        }
        return a(d.concat(", tumhare phone ko kisi ne haath lagaya hai."), AbstractC1564Pa2.s0(str).toString(), "Boss", RU1.q0);
    }

    public static W82 c(String str) {
        a.getClass();
        return str != null ? e(C8502x92.s, new C1727Qp1("name", new C4720i12(str))) : e(C8502x92.t, new C1727Qp1[0]);
    }

    public static W82 d(int i, String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() <= 0 || AbstractC1564Pa2.x(obj, "maya", true)) {
            obj = null;
        }
        String str2 = "Hello";
        String str3 = (4 > i || i >= 12) ? (12 > i || i >= 17) ? (17 > i || i >= 21) ? "Hello" : "Good evening" : "Good afternoon" : "Good morning";
        String l = obj != null ? AbstractC2628Zg2.l(str3, ", ", obj, "!") : str3.concat("!");
        if (4 <= i && i < 12) {
            str2 = "Good morning";
        } else if (12 <= i && i < 17) {
            str2 = "Good afternoon";
        } else if (17 <= i && i < 21) {
            str2 = "Good evening";
        }
        C5471l12 c5471l12 = new C5471l12(str2);
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        C8252w92 c8252w92 = W82.c;
        a.getClass();
        W82 s = L03.s(l, Collections.singletonList(new C1955Su1(C8502x92.X, CP0.f(new C1727Qp1("greet", c5471l12), new C1727Qp1("name", new C4720i12(obj2))))));
        return s.a() ? s : L03.s(l, Collections.singletonList(new C1955Su1(C8502x92.W, Collections.singletonMap("greet", c5471l12))));
    }

    public static W82 e(C8252w92 c8252w92, C1727Qp1... c1727Qp1Arr) {
        C8252w92 c8252w922 = W82.c;
        List singletonList = Collections.singletonList(new C1955Su1(c8252w92, CP0.f((C1727Qp1[]) Arrays.copyOf(c1727Qp1Arr, c1727Qp1Arr.length))));
        String v = L03.v(singletonList);
        return v == null ? L03.t("") : new W82(v, singletonList);
    }

    public static ArrayList f(List list) {
        ArrayList arrayList = new ArrayList();
        a.getClass();
        Iterator it = TK.m(C8502x92.b, C8502x92.c, C8502x92.d, C8502x92.e, C8502x92.f, C8502x92.g).iterator();
        while (it.hasNext()) {
            arrayList.add(e((C8252w92) it.next(), new C1727Qp1[0]));
        }
        List list2 = b;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(e(C8502x92.r, new C1727Qp1("n", new C4969j12(((Number) it2.next()).intValue()))));
        }
        Iterator it3 = TK.m(C8502x92.h, C8502x92.i, C8502x92.j, C8502x92.k, C8502x92.l, C8502x92.m).iterator();
        while (it3.hasNext()) {
            arrayList.add(e((C8252w92) it3.next(), new C1727Qp1[0]));
        }
        int i = 95;
        int b2 = RT2.b(95, 25, -5);
        if (b2 <= 95) {
            while (true) {
                if (!list2.contains(Integer.valueOf(i))) {
                    arrayList.add(e(C8502x92.r, new C1727Qp1("n", new C4969j12(i))));
                }
                if (i == b2) {
                    break;
                }
                i -= 5;
            }
        }
        arrayList.add(e(C8502x92.t, new C1727Qp1[0]));
        arrayList.add(e(C8502x92.v, new C1727Qp1[0]));
        arrayList.add(e(C8502x92.u, new C1727Qp1[0]));
        Iterator it4 = SK.E(list).iterator();
        while (it4.hasNext()) {
            arrayList.add(c((String) it4.next()));
        }
        for (int i2 = 99; i2 > 0; i2--) {
            if (i2 % 5 != 0) {
                arrayList.add(e(C8502x92.r, new C1727Qp1("n", new C4969j12(i2))));
            }
        }
        return arrayList;
    }
}
