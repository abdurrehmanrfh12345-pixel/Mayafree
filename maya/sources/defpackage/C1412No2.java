package defpackage;

/* renamed from: No2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1412No2 implements J92 {
    public final C0897Ip2 N;
    public final C3419cq1 O;
    public final C3419cq1 P;
    public final C3419cq1 Q;
    public final C3419cq1 R;
    public final C2559Yp1 S;
    public boolean T;
    public final C3419cq1 U;
    public AbstractC7869ud V;
    public final C2918aq1 W;
    public boolean X;
    public final C8498x82 Y;
    public final /* synthetic */ C1620Po2 Z;

    public C1412No2(C1620Po2 c1620Po2, Object obj, AbstractC7869ud abstractC7869ud, C0897Ip2 c0897Ip2) {
        this.Z = c1620Po2;
        this.N = c0897Ip2;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        C3419cq1 g = AbstractC6217o03.g(obj, c7562tO2);
        this.O = g;
        Object obj2 = null;
        C3419cq1 g2 = AbstractC6217o03.g(AbstractC4833iT2.o(0.0f, 0.0f, null, 7), c7562tO2);
        this.P = g2;
        this.Q = AbstractC6217o03.g(new C4884ig2((InterfaceC6113nb0) g2.getValue(), c0897Ip2, obj, g.getValue(), abstractC7869ud), c7562tO2);
        this.R = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
        this.S = JT2.k(-1.0f);
        this.U = AbstractC6217o03.g(obj, c7562tO2);
        this.V = abstractC7869ud;
        this.W = AbstractC5967n03.i(c().c());
        Float f = (Float) AbstractC2168Uv2.a.get(c0897Ip2);
        if (f != null) {
            float floatValue = f.floatValue();
            AbstractC7869ud abstractC7869ud2 = (AbstractC7869ud) c0897Ip2.a.l(obj);
            int b = abstractC7869ud2.b();
            for (int i = 0; i < b; i++) {
                abstractC7869ud2.e(floatValue, i);
            }
            obj2 = this.N.b.l(abstractC7869ud2);
        }
        this.Y = AbstractC4833iT2.o(0.0f, 0.0f, obj2, 3);
    }

    public final C4884ig2 c() {
        return (C4884ig2) this.Q.getValue();
    }

    public final void d() {
        if (this.S.h() == -1.0f) {
            this.X = true;
            boolean b = TX2.b(c().c, c().d);
            C3419cq1 c3419cq1 = this.U;
            if (b) {
                c3419cq1.setValue(c().c);
            } else {
                c3419cq1.setValue(c().b(0L));
                this.V = c().f(0L);
            }
        }
    }

    public final void e(Object obj, boolean z) {
        C3419cq1 c3419cq1 = this.O;
        boolean b = TX2.b(null, c3419cq1.getValue());
        C2918aq1 c2918aq1 = this.W;
        C3419cq1 c3419cq12 = this.Q;
        if (b) {
            c3419cq12.setValue(new C4884ig2(this.Y, this.N, obj, obj, this.V.c()));
            this.T = true;
            c2918aq1.i(c().c());
            return;
        }
        C3419cq1 c3419cq13 = this.P;
        InterfaceC6113nb0 interfaceC6113nb0 = (!z || this.X) ? (InterfaceC6113nb0) c3419cq13.getValue() : ((InterfaceC6113nb0) c3419cq13.getValue()) instanceof C8498x82 ? (InterfaceC6113nb0) c3419cq13.getValue() : this.Y;
        C1620Po2 c1620Po2 = this.Z;
        long j = 0;
        c3419cq12.setValue(new C4884ig2(c1620Po2.e() <= 0 ? interfaceC6113nb0 : new C9002z92(interfaceC6113nb0, c1620Po2.e()), this.N, obj, c3419cq1.getValue(), this.V));
        c2918aq1.i(c().c());
        this.T = false;
        Boolean bool = Boolean.TRUE;
        C3419cq1 c3419cq14 = c1620Po2.h;
        c3419cq14.setValue(bool);
        if (c1620Po2.g()) {
            C6986r52 c6986r52 = c1620Po2.i;
            int size = c6986r52.size();
            for (int i = 0; i < size; i++) {
                C1412No2 c1412No2 = (C1412No2) c6986r52.get(i);
                j = Math.max(j, c1412No2.W.h());
                c1412No2.d();
            }
            c3419cq14.setValue(Boolean.FALSE);
        }
    }

    public final void f(Object obj, Object obj2, InterfaceC6113nb0 interfaceC6113nb0) {
        this.O.setValue(obj2);
        this.P.setValue(interfaceC6113nb0);
        if (TX2.b(c().d, obj) && TX2.b(c().c, obj2)) {
            return;
        }
        e(obj, false);
    }

    public final void g(Object obj, InterfaceC6113nb0 interfaceC6113nb0) {
        if (this.T && TX2.b(obj, null)) {
            return;
        }
        C3419cq1 c3419cq1 = this.O;
        boolean b = TX2.b(c3419cq1.getValue(), obj);
        C2559Yp1 c2559Yp1 = this.S;
        if (b && c2559Yp1.h() == -1.0f) {
            return;
        }
        c3419cq1.setValue(obj);
        this.P.setValue(interfaceC6113nb0);
        float h = c2559Yp1.h();
        C3419cq1 c3419cq12 = this.U;
        Object value = h == -3.0f ? obj : c3419cq12.getValue();
        C3419cq1 c3419cq13 = this.R;
        e(value, !((Boolean) c3419cq13.getValue()).booleanValue());
        c3419cq13.setValue(Boolean.valueOf(c2559Yp1.h() == -3.0f));
        if (c2559Yp1.h() >= 0.0f) {
            c3419cq12.setValue(c().b(c2559Yp1.h() * ((float) c().c())));
        } else if (c2559Yp1.h() == -3.0f) {
            c3419cq12.setValue(obj);
        }
        this.T = false;
        c2559Yp1.i(-1.0f);
    }

    @Override // defpackage.J92
    public final Object getValue() {
        return this.U.getValue();
    }

    public final String toString() {
        return "current value: " + this.U.getValue() + ", target: " + this.O.getValue() + ", spec: " + ((InterfaceC6113nb0) this.P.getValue());
    }
}
