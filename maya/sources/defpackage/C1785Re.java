package defpackage;

/* renamed from: Re, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1785Re extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0959Jf0 O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ InterfaceC1063Kf0 R;
    public final /* synthetic */ float S;
    public final /* synthetic */ OD2 T;
    public final /* synthetic */ C2907an2 U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1785Re(C5802mM c5802mM, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1063Kf0 interfaceC1063Kf0, float f, OD2 od2, C2907an2 c2907an2, int i) {
        super(2);
        this.O = c5802mM;
        this.P = interfaceC0216Cb1;
        this.Q = interfaceC0959Jf0;
        this.R = interfaceC1063Kf0;
        this.S = f;
        this.T = od2;
        this.U = c2907an2;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        OD2 od2 = this.T;
        AbstractC2513Ye.a((C5802mM) this.O, this.P, this.Q, this.R, this.S, od2, this.U, (TO) obj, h);
        return C0589Fq2.a;
    }
}
