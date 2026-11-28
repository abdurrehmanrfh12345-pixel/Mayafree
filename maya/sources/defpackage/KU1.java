package defpackage;

/* loaded from: classes.dex */
public final class KU1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1854Rv0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ long T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ String W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KU1(C1854Rv0 c1854Rv0, String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, String str3, long j, boolean z, String str4, int i, int i2) {
        super(2);
        this.O = 2;
        this.P = c1854Rv0;
        this.Q = str;
        this.U = interfaceC0439Ef0;
        this.R = interfaceC0216Cb1;
        this.S = str2;
        this.W = str3;
        this.T = j;
        this.V = z;
        this.X = str4;
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.Y | 1);
                int i = this.Z;
                AbstractC5106jZ2.k(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, (C5802mM) ((InterfaceC1063Kf0) this.X), to, h, i);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.Y | 1);
                int i2 = this.Z;
                AbstractC5106jZ2.k(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, (C5802mM) ((InterfaceC1063Kf0) this.X), to, h2, i2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.Y | 1);
                AbstractC5106jZ2.j(this.P, this.Q, this.U, this.R, this.S, this.W, this.T, this.V, (String) this.X, to, h3, this.Z);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KU1(C1854Rv0 c1854Rv0, String str, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, long j, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, String str3, C5802mM c5802mM, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = c1854Rv0;
        this.Q = str;
        this.R = interfaceC0216Cb1;
        this.S = str2;
        this.T = j;
        this.U = interfaceC0439Ef0;
        this.V = z;
        this.W = str3;
        this.X = c5802mM;
        this.Y = i;
        this.Z = i2;
    }
}
