package defpackage;

/* renamed from: Jt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1016Jt1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0216Cb1 O;
    public final /* synthetic */ long P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ InterfaceC8669xp1 R;
    public final /* synthetic */ InterfaceC1063Kf0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1016Jt1(InterfaceC0216Cb1 interfaceC0216Cb1, long j, float f, InterfaceC8669xp1 interfaceC8669xp1, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = interfaceC0216Cb1;
        this.P = j;
        this.Q = f;
        this.R = interfaceC8669xp1;
        this.S = c5802mM;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.T | 1);
        int i = this.U;
        C5802mM c5802mM = (C5802mM) this.S;
        HR2.a(this.O, this.P, this.Q, this.R, c5802mM, (TO) obj, h, i);
        return C0589Fq2.a;
    }
}
