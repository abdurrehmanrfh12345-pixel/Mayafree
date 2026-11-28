package defpackage;

/* renamed from: a41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2726a41 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0216Cb1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ InterfaceC2629Zh S;
    public final /* synthetic */ InterfaceC1063Kf0 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2726a41(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, float f, float f2, InterfaceC2629Zh interfaceC2629Zh, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = interfaceC0216Cb1;
        this.P = z;
        this.Q = f;
        this.R = f2;
        this.S = interfaceC2629Zh;
        this.T = c5802mM;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.U | 1);
        int i = this.V;
        C5802mM c5802mM = (C5802mM) this.T;
        R03.b(this.O, this.P, this.Q, this.R, this.S, c5802mM, (TO) obj, h, i);
        return C0589Fq2.a;
    }
}
