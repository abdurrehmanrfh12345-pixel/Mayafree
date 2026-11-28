package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: a21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2718a21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public UG1 R;
    public MayaForegroundService S;
    public QO0 T;
    public Map U;
    public Iterator V;
    public UO0 W;
    public Object X;
    public JSONObject Y;
    public int Z;
    public int a0;
    public int b0;
    public boolean c0;
    public int d0;
    public /* synthetic */ Object e0;
    public final /* synthetic */ QO0 f0;
    public final /* synthetic */ MayaForegroundService g0;
    public final /* synthetic */ Map h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2718a21(QO0 qo0, MayaForegroundService mayaForegroundService, LinkedHashMap linkedHashMap, CS cs) {
        super(2, cs);
        this.f0 = qo0;
        this.g0 = mayaForegroundService;
        this.h0 = linkedHashMap;
    }

    public static final void x(UG1 ug1, int i, int i2) {
        Iterable<C8233w5> iterable = (Iterable) ug1.N;
        ArrayList arrayList = new ArrayList(UK.t(iterable, 10));
        for (C8233w5 c8233w5 : iterable) {
            if (c8233w5.a == i) {
                c8233w5 = C8233w5.a(c8233w5, 0, i2, 3);
            }
            arrayList.add(c8233w5);
        }
        ug1.N = arrayList;
    }

    public static final void y(QO0 qo0, UG1 ug1, int i, String str) {
        M92 m92 = MayaForegroundService.p6;
        T5 t5 = new T5(i, 48, AbstractC5894mj.s("▶️ ", qo0.b), str, (List) ug1.N);
        m92.getClass();
        m92.j(null, t5);
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2718a21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2718a21 c2718a21 = new C2718a21(this.f0, this.g0, (LinkedHashMap) this.h0, cs);
        c2718a21.e0 = obj;
        return c2718a21;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:100|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|(1:118)(11:119|120|121|122|123|(1:34)|96|57|(0)|82|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:47|48|49|50|(1:52)(8:53|54|55|56|57|(1:59)|82|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0309, code lost:
    
        r0 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0307, code lost:
    
        r3 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x030c, code lost:
    
        r17 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x030f, code lost:
    
        r13 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0312, code lost:
    
        r8 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0315, code lost:
    
        r8 = r24;
        r13 = r17;
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x03be, code lost:
    
        r4 = r17;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0007. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0346 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x038b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0453 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0454  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x04b9 -> B:7:0x04bb). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        int size;
        QO0 qo0;
        MayaForegroundService mayaForegroundService;
        Map map;
        Iterator it;
        int i;
        U41 u41;
        boolean z;
        int i2;
        int i3;
        int i4;
        JSONObject jSONObject;
        UG1 ug1;
        EnumC7579tT enumC7579tT;
        QO0 qo02;
        Iterator it2;
        InterfaceC7329sT interfaceC7329sT2;
        MayaForegroundService mayaForegroundService2;
        Map map2;
        UO0 uo0;
        boolean z2;
        int i5;
        int i6;
        int i7;
        String str;
        QO0 qo03;
        QO0 qo04;
        boolean z3;
        Object obj2;
        boolean z4;
        int i8;
        JSONObject jSONObject2;
        InterfaceC7329sT interfaceC7329sT3;
        int i9;
        MayaForegroundService mayaForegroundService3;
        Map map3;
        UO0 uo02;
        int i10;
        UG1 ug12;
        QO0 qo05;
        Iterator it3;
        Object obj3;
        UG1 ug13;
        EnumC7579tT enumC7579tT2;
        JSONObject jSONObject3;
        Map map4;
        Iterator it4;
        UO0 uo03;
        InterfaceC7329sT interfaceC7329sT4;
        int i11;
        int i12;
        int i13;
        boolean z5;
        QO0 qo06;
        JSONObject jSONObject4;
        QO0 qo07;
        Iterator it5;
        int i14;
        MayaForegroundService mayaForegroundService4;
        int i15;
        boolean z6;
        InterfaceC7329sT interfaceC7329sT5;
        int i16;
        EnumC7579tT enumC7579tT3;
        int i17;
        U41 u412;
        Map map5;
        MayaForegroundService mayaForegroundService5;
        int i18;
        U41 u413;
        UG1 ug14;
        int i19;
        U41 u414;
        EnumC7579tT enumC7579tT4;
        boolean z7;
        C2718a21 c2718a21 = this;
        EnumC7579tT enumC7579tT5 = EnumC7579tT.N;
        switch (c2718a21.d0) {
            case 0:
                LX2.c(obj);
                interfaceC7329sT = (InterfaceC7329sT) c2718a21.e0;
                size = c2718a21.f0.e.size();
                ?? obj4 = new Object();
                List list = c2718a21.f0.e;
                MayaForegroundService mayaForegroundService6 = c2718a21.g0;
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                int i20 = 0;
                for (Object obj5 : list) {
                    int i21 = i20 + 1;
                    if (i20 < 0) {
                        TK.s();
                        throw null;
                    }
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    mayaForegroundService6.getClass();
                    arrayList.add(new C8233w5(i21, MayaForegroundService.M1((UO0) obj5), 1));
                    i20 = i21;
                }
                obj4.N = arrayList;
                y(c2718a21.f0, obj4, 2, "Task chal raha hai…");
                String r2 = MayaForegroundService.r2("serviceMacroStart", new C1727Qp1("name", c2718a21.f0.b), new C1727Qp1("lang", c2718a21.g0.q3()));
                if (r2 != null && (u41 = c2718a21.g0.O) != null) {
                    U41.V(u41, r2, false, false, 6);
                }
                qo0 = c2718a21.f0;
                List list2 = qo0.e;
                mayaForegroundService = c2718a21.g0;
                map = c2718a21.h0;
                it = list2.iterator();
                i = 0;
                ug14 = obj4;
                if (it.hasNext()) {
                    Object next = it.next();
                    int i22 = i + 1;
                    if (i < 0) {
                        TK.s();
                        throw null;
                    }
                    UO0 uo04 = (UO0) next;
                    boolean optBoolean = uo04.b.optBoolean("_optional", false);
                    JSONObject jSONObject5 = uo04.b;
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    mayaForegroundService.getClass();
                    if (map.isEmpty()) {
                        enumC7579tT4 = enumC7579tT5;
                        z7 = optBoolean;
                    } else {
                        JSONObject jSONObject6 = new JSONObject();
                        Iterator<String> keys = jSONObject5.keys();
                        while (keys.hasNext()) {
                            EnumC7579tT enumC7579tT6 = enumC7579tT5;
                            String next2 = keys.next();
                            boolean z8 = optBoolean;
                            Object opt = jSONObject5.opt(next2);
                            JSONObject jSONObject7 = jSONObject5;
                            if (opt instanceof String) {
                                opt = MayaForegroundService.V1((String) opt, qo0, map);
                            }
                            jSONObject6.put(next2, opt);
                            optBoolean = z8;
                            jSONObject5 = jSONObject7;
                            enumC7579tT5 = enumC7579tT6;
                        }
                        enumC7579tT4 = enumC7579tT5;
                        z7 = optBoolean;
                        jSONObject5 = jSONObject6;
                    }
                    JSONObject jSONObject8 = new JSONObject(jSONObject5.toString());
                    jSONObject8.remove("_optional");
                    x(ug14, i22, 2);
                    String M1 = MayaForegroundService.M1(uo04);
                    StringBuilder p = AbstractC5894mj.p(i22, size, "Step ", "/", ": ");
                    p.append(M1);
                    y(qo0, ug14, 2, p.toString());
                    c2718a21.e0 = interfaceC7329sT;
                    c2718a21.R = ug14;
                    c2718a21.S = mayaForegroundService;
                    c2718a21.T = qo0;
                    c2718a21.U = map;
                    c2718a21.V = it;
                    c2718a21.W = uo04;
                    c2718a21.X = jSONObject8;
                    c2718a21.Z = size;
                    c2718a21.a0 = i22;
                    c2718a21.b0 = i;
                    boolean z9 = z7;
                    c2718a21.c0 = z9;
                    c2718a21.d0 = 1;
                    enumC7579tT = enumC7579tT4;
                    if (MayaForegroundService.l1(mayaForegroundService, c2718a21) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ug1 = ug14;
                    i3 = i22;
                    map2 = map;
                    interfaceC7329sT2 = interfaceC7329sT;
                    z = z9;
                    qo02 = qo0;
                    i4 = size;
                    i2 = i;
                    uo0 = uo04;
                    it2 = it;
                    jSONObject = jSONObject8;
                    mayaForegroundService2 = mayaForegroundService;
                    if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                        return C0589Fq2.a;
                    }
                    EnumC7579tT enumC7579tT7 = enumC7579tT;
                    boolean z10 = z;
                    int i23 = i2;
                    int i24 = i3;
                    int i25 = i4;
                    C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("name", qo02.b), new C1727Qp1("step", String.valueOf(i2 + 1)), new C1727Qp1("total", String.valueOf(i4)), new C1727Qp1("tool", uo0.a)};
                    C3160bo0 c3160bo03 = MayaForegroundService.p5;
                    mayaForegroundService2.getClass();
                    String r22 = MayaForegroundService.r2("serviceMacroStep", c1727Qp1Arr);
                    if (r22 != null && (u413 = mayaForegroundService2.O) != null) {
                        U41.V(u413, r22, false, false, 6);
                    }
                    str = C0767Hj0.e0.U(uo0.a);
                    if (str != null) {
                        i13 = i23;
                        jSONObject3 = new JSONObject().put("success", false).put("message", str);
                        map4 = map2;
                        z5 = z10;
                        i12 = i24;
                        qo06 = qo02;
                        it4 = it2;
                        enumC7579tT5 = enumC7579tT7;
                        uo03 = uo0;
                        interfaceC7329sT4 = interfaceC7329sT2;
                        jSONObject2 = jSONObject;
                        i11 = i25;
                        if (str == null || (jSONObject3 != null && jSONObject3.optBoolean("success"))) {
                            Map map6 = map4;
                            qo07 = qo06;
                            i16 = i12;
                            i15 = i13;
                            z6 = z5;
                            interfaceC7329sT5 = interfaceC7329sT4;
                            i14 = i11;
                            mayaForegroundService4 = mayaForegroundService2;
                            map3 = map6;
                            Iterator it6 = it4;
                            uo02 = uo03;
                            it5 = it6;
                            enumC7579tT3 = enumC7579tT5;
                            if (!(jSONObject3 == null && jSONObject3.optBoolean("success")) && z6) {
                                int i26 = i15 + 1;
                                String i27 = AbstractC8195vw.i("step ", i26, " (", uo02.a, ") skipped — optional, not applicable");
                                C3160bo0 c3160bo04 = MayaForegroundService.p5;
                                mayaForegroundService4.getClass();
                                MayaForegroundService.o2(i27);
                                x(ug1, i26, 3);
                                y(qo07, ug1, 2, AbstractC6454oy.e(i26, i14, "Step ", "/", " skip (zaroori nahi tha)"));
                                c2718a21 = this;
                                c2718a21.e0 = interfaceC7329sT5;
                                c2718a21.R = ug1;
                                c2718a21.S = mayaForegroundService4;
                                c2718a21.T = qo07;
                                c2718a21.U = map3;
                                c2718a21.V = it5;
                                c2718a21.W = null;
                                c2718a21.X = null;
                                c2718a21.Y = null;
                                c2718a21.Z = i14;
                                c2718a21.a0 = i16;
                                c2718a21.d0 = 5;
                                enumC7579tT2 = enumC7579tT3;
                                if (AbstractC4040fJ2.d(1200L, c2718a21) != enumC7579tT2) {
                                    return enumC7579tT2;
                                }
                                QO0 qo08 = qo07;
                                MayaForegroundService mayaForegroundService7 = mayaForegroundService4;
                                UG1 ug15 = ug1;
                                InterfaceC7329sT interfaceC7329sT6 = interfaceC7329sT5;
                                size = i14;
                                Iterator it7 = it5;
                                Map map7 = map3;
                                ug13 = ug15;
                                it = it7;
                                map = map7;
                                qo0 = qo08;
                                mayaForegroundService = mayaForegroundService7;
                                i = i16;
                                interfaceC7329sT = interfaceC7329sT6;
                                enumC7579tT5 = enumC7579tT2;
                                ug14 = ug13;
                                if (it.hasNext()) {
                                    y(c2718a21.f0, ug14, 4, "Task pura ho gaya ✅");
                                    TO0 to0 = c2718a21.g0.q1;
                                    if (to0 == null) {
                                        to0 = null;
                                    }
                                    long j = c2718a21.f0.a;
                                    synchronized (to0.f) {
                                        try {
                                            List f = to0.f();
                                            Iterator it8 = f.iterator();
                                            int i28 = 0;
                                            while (true) {
                                                if (!it8.hasNext()) {
                                                    i28 = -1;
                                                } else if (((QO0) it8.next()).a != j) {
                                                    i28++;
                                                }
                                            }
                                            if (i28 >= 0) {
                                                QO0 qo09 = (QO0) f.get(i28);
                                                f.set(i28, QO0.a(qo09, 0L, qo09.g + 1, false, 447));
                                                to0.j(f);
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    MayaForegroundService mayaForegroundService8 = c2718a21.g0;
                                    C1727Qp1[] c1727Qp1Arr2 = {new C1727Qp1("name", c2718a21.f0.b)};
                                    mayaForegroundService8.getClass();
                                    String r23 = MayaForegroundService.r2("serviceMacroDone", c1727Qp1Arr2);
                                    if (r23 == null || (u414 = c2718a21.g0.O) == null) {
                                        i19 = 0;
                                    } else {
                                        i19 = 0;
                                        U41.V(u414, r23, false, false, 6);
                                    }
                                    MayaForegroundService mayaForegroundService9 = c2718a21.g0;
                                    KX2.d(mayaForegroundService9.N, null, i19, new ZW0(mayaForegroundService9, null), 3);
                                    return C0589Fq2.a;
                                }
                            } else {
                                c2718a21 = this;
                                enumC7579tT2 = enumC7579tT3;
                                if (jSONObject3 == null || !jSONObject3.optBoolean("success")) {
                                    x(ug1, i15 + 1, 4);
                                    y(qo07, ug1, 5, "Step fail — Maya apne tarike se poora kar rahi hai");
                                    String str2 = qo07.c;
                                    if (AbstractC2396Xa2.p(str2)) {
                                        str2 = qo07.b;
                                    }
                                    mayaForegroundService4.getClass();
                                    String r24 = MayaForegroundService.r2("serviceMacroStepFailed", new C1727Qp1("tool", uo02.a), new C1727Qp1("intent", MayaForegroundService.V1(str2, qo07, map3)));
                                    if (r24 == null || (u412 = mayaForegroundService4.O) == null) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                        U41.V(u412, r24, false, false, 6);
                                    }
                                    KX2.d(mayaForegroundService4.N, null, i17, new ZW0(mayaForegroundService4, null), 3);
                                    return C0589Fq2.a;
                                }
                                int i29 = i15 + 1;
                                x(ug1, i29, 3);
                                y(qo07, ug1, 2, "Step " + i29 + "/" + i14 + " done ✅");
                                c2718a21.e0 = interfaceC7329sT5;
                                c2718a21.R = ug1;
                                c2718a21.S = mayaForegroundService4;
                                c2718a21.T = qo07;
                                c2718a21.U = map3;
                                c2718a21.V = it5;
                                c2718a21.W = null;
                                c2718a21.X = null;
                                c2718a21.Y = null;
                                c2718a21.Z = i14;
                                c2718a21.a0 = i16;
                                c2718a21.d0 = 6;
                                if (AbstractC4040fJ2.d(1200L, c2718a21) == enumC7579tT2) {
                                    return enumC7579tT2;
                                }
                                map5 = map3;
                                mayaForegroundService5 = mayaForegroundService4;
                                it = it5;
                                map = map5;
                                qo0 = qo07;
                                mayaForegroundService = mayaForegroundService5;
                                ug13 = ug1;
                                int i30 = i14;
                                i = i16;
                                interfaceC7329sT = interfaceC7329sT5;
                                size = i30;
                                enumC7579tT5 = enumC7579tT2;
                                ug14 = ug13;
                                if (it.hasNext()) {
                                }
                            }
                        } else {
                            c2718a21.e0 = interfaceC7329sT4;
                            c2718a21.R = ug1;
                            c2718a21.S = mayaForegroundService2;
                            c2718a21.T = qo06;
                            c2718a21.U = map4;
                            c2718a21.V = it4;
                            c2718a21.W = uo03;
                            c2718a21.X = jSONObject2;
                            c2718a21.Y = null;
                            c2718a21.Z = i11;
                            c2718a21.a0 = i12;
                            c2718a21.b0 = i13;
                            c2718a21.c0 = z5;
                            c2718a21.d0 = 3;
                            if (AbstractC4040fJ2.d(1500L, c2718a21) == enumC7579tT5) {
                                return enumC7579tT5;
                            }
                            interfaceC7329sT3 = interfaceC7329sT4;
                            i9 = i12;
                            ug12 = ug1;
                            qo05 = qo06;
                            z4 = z5;
                            i8 = i13;
                            mayaForegroundService3 = mayaForegroundService2;
                            map3 = map4;
                            it3 = it4;
                            uo02 = uo03;
                            i10 = i11;
                            if (AbstractC5815mP0.d(interfaceC7329sT3)) {
                                return C0589Fq2.a;
                            }
                            try {
                            } catch (Exception unused) {
                                break;
                            }
                            C0157Bm2 c0157Bm2 = mayaForegroundService3.r1;
                            if (c0157Bm2 != null) {
                                String str3 = uo02.a;
                                c2718a21.e0 = interfaceC7329sT3;
                                c2718a21.R = ug12;
                                c2718a21.S = mayaForegroundService3;
                                c2718a21.T = qo05;
                                c2718a21.U = map3;
                                c2718a21.V = it3;
                                c2718a21.W = uo02;
                                MayaForegroundService mayaForegroundService10 = mayaForegroundService3;
                                c2718a21.X = null;
                                c2718a21.Z = i10;
                                c2718a21.a0 = i9;
                                c2718a21.b0 = i8;
                                c2718a21.c0 = z4;
                                c2718a21.d0 = 4;
                                List list3 = C0157Bm2.n;
                                obj3 = c0157Bm2.e(str3, jSONObject2, false, c2718a21);
                                if (obj3 == enumC7579tT5) {
                                    return enumC7579tT5;
                                }
                                mayaForegroundService3 = mayaForegroundService10;
                                jSONObject4 = (JSONObject) obj3;
                                int i31 = i8;
                                jSONObject3 = jSONObject4;
                                mayaForegroundService4 = mayaForegroundService3;
                                z6 = z4;
                                interfaceC7329sT5 = interfaceC7329sT3;
                                UG1 ug16 = ug12;
                                i15 = i31;
                                i16 = i9;
                                i14 = i10;
                                it5 = it3;
                                qo07 = qo05;
                                ug1 = ug16;
                                enumC7579tT3 = enumC7579tT5;
                                if (jSONObject3 == null) {
                                }
                                int i262 = i15 + 1;
                                String i272 = AbstractC8195vw.i("step ", i262, " (", uo02.a, ") skipped — optional, not applicable");
                                C3160bo0 c3160bo042 = MayaForegroundService.p5;
                                mayaForegroundService4.getClass();
                                MayaForegroundService.o2(i272);
                                x(ug1, i262, 3);
                                y(qo07, ug1, 2, AbstractC6454oy.e(i262, i14, "Step ", "/", " skip (zaroori nahi tha)"));
                                c2718a21 = this;
                                c2718a21.e0 = interfaceC7329sT5;
                                c2718a21.R = ug1;
                                c2718a21.S = mayaForegroundService4;
                                c2718a21.T = qo07;
                                c2718a21.U = map3;
                                c2718a21.V = it5;
                                c2718a21.W = null;
                                c2718a21.X = null;
                                c2718a21.Y = null;
                                c2718a21.Z = i14;
                                c2718a21.a0 = i16;
                                c2718a21.d0 = 5;
                                enumC7579tT2 = enumC7579tT3;
                                if (AbstractC4040fJ2.d(1200L, c2718a21) != enumC7579tT2) {
                                }
                            } else {
                                jSONObject4 = null;
                                int i312 = i8;
                                jSONObject3 = jSONObject4;
                                mayaForegroundService4 = mayaForegroundService3;
                                z6 = z4;
                                interfaceC7329sT5 = interfaceC7329sT3;
                                UG1 ug162 = ug12;
                                i15 = i312;
                                i16 = i9;
                                i14 = i10;
                                it5 = it3;
                                qo07 = qo05;
                                ug1 = ug162;
                                enumC7579tT3 = enumC7579tT5;
                                if (jSONObject3 == null) {
                                }
                                int i2622 = i15 + 1;
                                String i2722 = AbstractC8195vw.i("step ", i2622, " (", uo02.a, ") skipped — optional, not applicable");
                                C3160bo0 c3160bo0422 = MayaForegroundService.p5;
                                mayaForegroundService4.getClass();
                                MayaForegroundService.o2(i2722);
                                x(ug1, i2622, 3);
                                y(qo07, ug1, 2, AbstractC6454oy.e(i2622, i14, "Step ", "/", " skip (zaroori nahi tha)"));
                                c2718a21 = this;
                                c2718a21.e0 = interfaceC7329sT5;
                                c2718a21.R = ug1;
                                c2718a21.S = mayaForegroundService4;
                                c2718a21.T = qo07;
                                c2718a21.U = map3;
                                c2718a21.V = it5;
                                c2718a21.W = null;
                                c2718a21.X = null;
                                c2718a21.Y = null;
                                c2718a21.Z = i14;
                                c2718a21.a0 = i16;
                                c2718a21.d0 = 5;
                                enumC7579tT2 = enumC7579tT3;
                                if (AbstractC4040fJ2.d(1200L, c2718a21) != enumC7579tT2) {
                                }
                            }
                        }
                    } else {
                        try {
                        } catch (Exception unused2) {
                            i18 = i23;
                            z3 = z10;
                            i6 = i24;
                            i7 = i25;
                            break;
                        }
                        C0157Bm2 c0157Bm22 = mayaForegroundService2.r1;
                        if (c0157Bm22 != null) {
                            String str4 = uo0.a;
                            c2718a21.e0 = interfaceC7329sT2;
                            c2718a21.R = ug1;
                            c2718a21.S = mayaForegroundService2;
                            c2718a21.T = qo02;
                            c2718a21.U = map2;
                            c2718a21.V = it2;
                            c2718a21.W = uo0;
                            c2718a21.X = str;
                            c2718a21.Y = jSONObject;
                            i7 = i25;
                            c2718a21.Z = i7;
                            i6 = i24;
                            c2718a21.a0 = i6;
                            i18 = i23;
                            c2718a21.b0 = i18;
                            z3 = z10;
                            c2718a21.c0 = z3;
                            qo04 = qo02;
                            c2718a21.d0 = 2;
                            List list4 = C0157Bm2.n;
                            obj2 = c0157Bm22.e(str4, jSONObject, false, c2718a21);
                            enumC7579tT5 = enumC7579tT7;
                            if (obj2 == enumC7579tT5) {
                                return enumC7579tT5;
                            }
                            i5 = i18;
                            try {
                            } catch (Exception unused3) {
                                z2 = z3;
                                qo03 = qo04;
                                String str5 = uo0.a;
                                qo04 = qo03;
                                jSONObject3 = null;
                                map4 = map2;
                                it4 = it2;
                                uo03 = uo0;
                                interfaceC7329sT4 = interfaceC7329sT2;
                                jSONObject2 = jSONObject;
                                i11 = i7;
                                i12 = i6;
                                i13 = i5;
                                z5 = z2;
                                qo06 = qo04;
                                if (str == null) {
                                }
                                Map map62 = map4;
                                qo07 = qo06;
                                i16 = i12;
                                i15 = i13;
                                z6 = z5;
                                interfaceC7329sT5 = interfaceC7329sT4;
                                i14 = i11;
                                mayaForegroundService4 = mayaForegroundService2;
                                map3 = map62;
                                Iterator it62 = it4;
                                uo02 = uo03;
                                it5 = it62;
                                enumC7579tT3 = enumC7579tT5;
                                if (jSONObject3 == null) {
                                }
                                int i26222 = i15 + 1;
                                String i27222 = AbstractC8195vw.i("step ", i26222, " (", uo02.a, ") skipped — optional, not applicable");
                                C3160bo0 c3160bo04222 = MayaForegroundService.p5;
                                mayaForegroundService4.getClass();
                                MayaForegroundService.o2(i27222);
                                x(ug1, i26222, 3);
                                y(qo07, ug1, 2, AbstractC6454oy.e(i26222, i14, "Step ", "/", " skip (zaroori nahi tha)"));
                                c2718a21 = this;
                                c2718a21.e0 = interfaceC7329sT5;
                                c2718a21.R = ug1;
                                c2718a21.S = mayaForegroundService4;
                                c2718a21.T = qo07;
                                c2718a21.U = map3;
                                c2718a21.V = it5;
                                c2718a21.W = null;
                                c2718a21.X = null;
                                c2718a21.Y = null;
                                c2718a21.Z = i14;
                                c2718a21.a0 = i16;
                                c2718a21.d0 = 5;
                                enumC7579tT2 = enumC7579tT3;
                                if (AbstractC4040fJ2.d(1200L, c2718a21) != enumC7579tT2) {
                                }
                            }
                            jSONObject3 = (JSONObject) obj2;
                            z2 = z3;
                            map4 = map2;
                            it4 = it2;
                            uo03 = uo0;
                            interfaceC7329sT4 = interfaceC7329sT2;
                            jSONObject2 = jSONObject;
                            i11 = i7;
                            i12 = i6;
                            i13 = i5;
                            z5 = z2;
                            qo06 = qo04;
                            if (str == null) {
                            }
                            Map map622 = map4;
                            qo07 = qo06;
                            i16 = i12;
                            i15 = i13;
                            z6 = z5;
                            interfaceC7329sT5 = interfaceC7329sT4;
                            i14 = i11;
                            mayaForegroundService4 = mayaForegroundService2;
                            map3 = map622;
                            Iterator it622 = it4;
                            uo02 = uo03;
                            it5 = it622;
                            enumC7579tT3 = enumC7579tT5;
                            if (jSONObject3 == null) {
                            }
                            int i262222 = i15 + 1;
                            String i272222 = AbstractC8195vw.i("step ", i262222, " (", uo02.a, ") skipped — optional, not applicable");
                            C3160bo0 c3160bo042222 = MayaForegroundService.p5;
                            mayaForegroundService4.getClass();
                            MayaForegroundService.o2(i272222);
                            x(ug1, i262222, 3);
                            y(qo07, ug1, 2, AbstractC6454oy.e(i262222, i14, "Step ", "/", " skip (zaroori nahi tha)"));
                            c2718a21 = this;
                            c2718a21.e0 = interfaceC7329sT5;
                            c2718a21.R = ug1;
                            c2718a21.S = mayaForegroundService4;
                            c2718a21.T = qo07;
                            c2718a21.U = map3;
                            c2718a21.V = it5;
                            c2718a21.W = null;
                            c2718a21.X = null;
                            c2718a21.Y = null;
                            c2718a21.Z = i14;
                            c2718a21.a0 = i16;
                            c2718a21.d0 = 5;
                            enumC7579tT2 = enumC7579tT3;
                            if (AbstractC4040fJ2.d(1200L, c2718a21) != enumC7579tT2) {
                            }
                        } else {
                            i6 = i24;
                            i7 = i25;
                            qo04 = qo02;
                            enumC7579tT5 = enumC7579tT7;
                            i5 = i23;
                            z2 = z10;
                            jSONObject3 = null;
                            map4 = map2;
                            it4 = it2;
                            uo03 = uo0;
                            interfaceC7329sT4 = interfaceC7329sT2;
                            jSONObject2 = jSONObject;
                            i11 = i7;
                            i12 = i6;
                            i13 = i5;
                            z5 = z2;
                            qo06 = qo04;
                            if (str == null) {
                            }
                            Map map6222 = map4;
                            qo07 = qo06;
                            i16 = i12;
                            i15 = i13;
                            z6 = z5;
                            interfaceC7329sT5 = interfaceC7329sT4;
                            i14 = i11;
                            mayaForegroundService4 = mayaForegroundService2;
                            map3 = map6222;
                            Iterator it6222 = it4;
                            uo02 = uo03;
                            it5 = it6222;
                            enumC7579tT3 = enumC7579tT5;
                            if (jSONObject3 == null) {
                            }
                            int i2622222 = i15 + 1;
                            String i2722222 = AbstractC8195vw.i("step ", i2622222, " (", uo02.a, ") skipped — optional, not applicable");
                            C3160bo0 c3160bo0422222 = MayaForegroundService.p5;
                            mayaForegroundService4.getClass();
                            MayaForegroundService.o2(i2722222);
                            x(ug1, i2622222, 3);
                            y(qo07, ug1, 2, AbstractC6454oy.e(i2622222, i14, "Step ", "/", " skip (zaroori nahi tha)"));
                            c2718a21 = this;
                            c2718a21.e0 = interfaceC7329sT5;
                            c2718a21.R = ug1;
                            c2718a21.S = mayaForegroundService4;
                            c2718a21.T = qo07;
                            c2718a21.U = map3;
                            c2718a21.V = it5;
                            c2718a21.W = null;
                            c2718a21.X = null;
                            c2718a21.Y = null;
                            c2718a21.Z = i14;
                            c2718a21.a0 = i16;
                            c2718a21.d0 = 5;
                            enumC7579tT2 = enumC7579tT3;
                            if (AbstractC4040fJ2.d(1200L, c2718a21) != enumC7579tT2) {
                            }
                        }
                    }
                }
                break;
            case 1:
                z = c2718a21.c0;
                i2 = c2718a21.b0;
                i3 = c2718a21.a0;
                i4 = c2718a21.Z;
                jSONObject = (JSONObject) c2718a21.X;
                UO0 uo05 = c2718a21.W;
                Iterator it9 = c2718a21.V;
                Map map8 = c2718a21.U;
                QO0 qo010 = c2718a21.T;
                MayaForegroundService mayaForegroundService11 = c2718a21.S;
                UG1 ug17 = c2718a21.R;
                InterfaceC7329sT interfaceC7329sT7 = (InterfaceC7329sT) c2718a21.e0;
                LX2.c(obj);
                ug1 = ug17;
                enumC7579tT = enumC7579tT5;
                qo02 = qo010;
                it2 = it9;
                interfaceC7329sT2 = interfaceC7329sT7;
                mayaForegroundService2 = mayaForegroundService11;
                map2 = map8;
                uo0 = uo05;
                if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                }
                break;
            case 2:
                z2 = c2718a21.c0;
                i5 = c2718a21.b0;
                i6 = c2718a21.a0;
                i7 = c2718a21.Z;
                jSONObject = c2718a21.Y;
                str = (String) c2718a21.X;
                uo0 = c2718a21.W;
                it2 = c2718a21.V;
                map2 = c2718a21.U;
                qo03 = c2718a21.T;
                mayaForegroundService2 = c2718a21.S;
                ug1 = c2718a21.R;
                interfaceC7329sT2 = (InterfaceC7329sT) c2718a21.e0;
                try {
                    LX2.c(obj);
                    qo04 = qo03;
                    z3 = z2;
                    obj2 = obj;
                } catch (Exception unused4) {
                    String str52 = uo0.a;
                    qo04 = qo03;
                    jSONObject3 = null;
                    map4 = map2;
                    it4 = it2;
                    uo03 = uo0;
                    interfaceC7329sT4 = interfaceC7329sT2;
                    jSONObject2 = jSONObject;
                    i11 = i7;
                    i12 = i6;
                    i13 = i5;
                    z5 = z2;
                    qo06 = qo04;
                    if (str == null) {
                    }
                    Map map62222 = map4;
                    qo07 = qo06;
                    i16 = i12;
                    i15 = i13;
                    z6 = z5;
                    interfaceC7329sT5 = interfaceC7329sT4;
                    i14 = i11;
                    mayaForegroundService4 = mayaForegroundService2;
                    map3 = map62222;
                    Iterator it62222 = it4;
                    uo02 = uo03;
                    it5 = it62222;
                    enumC7579tT3 = enumC7579tT5;
                    if (jSONObject3 == null) {
                    }
                    int i26222222 = i15 + 1;
                    String i27222222 = AbstractC8195vw.i("step ", i26222222, " (", uo02.a, ") skipped — optional, not applicable");
                    C3160bo0 c3160bo04222222 = MayaForegroundService.p5;
                    mayaForegroundService4.getClass();
                    MayaForegroundService.o2(i27222222);
                    x(ug1, i26222222, 3);
                    y(qo07, ug1, 2, AbstractC6454oy.e(i26222222, i14, "Step ", "/", " skip (zaroori nahi tha)"));
                    c2718a21 = this;
                    c2718a21.e0 = interfaceC7329sT5;
                    c2718a21.R = ug1;
                    c2718a21.S = mayaForegroundService4;
                    c2718a21.T = qo07;
                    c2718a21.U = map3;
                    c2718a21.V = it5;
                    c2718a21.W = null;
                    c2718a21.X = null;
                    c2718a21.Y = null;
                    c2718a21.Z = i14;
                    c2718a21.a0 = i16;
                    c2718a21.d0 = 5;
                    enumC7579tT2 = enumC7579tT3;
                    if (AbstractC4040fJ2.d(1200L, c2718a21) != enumC7579tT2) {
                    }
                }
                jSONObject3 = (JSONObject) obj2;
                z2 = z3;
                map4 = map2;
                it4 = it2;
                uo03 = uo0;
                interfaceC7329sT4 = interfaceC7329sT2;
                jSONObject2 = jSONObject;
                i11 = i7;
                i12 = i6;
                i13 = i5;
                z5 = z2;
                qo06 = qo04;
                if (str == null) {
                }
                Map map622222 = map4;
                qo07 = qo06;
                i16 = i12;
                i15 = i13;
                z6 = z5;
                interfaceC7329sT5 = interfaceC7329sT4;
                i14 = i11;
                mayaForegroundService4 = mayaForegroundService2;
                map3 = map622222;
                Iterator it622222 = it4;
                uo02 = uo03;
                it5 = it622222;
                enumC7579tT3 = enumC7579tT5;
                if (jSONObject3 == null) {
                }
                int i262222222 = i15 + 1;
                String i272222222 = AbstractC8195vw.i("step ", i262222222, " (", uo02.a, ") skipped — optional, not applicable");
                C3160bo0 c3160bo042222222 = MayaForegroundService.p5;
                mayaForegroundService4.getClass();
                MayaForegroundService.o2(i272222222);
                x(ug1, i262222222, 3);
                y(qo07, ug1, 2, AbstractC6454oy.e(i262222222, i14, "Step ", "/", " skip (zaroori nahi tha)"));
                c2718a21 = this;
                c2718a21.e0 = interfaceC7329sT5;
                c2718a21.R = ug1;
                c2718a21.S = mayaForegroundService4;
                c2718a21.T = qo07;
                c2718a21.U = map3;
                c2718a21.V = it5;
                c2718a21.W = null;
                c2718a21.X = null;
                c2718a21.Y = null;
                c2718a21.Z = i14;
                c2718a21.a0 = i16;
                c2718a21.d0 = 5;
                enumC7579tT2 = enumC7579tT3;
                if (AbstractC4040fJ2.d(1200L, c2718a21) != enumC7579tT2) {
                }
                break;
            case 3:
                z4 = c2718a21.c0;
                i8 = c2718a21.b0;
                int i32 = c2718a21.a0;
                int i33 = c2718a21.Z;
                JSONObject jSONObject9 = (JSONObject) c2718a21.X;
                UO0 uo06 = c2718a21.W;
                Iterator it10 = c2718a21.V;
                Map map9 = c2718a21.U;
                QO0 qo011 = c2718a21.T;
                MayaForegroundService mayaForegroundService12 = c2718a21.S;
                UG1 ug18 = c2718a21.R;
                InterfaceC7329sT interfaceC7329sT8 = (InterfaceC7329sT) c2718a21.e0;
                LX2.c(obj);
                jSONObject2 = jSONObject9;
                interfaceC7329sT3 = interfaceC7329sT8;
                i9 = i32;
                mayaForegroundService3 = mayaForegroundService12;
                map3 = map9;
                uo02 = uo06;
                i10 = i33;
                ug12 = ug18;
                qo05 = qo011;
                it3 = it10;
                if (AbstractC5815mP0.d(interfaceC7329sT3)) {
                }
                break;
            case 4:
                z4 = c2718a21.c0;
                i8 = c2718a21.b0;
                i9 = c2718a21.a0;
                i10 = c2718a21.Z;
                uo02 = c2718a21.W;
                it3 = c2718a21.V;
                map3 = c2718a21.U;
                qo05 = c2718a21.T;
                mayaForegroundService3 = c2718a21.S;
                ug12 = c2718a21.R;
                interfaceC7329sT3 = (InterfaceC7329sT) c2718a21.e0;
                try {
                    LX2.c(obj);
                    obj3 = obj;
                } catch (Exception unused5) {
                    String str6 = uo02.a;
                    jSONObject4 = null;
                    int i3122 = i8;
                    jSONObject3 = jSONObject4;
                    mayaForegroundService4 = mayaForegroundService3;
                    z6 = z4;
                    interfaceC7329sT5 = interfaceC7329sT3;
                    UG1 ug1622 = ug12;
                    i15 = i3122;
                    i16 = i9;
                    i14 = i10;
                    it5 = it3;
                    qo07 = qo05;
                    ug1 = ug1622;
                    enumC7579tT3 = enumC7579tT5;
                    if (jSONObject3 == null) {
                    }
                    int i2622222222 = i15 + 1;
                    String i2722222222 = AbstractC8195vw.i("step ", i2622222222, " (", uo02.a, ") skipped — optional, not applicable");
                    C3160bo0 c3160bo0422222222 = MayaForegroundService.p5;
                    mayaForegroundService4.getClass();
                    MayaForegroundService.o2(i2722222222);
                    x(ug1, i2622222222, 3);
                    y(qo07, ug1, 2, AbstractC6454oy.e(i2622222222, i14, "Step ", "/", " skip (zaroori nahi tha)"));
                    c2718a21 = this;
                    c2718a21.e0 = interfaceC7329sT5;
                    c2718a21.R = ug1;
                    c2718a21.S = mayaForegroundService4;
                    c2718a21.T = qo07;
                    c2718a21.U = map3;
                    c2718a21.V = it5;
                    c2718a21.W = null;
                    c2718a21.X = null;
                    c2718a21.Y = null;
                    c2718a21.Z = i14;
                    c2718a21.a0 = i16;
                    c2718a21.d0 = 5;
                    enumC7579tT2 = enumC7579tT3;
                    if (AbstractC4040fJ2.d(1200L, c2718a21) != enumC7579tT2) {
                    }
                }
                jSONObject4 = (JSONObject) obj3;
                int i31222 = i8;
                jSONObject3 = jSONObject4;
                mayaForegroundService4 = mayaForegroundService3;
                z6 = z4;
                interfaceC7329sT5 = interfaceC7329sT3;
                UG1 ug16222 = ug12;
                i15 = i31222;
                i16 = i9;
                i14 = i10;
                it5 = it3;
                qo07 = qo05;
                ug1 = ug16222;
                enumC7579tT3 = enumC7579tT5;
                if (jSONObject3 == null) {
                }
                int i26222222222 = i15 + 1;
                String i27222222222 = AbstractC8195vw.i("step ", i26222222222, " (", uo02.a, ") skipped — optional, not applicable");
                C3160bo0 c3160bo04222222222 = MayaForegroundService.p5;
                mayaForegroundService4.getClass();
                MayaForegroundService.o2(i27222222222);
                x(ug1, i26222222222, 3);
                y(qo07, ug1, 2, AbstractC6454oy.e(i26222222222, i14, "Step ", "/", " skip (zaroori nahi tha)"));
                c2718a21 = this;
                c2718a21.e0 = interfaceC7329sT5;
                c2718a21.R = ug1;
                c2718a21.S = mayaForegroundService4;
                c2718a21.T = qo07;
                c2718a21.U = map3;
                c2718a21.V = it5;
                c2718a21.W = null;
                c2718a21.X = null;
                c2718a21.Y = null;
                c2718a21.Z = i14;
                c2718a21.a0 = i16;
                c2718a21.d0 = 5;
                enumC7579tT2 = enumC7579tT3;
                if (AbstractC4040fJ2.d(1200L, c2718a21) != enumC7579tT2) {
                }
                break;
            case 5:
                int i34 = c2718a21.a0;
                size = c2718a21.Z;
                Iterator it11 = c2718a21.V;
                Map map10 = c2718a21.U;
                QO0 qo012 = c2718a21.T;
                MayaForegroundService mayaForegroundService13 = c2718a21.S;
                ug13 = c2718a21.R;
                InterfaceC7329sT interfaceC7329sT9 = (InterfaceC7329sT) c2718a21.e0;
                LX2.c(obj);
                enumC7579tT2 = enumC7579tT5;
                it = it11;
                map = map10;
                qo0 = qo012;
                mayaForegroundService = mayaForegroundService13;
                i = i34;
                interfaceC7329sT = interfaceC7329sT9;
                enumC7579tT5 = enumC7579tT2;
                ug14 = ug13;
                if (it.hasNext()) {
                }
                break;
            case 6:
                i16 = c2718a21.a0;
                i14 = c2718a21.Z;
                it5 = c2718a21.V;
                map5 = c2718a21.U;
                qo07 = c2718a21.T;
                mayaForegroundService5 = c2718a21.S;
                ug1 = c2718a21.R;
                interfaceC7329sT5 = (InterfaceC7329sT) c2718a21.e0;
                LX2.c(obj);
                enumC7579tT2 = enumC7579tT5;
                it = it5;
                map = map5;
                qo0 = qo07;
                mayaForegroundService = mayaForegroundService5;
                ug13 = ug1;
                int i302 = i14;
                i = i16;
                interfaceC7329sT = interfaceC7329sT5;
                size = i302;
                enumC7579tT5 = enumC7579tT2;
                ug14 = ug13;
                if (it.hasNext()) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
