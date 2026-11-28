package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class WH extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WH(InterfaceC1367Nd1 interfaceC1367Nd1, long j, String str, InterfaceC1367Nd1 interfaceC1367Nd12, OH oh, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(1);
        this.Q = interfaceC1367Nd1;
        this.P = j;
        this.U = str;
        this.R = interfaceC1367Nd12;
        this.V = oh;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z;
        InterfaceC2712a10 interfaceC2712a10;
        C0589Fq2 c0589Fq2;
        long i;
        float f;
        long a;
        int i2 = 6;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        Object obj2 = this.V;
        Object obj3 = this.U;
        Object obj4 = this.S;
        long j = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
        Object obj5 = this.R;
        switch (this.O) {
            case 0:
                C9024zF0 c9024zF0 = (C9024zF0) obj;
                if (((List) interfaceC1367Nd12.getValue()).isEmpty()) {
                    C9024zF0.o(c9024zF0, null, LM.b, 3);
                }
                C9024zF0.q(c9024zF0, ((List) interfaceC1367Nd12.getValue()).size(), null, new C5802mM(new VH(this.P, this.Q, (String) obj3, (InterfaceC1367Nd1) obj5, (OH) obj2, (InterfaceC1367Nd1) obj4), true, 1389128405), 6);
                if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    F0 f0 = new F0(2, j);
                    z = true;
                    C9024zF0.o(c9024zF0, null, new C5802mM(f0, true, 1457109868), 3);
                } else {
                    z = true;
                }
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj5;
                if (AbstractC2396Xa2.p((String) interfaceC1367Nd13.getValue()) ^ z) {
                    C9024zF0.o(c9024zF0, null, new C5802mM(new C1689Qg(interfaceC1367Nd13, i2), z, -1126579061), 3);
                }
                return c0589Fq22;
            default:
                InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
                float d = C5716m02.d(interfaceC2712a102.d()) / 10.0f;
                C3857ea2 c3857ea2 = (C3857ea2) obj5;
                boolean z2 = (((C7891ui1) interfaceC1367Nd12.getValue()) == null && (c3857ea2 == null || j == ((C2918aq1) interfaceC1367Nd1).h())) ? false : true;
                A42 a42 = (A42) obj4;
                C9204zy0 v = BU2.v(0, a42.a);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C8954yy0 it = v.iterator();
                while (true) {
                    boolean z3 = it.P;
                    List list = a42.b;
                    if (!z3) {
                        int i3 = 0;
                        while (i3 < a42.a) {
                            float f2 = 0.3f;
                            if (z2 && c3857ea2 != null && i3 == c3857ea2.a) {
                                C7891ui1 c7891ui1 = (C7891ui1) interfaceC1367Nd12.getValue();
                                if (c7891ui1 != null) {
                                    interfaceC2712a10 = interfaceC2712a102;
                                    a = c7891ui1.a;
                                } else {
                                    interfaceC2712a10 = interfaceC2712a102;
                                    C5229k32 c5229k32 = C5229k32.c;
                                    C1727Qp1 b = WZ2.b(c3857ea2.c);
                                    a = b == null ? HO2.a((i3 * 0.75f) + 0.55f, 10.45f) : HO2.a(((Number) b.N).floatValue() + 0.5f, (9 - ((Number) b.O).intValue()) + 0.5f);
                                }
                                f = ((C2559Yp1) obj3).h() * 0.3f;
                                long j2 = a;
                                c0589Fq2 = c0589Fq22;
                                i = j2;
                            } else {
                                interfaceC2712a10 = interfaceC2712a102;
                                int intValue = ((Number) list.get(i3)).intValue();
                                List list2 = (List) linkedHashMap.get(Integer.valueOf(intValue));
                                if (list2 == null) {
                                    list2 = H30.N;
                                }
                                long j3 = (intValue == 0 || list2.size() < 2) ? 0L : ((C7891ui1) ((List) AbstractC7478t32.a.get(list2.size() - 2)).get(list2.indexOf(Integer.valueOf(i3)))).a;
                                C5229k32 c5229k322 = C5229k32.c;
                                C1727Qp1 b2 = WZ2.b(intValue);
                                long a2 = b2 == null ? HO2.a((i3 * 0.75f) + 0.55f, 10.45f) : HO2.a(((Number) b2.N).floatValue() + 0.5f, (9 - ((Number) b2.O).intValue()) + 0.5f);
                                c0589Fq2 = c0589Fq22;
                                i = C7891ui1.i(a2, j3);
                                f = 0.0f;
                            }
                            float floatValue = (z2 || a42.b() || i3 != a42.c) ? 1.0f : ((Number) ((J92) obj2).getValue()).floatValue();
                            long a3 = HO2.a(C7891ui1.e(i) * d, (C7891ui1.f(i) - f) * d);
                            float f3 = 0.27f * d * floatValue;
                            boolean z4 = f > 0.01f;
                            int i4 = i3 % 4;
                            A42 a422 = a42;
                            boolean z5 = z2;
                            long j4 = ((ZK) O32.a.get(i4)).a;
                            long j5 = ((ZK) O32.b.get(i4)).a;
                            long b3 = AbstractC5216k03.b(1426063360);
                            float f4 = (z4 ? 0.8f : 1.0f) * f3;
                            LinkedHashMap linkedHashMap2 = linkedHashMap;
                            float f5 = f3 * 0.15f;
                            if (z4) {
                                f2 = 0.9f;
                            }
                            C3857ea2 c3857ea22 = c3857ea2;
                            r14.D(b3, f4, (r19 & 4) != 0 ? interfaceC2712a10.Y() : C7891ui1.i(a3, HO2.a(f5, f3 * f2)), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                            long j6 = ZK.d;
                            r14.D(j6, f3 * 1.08f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a3, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                            List m = TK.m(new ZK(ZK.b(1.0f, j4)), new ZK(j5));
                            float f6 = 0.35f * f3;
                            InterfaceC2712a10.U(interfaceC2712a10, UG.T(m, C7891ui1.h(a3, HO2.a(f6, f6)), 1.6f * f3, 8), f3, a3, 120);
                            r14.D(ZK.b(0.55f, j6), f3 * 0.28f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : C7891ui1.h(a3, HO2.a(f6, f6)), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                            i3++;
                            c0589Fq22 = c0589Fq2;
                            interfaceC2712a102 = interfaceC2712a10;
                            z2 = z5;
                            a42 = a422;
                            linkedHashMap = linkedHashMap2;
                            c3857ea2 = c3857ea22;
                            list = list;
                        }
                        return c0589Fq22;
                    }
                    Object next = it.next();
                    Integer valueOf = Integer.valueOf(((Number) list.get(((Number) next).intValue())).intValue());
                    Object obj6 = linkedHashMap.get(valueOf);
                    if (obj6 == null) {
                        obj6 = new ArrayList();
                        linkedHashMap.put(valueOf, obj6);
                    }
                    ((List) obj6).add(next);
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WH(C3857ea2 c3857ea2, long j, A42 a42, InterfaceC1367Nd1 interfaceC1367Nd1, C2918aq1 c2918aq1, C2559Yp1 c2559Yp1, C2945ax0 c2945ax0) {
        super(1);
        this.R = c3857ea2;
        this.P = j;
        this.S = a42;
        this.Q = interfaceC1367Nd1;
        this.T = c2918aq1;
        this.U = c2559Yp1;
        this.V = c2945ax0;
    }
}
