package defpackage;

/* renamed from: hf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4630hf2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ float S;
    public final /* synthetic */ InterfaceC1063Kf0 T;
    public final /* synthetic */ InterfaceC0959Jf0 U;
    public final /* synthetic */ InterfaceC0959Jf0 V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4630hf2(int i, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, float f, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, int i2) {
        super(2);
        this.O = i;
        this.P = interfaceC0216Cb1;
        this.Q = j;
        this.R = j2;
        this.S = f;
        this.T = interfaceC1063Kf0;
        this.U = interfaceC0959Jf0;
        this.V = c5802mM;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.W | 1);
        InterfaceC1063Kf0 interfaceC1063Kf0 = this.T;
        C5802mM c5802mM = (C5802mM) this.V;
        AbstractC6381of2.a(this.O, this.P, this.Q, this.R, this.S, interfaceC1063Kf0, this.U, c5802mM, (TO) obj, h);
        return C0589Fq2.a;
    }
}
