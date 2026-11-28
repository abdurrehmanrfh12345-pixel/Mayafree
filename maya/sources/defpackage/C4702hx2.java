package defpackage;

/* renamed from: hx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4702hx2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ C6986r52 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4702hx2(float f, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C6986r52 c6986r52) {
        super(3);
        this.O = f;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = c6986r52;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            to.b0(756653871);
            float f = this.O;
            boolean d = to.d(f);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (d || Q == c0767Hj0) {
                Q = new C4200fx2(f, this.P, this.Q);
                to.l0(Q);
            }
            to.r(false);
            RX2.c((InterfaceC0439Ef0) Q, null, false, null, null, null, null, null, null, AbstractC1416Np2.o(-1957736910, to, new AG(f, 2)), to, 805306368, 510);
            to.b0(756666087);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new C4451gx2(this.R, 0);
                to.l0(Q2);
            }
            to.r(false);
            RX2.c((InterfaceC0439Ef0) Q2, null, false, null, null, null, null, null, null, AbstractC6560pO.h, to, 805306374, 510);
        }
        return C0589Fq2.a;
    }
}
