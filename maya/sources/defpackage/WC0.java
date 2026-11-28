package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class WC0 {
    public static final WC0 a = new Object();

    /* JADX WARN: Removed duplicated region for block: B:19:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList a(VC0 vc0, VC0 vc02, UC0 uc0) {
        XC0 xc0;
        Double d;
        Double d2;
        Double d3;
        Double c;
        double doubleValue;
        Double d4;
        Double d5;
        Double c2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = SK.d0(vc02.i, vc0.i).iterator();
        while (it.hasNext()) {
            hashSet.add(((SC0) it.next()).c);
        }
        XC0 xc02 = XC0.X;
        XC0 xc03 = XC0.V;
        boolean b = b(hashSet, xc02, xc03);
        double d6 = uc0.a;
        if (b && (c2 = c((d4 = vc0.d), (d5 = vc02.d))) != null) {
            double doubleValue2 = c2.doubleValue();
            if (doubleValue2 >= d6) {
                xc0 = xc03;
                arrayList.add(new TC0("CPL", AbstractC6454oy.g(AbstractC8195vw.o("Cost per lead ", f(0, doubleValue2), "% badh gaya (", d(d5), " -> "), d(d4), "). Creative, audience ya landing page check karo.")));
                if (b(hashSet, xc02, XC0.W) && (c = c((d2 = vc0.e), (d3 = vc02.e))) != null) {
                    doubleValue = c.doubleValue();
                    if (doubleValue >= d6) {
                        arrayList.add(new TC0("CPA", AbstractC6454oy.g(AbstractC8195vw.o("Cost per conversion ", f(0, doubleValue), "% badh gaya (", d(d3), " -> "), d(d2), ").")));
                    }
                }
                d = vc0.f;
                if (d != null) {
                    double doubleValue3 = d.doubleValue() * 100;
                    double d7 = uc0.b;
                    if (doubleValue3 < d7) {
                        arrayList.add(new TC0("Conversion rate", "Conversion rate " + f(1, doubleValue3) + "% hai (" + d7 + "% se kam) - page ka CTA, speed aur offer dekho."));
                    }
                }
                if (b(hashSet, xc0)) {
                    Map map = vc0.c;
                    XC0 xc04 = xc0;
                    Double d8 = (Double) map.get(xc04);
                    Map map2 = vc02.c;
                    Double c3 = c(d8, (Double) map2.get(xc04));
                    if (c3 != null) {
                        double doubleValue4 = c3.doubleValue();
                        if (doubleValue4 <= (-uc0.c)) {
                            arrayList.add(new TC0("Leads", AbstractC6454oy.g(AbstractC8195vw.o("Leads ", f(0, -doubleValue4), "% gire (", e((Double) map2.get(xc04)), " -> "), e((Double) map.get(xc04)), ").")));
                        }
                    }
                }
                if (!hashSet.isEmpty()) {
                    arrayList.add(new TC0("Data", SK.R(hashSet, ", ", null, null, C0619Fy0.d0, 30).concat(" ka comparison nahi kiya - koi entry period ke andar poori nahi aati (jaise hafte ki entry jo do mahinon me baant jaati hai). Usi period ke hisaab se entry karo to comparison saaf aayega.")));
                }
                return arrayList;
            }
        }
        xc0 = xc03;
        if (b(hashSet, xc02, XC0.W)) {
            doubleValue = c.doubleValue();
            if (doubleValue >= d6) {
            }
        }
        d = vc0.f;
        if (d != null) {
        }
        if (b(hashSet, xc0)) {
        }
        if (!hashSet.isEmpty()) {
        }
        return arrayList;
    }

    public static final boolean b(HashSet hashSet, XC0... xc0Arr) {
        for (XC0 xc0 : xc0Arr) {
            if (hashSet.contains(xc0)) {
                return false;
            }
        }
        return true;
    }

    public static Double c(Double d, Double d2) {
        if (d == null || d2 == null || TX2.a(d2, 0.0d)) {
            return null;
        }
        return Double.valueOf(((d.doubleValue() - d2.doubleValue()) / d2.doubleValue()) * 100.0d);
    }

    public static String d(Double d) {
        return d == null ? "data nahi" : "Rs ".concat(e(d));
    }

    public static String e(Double d) {
        return d == null ? "data nahi" : (!TX2.a(d, Math.floor(d.doubleValue())) || d.doubleValue() >= 1.0E12d) ? String.format(Locale.ENGLISH, "%,.1f", Arrays.copyOf(new Object[]{d}, 1)) : String.format(Locale.ENGLISH, "%,d", Arrays.copyOf(new Object[]{Long.valueOf((long) d.doubleValue())}, 1));
    }

    public static String f(int i, double d) {
        return i == 0 ? String.format(Locale.ENGLISH, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static String h(VC0 vc0) {
        List list = vc0.i;
        if (list.isEmpty()) {
            return null;
        }
        return list.size() + " entry is period me poori nahi aati, isliye gini nahi gayi: " + SK.R(SK.l0(list, 4), "; ", null, null, C0619Fy0.e0, 30) + (list.size() > 4 ? " aur baaki." : ".");
    }

    public static VC0 i(List list, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            SC0 sc0 = (SC0) obj;
            if (sc0.f >= j && sc0.g <= j2) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            SC0 sc02 = (SC0) obj2;
            if (sc02.f <= j2 && sc02.g >= j) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            SC0 sc03 = (SC0) next;
            if (sc03.f < j || sc03.g > j2) {
                arrayList3.add(next);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            XC0 xc0 = ((SC0) next2).c;
            Object obj3 = linkedHashMap.get(xc0);
            if (obj3 == null) {
                obj3 = new ArrayList();
                linkedHashMap.put(xc0, obj3);
            }
            ((List) obj3).add(next2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(CP0.e(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterator it3 = ((List) entry.getValue()).iterator();
            double d = 0.0d;
            while (it3.hasNext()) {
                d += ((SC0) it3.next()).d;
            }
            linkedHashMap2.put(key, Double.valueOf(d));
        }
        XC0 xc02 = XC0.X;
        XC0 xc03 = XC0.V;
        Double j3 = j(linkedHashMap2, xc02, xc03);
        XC0 xc04 = XC0.W;
        Double j4 = j(linkedHashMap2, xc02, xc04);
        XC0 xc05 = XC0.U;
        Double j5 = j(linkedHashMap2, xc04, xc05);
        Double j6 = j(linkedHashMap2, xc03, xc05);
        ArrayList arrayList4 = new ArrayList(UK.t(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            AbstractC8195vw.w(((SC0) it4.next()).h, arrayList4);
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            Object next3 = it5.next();
            if (((String) next3).length() > 0) {
                arrayList5.add(next3);
            }
        }
        return new VC0(j, j2, linkedHashMap2, j3, j4, j5, j6, SK.E(arrayList5), arrayList3);
    }

    public static final Double j(LinkedHashMap linkedHashMap, XC0 xc0, XC0 xc02) {
        Double d = (Double) linkedHashMap.get(xc0);
        if (d == null) {
            return null;
        }
        double doubleValue = d.doubleValue();
        Double d2 = (Double) linkedHashMap.get(xc02);
        if (d2 == null) {
            return null;
        }
        double doubleValue2 = d2.doubleValue();
        if (doubleValue2 <= 0.0d) {
            return null;
        }
        return Double.valueOf(doubleValue / doubleValue2);
    }

    public final String g(Double d, Double d2) {
        if (d2.doubleValue() <= 0.0d) {
            return null;
        }
        if (d == null) {
            return AbstractC1815Rl1.g("data nahi / ", e(d2), " (number bataya hi nahi gaya)");
        }
        StringBuilder h = AbstractC8232w42.h(e(d), " / ", e(d2), " (", f(0, (d.doubleValue() / d2.doubleValue()) * 100));
        h.append("%)");
        return h.toString();
    }
}
