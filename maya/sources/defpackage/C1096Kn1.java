package defpackage;

/* renamed from: Kn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1096Kn1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ long P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ InterfaceC0751Hf0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1096Kn1(InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, int i) {
        super(2);
        this.S = interfaceC0216Cb1;
        this.P = j;
        this.Q = j2;
        this.T = interfaceC1063Kf0;
        this.U = interfaceC0959Jf0;
        this.V = c5802mM;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                long j = this.Q;
                F3 f3 = (F3) ((InterfaceC0543Ff0) this.V);
                AbstractC1303Mn1.e((EnumC0576Fn1) this.S, (EnumC1719Qn1) this.T, this.P, j, (C0795Hq0) this.U, f3, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.R | 1);
                InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) this.T;
                C5802mM c5802mM = (C5802mM) ((InterfaceC0959Jf0) this.V);
                AbstractC6381of2.d((InterfaceC0216Cb1) this.S, this.P, this.Q, interfaceC1063Kf0, (InterfaceC0959Jf0) this.U, c5802mM, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1096Kn1(EnumC0576Fn1 enumC0576Fn1, EnumC1719Qn1 enumC1719Qn1, long j, long j2, C0795Hq0 c0795Hq0, F3 f3, int i) {
        super(2);
        this.S = enumC0576Fn1;
        this.T = enumC1719Qn1;
        this.P = j;
        this.Q = j2;
        this.U = c0795Hq0;
        this.V = f3;
        this.R = i;
    }
}
