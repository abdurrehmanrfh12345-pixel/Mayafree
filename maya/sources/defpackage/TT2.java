package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class TT2 {
    public static C1854Rv0 a;

    /* JADX WARN: Removed duplicated region for block: B:109:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02be A[LOOP:10: B:118:0x02b6->B:120:0x02be, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03a1 A[LOOP:14: B:159:0x039b->B:161:0x03a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b9 A[LOOP:5: B:66:0x01b3->B:68:0x01b9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CD1 a(UC1 uc1, ArrayList arrayList, ArrayList arrayList2, ED1 ed1, long j, C4497h81 c4497h81, boolean z) {
        boolean z2;
        int i;
        ED1 ed12;
        int e;
        Iterator it;
        Iterator it2;
        ArrayList arrayList3;
        Iterator it3;
        Iterator it4;
        Iterator it5;
        int i2;
        int i3;
        String str;
        ArrayList arrayList4 = new ArrayList();
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            Object next = it6.next();
            if (!((O71) next).b() && (!AbstractC2396Xa2.p(r7.b))) {
                arrayList4.add(next);
            }
        }
        if (!z && ed1 != null) {
            long j2 = ed1.a;
            if (j - j2 < 86400000 && j >= j2) {
                z2 = false;
                if (z2) {
                    i = 10;
                    ed12 = ed1;
                } else {
                    List list = ZC1.a;
                    String c = ZC1.c(uc1, 3000);
                    List<DD1> k0 = SK.k0(arrayList, new C7107ra(new C8403wl1(17), 25));
                    StringBuilder sb = new StringBuilder();
                    ArrayList arrayList5 = new ArrayList();
                    for (DD1 dd1 : k0) {
                        String c2 = c(dd1, c4497h81);
                        if (c2.length() + sb.length() + 1 > 1200) {
                            break;
                        }
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        sb.append(c2);
                        arrayList5.add(Long.valueOf(dd1.a));
                    }
                    int length = 12500 - ((sb.length() + (c.length() + 79)) + 18);
                    ArrayList arrayList6 = new ArrayList();
                    for (O71 o71 : SK.k0(arrayList4, new C7107ra(new RG0(3, j), 26))) {
                        int length2 = d(o71, c4497h81).length() + 1;
                        if (length2 <= length) {
                            length -= length2;
                            arrayList6.add(o71);
                        }
                    }
                    C9196zw0 v0 = SK.v0(AbstractC4997j81.a);
                    int e2 = CP0.e(UK.t(v0, 10));
                    if (e2 < 16) {
                        e2 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(e2);
                    Iterator it7 = v0.iterator();
                    while (true) {
                        A10 a10 = (A10) it7;
                        if (!a10.O.hasNext()) {
                            break;
                        }
                        C8946yw0 c8946yw0 = (C8946yw0) a10.next();
                        linkedHashMap.put((String) c8946yw0.b, Integer.valueOf(c8946yw0.a));
                    }
                    List k02 = SK.k0(arrayList6, new C7107ra(new C7107ra(new FQ0(linkedHashMap, 1), 27), 28));
                    ArrayList arrayList7 = new ArrayList(UK.t(k02, 10));
                    Iterator it8 = k02.iterator();
                    while (it8.hasNext()) {
                        arrayList7.add(Long.valueOf(((O71) it8.next()).a));
                    }
                    i = 10;
                    ed12 = new ED1(j, c, sb.toString(), arrayList5, arrayList7);
                }
                StringBuilder sb2 = new StringBuilder("[MEMORY]");
                String str2 = ed12.b;
                b(sb2, "## Profile card (user ke baare me)", str2);
                b(sb2, "## Documents user ne diye (rakhe hue)", ed12.c);
                e = CP0.e(UK.t(arrayList4, i));
                if (e < 16) {
                    e = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(e);
                it = arrayList4.iterator();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    linkedHashMap2.put(Long.valueOf(((O71) next2).a), next2);
                }
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                List list2 = ed12.e;
                it2 = list2.iterator();
                while (it2.hasNext()) {
                    long longValue = ((Number) it2.next()).longValue();
                    O71 o712 = (O71) linkedHashMap2.get(Long.valueOf(longValue));
                    if (o712 != null) {
                        arrayList8.add(Long.valueOf(longValue));
                        str = d(o712, c4497h81);
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        arrayList9.add(str);
                    }
                }
                b(sb2, "## Yaadein", SK.R(arrayList9, "\n", null, null, null, 62));
                arrayList3 = new ArrayList();
                List list3 = ZC1.a;
                String c3 = ZC1.c(uc1, 3000);
                List S = AbstractC1564Pa2.S(str2);
                ArrayList arrayList10 = new ArrayList();
                for (Object obj : S) {
                    if (!AbstractC2396Xa2.p((String) obj)) {
                        arrayList10.add(obj);
                    }
                }
                Set<String> t0 = SK.t0(arrayList10);
                List S2 = AbstractC1564Pa2.S(c3);
                ArrayList arrayList11 = new ArrayList();
                for (Object obj2 : S2) {
                    if (!AbstractC2396Xa2.p((String) obj2)) {
                        arrayList11.add(obj2);
                    }
                }
                it3 = arrayList11.iterator();
                while (it3.hasNext()) {
                    String str3 = (String) it3.next();
                    if (!t0.contains(str3)) {
                        arrayList3.add("- Card update: " + str3);
                    }
                }
                ArrayList arrayList12 = new ArrayList(UK.t(arrayList11, i));
                it4 = arrayList11.iterator();
                while (it4.hasNext()) {
                    String str4 = (String) it4.next();
                    arrayList12.add(AbstractC1564Pa2.l0(str4, ':', str4));
                }
                Set t02 = SK.t0(arrayList12);
                for (String str5 : t0) {
                    String l0 = AbstractC1564Pa2.l0(str5, ':', str5);
                    if (!t02.contains(l0)) {
                        arrayList3.add("- Card update: " + l0 + " hata diya gaya");
                    }
                }
                for (DD1 dd12 : SK.k0(arrayList, new C7107ra(new C8403wl1(15), 23))) {
                    ArrayList arrayList13 = arrayList4;
                    if (!ed12.d.contains(Long.valueOf(dd12.a))) {
                        arrayList3.add("- Naya document: " + c(dd12, c4497h81));
                    }
                    arrayList4 = arrayList13;
                }
                HashSet o0 = SK.o0(list2);
                ArrayList arrayList14 = new ArrayList();
                it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    Object next3 = it5.next();
                    O71 o713 = (O71) next3;
                    if (!o0.contains(Long.valueOf(o713.a)) && o713.d > ed12.a) {
                        arrayList14.add(next3);
                    }
                }
                List<O71> k03 = SK.k0(arrayList14, new C7107ra(new C8403wl1(16), 24));
                HashMap hashMap = new HashMap();
                for (O71 o714 : k03) {
                    hashMap.put(Integer.valueOf(arrayList3.size()), Long.valueOf(o714.a));
                    arrayList3.add(d(o714, c4497h81));
                }
                if (!(!arrayList3.isEmpty())) {
                    i2 = 0;
                    if (((String) arrayList3.get(0)).length() + sb2.length() + 31 <= 15000) {
                        sb2.append("\n## Nayi yaadein (latest last)");
                        Iterator it9 = arrayList3.iterator();
                        int i4 = 0;
                        while (it9.hasNext()) {
                            int i5 = i4 + 1;
                            String str6 = (String) it9.next();
                            if (str6.length() + sb2.length() + 1 > 15000) {
                                i3 = arrayList3.size() - i4;
                                break;
                            }
                            sb2.append('\n');
                            sb2.append(str6);
                            Long l = (Long) hashMap.get(Integer.valueOf(i4));
                            if (l != null) {
                                arrayList8.add(l);
                            }
                            i4 = i5;
                        }
                    } else {
                        i3 = arrayList3.size();
                    }
                    return new CD1(sb2.length() == 8 ? "" : sb2.toString(), ed12, z2, arrayList8, i3);
                }
                i2 = 0;
                i3 = i2;
                return new CD1(sb2.length() == 8 ? "" : sb2.toString(), ed12, z2, arrayList8, i3);
            }
        }
        z2 = true;
        if (z2) {
        }
        StringBuilder sb22 = new StringBuilder("[MEMORY]");
        String str22 = ed12.b;
        b(sb22, "## Profile card (user ke baare me)", str22);
        b(sb22, "## Documents user ne diye (rakhe hue)", ed12.c);
        e = CP0.e(UK.t(arrayList4, i));
        if (e < 16) {
        }
        LinkedHashMap linkedHashMap22 = new LinkedHashMap(e);
        it = arrayList4.iterator();
        while (it.hasNext()) {
        }
        ArrayList arrayList82 = new ArrayList();
        ArrayList arrayList92 = new ArrayList();
        List list22 = ed12.e;
        it2 = list22.iterator();
        while (it2.hasNext()) {
        }
        b(sb22, "## Yaadein", SK.R(arrayList92, "\n", null, null, null, 62));
        arrayList3 = new ArrayList();
        List list32 = ZC1.a;
        String c32 = ZC1.c(uc1, 3000);
        List S3 = AbstractC1564Pa2.S(str22);
        ArrayList arrayList102 = new ArrayList();
        while (r3.hasNext()) {
        }
        Set<String> t03 = SK.t0(arrayList102);
        List S22 = AbstractC1564Pa2.S(c32);
        ArrayList arrayList112 = new ArrayList();
        while (r0.hasNext()) {
        }
        it3 = arrayList112.iterator();
        while (it3.hasNext()) {
        }
        ArrayList arrayList122 = new ArrayList(UK.t(arrayList112, i));
        it4 = arrayList112.iterator();
        while (it4.hasNext()) {
        }
        Set t022 = SK.t0(arrayList122);
        while (r3.hasNext()) {
        }
        while (r0.hasNext()) {
        }
        HashSet o02 = SK.o0(list22);
        ArrayList arrayList142 = new ArrayList();
        it5 = arrayList4.iterator();
        while (it5.hasNext()) {
        }
        List<O71> k032 = SK.k0(arrayList142, new C7107ra(new C8403wl1(16), 24));
        HashMap hashMap2 = new HashMap();
        while (r0.hasNext()) {
        }
        if (!(!arrayList3.isEmpty())) {
        }
        i3 = i2;
        return new CD1(sb22.length() == 8 ? "" : sb22.toString(), ed12, z2, arrayList82, i3);
    }

    public static final void b(StringBuilder sb, String str, String str2) {
        if (AbstractC2396Xa2.p(str2)) {
            return;
        }
        sb.append('\n');
        sb.append(str);
        sb.append('\n');
        sb.append(str2);
    }

    public static String c(DD1 dd1, C4497h81 c4497h81) {
        Object l = c4497h81.l(Long.valueOf(dd1.c));
        String str = dd1.d;
        return "- " + dd1.b + " (" + l + ")" + (AbstractC2396Xa2.p(str) ^ true ? ": ".concat(str) : "");
    }

    public static String d(O71 o71, C4497h81 c4497h81) {
        String str = o71.e;
        String str2 = TX2.b(str, "pc") ? "PC · " : TX2.b(str, "android") ? "Phone · " : "";
        String str3 = TX2.b(o71.l, "document") ? "document · " : "";
        Object l = c4497h81.l(Long.valueOf(o71.d));
        StringBuilder sb = new StringBuilder("- ");
        AbstractC3637di0.o(sb, o71.b, " (", str3, str2);
        sb.append(l);
        sb.append(")");
        return sb.toString();
    }

    public static void e(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            LD2.a(window, z);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static final void f(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException(AbstractC6454oy.e(i, i2, "both minLines ", " and maxLines ", " must be greater than zero").toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i, i2, "minLines ", " must be less than or equal to maxLines ").toString());
        }
    }
}
