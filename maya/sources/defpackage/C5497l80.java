package defpackage;

/* renamed from: l80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5497l80 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ InterfaceC0751Hf0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5497l80(InterfaceC0216Cb1 interfaceC0216Cb1, C1854Rv0 c1854Rv0, String str, String str2, String str3, C1854Rv0 c1854Rv02, String str4, InterfaceC1063Kf0 interfaceC1063Kf0, int i, int i2) {
        super(2);
        this.P = interfaceC0216Cb1;
        this.W = c1854Rv0;
        this.Q = str;
        this.R = str2;
        this.S = str3;
        this.X = c1854Rv02;
        this.T = str4;
        this.Y = interfaceC1063Kf0;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.U | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.Y;
                String str = this.T;
                AbstractC6996r80.a(this.Q, this.R, (InterfaceC0439Ef0) this.W, (InterfaceC0439Ef0) this.X, this.P, this.S, interfaceC0439Ef0, str, (TO) obj, h, this.V);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.U | 1);
                InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) this.Y;
                AbstractC0163Bo0.e(this.P, (C1854Rv0) this.W, this.Q, this.R, this.S, (C1854Rv0) this.X, this.T, interfaceC1063Kf0, (TO) obj, h2, this.V);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5497l80(String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0216Cb1 interfaceC0216Cb1, String str3, InterfaceC0439Ef0 interfaceC0439Ef03, String str4, int i, int i2) {
        super(2);
        this.Q = str;
        this.R = str2;
        this.W = interfaceC0439Ef0;
        this.X = interfaceC0439Ef02;
        this.P = interfaceC0216Cb1;
        this.S = str3;
        this.Y = interfaceC0439Ef03;
        this.T = str4;
        this.U = i;
        this.V = i2;
    }
}
