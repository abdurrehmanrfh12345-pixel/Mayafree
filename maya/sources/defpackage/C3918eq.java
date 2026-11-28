package defpackage;

/* renamed from: eq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3918eq extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3918eq(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(2);
        this.Q = interfaceC0439Ef0;
        this.P = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                    if (((C6668pp) interfaceC1367Nd1.getValue()) != null) {
                        Object h = AbstractC4244g8.h(-205923475, 1933021009, to);
                        if (h == OO.a) {
                            h = new C3131bh(interfaceC1367Nd1, this.R, 2);
                            to.l0(h);
                        }
                        to.r(false);
                        RX2.c((InterfaceC0439Ef0) h, null, !((Boolean) this.S.getValue()).booleanValue(), null, null, null, null, null, null, CM.e, to, 805306374, 506);
                        to.r(false);
                    } else {
                        to.b0(-205694633);
                        RX2.c(this.Q, null, false, null, null, null, null, null, null, CM.f, to, 805306368, 510);
                        to.r(false);
                    }
                }
                return C0589Fq2.a;
            default:
                this.P.setValue(Boolean.FALSE);
                I90.d((KU0) this.Q, this.R, this.S, new C2737a70(1, (String) obj, (String) obj2, true));
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3918eq(InterfaceC1367Nd1 interfaceC1367Nd1, KU0 ku0, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(2);
        this.P = interfaceC1367Nd1;
        this.Q = ku0;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
    }
}
