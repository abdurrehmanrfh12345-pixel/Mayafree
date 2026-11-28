package defpackage;

/* loaded from: classes.dex */
public final class QF extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ OR1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0959Jf0 R;
    public final /* synthetic */ C6655pl2 S;
    public final /* synthetic */ InterfaceC0959Jf0 T;
    public final /* synthetic */ InterfaceC0959Jf0 U;
    public final /* synthetic */ float V;
    public final /* synthetic */ InterfaceC8669xp1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QF(OR1 or1, boolean z, boolean z2, C5802mM c5802mM, C6655pl2 c6655pl2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, float f, C9169zp1 c9169zp1) {
        super(2);
        this.O = or1;
        this.P = z;
        this.Q = z2;
        this.R = c5802mM;
        this.S = c6655pl2;
        this.T = interfaceC0959Jf0;
        this.U = interfaceC0959Jf02;
        this.V = f;
        this.W = c9169zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            OR1 or1 = this.O;
            boolean z = this.P;
            boolean z2 = this.Q;
            SF.c((C5802mM) this.R, this.S, !z ? or1.f : !z2 ? or1.b : or1.k, this.T, this.U, !z ? or1.g : !z2 ? or1.c : or1.l, !z ? or1.h : !z2 ? or1.d : or1.m, this.V, (C9169zp1) this.W, to, 0);
        }
        return C0589Fq2.a;
    }
}
