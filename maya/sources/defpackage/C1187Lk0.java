package defpackage;

/* renamed from: Lk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1187Lk0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187Lk0(int i, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, int i2) {
        super(2);
        this.P = i;
        this.Q = interfaceC0216Cb1;
        this.R = j;
        this.S = j2;
        this.U = interfaceC1063Kf0;
        this.V = interfaceC0959Jf0;
        this.W = c5802mM;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.P | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = this.Q;
                NB1 nb1 = (NB1) this.W;
                AbstractC4331gT2.b((String) this.U, this.R, this.S, (EnumC1290Mk0) this.V, interfaceC0216Cb1, nb1, (TO) obj, h, this.T);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) this.U;
                C5802mM c5802mM = (C5802mM) ((InterfaceC0959Jf0) this.W);
                AbstractC6381of2.c(this.P, this.Q, this.R, this.S, interfaceC1063Kf0, (InterfaceC0959Jf0) this.V, c5802mM, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187Lk0(String str, long j, long j2, EnumC1290Mk0 enumC1290Mk0, InterfaceC0216Cb1 interfaceC0216Cb1, NB1 nb1, int i, int i2) {
        super(2);
        this.U = str;
        this.R = j;
        this.S = j2;
        this.V = enumC1290Mk0;
        this.Q = interfaceC0216Cb1;
        this.W = nb1;
        this.P = i;
        this.T = i2;
    }
}
