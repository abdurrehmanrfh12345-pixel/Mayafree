package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class GP0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ Double P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ Integer S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GP0(List list, Double d, long j, long j2, Integer num, long j3) {
        super(1);
        this.O = list;
        this.P = d;
        this.Q = j;
        this.R = j2;
        this.S = num;
        this.T = j3;
    }

    public static final float c(float f, double d, double d2, float f2, double d3) {
        return f + ((float) (((d - d3) / d2) * f2));
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        float f;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        List list = this.O;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((C2281Vy) it.next()).e));
        }
        double b0 = SK.b0(arrayList);
        Double d = this.P;
        double min = Math.min(b0, d != null ? d.doubleValue() : SK.b0(arrayList));
        double max = Math.max(SK.W(arrayList), d != null ? d.doubleValue() : SK.W(arrayList));
        double d2 = max - min;
        Double valueOf = Double.valueOf(d2);
        if (d2 <= 0.0d) {
            valueOf = null;
        }
        double doubleValue = valueOf != null ? valueOf.doubleValue() : 1.0d;
        float b = C5716m02.b(interfaceC2712a10.d()) * 0.08f;
        float f2 = 2;
        float b2 = C5716m02.b(interfaceC2712a10.d()) - (b * f2);
        float d3 = C5716m02.d(interfaceC2712a10.d()) / (arrayList.size() - 1);
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            float f3 = ((i2 * b2) / 4.0f) + b;
            interfaceC2712a10.w(this.T, HO2.a(0.0f, f3), HO2.a(C5716m02.d(interfaceC2712a10.d()), f3), 1.0f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            i = i2;
            f2 = f2;
            d = d;
        }
        float f4 = f2;
        Double d4 = d;
        if (d4 != null) {
            f = 0.0f;
            interfaceC2712a10.w(this.Q, HO2.a(0.0f, c(b, max, doubleValue, b2, d4.doubleValue())), HO2.a(C5716m02.d(interfaceC2712a10.d()), c(b, max, doubleValue, b2, d4.doubleValue())), interfaceC2712a10.B(1), (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : C7562tO2.n(new float[]{8.0f, 8.0f}), 1.0f, null, 3);
        } else {
            f = 0.0f;
        }
        C0526Fb a = TS2.a();
        a.i(f, c(b, max, doubleValue, b2, ((Number) SK.K(arrayList)).doubleValue()));
        Iterator it2 = arrayList.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                TK.s();
                throw null;
            }
            double doubleValue2 = ((Number) next).doubleValue();
            if (i3 > 0) {
                a.h(i3 * d3, c(b, max, doubleValue, b2, doubleValue2));
            }
            i3 = i4;
        }
        C0526Fb a2 = TS2.a();
        InterfaceC5424kq1.d(a2, a);
        a2.h(C5716m02.d(interfaceC2712a10.d()), C5716m02.b(interfaceC2712a10.d()));
        a2.h(f, C5716m02.b(interfaceC2712a10.d()));
        a2.e();
        long j = this.R;
        InterfaceC2712a10.j(interfaceC2712a10, a2, UG.g0(TK.m(new ZK(ZK.b(0.22f, j)), new ZK(ZK.b(f, j))), f, f, 14), 0.0f, null, 60);
        InterfaceC2712a10.O(interfaceC2712a10, a, this.R, new C2500Ya2(interfaceC2712a10.B(f4), 0.0f, 1, 0, null, 26), 52);
        Integer num = this.S;
        Integer valueOf2 = num != null ? Integer.valueOf(BU2.l(num.intValue(), 0, TK.l(arrayList))) : null;
        if (valueOf2 != null) {
            float intValue = valueOf2.intValue() * d3;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            interfaceC2712a10.w(C1589Ph.c().q, HO2.a(intValue, f), HO2.a(intValue, C5716m02.b(interfaceC2712a10.d())), interfaceC2712a10.B(1), (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            c1589Ph.a();
            interfaceC2712a10.D(C1589Ph.c().h, interfaceC2712a10.B(5), (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(intValue, c(b, max, doubleValue, b2, ((Number) arrayList.get(valueOf2.intValue())).doubleValue())), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
            interfaceC2712a10.D(this.R, interfaceC2712a10.B((float) 3.5d), (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(intValue, c(b, max, doubleValue, b2, ((Number) arrayList.get(valueOf2.intValue())).doubleValue())), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
        } else {
            interfaceC2712a10.D(this.R, interfaceC2712a10.B(3), (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(C5716m02.d(interfaceC2712a10.d()), c(b, max, doubleValue, b2, ((Number) SK.S(arrayList)).doubleValue())), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
        }
        return C0589Fq2.a;
    }
}
