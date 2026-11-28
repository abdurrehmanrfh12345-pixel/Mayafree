package defpackage;

/* renamed from: q9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6750q9 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6027nF2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6750q9(C6027nF2 c6027nF2, int i) {
        super(0);
        this.O = i;
        this.P = c6027nF2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object b;
        switch (this.O) {
            case 0:
                return this.P.f();
            case 1:
                C6027nF2 c6027nF2 = this.P;
                return new C1727Qp1(c6027nF2.f(), c6027nF2.m());
            case 2:
                C6027nF2 c6027nF22 = this.P;
                Object value = ((C3419cq1) c6027nF22.l).getValue();
                if (value != null) {
                    return value;
                }
                float h = ((C2559Yp1) c6027nF22.j).h();
                boolean isNaN = Float.isNaN(h);
                C3419cq1 c3419cq1 = (C3419cq1) c6027nF22.g;
                if (isNaN) {
                    return c3419cq1.getValue();
                }
                Object value2 = c3419cq1.getValue();
                C8064vP0 f = c6027nF22.f();
                float d = f.d(value2);
                if (d != h && !Float.isNaN(d) && (d >= h ? (b = f.b(h, false)) != null : (b = f.b(h, true)) != null)) {
                    value2 = b;
                }
                return value2;
            case 3:
                C6027nF2 c6027nF23 = this.P;
                float d2 = c6027nF23.f().d(((C3419cq1) c6027nF23.g).getValue());
                float d3 = c6027nF23.f().d(((C2840aX) c6027nF23.i).getValue()) - d2;
                float abs = Math.abs(d3);
                float f2 = 1.0f;
                if (!Float.isNaN(abs) && abs > 1.0E-6f) {
                    float s = (c6027nF23.s() - d2) / d3;
                    if (s < 1.0E-6f) {
                        f2 = 0.0f;
                    } else if (s <= 0.999999f) {
                        f2 = s;
                    }
                }
                return Float.valueOf(f2);
            default:
                C6027nF2 c6027nF24 = this.P;
                Object value3 = ((C3419cq1) c6027nF24.l).getValue();
                if (value3 != null) {
                    return value3;
                }
                float h2 = ((C2559Yp1) c6027nF24.j).h();
                boolean isNaN2 = Float.isNaN(h2);
                C3419cq1 c3419cq12 = (C3419cq1) c6027nF24.g;
                return !isNaN2 ? c6027nF24.c(h2, 0.0f, c3419cq12.getValue()) : c3419cq12.getValue();
        }
    }
}
