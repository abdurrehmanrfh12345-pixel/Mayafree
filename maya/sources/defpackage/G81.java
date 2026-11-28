package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.Serializable;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class G81 {
    public static final C0555Fi0 o = new Object();
    public static volatile G81 p;
    public final Context a;
    public final File b;
    public final File c;
    public final Z71 d;
    public final Object e;
    public final AS f;
    public volatile C5186jt2 g;
    public boolean h;
    public volatile Set i;
    public volatile InterfaceC0439Ef0 j;
    public final C7680ts0 k;
    public F82 l;
    public volatile String m;
    public final C2258Vs0 n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [RK1] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    public G81(Context context) {
        H30 rk1;
        int i = 1;
        int i2 = 0;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new File(applicationContext.getFilesDir(), "maya_memory_v3.json");
        this.c = new File(applicationContext.getFilesDir(), "memory_docs");
        Z71 l = Z71.r.l(applicationContext);
        this.d = l;
        this.e = new Object();
        this.f = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        this.i = M30.N;
        this.j = new C5248k81(this, 2);
        C3494d81 c3494d81 = C3494d81.a;
        C7680ts0 c7680ts0 = C3494d81.c;
        if (c7680ts0 == null) {
            synchronized (c3494d81) {
                c7680ts0 = C3494d81.c;
                if (c7680ts0 == null) {
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    C7680ts0 c7680ts02 = new C7680ts0(new File(applicationContext2.getFilesDir(), "memsearch_index"), new C2856ab(applicationContext2, 2), new C6819qQ0(applicationContext2, 16), P31.r0, C3494d81.b, 480);
                    C3494d81.c = c7680ts02;
                    c7680ts0 = c7680ts02;
                }
            }
        }
        this.k = c7680ts0;
        l.m = new C5248k81(this, i2);
        l.n = new C5248k81(this, i);
        k();
        this.m = "";
        String str = "";
        try {
            String string = applicationContext.getSharedPreferences("memory_v3", 0).getString("recall_embed_ms", "");
            if (string != null) {
                str = string;
            }
            List d0 = AbstractC1564Pa2.d0(str, new char[]{','}, 0, 6);
            rk1 = new ArrayList();
            Iterator it = d0.iterator();
            while (it.hasNext()) {
                Long l2 = AbstractC2292Wa2.l(AbstractC1564Pa2.s0((String) it.next()).toString());
                if (l2 != null) {
                    rk1.add(l2);
                }
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        this.n = new C2258Vs0(rk1 instanceof RK1 ? H30.N : rk1);
        this.k.E = new C2893ak0(this, 23);
    }

    public static final C5186jt2 a(G81 g81, C5186jt2 c5186jt2, long j) {
        Object obj;
        g81.getClass();
        List list = c5186jt2.b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C4686ht2) obj).a == j) {
                break;
            }
        }
        C4686ht2 c4686ht2 = (C4686ht2) obj;
        if (c4686ht2 == null) {
            return c5186jt2;
        }
        Map map = c5186jt2.a.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            VC1 vc1 = (VC1) entry.getValue();
            if (!TX2.b(vc1.c, "document") || !TX2.b(vc1.d, c4686ht2.b)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        UC1 uc1 = new UC1(linkedHashMap);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((C4686ht2) obj2).a != j) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : c5186jt2.c) {
            if (((C4435gt2) obj3).b != j) {
                arrayList2.add(obj3);
            }
        }
        return C5186jt2.a(c5186jt2, uc1, arrayList, arrayList2, null, null, 40);
    }

    public static final ArrayList b(G81 g81) {
        C5186jt2 h;
        ArrayList v = g81.d.v();
        synchronized (g81.e) {
            h = g81.h();
        }
        int size = v.size();
        List<C4435gt2> list = h.c;
        int size2 = list.size() + size;
        List<C4935it2> list2 = h.d;
        ArrayList arrayList = new ArrayList(list2.size() + size2);
        Iterator it = v.iterator();
        while (it.hasNext()) {
            O71 o71 = (O71) it.next();
            arrayList.add(new C8696xw0(o71.a, o71.b, T71.FACT, o71.d));
        }
        List<C4686ht2> list3 = h.b;
        int e = CP0.e(UK.t(list3, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        for (C4686ht2 c4686ht2 : list3) {
            linkedHashMap.put(Long.valueOf(c4686ht2.a), Long.valueOf(c4686ht2.e));
        }
        for (C4435gt2 c4435gt2 : list) {
            long j = c4435gt2.a;
            T71 t71 = T71.DOC;
            Long l = (Long) linkedHashMap.get(Long.valueOf(c4435gt2.b));
            arrayList.add(new C8696xw0(j, c4435gt2.d, t71, l != null ? l.longValue() : 0L));
        }
        for (C4935it2 c4935it2 : list2) {
            C6534pH1 c6534pH1 = NY.a;
            arrayList.add(new C8696xw0(-c4935it2.a, c4935it2.c, T71.CONVO, c4935it2.b));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(G81 g81, String str, EnumC3772eF1 enumC3772eF1, long j, CS cs) {
        B81 b81;
        int i;
        EnumC3772eF1 enumC3772eF12;
        long j2;
        String str2;
        WQ1 wq1;
        List g;
        String a;
        String str3;
        ArrayList arrayList;
        EnumC3772eF1 enumC3772eF13;
        G81 g812;
        WQ1 wq12;
        List list;
        EnumC3772eF1 enumC3772eF14;
        ArrayList arrayList2;
        UC1 uc1;
        String c;
        G81 g813 = g81;
        g81.getClass();
        if (cs instanceof B81) {
            b81 = (B81) cs;
            int i2 = b81.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b81.Y = i2 - Integer.MIN_VALUE;
                Object obj = b81.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = b81.Y;
                if (i != 0) {
                    LX2.c(obj);
                    Set set = AbstractC4023fF1.a;
                    String b = AbstractC4023fF1.b(str, g813.i);
                    C7680ts0 c7680ts0 = g813.k;
                    Long l = new Long(j);
                    b81.Q = g813;
                    enumC3772eF12 = enumC3772eF1;
                    b81.R = enumC3772eF12;
                    b81.S = b;
                    b81.V = j;
                    b81.Y = 1;
                    Object e = AbstractC5815mP0.e(c7680ts0, b, 8, null, l, b81);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    j2 = j;
                    str2 = b;
                    obj = e;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        arrayList = b81.U;
                        list = (List) b81.T;
                        wq12 = (WQ1) b81.S;
                        enumC3772eF14 = b81.R;
                        g812 = b81.Q;
                        LX2.c(obj);
                        WQ1 wq13 = (WQ1) obj;
                        synchronized (g812.e) {
                            try {
                                List list2 = g812.h().c;
                                int e2 = CP0.e(UK.t(list2, 10));
                                if (e2 < 16) {
                                    e2 = 16;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap(e2);
                                for (Object obj2 : list2) {
                                    linkedHashMap.put(new Long(((C4435gt2) obj2).a), obj2);
                                }
                                List list3 = wq13.a ? wq13.b : wq13.c;
                                arrayList2 = new ArrayList();
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    C4435gt2 c4435gt2 = (C4435gt2) linkedHashMap.get(new Long(((SQ1) it.next()).a));
                                    String str4 = c4435gt2 != null ? c4435gt2.d : null;
                                    if (str4 != null) {
                                        arrayList2.add(str4);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        List list4 = ZC1.a;
                        synchronized (g812.e) {
                            uc1 = g812.h().a;
                        }
                        String c2 = ZC1.c(uc1, 3000);
                        Set set2 = AbstractC4023fF1.a;
                        if (AbstractC2396Xa2.p(c2) && arrayList2.isEmpty()) {
                            c = null;
                        } else {
                            String R = SK.R(SK.l0(arrayList2, 4), "\n", null, null, XD1.T, 30);
                            if (AbstractC2396Xa2.p(c2)) {
                                c2 = "-";
                            }
                            if (AbstractC2396Xa2.p(R)) {
                                R = "-";
                            }
                            C6909qm2 c6909qm2 = C6909qm2.a;
                            c = C6909qm2.c("memoryTaskNote", new C1727Qp1("card", c2), new C1727Qp1("pieces", R));
                        }
                        if (c != null) {
                            arrayList.add(c);
                        }
                        g = list;
                        wq1 = wq12;
                        enumC3772eF13 = enumC3772eF14;
                        String R2 = SK.R(arrayList, "\n\n", null, null, null, 62);
                        return new C6498p81(R2.length() != 0 ? null : R2, g.size(), wq1.a, enumC3772eF13, 0L, wq1.g, wq1.d.N);
                    }
                    long j3 = b81.V;
                    str2 = (String) b81.S;
                    EnumC3772eF1 enumC3772eF15 = b81.R;
                    G81 g814 = b81.Q;
                    LX2.c(obj);
                    enumC3772eF12 = enumC3772eF15;
                    j2 = j3;
                    g813 = g814;
                }
                long j4 = j2;
                wq1 = (WQ1) obj;
                ZoneId systemDefault = ZoneId.systemDefault();
                String str5 = g813.m;
                g = !wq1.a ? g813.g(wq1.b) : H30.N;
                a = AbstractC4023fF1.a(g, new C4497h81(systemDefault, 2), new C3334cV0(str5, 5));
                ArrayList arrayList3 = new ArrayList();
                if (AbstractC2396Xa2.p(a)) {
                    C6909qm2 c6909qm22 = C6909qm2.a;
                    str3 = C6909qm2.c("memoryRecallNote", new C1727Qp1("memories", a));
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    arrayList3.add(str3);
                }
                if (enumC3772eF12 != EnumC3772eF1.NONE) {
                    arrayList = arrayList3;
                    enumC3772eF13 = enumC3772eF12;
                    String R22 = SK.R(arrayList, "\n\n", null, null, null, 62);
                    return new C6498p81(R22.length() != 0 ? null : R22, g.size(), wq1.a, enumC3772eF13, 0L, wq1.g, wq1.d.N);
                }
                C7680ts0 c7680ts02 = g813.k;
                Set singleton = Collections.singleton(T71.DOC);
                if (wq1.g) {
                    j4 = 0;
                }
                Long l2 = new Long(j4);
                b81.Q = g813;
                b81.R = enumC3772eF12;
                b81.S = wq1;
                b81.T = g;
                b81.U = arrayList3;
                b81.Y = 2;
                obj = AbstractC5815mP0.e(c7680ts02, str2, 4, singleton, l2, b81);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                g812 = g813;
                wq12 = wq1;
                arrayList = arrayList3;
                list = g;
                enumC3772eF14 = enumC3772eF12;
                WQ1 wq132 = (WQ1) obj;
                synchronized (g812.e) {
                }
            }
        }
        b81 = new B81(g813, cs);
        Object obj3 = b81.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = b81.Y;
        if (i != 0) {
        }
        long j42 = j2;
        wq1 = (WQ1) obj3;
        ZoneId systemDefault2 = ZoneId.systemDefault();
        String str52 = g813.m;
        if (!wq1.a) {
        }
        a = AbstractC4023fF1.a(g, new C4497h81(systemDefault2, 2), new C3334cV0(str52, 5));
        ArrayList arrayList32 = new ArrayList();
        if (AbstractC2396Xa2.p(a)) {
        }
        if (str3 != null) {
        }
        if (enumC3772eF12 != EnumC3772eF1.NONE) {
        }
    }

    public static String e(G81 g81) {
        CD1 a;
        ((Boolean) g81.j.a()).getClass();
        ArrayList v = g81.d.v();
        ZoneId systemDefault = ZoneId.systemDefault();
        synchronized (g81.e) {
            try {
                C5186jt2 h = g81.h();
                List<C4686ht2> list = h.b;
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                for (C4686ht2 c4686ht2 : list) {
                    arrayList.add(new DD1(c4686ht2.a, c4686ht2.e, c4686ht2.b, c4686ht2.g));
                }
                a = TT2.a(h.a, arrayList, v, h.e, System.currentTimeMillis(), new C4497h81(systemDefault, 1), false);
                if (a.c) {
                    g81.j(C5186jt2.a(h, null, null, null, null, a.b, 47));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g81.m = a.a;
        File file = W5.a;
        W5.c("[memory] block chars=" + a.a.length() + " rebuilt=" + a.c + " facts=" + a.d.size() + " overflow=" + a.e + " cap=15000");
        return a.a;
    }

    public final boolean d() {
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("memory_v3", 0);
        return sharedPreferences.contains("auto_extract") ? sharedPreferences.getBoolean("auto_extract", false) : ((Boolean) this.j.a()).booleanValue();
    }

    public final void f() {
        synchronized (this.e) {
            C5186jt2 h = h();
            if (h.e != null) {
                j(C5186jt2.a(h, null, null, null, null, null, 47));
            }
        }
    }

    public final ArrayList g(List list) {
        C5186jt2 h;
        ArrayList v = this.d.v();
        synchronized (this.e) {
            h = h();
        }
        int e = CP0.e(UK.t(v, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        Iterator it = v.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(Long.valueOf(((O71) next).a), next);
        }
        List list2 = h.c;
        int e2 = CP0.e(UK.t(list2, 10));
        if (e2 < 16) {
            e2 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(e2);
        for (Object obj : list2) {
            linkedHashMap2.put(Long.valueOf(((C4435gt2) obj).a), obj);
        }
        List list3 = h.d;
        int e3 = CP0.e(UK.t(list3, 10));
        if (e3 < 16) {
            e3 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(e3);
        for (Object obj2 : list3) {
            C6534pH1 c6534pH1 = NY.a;
            linkedHashMap3.put(Long.valueOf(-((C4935it2) obj2).a), obj2);
        }
        List<C4686ht2> list4 = h.b;
        int e4 = CP0.e(UK.t(list4, 10));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(e4 >= 16 ? e4 : 16);
        for (C4686ht2 c4686ht2 : list4) {
            linkedHashMap4.put(Long.valueOf(c4686ht2.a), Long.valueOf(c4686ht2.e));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            SQ1 sq1 = (SQ1) it2.next();
            int ordinal = sq1.b.ordinal();
            long j = sq1.a;
            C3522dF1 c3522dF1 = null;
            if (ordinal == 0) {
                O71 o71 = (O71) linkedHashMap.get(Long.valueOf(j));
                if (o71 != null) {
                    c3522dF1 = new C3522dF1(o71.b, o71.d, "fact");
                }
            } else if (ordinal == 1) {
                C4935it2 c4935it2 = (C4935it2) linkedHashMap3.get(Long.valueOf(j));
                if (c4935it2 != null) {
                    c3522dF1 = new C3522dF1(c4935it2.c, c4935it2.b, "convo");
                }
            } else {
                if (ordinal != 2) {
                    throw new RuntimeException();
                }
                C4435gt2 c4435gt2 = (C4435gt2) linkedHashMap2.get(Long.valueOf(j));
                if (c4435gt2 != null) {
                    Long l = (Long) linkedHashMap4.get(Long.valueOf(c4435gt2.b));
                    c3522dF1 = new C3522dF1(c4435gt2.d, l != null ? l.longValue() : sq1.c, "doc");
                }
            }
            if (c3522dF1 != null) {
                arrayList.add(c3522dF1);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r0 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5186jt2 h() {
        Object rk1;
        C5186jt2 c5186jt2;
        C5186jt2 c5186jt22 = this.g;
        if (c5186jt22 != null) {
            return c5186jt22;
        }
        C1074Ki c = T03.c(this.b, C3995f81.S);
        this.h = T03.d(c);
        String str = c.a;
        if (str != null) {
            try {
                rk1 = HE1.a(str);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            c5186jt2 = (C5186jt2) rk1;
        }
        c5186jt2 = new C5186jt2();
        this.g = c5186jt2;
        List list = ZC1.a;
        this.i = ZC1.b(c5186jt2.a);
        return c5186jt2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0125, code lost:
    
        if ((!r1.isEmpty()) == false) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0114 A[LOOP:1: B:49:0x010e->B:51:0x0114, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, CS cs) {
        C8997z81 c8997z81;
        int i;
        EnumC3772eF1 enumC3772eF1;
        EnumC3772eF1 enumC3772eF12;
        M30 m30;
        ArrayList arrayList;
        Iterator it;
        EnumC3772eF1 enumC3772eF13;
        long j;
        long j2;
        Iterator it2;
        C6498p81 c6498p81;
        if (cs instanceof C8997z81) {
            c8997z81 = (C8997z81) cs;
            int i2 = c8997z81.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8997z81.V = i2 - Integer.MIN_VALUE;
                C8997z81 c8997z812 = c8997z81;
                Object obj = c8997z812.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8997z812.V;
                if (i != 0) {
                    LX2.c(obj);
                    long currentTimeMillis = System.currentTimeMillis();
                    boolean a = AbstractC4023fF1.b.a(str);
                    C6534pH1 c6534pH1 = AbstractC4023fF1.d;
                    C6534pH1 c6534pH12 = AbstractC4023fF1.c;
                    EnumC3772eF1 enumC3772eF14 = EnumC3772eF1.NONE;
                    if (a && (c6534pH12.a(str) || c6534pH1.a(str) || Pattern.compile("\\b(apply|naukri|nokri|job)\\b", C0779Hm0.b(2)).matcher(str).find())) {
                        enumC3772eF12 = EnumC3772eF1.JOB;
                    } else if (c6534pH12.a(str)) {
                        enumC3772eF12 = EnumC3772eF1.FORM;
                    } else if (c6534pH1.a(str) && Pattern.compile("\\b(likho|likh|draft|write|bana|banao)\\b", C0779Hm0.b(2)).matcher(str).find()) {
                        enumC3772eF12 = EnumC3772eF1.WRITE;
                    } else if (AbstractC4023fF1.e.a(str)) {
                        enumC3772eF12 = EnumC3772eF1.DOCUMENT;
                    } else {
                        enumC3772eF1 = enumC3772eF14;
                        C6534pH1 c6534pH13 = C0773Hk2.a;
                        m30 = M30.N;
                        ArrayList d = C0773Hk2.d(str, m30);
                        arrayList = new ArrayList();
                        it = d.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            String str2 = (String) next;
                            Set set = AbstractC4023fF1.a;
                            if (!set.contains(str2)) {
                                C6534pH1 c6534pH14 = C0773Hk2.a;
                                if (!set.contains(C0773Hk2.e(str2))) {
                                    arrayList.add(next);
                                }
                            }
                        }
                        if ((!arrayList.isEmpty()) && str.length() >= 6) {
                            HashSet hashSet = GC0.a;
                            ArrayList a2 = GC0.a(GC0.d(AbstractC4023fF1.b(str, m30)), 0, true, C0619Fy0.Y);
                            ArrayList arrayList2 = new ArrayList(UK.t(a2, 10));
                            it2 = a2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((FC0) it2.next()).a);
                            }
                        }
                        if (enumC3772eF1 == enumC3772eF14) {
                            return new C6498p81(null, 0, false, enumC3772eF1, 0L, false, "");
                        }
                        long r = this.n.r();
                        EnumC3772eF1 enumC3772eF15 = enumC3772eF1;
                        A81 a81 = new A81(this, str, enumC3772eF1, r, null);
                        c8997z812.S = enumC3772eF15;
                        c8997z812.Q = currentTimeMillis;
                        c8997z812.R = r;
                        c8997z812.V = 1;
                        obj = AbstractC6067nP2.e(r + 150, new C4274gF1(KX2.b(this.f, null, new C4525hF1(a81, null), 3), null), c8997z812);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        enumC3772eF13 = enumC3772eF15;
                        j = currentTimeMillis;
                        j2 = r;
                    }
                    enumC3772eF1 = enumC3772eF12;
                    C6534pH1 c6534pH132 = C0773Hk2.a;
                    m30 = M30.N;
                    ArrayList d2 = C0773Hk2.d(str, m30);
                    arrayList = new ArrayList();
                    it = d2.iterator();
                    while (it.hasNext()) {
                    }
                    if (!arrayList.isEmpty()) {
                        HashSet hashSet2 = GC0.a;
                        ArrayList a22 = GC0.a(GC0.d(AbstractC4023fF1.b(str, m30)), 0, true, C0619Fy0.Y);
                        ArrayList arrayList22 = new ArrayList(UK.t(a22, 10));
                        it2 = a22.iterator();
                        while (it2.hasNext()) {
                        }
                    }
                    if (enumC3772eF1 == enumC3772eF14) {
                    }
                    long r2 = this.n.r();
                    EnumC3772eF1 enumC3772eF152 = enumC3772eF1;
                    A81 a812 = new A81(this, str, enumC3772eF1, r2, null);
                    c8997z812.S = enumC3772eF152;
                    c8997z812.Q = currentTimeMillis;
                    c8997z812.R = r2;
                    c8997z812.V = 1;
                    obj = AbstractC6067nP2.e(r2 + 150, new C4274gF1(KX2.b(this.f, null, new C4525hF1(a812, null), 3), null), c8997z812);
                    if (obj != enumC7579tT) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j2 = c8997z812.R;
                    j = c8997z812.Q;
                    enumC3772eF13 = c8997z812.S;
                    LX2.c(obj);
                }
                c6498p81 = (C6498p81) obj;
                long currentTimeMillis2 = System.currentTimeMillis() - j;
                if (c6498p81 == null) {
                    c6498p81 = new C6498p81(null, 0, false, enumC3772eF13, currentTimeMillis2, true, "none");
                }
                File file = W5.a;
                String str3 = enumC3772eF13.N;
                StringBuilder f = AbstractC8232w42.f(currentTimeMillis2, "[memory] recall ms=", " hits=");
                f.append(c6498p81.b);
                f.append(" found=");
                f.append(c6498p81.c);
                f.append(" task=");
                f.append(str3);
                f.append(" late=");
                f.append(c6498p81.f);
                f.append(" mode=");
                f.append(c6498p81.g);
                f.append(" deadline_ms=");
                f.append(j2);
                W5.c(f.toString());
                return new C6498p81(c6498p81.a, c6498p81.b, c6498p81.c, c6498p81.d, currentTimeMillis2, c6498p81.f, c6498p81.g);
            }
        }
        c8997z81 = new C8997z81(this, cs);
        C8997z81 c8997z8122 = c8997z81;
        Object obj2 = c8997z8122.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8997z8122.V;
        if (i != 0) {
        }
        c6498p81 = (C6498p81) obj2;
        long currentTimeMillis22 = System.currentTimeMillis() - j;
        if (c6498p81 == null) {
        }
        File file2 = W5.a;
        String str32 = enumC3772eF13.N;
        StringBuilder f2 = AbstractC8232w42.f(currentTimeMillis22, "[memory] recall ms=", " hits=");
        f2.append(c6498p81.b);
        f2.append(" found=");
        f2.append(c6498p81.c);
        f2.append(" task=");
        f2.append(str32);
        f2.append(" late=");
        f2.append(c6498p81.f);
        f2.append(" mode=");
        f2.append(c6498p81.g);
        f2.append(" deadline_ms=");
        f2.append(j2);
        W5.c(f2.toString());
        return new C6498p81(c6498p81.a, c6498p81.b, c6498p81.c, c6498p81.d, currentTimeMillis22, c6498p81.f, c6498p81.g);
    }

    public final boolean j(C5186jt2 c5186jt2) {
        this.g = c5186jt2;
        List list = ZC1.a;
        this.i = ZC1.b(c5186jt2.a);
        boolean z = this.h;
        boolean b = c5186jt2.b();
        if (z && b) {
            return false;
        }
        boolean j = AbstractC4084fU2.j(this.b, HE1.c(c5186jt2, System.currentTimeMillis()));
        if (j) {
            this.h = false;
        }
        return j;
    }

    public final void k() {
        synchronized (this) {
            F82 f82 = this.l;
            if (f82 != null) {
                f82.g(null);
            }
            this.l = KX2.d(this.f, null, 0, new C81(this, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable l(int i, CS cs, String str) {
        D81 d81;
        int i2;
        G81 g81;
        if (cs instanceof D81) {
            d81 = (D81) cs;
            int i3 = d81.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                d81.T = i3 - Integer.MIN_VALUE;
                D81 d812 = d81;
                Object obj = d812.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = d812.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    C7680ts0 c7680ts0 = this.k;
                    Set set = AbstractC4023fF1.a;
                    String b = AbstractC4023fF1.b(str, this.i);
                    Long l = new Long(Math.max(this.n.r(), 2000L));
                    d812.Q = this;
                    d812.T = 1;
                    obj = AbstractC5815mP0.e(c7680ts0, b, i, null, l, d812);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    g81 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g81 = d812.Q;
                    LX2.c(obj);
                }
                WQ1 wq1 = (WQ1) obj;
                return new C1727Qp1(Boolean.valueOf(wq1.a), g81.g(!wq1.a ? wq1.b : H30.N));
            }
        }
        d81 = new D81(this, cs);
        D81 d8122 = d81;
        Object obj2 = d8122.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = d8122.T;
        if (i2 != 0) {
        }
        WQ1 wq12 = (WQ1) obj2;
        return new C1727Qp1(Boolean.valueOf(wq12.a), g81.g(!wq12.a ? wq12.b : H30.N));
    }

    public final PT2 m(String str, String str2, boolean z) {
        PT2 d;
        synchronized (this.e) {
            C5186jt2 h = h();
            List list = ZC1.a;
            d = ZC1.d(h.a, str, str2, "said", "", System.currentTimeMillis(), z);
            if ((d instanceof YC1) && ((YC1) d).c) {
                j(C5186jt2.a(h, ((YC1) d).b, null, null, null, null, 62));
            }
        }
        File file = W5.a;
        AT0.l("[memory] card set ok=", d instanceof YC1);
        return d;
    }

    public final void n(LW0 lw0) {
        this.j = lw0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(CS cs) {
        E81 e81;
        int i;
        if (cs instanceof E81) {
            e81 = (E81) cs;
            int i2 = e81.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e81.S = i2 - Integer.MIN_VALUE;
                Object obj = e81.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = e81.S;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    F81 f81 = new F81(this, null);
                    e81.S = 1;
                    obj = KX2.h(lv, f81, e81);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((SK1) obj).N;
            }
        }
        e81 = new E81(this, cs);
        Object obj2 = e81.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = e81.S;
        if (i != 0) {
        }
        return ((SK1) obj2).N;
    }
}
