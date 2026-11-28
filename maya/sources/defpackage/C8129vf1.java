package defpackage;

/* renamed from: vf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8129vf1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8129vf1(C5802mM c5802mM, InterfaceC0216Cb1 interfaceC0216Cb1, C5218k10 c5218k10, boolean z, long j, C5802mM c5802mM2, int i) {
        super(2);
        this.T = c5802mM;
        this.P = interfaceC0216Cb1;
        this.V = c5218k10;
        this.Q = z;
        this.R = j;
        this.U = c5802mM2;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                C5802mM c5802mM = (C5802mM) ((InterfaceC0959Jf0) this.T);
                C5802mM c5802mM2 = (C5802mM) ((InterfaceC0959Jf0) this.U);
                AbstractC8629xf1.c(c5802mM, this.P, (C5218k10) this.V, this.Q, this.R, c5802mM2, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = this.P;
                R02 r02 = (R02) this.V;
                ((W02) this.T).a((C7121rd1) this.U, interfaceC0216Cb1, r02, this.Q, this.R, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8129vf1(W02 w02, C7121rd1 c7121rd1, InterfaceC0216Cb1 interfaceC0216Cb1, R02 r02, boolean z, long j, int i) {
        super(2);
        this.T = w02;
        this.U = c7121rd1;
        this.P = interfaceC0216Cb1;
        this.V = r02;
        this.Q = z;
        this.R = j;
        this.S = i;
    }
}
