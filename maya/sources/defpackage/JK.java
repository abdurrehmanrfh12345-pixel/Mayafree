package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class JK {
    public static final C6534pH1 b = new C6534pH1("^(<{7}|={7}|>{7})", EnumC6784qH1.MULTILINE);
    public final Context a;

    public JK(Context context) {
        this.a = context;
    }

    public static String g(JK jk, String str, String str2) {
        Object rk1;
        String l;
        try {
            rk1 = new C6534pH1(str2, EnumC6784qH1.IGNORE_CASE);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        C6534pH1 c6534pH1 = (C6534pH1) rk1;
        ArrayList arrayList = new ArrayList();
        for (String str3 : h(jk, str)) {
            if (BI.c(str3) && (l = jk.l(str, str3)) != null) {
                int i = 0;
                for (Object obj : AbstractC1564Pa2.e0(l, new String[]{"\n"})) {
                    int i2 = i + 1;
                    if (i < 0) {
                        TK.s();
                        throw null;
                    }
                    String str4 = (String) obj;
                    if (arrayList.size() < 40) {
                        if (c6534pH1 != null ? c6534pH1.a(str4) : AbstractC1564Pa2.x(str4, str2, true)) {
                            arrayList.add(AbstractC3637di0.l(str3, i2, ":", ": ", AbstractC8195vw.h(str4, 160)));
                        }
                    }
                    i = i2;
                }
            }
        }
        return arrayList.isEmpty() ? "koi match nahi mila." : SK.R(arrayList, "\n", null, null, null, 62);
    }

    public static List h(JK jk, String str) {
        File d = jk.d(str);
        if (!d.isDirectory()) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList();
        C0211Ca0 m = AbstractC1250Ma0.m(d, 1);
        C2394Xa0 c2394Xa0 = new C2394Xa0(XT1.f(new C0211Ca0(m.a, m.b, EG.g0, m.d, m.e, m.f), EG.h0));
        while (c2394Xa0.hasNext()) {
            File file = (File) c2394Xa0.next();
            if (arrayList.size() < 60) {
                arrayList.add(AbstractC1250Ma0.l(file, d).getPath().replace('\\', '/'));
            }
        }
        return SK.j0(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x022c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[LOOP:6: B:132:0x01d8->B:141:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(FI fi) {
        Object obj;
        boolean z;
        C3915ep0 c3915ep0;
        Object obj2;
        boolean a;
        boolean z2;
        String str;
        Integer k;
        int intValue;
        String str2;
        Integer k2;
        int i = 6;
        LinkedHashMap s = s(fi.a);
        Iterator it = s.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b((String) obj, fi.e)) {
                break;
            }
        }
        String str3 = (String) obj;
        if (str3 == null) {
            Set set = BI.a;
            str3 = BI.e(SK.q0(s.keySet()));
            if (str3 == null) {
                return "";
            }
        }
        if (!BI.b(str3)) {
            return "";
        }
        C6534pH1 c6534pH1 = C4166fp0.a;
        String str4 = (String) s.get(str3);
        if (str4 == null) {
            return "";
        }
        String c = C4166fp0.c(str4, s);
        ArrayList arrayList = new ArrayList();
        String lowerCase = c.toLowerCase(Locale.ROOT);
        if (!C4166fp0.e.a(c)) {
            arrayList.add(new C3915ep0("no-viewport", "viewport meta tag missing - phone par sab chhota dikhega"));
        }
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        Iterator it2 = SK.l0(XT1.o(XT1.f(XT1.j(C6534pH1.c(new C6534pH1("(?<![a-z-])width\\s*:\\s*([0-9][0-9][0-9]+)\\s*px", enumC6784qH1), c), C7652tl0.g0), C7652tl0.h0)), 3).iterator();
        while (it2.hasNext()) {
            arrayList.add(new C3915ep0("fixed-width", AbstractC5894mj.i("fixed width: ", ((Number) it2.next()).intValue(), "px - max-width + % use karo")));
        }
        if (!AbstractC1564Pa2.x(lowerCase, "@media", false)) {
            arrayList.add(new C3915ep0("no-media-query", "koi @media breakpoint nahi hai"));
        }
        if (!AbstractC1564Pa2.x(lowerCase, "flex", false) && !AbstractC1564Pa2.x(lowerCase, "grid", false) && !AbstractC1564Pa2.x(lowerCase, "%", false)) {
            arrayList.add(new C3915ep0("no-fluid-layout", "layout flex/grid/% pe nahi hai - reflow nahi hoga"));
        }
        C1486Oh0 c1486Oh0 = new C1486Oh0(C6534pH1.c(new C6534pH1("font-size\\s*:\\s*([0-9]+)\\s*px", enumC6784qH1), c));
        while (true) {
            if (!c1486Oh0.hasNext()) {
                z = false;
                break;
            }
            Integer k3 = AbstractC2292Wa2.k(10, (String) ((C3076bT0) ((C3577dT0) c1486Oh0.next()).a()).get(1));
            if ((k3 != null ? k3.intValue() : 99) < 12) {
                z = true;
                break;
            }
        }
        if (z) {
            arrayList.add(new C3915ep0("tiny-text", "12px se chhota text hai - phone par padha nahi jayega"));
        }
        C1486Oh0 c1486Oh02 = new C1486Oh0(C6534pH1.c(C4166fp0.h, c));
        while (true) {
            if (!c1486Oh02.hasNext()) {
                c3915ep0 = null;
                break;
            }
            C3577dT0 c3577dT0 = (C3577dT0) c1486Oh02.next();
            String str5 = (String) ((C3076bT0) c3577dT0.a()).get(1);
            String j0 = AbstractC1564Pa2.j0(str5, '}', str5);
            int O = AbstractC1564Pa2.O(2, j0, "<style", true);
            if (O >= 0) {
                String substring = j0.substring(O);
                j0 = AbstractC1564Pa2.h0(substring, '>', substring);
            }
            if (AbstractC1564Pa2.y(j0, '<')) {
                j0 = AbstractC1564Pa2.j0(j0, '>', j0);
            }
            String obj3 = AbstractC1564Pa2.s0(AbstractC1564Pa2.k0(j0, "*/")).toString();
            String str6 = (String) ((C3076bT0) c3577dT0.a()).get(2);
            if (obj3.length() != 0 && !AbstractC2396Xa2.u(obj3, "@", false)) {
                List d0 = AbstractC1564Pa2.d0(obj3, new char[]{','}, 0, i);
                if (!d0.isEmpty()) {
                    Iterator it3 = d0.iterator();
                    while (it3.hasNext()) {
                        String obj4 = AbstractC1564Pa2.s0((String) it3.next()).toString();
                        if (!AbstractC1564Pa2.x(obj4, "::", false)) {
                            char[] cArr = new char[i];
                            // fill-array-data instruction
                            cArr[0] = ' ';
                            cArr[1] = '>';
                            cArr[2] = '+';
                            cArr[3] = '~';
                            cArr[4] = '\t';
                            cArr[5] = '\n';
                            List d02 = AbstractC1564Pa2.d0(obj4, cArr, 0, i);
                            ListIterator listIterator = d02.listIterator(d02.size());
                            while (true) {
                                if (!listIterator.hasPrevious()) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = listIterator.previous();
                                if (!AbstractC2396Xa2.p((String) obj2)) {
                                    break;
                                }
                            }
                            String str7 = (String) obj2;
                            if (str7 != null) {
                                a = C4166fp0.i.a(str7);
                                if (!a) {
                                    z2 = false;
                                    break;
                                }
                            }
                        }
                        a = false;
                        if (!a) {
                        }
                    }
                }
                z2 = true;
                if (z2) {
                    continue;
                } else {
                    C3577dT0 a2 = YV2.a(C4166fp0.a("(?:min-)?height").N.matcher(str6), 0, str6);
                    if (a2 != null && (str = (String) ((C3076bT0) a2.a()).get(1)) != null && (k = AbstractC2292Wa2.k(10, str)) != null) {
                        int intValue2 = k.intValue();
                        if (intValue2 < 28) {
                            C2394Xa0 c2394Xa0 = new C2394Xa0(XT1.j(C6534pH1.c(C4166fp0.a("padding-(?:top|bottom)"), str6), C7652tl0.i0));
                            int i2 = 0;
                            while (c2394Xa0.hasNext()) {
                                i2 = ((Number) c2394Xa0.next()).intValue() + i2;
                            }
                            Integer valueOf = Integer.valueOf(i2);
                            if (!(i2 > 0)) {
                                valueOf = null;
                            }
                            if (valueOf != null) {
                                intValue = valueOf.intValue();
                            } else {
                                C3577dT0 a3 = YV2.a(C4166fp0.a("padding").N.matcher(str6), 0, str6);
                                intValue = (a3 == null || (str2 = (String) ((C3076bT0) a3.a()).get(1)) == null || (k2 = AbstractC2292Wa2.k(10, str2)) == null) ? 0 : k2.intValue() * 2;
                            }
                            int i3 = intValue + intValue2;
                            if (i3 < 28) {
                                c3915ep0 = new C3915ep0("small-tap-target", AbstractC5894mj.m(AbstractC5894mj.q("'", intValue2, AbstractC1564Pa2.p0(40, obj3), "' ki height ", "px hai (padding ke saath "), i3, "px) - thumb ke liye 28px chahiye. Isi selector me min-height 28px do."));
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i = 6;
                }
            }
        }
        if (c3915ep0 != null) {
            arrayList.add(c3915ep0);
        }
        if (AbstractC1564Pa2.x(lowerCase, "<img", false) && !AbstractC1564Pa2.x(lowerCase, "max-width", false)) {
            arrayList.add(new C3915ep0("img-overflow", "img ke liye max-width:100% nahi hai - image page se bahar niklegi"));
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("MOBILE CHECK - ye galtiyan mili hain, inhe theek karo:\n");
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            C3915ep0 c3915ep02 = (C3915ep0) it4.next();
            sb.append("- [");
            sb.append(c3915ep02.a);
            sb.append("] ");
            sb.append(c3915ep02.b);
            sb.append('\n');
        }
        return sb.toString();
    }

    public final File b(FI fi) {
        Object obj;
        Object obj2;
        String str = fi.a;
        LinkedHashMap s = s(str);
        Iterator it = s.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b((String) obj, fi.e)) {
                break;
            }
        }
        String str2 = (String) obj;
        if (str2 == null) {
            Set set = BI.a;
            str2 = BI.e(SK.q0(s.keySet()));
            if (str2 == null) {
                return null;
            }
        }
        if (!BI.b(str2)) {
            return null;
        }
        C6534pH1 c6534pH1 = C4166fp0.a;
        String str3 = (String) s.get(str2);
        if (str3 == null) {
            return null;
        }
        String c = C4166fp0.c(str3, s);
        File file = new File(j(str), "preview.html");
        try {
            AbstractC1250Ma0.o(file, c);
            obj2 = file;
        } catch (Throwable th) {
            obj2 = new RK1(th);
        }
        return (File) (obj2 instanceof RK1 ? null : obj2);
    }

    public final FI c(String str, String str2) {
        String g = BI.g(str);
        FI i = i(g);
        if (i != null) {
            return i;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String obj = AbstractC1564Pa2.s0(str).toString();
        FI fi = new FI(currentTimeMillis, currentTimeMillis, g, AbstractC2396Xa2.p(obj) ? g : obj, str2);
        d(g).mkdirs();
        r(fi);
        return fi;
    }

    public final File d(String str) {
        File file = new File(this.a.getExternalFilesDir(null), "code");
        file.mkdirs();
        return new File(file, str);
    }

    public final FI e(String str) {
        BK f = f(str);
        AK ak = f instanceof AK ? (AK) f : null;
        if (ak != null) {
            return ak.a;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final BK f(String str) {
        Object obj;
        Object obj2;
        Set set;
        Object c5536lI;
        int i;
        int i2 = 1;
        List<FI> k = k();
        boolean isEmpty = k.isEmpty();
        C9043zK c9043zK = C9043zK.a;
        if (isEmpty) {
            return c9043zK;
        }
        int e = CP0.e(UK.t(k, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        for (Object obj3 : k) {
            linkedHashMap.put(((FI) obj3).a, obj3);
        }
        Set set2 = AbstractC5786mI.a;
        ArrayList arrayList = new ArrayList(UK.t(k, 10));
        for (FI fi : k) {
            arrayList.add(new C4786iI(fi.a, fi.b));
        }
        boolean isEmpty2 = arrayList.isEmpty();
        C5286kI c5286kI = C5286kI.b;
        if (!isEmpty2) {
            String obj4 = AbstractC1564Pa2.s0(str).toString();
            if (obj4.length() != 0) {
                String g = BI.g(obj4);
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (TX2.b(((C4786iI) obj).a, g)) {
                        break;
                    }
                }
                C4786iI c4786iI = (C4786iI) obj;
                if (c4786iI != null) {
                    c5536lI = new C5536lI(c4786iI.a, true);
                } else {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it2.next();
                        if (AbstractC2396Xa2.o(AbstractC1564Pa2.s0(((C4786iI) obj2).b).toString(), obj4)) {
                            break;
                        }
                    }
                    C4786iI c4786iI2 = (C4786iI) obj2;
                    if (c4786iI2 != null) {
                        c5536lI = new C5536lI(c4786iI2.a, true);
                    } else {
                        char c = '-';
                        int i3 = 6;
                        List d0 = AbstractC1564Pa2.d0(g, new char[]{'-'}, 0, 6);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = d0.iterator();
                        while (true) {
                            boolean hasNext = it3.hasNext();
                            set = AbstractC5786mI.a;
                            if (!hasNext) {
                                break;
                            }
                            Object next = it3.next();
                            String str2 = (String) next;
                            if (str2.length() >= 3 && !set.contains(str2) && !AbstractC5786mI.b.contains(str2)) {
                                arrayList2.add(next);
                            }
                        }
                        List<String> E = SK.E(arrayList2);
                        if (!E.isEmpty()) {
                            int max = Math.max(1, (E.size() / 2) + 1);
                            ArrayList arrayList3 = new ArrayList(UK.t(arrayList, 10));
                            Iterator it4 = arrayList.iterator();
                            while (it4.hasNext()) {
                                C4786iI c4786iI3 = (C4786iI) it4.next();
                                String str3 = c4786iI3.a;
                                char[] cArr = new char[i2];
                                cArr[0] = c;
                                List d02 = AbstractC1564Pa2.d0(str3, cArr, 0, i3);
                                Set set3 = BI.a;
                                String g2 = BI.g(c4786iI3.b);
                                char[] cArr2 = new char[i2];
                                cArr2[0] = c;
                                ArrayList d03 = SK.d0(AbstractC1564Pa2.d0(g2, cArr2, 0, i3), d02);
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it5 = d03.iterator();
                                while (it5.hasNext()) {
                                    Object next2 = it5.next();
                                    String str4 = (String) next2;
                                    if (str4.length() >= 3 && !set.contains(str4)) {
                                        arrayList4.add(next2);
                                    }
                                }
                                List<String> E2 = SK.E(arrayList4);
                                if (E.isEmpty()) {
                                    i = 0;
                                } else {
                                    i = 0;
                                    for (String str5 : E) {
                                        if (!E2.isEmpty()) {
                                            for (String str6 : E2) {
                                                if (TX2.b(str6, str5) || AbstractC2396Xa2.u(str6, str5, false) || AbstractC2396Xa2.u(str5, str6, false)) {
                                                    i++;
                                                    if (i < 0) {
                                                        TK.r();
                                                        throw null;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList3.add(new C1727Qp1(c4786iI3, Integer.valueOf(i)));
                                i2 = 1;
                                c = '-';
                                i3 = 6;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it6 = arrayList3.iterator();
                            while (it6.hasNext()) {
                                Object next3 = it6.next();
                                if (((Number) ((C1727Qp1) next3).O).intValue() >= max) {
                                    arrayList5.add(next3);
                                }
                            }
                            List k0 = SK.k0(arrayList5, new C6108na(22));
                            if (!k0.isEmpty()) {
                                int intValue = ((Number) ((C1727Qp1) SK.K(k0)).O).intValue();
                                ArrayList arrayList6 = new ArrayList();
                                for (Object obj5 : k0) {
                                    if (((Number) ((C1727Qp1) obj5).O).intValue() == intValue) {
                                        arrayList6.add(obj5);
                                    }
                                }
                                if (arrayList6.size() > 1) {
                                    ArrayList arrayList7 = new ArrayList(UK.t(arrayList6, 10));
                                    Iterator it7 = arrayList6.iterator();
                                    while (it7.hasNext()) {
                                        arrayList7.add(((C4786iI) ((C1727Qp1) it7.next()).N).a);
                                    }
                                    c5536lI = new C5035jI(arrayList7);
                                } else {
                                    c5536lI = new C5536lI(((C4786iI) ((C1727Qp1) SK.K(k0)).N).a, false);
                                }
                            }
                        }
                    }
                }
                if (!(c5536lI instanceof C5536lI)) {
                    C5536lI c5536lI2 = (C5536lI) c5536lI;
                    FI fi2 = (FI) linkedHashMap.get(c5536lI2.b);
                    return fi2 != null ? new AK(fi2, c5536lI2.c) : c9043zK;
                }
                if (!(c5536lI instanceof C5035jI)) {
                    if (c5536lI.equals(c5286kI)) {
                        return c9043zK;
                    }
                    throw new RuntimeException();
                }
                ArrayList arrayList8 = new ArrayList();
                Iterator it8 = ((C5035jI) c5536lI).b.iterator();
                while (it8.hasNext()) {
                    FI fi3 = (FI) linkedHashMap.get((String) it8.next());
                    if (fi3 != null) {
                        arrayList8.add(fi3);
                    }
                }
                return new C8793yK(arrayList8);
            }
        }
        c5536lI = c5286kI;
        if (!(c5536lI instanceof C5536lI)) {
        }
    }

    public final FI i(String str) {
        Object rk1;
        File file = new File(j(str), "project.json");
        if (!file.exists()) {
            return null;
        }
        try {
            rk1 = AbstractC2710a03.e(new JSONObject(AbstractC1250Ma0.k(file)));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (FI) (rk1 instanceof RK1 ? null : rk1);
    }

    public final File j(String str) {
        File file = new File(d(str), ".maya");
        file.mkdirs();
        return file;
    }

    public final List k() {
        File[] listFiles;
        Context context = this.a;
        File file = new File(context.getExternalFilesDir(null), "websites");
        if (file.isDirectory() && (listFiles = file.listFiles(new C8293wK(1))) != null) {
            for (File file2 : listFiles) {
                File file3 = new File(file2, "index.html");
                if (file3.isFile()) {
                    Set set = BI.a;
                    String g = BI.g(file2.getName());
                    if (!new File(j(g), "project.json").exists()) {
                        try {
                            d(g).mkdirs();
                            AbstractC1250Ma0.o(new File(d(g), "index.html"), AbstractC1250Ma0.k(file3));
                            long lastModified = file3.lastModified();
                            Long valueOf = Long.valueOf(lastModified);
                            if (lastModified <= 0) {
                                valueOf = null;
                            }
                            long longValue = valueOf != null ? valueOf.longValue() : System.currentTimeMillis();
                            r(new FI(longValue, longValue, g, file2.getName().replace('-', ' '), "Purani website (Maya ke pehle version se)."));
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
        File file4 = new File(context.getExternalFilesDir(null), "code");
        file4.mkdirs();
        File[] listFiles2 = file4.listFiles(new C8293wK(0));
        if (listFiles2 == null) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList();
        for (File file5 : listFiles2) {
            FI i = i(file5.getName());
            if (i != null) {
                arrayList.add(i);
            }
        }
        return SK.k0(arrayList, new C6108na(23));
    }

    public final String l(String str, String str2) {
        HK m = m(str, str2);
        EK ek = m instanceof EK ? (EK) m : null;
        if (ek != null) {
            return ek.a;
        }
        return null;
    }

    public final HK m(String str, String str2) {
        Object rk1;
        String f = BI.f(str2);
        CK ck = CK.a;
        if (f == null) {
            return ck;
        }
        File file = new File(d(str), f);
        if (!file.isFile()) {
            return ck;
        }
        if (!BI.c(f)) {
            return DK.a;
        }
        long length = file.length();
        if (length > 400000) {
            return new FK(length);
        }
        try {
            rk1 = new EK(AbstractC1250Ma0.k(file));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        if (a != null) {
            String message = a.getMessage();
            if (message == null) {
                message = a.getClass().getSimpleName();
            }
            rk1 = new GK(message);
        }
        return (HK) rk1;
    }

    public final String n(int i, int i2, String str, String str2) {
        String l = l(str, str2);
        if (l == null) {
            return null;
        }
        List e0 = AbstractC1564Pa2.e0(l, new String[]{"\n"});
        int i3 = 0;
        int l2 = BU2.l(i - 1, 0, Math.max(0, e0.size() - 1));
        List subList = e0.subList(l2, BU2.l(i2, l2 + 1, e0.size()));
        ArrayList arrayList = new ArrayList(UK.t(subList, 10));
        for (Object obj : subList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                TK.s();
                throw null;
            }
            arrayList.add((i3 + l2 + 1) + ": " + ((String) obj));
            i3 = i4;
        }
        return SK.R(arrayList, "\n", null, null, null, 62);
    }

    public final String o(String str, String str2, String str3) {
        C6534pH1 c6534pH1 = b;
        int e = XT1.e(C6534pH1.c(c6534pH1, str3));
        String l = l(str, str2);
        if (l == null) {
            l = "";
        }
        return e > XT1.e(C6534pH1.c(c6534pH1, l)) ? str2.concat(": is write se file me SEARCH/REPLACE marker (saat < ya = ya > wali line) BADH jaate. Block ke ANDAR dobara block mat likho - replace section me sirf asli code hona chahiye. (Marker HATANA allowed hai - jitne file me hain usse zyada mat banao.)") : str3.length() > 400000 ? IB0.g(str3.length(), str2, ": content bahut bada hai (", " characters, limit 400000). Chhoti files me todo.") : h(this, str).size() >= 60 ? str2.concat(": is project me 60 se zyada file nahi ban sakti.") : str2.concat(": save nahi hui (storage ya path ka issue).");
    }

    public final ArrayList p(String str) {
        List h = h(this, str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : h) {
            if (BI.c((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String q = q(str, (String) it.next());
            if (q != null) {
                arrayList2.add(q);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b5, code lost:
    
        r4 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String q(String str, String str2) {
        String l;
        C4535hI c4535hI;
        String f = BI.f(str2);
        if (f == null || (l = l(str, f)) == null) {
            return null;
        }
        C0893Io2 R = AbstractC1564Pa2.R(l);
        Iterator it = R.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (AbstractC2396Xa2.u((String) R.b.l(it.next()), "<<<<<<<", false)) {
                List<String> e0 = AbstractC1564Pa2.e0(AbstractC2396Xa2.s(l, "\r\n", "\n", false), new String[]{"\n"});
                ArrayList arrayList = new ArrayList(e0.size());
                boolean z = false;
                boolean z2 = false;
                int i = 0;
                int i2 = 0;
                for (String str3 : e0) {
                    if (AbstractC2396Xa2.u(str3, "<<<<<<<", false)) {
                        if (z || z2) {
                            i++;
                        }
                        z = true;
                    } else if (z && AbstractC2396Xa2.u(str3, "=======", false)) {
                        z2 = true;
                        z = false;
                    } else if (z2 && AbstractC2396Xa2.u(str3, ">>>>>>>", false)) {
                        i++;
                    } else if (z2) {
                        arrayList.add(str3);
                    } else if (!z) {
                        if (AbstractC2396Xa2.u(str3, "=======", false) || AbstractC2396Xa2.u(str3, ">>>>>>>", false)) {
                            i2++;
                        } else {
                            arrayList.add(str3);
                        }
                    }
                    z2 = false;
                }
                if (z || z2) {
                    i++;
                }
                if (i != 0 || i2 != 0) {
                    c4535hI = new C4535hI(SK.R(arrayList, "\n", null, null, null, 62), i, i2);
                }
            }
        }
        if (c4535hI == null || !u(str, f, c4535hI.a)) {
            return null;
        }
        StringBuilder i3 = AbstractC1815Rl1.i(f, ": ");
        int i4 = c4535hI.b;
        if (i4 > 0) {
            i3.append(i4);
            i3.append(" leftover SEARCH/REPLACE block");
            if (i4 > 1) {
                i3.append('s');
            }
            i3.append(" collapsed (REPLACE half kept)");
        }
        int i5 = c4535hI.c;
        if (i5 > 0) {
            if (i4 > 0) {
                i3.append(", ");
            }
            i3.append(i5);
            i3.append(" stray marker line");
            if (i5 > 1) {
                i3.append('s');
            }
            i3.append(" removed");
        }
        return i3.toString();
    }

    public final void r(FI fi) {
        List list = fi.l;
        FI a = list.size() <= 40 ? fi : FI.a(fi, null, null, null, 0L, null, null, null, null, SK.m0(40, list), null, 6143);
        String str = fi.a;
        j(str);
        File file = new File(j(str), "project.json");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("slug", a.a);
        jSONObject.put("name", a.b);
        jSONObject.put("brief", a.c);
        jSONObject.put("kind", a.d);
        jSONObject.put("entry", a.e);
        jSONObject.put("createdAt", a.f);
        jSONObject.put("updatedAt", a.g);
        jSONObject.put("githubRepo", a.h);
        jSONObject.put("githubUrl", a.i);
        jSONObject.put("siteName", a.j);
        jSONObject.put("siteUrl", a.k);
        JSONArray jSONArray = new JSONArray();
        for (EI ei : a.l) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("at", ei.a);
            jSONObject2.put("request", ei.b);
            jSONObject2.put("summary", ei.c);
            jSONObject2.put("ok", ei.d);
            jSONObject2.put("filesTouched", ei.e);
            jSONObject2.put("turns", ei.f);
            jSONObject2.put("brainNote", ei.g);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("revisions", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (DI di : a.m) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("at", di.a);
            jSONObject3.put("liked", di.b);
            jSONObject3.put("text", di.c);
            jSONArray2.put(jSONObject3);
        }
        jSONObject.put("feedback", jSONArray2);
        AbstractC1250Ma0.o(file, jSONObject.toString(2));
    }

    public final LinkedHashMap s(String str) {
        String l;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long j = 0;
        for (String str2 : h(this, str)) {
            if (BI.c(str2) && (l = l(str, str2)) != null) {
                j += l.length();
                if (j > 1200000) {
                    break;
                }
                linkedHashMap.put(str2, l);
            }
        }
        return linkedHashMap;
    }

    public final ArrayList t() {
        Object rk1;
        CI ci;
        List<FI> k = k();
        ArrayList arrayList = new ArrayList();
        for (FI fi : k) {
            try {
                C6790qJ c6790qJ = new C6790qJ(new File(j(fi.a), "session.json"));
                synchronized (c6790qJ.b) {
                    rk1 = c6790qJ.d();
                }
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            IK ik = null;
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            C6540pJ c6540pJ = (C6540pJ) rk1;
            if (c6540pJ != null && (ci = c6540pJ.g) != null && !ci.f()) {
                ik = new IK(fi, ci, (ci.f() || TX2.b(c6540pJ.h, "user")) ? false : true);
            }
            if (ik != null) {
                arrayList.add(ik);
            }
        }
        return arrayList;
    }

    public final boolean u(String str, String str2, String str3) {
        Object rk1;
        String f = BI.f(str2);
        if (f == null || str3.length() > 400000) {
            return false;
        }
        String l = l(str, f);
        if (l == null) {
            l = "";
        }
        C6534pH1 c6534pH1 = b;
        if (XT1.e(C6534pH1.c(c6534pH1, str3)) > XT1.e(C6534pH1.c(c6534pH1, l))) {
            return false;
        }
        if (h(this, str).size() >= 60 && l(str, f) == null) {
            return false;
        }
        File file = new File(d(str), f);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            AbstractC1250Ma0.o(file, str3);
            rk1 = Boolean.TRUE;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }
}
