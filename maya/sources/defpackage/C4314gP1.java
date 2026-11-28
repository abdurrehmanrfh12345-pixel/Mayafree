package defpackage;

import java.util.ArrayList;

/* renamed from: gP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4314gP1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C6986r52 O;
    public final /* synthetic */ float P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ C0692Gq1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4314gP1(C6986r52 c6986r52, float f, float f2, C0692Gq1 c0692Gq1, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(1);
        this.O = c6986r52;
        this.P = f;
        this.Q = f2;
        this.R = c0692Gq1;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long j;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        int d = (int) C5716m02.d(interfaceC2712a10.d());
        int b = (int) C5716m02.b(interfaceC2712a10.d());
        C8704xy0 c8704xy0 = new C8704xy0(0, 8, 1);
        ArrayList arrayList = new ArrayList(UK.t(c8704xy0, 10));
        C8954yy0 it = c8704xy0.iterator();
        while (it.P) {
            int a = it.a();
            C0692Gq1 c0692Gq1 = this.R;
            arrayList.add(new C0796Hq1(((((((a % 3) * 2) + 1) / 6.0f) * c0692Gq1.b()) + c0692Gq1.a) * d, ((((((a / 3) * 2) + 1) / 6.0f) * c0692Gq1.a()) + c0692Gq1.b) * b));
        }
        C6986r52 c6986r52 = this.O;
        int size = c6986r52.size() - 1;
        int i = 0;
        while (i < size) {
            C0796Hq1 c0796Hq1 = (C0796Hq1) arrayList.get(((Number) c6986r52.get(i)).intValue());
            int i2 = i + 1;
            C0796Hq1 c0796Hq12 = (C0796Hq1) arrayList.get(((Number) c6986r52.get(i2)).intValue());
            C1589Ph.a.a();
            interfaceC2712a10.w(C1589Ph.c().k, HO2.a(c0796Hq1.a, c0796Hq1.b), HO2.a(c0796Hq12.a, c0796Hq12.b), this.P, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            size = size;
            i = i2;
        }
        C7891ui1 c7891ui1 = (C7891ui1) this.S.getValue();
        Integer num = (Integer) SK.T(c6986r52);
        if (c7891ui1 != null && num != null) {
            C0796Hq1 c0796Hq13 = (C0796Hq1) arrayList.get(num.intValue());
            C1589Ph.a.a();
            interfaceC2712a10.w(ZK.b(0.4f, C1589Ph.c().k), HO2.a(c0796Hq13.a, c0796Hq13.b), c7891ui1.a, this.P, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
        }
        for (int i3 = 0; i3 < 9; i3++) {
            C0796Hq1 c0796Hq14 = (C0796Hq1) arrayList.get(i3);
            boolean contains = c6986r52.contains(Integer.valueOf(i3));
            if (contains) {
                C1589Ph.a.a();
                interfaceC2712a10.D(ZK.b(0.18f, C1589Ph.c().k), 2.4f * this.Q, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(c0796Hq14.a, c0796Hq14.b), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
            }
            if (contains) {
                C1589Ph.a.a();
                j = C1589Ph.c().k;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().j;
            }
            interfaceC2712a10.D(j, this.Q, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(c0796Hq14.a, c0796Hq14.b), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
        }
        return C0589Fq2.a;
    }
}
