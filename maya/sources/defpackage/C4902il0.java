package defpackage;

/* renamed from: il0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4902il0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC0216Cb1 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC0751Hf0 X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4902il0(String str, InterfaceC0439Ef0 interfaceC0439Ef0, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC2629Zh interfaceC2629Zh, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.P = str;
        this.T = interfaceC0439Ef0;
        this.Q = str2;
        this.U = interfaceC0216Cb1;
        this.R = z;
        this.W = interfaceC2629Zh;
        this.X = interfaceC0959Jf0;
        this.Y = c5802mM;
        this.S = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                int i = this.V;
                C5802mM c5802mM = (C5802mM) ((InterfaceC1063Kf0) this.Y);
                AbstractC5833mT2.f(this.P, this.T, this.Q, this.U, this.R, (InterfaceC2629Zh) this.W, (InterfaceC0959Jf0) this.X, c5802mM, (TO) obj, h, i);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.V | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.W;
                GU0 gu0 = (GU0) this.T;
                C6035nH2.j(this.P, this.Q, this.R, this.S, gu0, this.U, interfaceC0439Ef0, (InterfaceC0439Ef0) this.X, (String) this.Y, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4902il0(String str, String str2, boolean z, int i, GU0 gu0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, String str3, int i2) {
        super(2);
        this.P = str;
        this.Q = str2;
        this.R = z;
        this.S = i;
        this.T = gu0;
        this.U = interfaceC0216Cb1;
        this.W = interfaceC0439Ef0;
        this.X = interfaceC0439Ef02;
        this.Y = str3;
        this.V = i2;
    }
}
