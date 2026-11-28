package defpackage;

/* renamed from: Ze2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2620Ze2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ C7121rd1 U;
    public final /* synthetic */ InterfaceC1063Kf0 V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2620Ze2(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, long j, long j2, C7121rd1 c7121rd1, C5802mM c5802mM, int i) {
        super(2);
        this.O = z;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC0216Cb1;
        this.R = z2;
        this.S = j;
        this.T = j2;
        this.U = c7121rd1;
        this.V = c5802mM;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.W | 1);
        long j = this.T;
        C5802mM c5802mM = (C5802mM) this.V;
        AbstractC3376cf2.a(this.O, this.P, this.Q, this.R, this.S, j, this.U, c5802mM, (TO) obj, h);
        return C0589Fq2.a;
    }
}
