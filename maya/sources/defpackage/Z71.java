package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Z71 {
    public static final C2366Wt0 r = new C2366Wt0(4);
    public static volatile Z71 s;
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final Object e;
    public List f;
    public final SI1 g;
    public long h;
    public final AS i;
    public volatile InterfaceC1063Kf0 j;
    public volatile boolean k;
    public volatile boolean l;
    public volatile InterfaceC0439Ef0 m;
    public volatile InterfaceC0439Ef0 n;
    public volatile int o;
    public int p;
    public final SimpleDateFormat q;

    public Z71(Context context) {
        File filesDir = context.getFilesDir();
        this.a = filesDir;
        this.b = new File(filesDir, "maya_memory.json");
        this.c = new File(filesDir, "maya_memory.json.tmp");
        this.d = new File(filesDir, "maya_memory.v1.backup.json");
        this.e = new Object();
        this.g = new SI1();
        this.i = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        this.k = true;
        this.m = C7294sK0.p0;
        this.q = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
    }

    public static final void a(Z71 z71, long j, E71 e71) {
        Object obj;
        Object obj2;
        O71 a;
        z71.getClass();
        Long l = e71.b;
        if (l != null) {
            long longValue = l.longValue();
            synchronized (z71.e) {
                try {
                    List g = z71.g();
                    Iterator it = g.iterator();
                    while (true) {
                        obj = null;
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = it.next();
                            if (((O71) obj2).a == j) {
                                break;
                            }
                        }
                    }
                    O71 o71 = (O71) obj2;
                    if (o71 == null) {
                        return;
                    }
                    Iterator it2 = g.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (((O71) next).a == longValue) {
                            obj = next;
                            break;
                        }
                    }
                    O71 o712 = (O71) obj;
                    if (o712 == null) {
                        return;
                    }
                    C6534pH1 c6534pH1 = F71.a;
                    if (o712.b() || o71.b()) {
                        return;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    int C = AbstractC8195vw.C(e71.a);
                    if (C == 0) {
                        String str = o71.c;
                        if (AbstractC2396Xa2.p(str)) {
                            str = o712.c;
                        }
                        a = O71.a(o712, 0L, o71.b, str, 0L, o71.f, Math.max(o712.g, o71.g), TX2.b(o71.h, "explicit") ? o71.h : o712.h, currentTimeMillis, currentTimeMillis, 0, null, 0L, 0L, null, 0L, null, false, 261145);
                    } else {
                        if (C != 1) {
                            if (C != 2) {
                                throw new RuntimeException();
                            }
                            return;
                        }
                        a = F71.a(o712, o71, currentTimeMillis);
                    }
                    n(g, a);
                    YK.y(g, new C0938Ja(9, j));
                    z71.g.a(j);
                    z71.g.a.remove(l);
                    z71.k(g);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static String d(int i) {
        return AbstractC5894mj.i("maya_memory.bak", i, ".json");
    }

    public static void e(Z71 z71) {
        synchronized (z71.e) {
            try {
                List g = z71.g();
                if (!g.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : g) {
                        if (true ^ ((O71) obj).b()) {
                            arrayList.add(obj);
                        }
                    }
                    List h = AbstractC4078fT0.h(arrayList, 40, System.currentTimeMillis());
                    if (!h.isEmpty()) {
                        z71.h(g, h, true);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static long j(List list, long j) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((O71) it.next()).a));
        }
        while (hashSet.contains(Long.valueOf(j))) {
            j++;
        }
        return j;
    }

    public static void n(List list, O71 o71) {
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((O71) it.next()).a == o71.a) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            list.set(i, o71);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC1675Qc1 p(Z71 z71, String str, String str2, int i, String str3, int i2) {
        Object q71;
        Object obj;
        Object obj2;
        List list;
        O71 o71;
        DU2 d;
        O71 o712;
        O71 o713;
        InterfaceC1063Kf0 interfaceC1063Kf0;
        boolean z;
        int i3;
        String str4 = (i2 & 16) != 0 ? "" : str3;
        z71.getClass();
        String obj3 = AbstractC1564Pa2.s0(str).toString();
        int l = BU2.l(i, 1, 3);
        boolean z2 = l >= 3;
        List list2 = S71.a;
        String obj4 = AbstractC1564Pa2.s0(obj3).toString();
        if (obj4.length() < 3) {
            q71 = new R71("too short to be a fact", false);
        } else if (obj4.length() > 400) {
            q71 = new R71("too long to be one fact", false);
        } else if (S71.a(obj4)) {
            q71 = new R71("looks like a secret (password / OTP / card / PIN) — never stored", true);
        } else {
            String a = AbstractC4997j81.a(str2, obj4);
            q71 = z2 ? new Q71(a) : (S71.b.a(obj4) || S71.c.a(obj4)) ? new R71("transient state, not a durable fact", false) : S71.d.a(obj4) ? new R71("one-off task content, not a fact", false) : (AbstractC4997j81.b.contains(a) || l > 1) ? new Q71(a) : new R71("minor and uncategorisable — not worth keeping", false);
            if (!(q71 instanceof R71)) {
                R71 r71 = (R71) q71;
                return new U71(r71.c, r71.d);
            }
            if (!(q71 instanceof Q71)) {
                throw new RuntimeException();
            }
            Q71 q712 = (Q71) q71;
            if (z71.l) {
                return new W71("incognito mode — nothing saved");
            }
            if (!z2 && !z71.k) {
                return new W71("auto-save is off — ask the user to confirm");
            }
            if (z71.o > 0) {
                synchronized (z71.e) {
                    try {
                        List g = z71.g();
                        if (!g.isEmpty()) {
                            Iterator it = g.iterator();
                            while (it.hasNext()) {
                                if (AbstractC2396Xa2.o(((O71) it.next()).b, obj3)) {
                                    break;
                                }
                            }
                        }
                        if (g.isEmpty()) {
                            i3 = 0;
                        } else {
                            Iterator it2 = g.iterator();
                            i3 = 0;
                            while (it2.hasNext()) {
                                if ((!((O71) it2.next()).b()) && (i3 = i3 + 1) < 0) {
                                    TK.r();
                                    throw null;
                                }
                            }
                        }
                        if (i3 >= z71.o) {
                            z = true;
                        }
                        z = false;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    return new U71(AbstractC5894mj.i("Free me main sirf ", z71.o, " baatein yaad rakh sakti hoon, aur wo poori ho gayi hain. Purani koi bhool jaaun, ya Maya ka pura plan le lo — fir jitna chaho yaad rakhungi."), false);
                }
            }
            Object obj5 = z71.e;
            synchronized (obj5) {
                try {
                    List g2 = z71.g();
                    long currentTimeMillis = System.currentTimeMillis();
                    Iterator it3 = g2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it3.next();
                        O71 o714 = (O71) obj2;
                        if (!o714.b() && AbstractC2396Xa2.o(o714.b, obj3)) {
                            break;
                        }
                    }
                    O71 o715 = (O71) obj2;
                    if (o715 != null) {
                        list = g2;
                        obj = obj5;
                        o71 = o715;
                        d = null;
                    } else {
                        List list3 = LF2.a;
                        list = g2;
                        obj = obj5;
                        o71 = o715;
                        try {
                            d = LF2.d(obj3, g2, currentTimeMillis, ZoneId.systemDefault(), (Set) z71.m.a());
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                    if (d instanceof JF2) {
                        o712 = null;
                        o713 = null;
                    } else {
                        if (d instanceof IF2) {
                            Iterator it4 = list.iterator();
                            int i4 = 0;
                            while (true) {
                                if (!it4.hasNext()) {
                                    i4 = -1;
                                    break;
                                }
                                if (((O71) it4.next()).a == ((IF2) d).a) {
                                    break;
                                }
                                i4++;
                            }
                            List list4 = list;
                            O71 o716 = (O71) list4.get(i4);
                            C6534pH1 c6534pH1 = F71.a;
                            O71 a2 = F71.a(o716, O71.a(o716, 0L, null, null, 0L, null, l, z2 ? "explicit" : "inferred", 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 261951), currentTimeMillis);
                            if (!TX2.b(a2.b, ((IF2) d).b)) {
                                String str5 = ((IF2) d).b;
                                List list5 = LF2.a;
                                GF2 a3 = LF2.a(((IF2) d).b, (Set) z71.m.a());
                                String str6 = a3 != null ? a3.b : null;
                                a2 = O71.a(a2, 0L, str5, null, 0L, null, 0, null, currentTimeMillis, 0L, 0, null, 0L, 0L, null, 0L, str6 == null ? "" : str6, false, 196349);
                            }
                            o713 = a2;
                            list4.set(i4, o713);
                            z71.g.a(o713.a);
                            z71.k(list4);
                        } else {
                            List list6 = list;
                            if (o71 != null) {
                                C6534pH1 c6534pH12 = F71.a;
                                o713 = F71.a(o71, O71.a(o71, 0L, null, null, 0L, null, l, z2 ? "explicit" : "inferred", 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 261951), currentTimeMillis);
                                n(list6, o713);
                                z71.k(list6);
                            } else {
                                HF2 hf2 = (HF2) d;
                                long j = j(list6, currentTimeMillis);
                                String str7 = hf2.a;
                                String obj6 = AbstractC1564Pa2.s0(str2).toString();
                                if (obj6.length() == 0) {
                                    obj6 = "general";
                                }
                                String str8 = obj6;
                                String str9 = "android".length() == 0 ? "android" : "android";
                                String str10 = q712.c;
                                String str11 = z2 ? "explicit" : "inferred";
                                if (str4.length() == 0) {
                                    str4 = z2 ? "said" : "inferred";
                                }
                                o712 = new O71(j, str7, str8, currentTimeMillis, str9, str10, l, str11, currentTimeMillis, currentTimeMillis, 0, str4, hf2.d, hf2.c, 159744);
                                list6.add(o712);
                                if (!hf2.b.isEmpty()) {
                                    int size = list6.size();
                                    for (int i5 = 0; i5 < size; i5++) {
                                        if (hf2.b.contains(Long.valueOf(((O71) list6.get(i5)).a))) {
                                            list6.set(i5, O71.a((O71) list6.get(i5), 0L, null, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, o712.a, "superseded", 0L, null, false, 237567));
                                            z71.g.a(((O71) list6.get(i5)).a);
                                        }
                                    }
                                }
                                z71.f(list6);
                                z71.k(list6);
                                o713 = o712;
                                d = null;
                            }
                        }
                        o712 = null;
                        d = null;
                    }
                    JF2 jf2 = (JF2) d;
                    if (jf2 != null) {
                        return new U71(jf2.b, jf2.a, false);
                    }
                    if (o712 != null && (interfaceC1063Kf0 = z71.j) != null) {
                        KX2.d(z71.i, null, 0, new Y71(z71, o712, interfaceC1063Kf0, null), 3);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef0 = z71.n;
                    if (interfaceC0439Ef0 != null) {
                        interfaceC0439Ef0.a();
                    }
                    return new V71(o713);
                } catch (Throwable th3) {
                    th = th3;
                    obj = obj5;
                }
            }
        }
        if (!(q71 instanceof R71)) {
        }
    }

    public static List q(Z71 z71, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        synchronized (z71.e) {
            List g = z71.g();
            if (AbstractC2396Xa2.p(str)) {
                return z71.m(i);
            }
            C6534pH1 c6534pH1 = AbstractC3243c81.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : g) {
                if (!((O71) obj).b()) {
                    arrayList.add(obj);
                }
            }
            ArrayList b = AbstractC3243c81.b(str, arrayList, i, z71.g);
            if (b.isEmpty() && AbstractC3243c81.d(str).isEmpty()) {
                return z71.m(i);
            }
            if (!b.isEmpty()) {
                z71.h(g, b, false);
            }
            return b;
        }
    }

    public static void u(Z71 z71, long j, String str) {
        synchronized (z71.e) {
            List g = z71.g();
            Iterator it = g.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (((O71) it.next()).a == j) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            O71 o71 = (O71) g.get(i);
            String obj = AbstractC1564Pa2.s0(str).toString();
            if (obj.length() == 0) {
                obj = o71.b;
            }
            String str2 = obj;
            String str3 = o71.c;
            g.set(i, O71.a(o71, 0L, str2, str3, 0L, AbstractC4997j81.a(str3, str2), 0, "explicit", System.currentTimeMillis(), 0L, 0, null, 0L, 0L, null, 0L, null, false, 261721));
            z71.g.a(j);
            z71.k(g);
        }
    }

    public final boolean b(List list) {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        HashMap hashMap4;
        HashMap hashMap5;
        Set set;
        List list2 = LF2.a;
        Set set2 = (Set) this.m.a();
        ArrayList arrayList = new ArrayList();
        HashMap hashMap6 = new HashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap hashMap7 = new HashMap();
        HashMap hashMap8 = new HashMap();
        HashMap hashMap9 = new HashMap();
        HashMap hashMap10 = new HashMap();
        for (O71 o71 : SK.k0(list, new C6324oR1(new Z52(23), 9))) {
            if (!o71.b()) {
                String str = o71.b;
                if (LF2.f(str)) {
                    arrayList.add(new KF2(o71.a, 0L, "system"));
                } else if (LF2.g(str)) {
                    arrayList.add(new KF2(o71.a, 0L, "vague"));
                } else {
                    C6534pH1 c6534pH1 = C0773Hk2.a;
                    ArrayList f = C0773Hk2.f(LF2.l(str), set2);
                    HashMap hashMap11 = new HashMap();
                    for (String str2 : SK.t0(f)) {
                        if (!TX2.b(str2, "user") && (set = (Set) hashMap8.get(str2)) != null) {
                            if (set.size() <= 400) {
                                Iterator it = set.iterator();
                                while (it.hasNext()) {
                                    long longValue = ((Number) it.next()).longValue();
                                    Long valueOf = Long.valueOf(longValue);
                                    Integer num = (Integer) hashMap11.get(Long.valueOf(longValue));
                                    if (num == null) {
                                        num = 0;
                                    }
                                    hashMap11.put(valueOf, Integer.valueOf(num.intValue() + 1));
                                }
                            }
                        }
                    }
                    List l0 = SK.l0(SK.k0(hashMap11.entrySet(), new Z52(24)), 30);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = l0.iterator();
                    while (it2.hasNext()) {
                        O71 o712 = (O71) linkedHashMap.get(((Map.Entry) it2.next()).getKey());
                        if (o712 != null) {
                            arrayList2.add(o712);
                        }
                    }
                    O71 e = LF2.e(str, arrayList2, set2, new C0121Bd2(hashMap7, 10));
                    GF2 a = LF2.a(str, set2);
                    if (a != null) {
                        hashMap6.put(Long.valueOf(o71.a), a.b);
                    }
                    if (e != null) {
                        C6534pH1 c6534pH12 = C0773Hk2.a;
                        if (SK.t0(C0773Hk2.d(LF2.l(str), set2)).size() >= SK.t0(C0773Hk2.d(LF2.l(e.b), set2)).size()) {
                            arrayList.add(new KF2(e.a, o71.a, "duplicate"));
                            HashMap hashMap12 = hashMap7;
                            hashMap = hashMap10;
                            hashMap2 = hashMap8;
                            hashMap3 = hashMap9;
                            LF2.j(linkedHashMap, hashMap12, hashMap10, hashMap8, hashMap9, e.a);
                            hashMap4 = hashMap7;
                            LF2.i(linkedHashMap, hashMap12, hashMap, hashMap3, hashMap2, o71, f, a);
                        } else {
                            hashMap = hashMap10;
                            hashMap2 = hashMap8;
                            hashMap3 = hashMap9;
                            hashMap4 = hashMap7;
                            arrayList.add(new KF2(o71.a, e.a, "duplicate"));
                        }
                        hashMap7 = hashMap4;
                        hashMap10 = hashMap;
                        hashMap8 = hashMap2;
                        hashMap9 = hashMap3;
                    } else {
                        HashMap hashMap13 = hashMap10;
                        HashMap hashMap14 = hashMap8;
                        HashMap hashMap15 = hashMap9;
                        HashMap hashMap16 = hashMap7;
                        if (a != null) {
                            Set set3 = LF2.o;
                            String str3 = a.b;
                            if (!set3.contains(str3)) {
                                hashMap5 = hashMap15;
                                Iterable iterable = (Set) hashMap5.get(a.a + "|" + str3);
                                if (iterable == null) {
                                    iterable = M30.N;
                                }
                                List q0 = SK.q0(iterable);
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj : q0) {
                                    HashMap hashMap17 = hashMap13;
                                    GF2 gf2 = (GF2) hashMap17.get(Long.valueOf(((Number) obj).longValue()));
                                    if (gf2 != null) {
                                        C6534pH1 c6534pH13 = C0773Hk2.a;
                                        if (C0773Hk2.g(gf2.c, a.c) < 0.5d) {
                                            arrayList3.add(obj);
                                        }
                                    }
                                    hashMap13 = hashMap17;
                                }
                                HashMap hashMap18 = hashMap13;
                                Iterator it3 = arrayList3.iterator();
                                while (it3.hasNext()) {
                                    long longValue2 = ((Number) it3.next()).longValue();
                                    arrayList.add(new KF2(longValue2, o71.a, "superseded"));
                                    LF2.j(linkedHashMap, hashMap16, hashMap18, hashMap14, hashMap5, longValue2);
                                    hashMap18 = hashMap18;
                                }
                                hashMap13 = hashMap18;
                                HashMap hashMap19 = hashMap5;
                                LF2.i(linkedHashMap, hashMap16, hashMap13, hashMap5, hashMap14, o71, f, a);
                                hashMap7 = hashMap16;
                                hashMap9 = hashMap19;
                                hashMap10 = hashMap13;
                                hashMap8 = hashMap14;
                            }
                        }
                        hashMap5 = hashMap15;
                        HashMap hashMap192 = hashMap5;
                        LF2.i(linkedHashMap, hashMap16, hashMap13, hashMap5, hashMap14, o71, f, a);
                        hashMap7 = hashMap16;
                        hashMap9 = hashMap192;
                        hashMap10 = hashMap13;
                        hashMap8 = hashMap14;
                    }
                }
            }
        }
        boolean z = false;
        C0893Io2 c0893Io2 = new C0893Io2(XT1.f(new C6390oi(list, 1), C4514hC2.n0), C4514hC2.o0);
        HashSet hashSet = new HashSet();
        Iterator it4 = c0893Io2.iterator();
        while (true) {
            C0789Ho2 c0789Ho2 = (C0789Ho2) it4;
            if (!c0789Ho2.hasNext()) {
                break;
            }
            hashSet.add(c0789Ho2.next());
        }
        if (!hashSet.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                if (!hashSet.contains(Long.valueOf(((KF2) next).a))) {
                    arrayList4.add(next);
                }
            }
            arrayList = arrayList4;
        }
        int e2 = CP0.e(UK.t(arrayList, 10));
        if (e2 < 16) {
            e2 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(e2);
        for (Object obj2 : arrayList) {
            linkedHashMap2.put(Long.valueOf(((KF2) obj2).a), obj2);
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            O71 o713 = (O71) list.get(i2);
            KF2 kf2 = (KF2) linkedHashMap2.get(Long.valueOf(o713.a));
            O71 a2 = kf2 != null ? O71.a(o713, 0L, null, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, kf2.b, kf2.c, 0L, null, false, 237567) : o713;
            String str4 = (String) hashMap6.get(Long.valueOf(o713.a));
            if (!a2.b() && str4 != null && !str4.equals(a2.q)) {
                a2 = O71.a(a2, 0L, null, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, str4, false, 196607);
            }
            if (a2.equals(o713)) {
                i = 1;
            } else {
                list.set(i2, a2);
                this.g.a(o713.a);
                i = 1;
                z = true;
            }
            i2 += i;
        }
        if (!arrayList.isEmpty()) {
            arrayList.size();
        }
        return z;
    }

    public final int c(ArrayList arrayList, Set set) {
        int h;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        synchronized (this.e) {
            try {
                List g = g();
                h = AbstractC4508hB0.h(g, arrayList, set, System.currentTimeMillis());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.g.a(((O71) it.next()).a);
                }
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    this.g.a(((Number) it2.next()).longValue());
                }
                if (h > 0) {
                    b(g);
                    f(g);
                    k(g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (h > 0 && (interfaceC0439Ef0 = this.n) != null) {
            interfaceC0439Ef0.a();
        }
        return h;
    }

    public final void f(List list) {
        Object obj;
        if (list.size() <= 5000) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        while (list.size() > 5000) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                O71 o71 = (O71) obj2;
                if (o71.g < 3 || !TX2.b(o71.h, "explicit")) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    double g = AbstractC4078fT0.g((O71) next, currentTimeMillis);
                    do {
                        Object next2 = it.next();
                        double g2 = AbstractC4078fT0.g((O71) next2, currentTimeMillis);
                        if (Double.compare(g, g2) > 0) {
                            next = next2;
                            g = g2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            O71 o712 = (O71) obj;
            if (o712 == null) {
                list.size();
                return;
            } else {
                list.remove(o712);
                this.g.a(o712.a);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02bd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List g() {
        boolean z;
        int i;
        Object rk1;
        Throwable a;
        boolean z2;
        String message;
        boolean z3 = true;
        List list = this.f;
        if (list != null) {
            return list;
        }
        File file = this.b;
        ArrayList l = l(file);
        if (l == null) {
            if (file.exists()) {
                int i2 = 1;
                while (true) {
                    if (i2 >= 4) {
                        l = null;
                        break;
                    }
                    ArrayList l2 = l(new File(this.a, d(i2)));
                    if (l2 != null && (!l2.isEmpty())) {
                        l = l2;
                        break;
                    }
                    i2++;
                }
                if (l != null) {
                    l.size();
                }
                if (l == null) {
                    l = new ArrayList();
                }
            } else {
                l = new ArrayList();
            }
        }
        HashMap hashMap = new HashMap(l.size());
        Iterator it = l.iterator();
        boolean z4 = false;
        while (it.hasNext()) {
            O71 o71 = (O71) it.next();
            long j = o71.a;
            if (j != 0) {
                O71 o712 = (O71) hashMap.get(Long.valueOf(j));
                if (o712 == null) {
                    hashMap.put(Long.valueOf(o71.a), o71);
                } else if (TX2.b(o712.b, o71.b) && TX2.b(o712.c, o71.c)) {
                    it.remove();
                    z4 = true;
                }
            }
        }
        long lastModified = file.exists() ? file.lastModified() : 0L;
        int size = l.size();
        int i3 = 0;
        boolean z5 = false;
        while (i3 < size) {
            O71 o713 = (O71) l.get(i3);
            boolean z6 = z4;
            long j2 = o713.d;
            long j3 = lastModified;
            long j4 = j2 > 0 ? j2 : j3;
            O71 a2 = j4 != j2 ? O71.a(o713, 0L, null, null, j4, null, 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262135) : o713;
            if (a2.a == 0) {
                a2 = O71.a(a2, j(l, Math.max(j4, 1L)), null, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262142);
            }
            List list2 = AbstractC4997j81.a;
            String str = a2.f;
            if (str == null || !AbstractC4997j81.a.contains(str)) {
                a2 = O71.a(a2, 0L, null, null, 0L, AbstractC4997j81.a(a2.c, a2.b), 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262111);
            }
            int i4 = a2.g;
            if (1 > i4 || i4 >= 4) {
                a2 = O71.a(a2, 0L, null, null, 0L, null, 2, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262079);
            }
            String str2 = a2.h;
            if (!TX2.b(str2, "explicit") && !TX2.b(str2, "inferred")) {
                a2 = O71.a(a2, 0L, null, null, 0L, null, 0, "explicit", 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262015);
            }
            if (a2.i <= 0) {
                a2 = O71.a(a2, 0L, null, null, 0L, null, 0, null, j4, 0L, 0, null, 0L, 0L, null, 0L, null, false, 261887);
            }
            if (a2.j <= 0) {
                a2 = O71.a(a2, 0L, null, null, 0L, null, 0, null, 0L, j4, 0, null, 0L, 0L, null, 0L, null, false, 261631);
            }
            if (!a2.equals(o713)) {
                l.set(i3, a2);
                z5 = true;
            }
            i3++;
            z4 = z6;
            lastModified = j3;
        }
        boolean z7 = z4;
        if (z5) {
            File file2 = this.d;
            try {
            } catch (Exception e) {
                e = e;
                z = false;
            }
            if (!file2.exists() && file.exists()) {
                if (file.length() > 0) {
                    z = false;
                    try {
                        AbstractC1250Ma0.e(file, file2, false);
                        file2.getName();
                    } catch (Exception e2) {
                        e = e2;
                        e.getMessage();
                        i = this.p;
                        if (1 <= i) {
                        }
                        if (!z5) {
                        }
                        this.f = l;
                        if (z3) {
                        }
                        return l;
                    }
                    i = this.p;
                    if (1 <= i && i < 3 && (!l.isEmpty())) {
                        try {
                            rk1 = Boolean.valueOf(b(l));
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        a = SK1.a(rk1);
                        if (a != null && (message = a.getMessage()) != null) {
                            AbstractC1564Pa2.p0(80, message);
                        }
                        z2 = rk1 instanceof RK1;
                        if (!z2) {
                            Boolean bool = Boolean.FALSE;
                            if (z2) {
                                rk1 = bool;
                            }
                            this.p = 3;
                            z5 = true;
                        }
                    }
                    if (!z5 && !z7) {
                        z3 = z;
                    }
                    this.f = l;
                    if (z3) {
                        l.size();
                        k(l);
                    }
                    return l;
                }
            }
        }
        z = false;
        i = this.p;
        if (1 <= i) {
            rk1 = Boolean.valueOf(b(l));
            a = SK1.a(rk1);
            if (a != null) {
                AbstractC1564Pa2.p0(80, message);
            }
            z2 = rk1 instanceof RK1;
            if (!z2) {
            }
        }
        if (!z5) {
            z3 = z;
        }
        this.f = l;
        if (z3) {
        }
        return l;
    }

    public final void h(List list, List list2, boolean z) {
        int i;
        HashSet hashSet;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        HashSet hashSet2 = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hashSet2.add(Long.valueOf(((O71) it.next()).a));
        }
        int size = list.size();
        int i3 = 0;
        boolean z2 = false;
        while (i3 < size) {
            if (hashSet2.contains(Long.valueOf(((O71) list.get(i3)).a))) {
                O71 o71 = (O71) list.get(i3);
                hashSet = hashSet2;
                i2 = size;
                i = i3;
                list.set(i, O71.a(o71, 0L, null, null, 0L, null, 0, null, 0L, currentTimeMillis, o71.k + 1, null, 0L, 0L, null, 0L, null, false, 260607));
                z2 = true;
            } else {
                i = i3;
                hashSet = hashSet2;
                i2 = size;
            }
            i3 = i + 1;
            hashSet2 = hashSet;
            size = i2;
        }
        if (z2 && z) {
            k(list);
        }
    }

    public final String i(int i) {
        synchronized (this.e) {
            List g = g();
            if (g.isEmpty()) {
                return "";
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : g) {
                if (!((O71) obj).b()) {
                    arrayList.add(obj);
                }
            }
            return AbstractC7204ry0.e(arrayList, i, System.currentTimeMillis(), new C2893ak0(this, 22)).a;
        }
    }

    public final void k(List list) {
        this.f = list;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.n;
        if (interfaceC0439Ef0 != null) {
            interfaceC0439Ef0.a();
        }
        try {
            o(false);
            String j = AbstractC4508hB0.j(list, System.currentTimeMillis());
            FileOutputStream fileOutputStream = new FileOutputStream(this.c);
            try {
                fileOutputStream.write(j.getBytes(GC.a));
                fileOutputStream.flush();
                try {
                    fileOutputStream.getFD().sync();
                } catch (Throwable unused) {
                }
                PZ2.s(fileOutputStream, null);
                if (this.c.renameTo(this.b)) {
                    return;
                }
                AbstractC1250Ma0.e(this.c, this.b, true);
                this.c.delete();
            } finally {
            }
        } catch (Exception unused2) {
        }
    }

    public final ArrayList l(File file) {
        Character F;
        if (!file.exists() || file.length() == 0) {
            return null;
        }
        try {
            String k = AbstractC1250Ma0.k(file);
            int i = 0;
            try {
                F = AbstractC1564Pa2.F(AbstractC1564Pa2.w0(k).toString());
            } catch (Exception unused) {
            }
            if (F != null && F.charValue() == '[') {
                i = 1;
                this.p = i;
                return AbstractC4508hB0.i(k);
            }
            if (F.charValue() == '{') {
                i = new JSONObject(k).optInt("schema", 2);
            }
            this.p = i;
            return AbstractC4508hB0.i(k);
        } catch (Exception unused2) {
            file.getName();
            return null;
        }
    }

    public final List m(int i) {
        List m0;
        synchronized (this.e) {
            try {
                List g = g();
                ArrayList arrayList = new ArrayList();
                for (Object obj : g) {
                    if (!((O71) obj).b()) {
                        arrayList.add(obj);
                    }
                }
                m0 = SK.m0(i, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return m0;
    }

    public final void o(boolean z) {
        File file = this.b;
        if (!file.exists() || file.length() == 0) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (z || currentTimeMillis - this.h >= 300000) {
            int i = 3;
            while (true) {
                File file2 = this.a;
                if (1 >= i) {
                    AbstractC1250Ma0.e(file, new File(file2, d(1)), true);
                    this.h = currentTimeMillis;
                    return;
                }
                try {
                    File file3 = new File(file2, d(i));
                    File file4 = new File(file2, d(i - 1));
                    if (file4.exists()) {
                        file3.delete();
                        AbstractC1250Ma0.e(file4, file3, true);
                    }
                    i--;
                } catch (Exception e) {
                    e.getMessage();
                    return;
                }
                e.getMessage();
                return;
            }
        }
    }

    public final void r(C6224o21 c6224o21) {
        this.j = c6224o21;
    }

    public final List s() {
        List q0;
        synchronized (this.e) {
            q0 = SK.q0(g());
        }
        return q0;
    }

    public final void t(long j) {
        synchronized (this.e) {
            try {
                List g = g();
                Iterator it = g.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (((O71) it.next()).a == j) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0 && ((O71) g.get(i)).b()) {
                    g.set(i, O71.a((O71) g.get(i), 0L, null, null, 0L, null, 0, null, System.currentTimeMillis(), 0L, 0, null, 0L, 0L, "", 0L, null, true, 106239));
                    k(g);
                    InterfaceC0439Ef0 interfaceC0439Ef0 = this.n;
                    if (interfaceC0439Ef0 != null) {
                        interfaceC0439Ef0.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ArrayList v() {
        ArrayList arrayList;
        synchronized (this.e) {
            List g = g();
            arrayList = new ArrayList();
            for (Object obj : g) {
                if (!((O71) obj).b()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }
}
