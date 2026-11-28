package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: rG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7027rG extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ EnumC6528pG O;
    public final /* synthetic */ float P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7027rG(EnumC6528pG enumC6528pG, float f, boolean z) {
        super(1);
        this.O = enumC6528pG;
        this.P = f;
        this.Q = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        float f;
        OI0 oi0;
        C3934eu c3934eu = (C3934eu) obj;
        float min = Math.min(c3934eu.a() * this.P, Math.min(C5716m02.d(c3934eu.N.d()), C5716m02.b(c3934eu.N.d())) / 2.0f);
        long a = AbstractC7583tU.a(min, min);
        C0526Fb a2 = TS2.a();
        InterfaceC5424kq1.c(a2, SX2.a(0.0f, 0.0f, C5716m02.d(c3934eu.N.d()), C5716m02.b(c3934eu.N.d()), a));
        boolean j = JZ2.j();
        EnumC6528pG enumC6528pG = this.O;
        GG a3 = enumC6528pG.a();
        float f2 = a3.a;
        long d = c3934eu.N.d();
        List list = a3.b;
        if (list.size() == 1) {
            oi0 = new OI0(TK.m(((C1727Qp1) list.get(0)).O, ((C1727Qp1) list.get(0)).O), null, 0L, 9187343241974906880L, 0);
            f = min;
        } else {
            double radians = Math.toRadians(f2);
            f = min;
            float sin = (float) Math.sin(radians);
            float f3 = -((float) Math.cos(radians));
            float abs = Math.abs(C5716m02.b(d) * f3) + Math.abs(C5716m02.d(d) * sin);
            long a4 = HO2.a(C5716m02.d(d) / 2.0f, C5716m02.b(d) / 2.0f);
            long a5 = HO2.a((sin * abs) / 2.0f, (f3 * abs) / 2.0f);
            C1727Qp1[] c1727Qp1Arr = (C1727Qp1[]) list.toArray(new C1727Qp1[0]);
            C1727Qp1[] c1727Qp1Arr2 = (C1727Qp1[]) Arrays.copyOf(c1727Qp1Arr, c1727Qp1Arr.length);
            long h = C7891ui1.h(a4, a5);
            long i = C7891ui1.i(a4, a5);
            ArrayList arrayList = new ArrayList(c1727Qp1Arr2.length);
            for (C1727Qp1 c1727Qp1 : c1727Qp1Arr2) {
                arrayList.add(new ZK(((ZK) c1727Qp1.O).a));
            }
            ArrayList arrayList2 = new ArrayList(c1727Qp1Arr2.length);
            for (C1727Qp1 c1727Qp12 : c1727Qp1Arr2) {
                arrayList2.add(Float.valueOf(((Number) c1727Qp12.N).floatValue()));
            }
            oi0 = new OI0(arrayList, arrayList2, h, i, 0);
        }
        int e = AbstractC4078fT0.e(C5716m02.d(c3934eu.N.d()));
        int e2 = AbstractC4078fT0.e(C5716m02.b(c3934eu.N.d()));
        float f4 = f;
        return c3934eu.b(new C3683du(0, new C6778qG(JZ2.n(c3934eu, enumC6528pG, j, a3, f4, e, e2, false), a2, oi0, JZ2.n(c3934eu, enumC6528pG, j, a3, f4, e, e2, true), this.Q, c3934eu.a() * 2, f)));
    }
}
