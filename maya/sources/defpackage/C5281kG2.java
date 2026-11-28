package defpackage;

import android.content.Context;

/* renamed from: kG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5281kG2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5281kG2(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, VC1 vc1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, long j) {
        super(2);
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = context;
        this.U = vc1;
        this.S = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    RX2.c(new SF2((AS) this.P, (C6986r52) this.U, this.Q, this.R, (O71) this.V, this.S), null, false, null, null, null, null, null, null, AbstractC1416Np2.o(1690625929, to, new F0(4, this.T)), to, 805306368, 510);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    RX2.c(new C6468p1((AS) this.P, this.Q, this.R, (VC1) this.U, this.S, (InterfaceC1367Nd1) this.V), null, false, null, null, null, null, null, null, AbstractC1416Np2.o(416416329, to2, new F0(5, this.T)), to2, 805306368, 510);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5281kG2(AS as, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, O71 o71, InterfaceC1367Nd1 interfaceC1367Nd12, long j) {
        super(2);
        this.P = as;
        this.U = c6986r52;
        this.Q = interfaceC1367Nd1;
        this.R = context;
        this.V = o71;
        this.S = interfaceC1367Nd12;
        this.T = j;
    }
}
