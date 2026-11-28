package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class IU1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Serializable Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IU1(C4363gb2 c4363gb2, int i, boolean z, boolean z2, boolean z3, C1727Qp1 c1727Qp1, C5939mu0 c5939mu0, C6189nu0 c6189nu0, C6189nu0 c6189nu02, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, C6468p1 c6468p1, int i2, int i3) {
        super(2);
        this.O = 2;
        this.P = c4363gb2;
        this.a0 = i;
        this.R = z;
        this.U = z2;
        this.X = z3;
        this.Q = c1727Qp1;
        this.W = c5939mu0;
        this.S = c6189nu0;
        this.Y = c6189nu02;
        this.Z = interfaceC0439Ef0;
        this.T = interfaceC0439Ef02;
        this.V = c6468p1;
        this.b0 = i2;
        this.c0 = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.a0 | 1);
                int h2 = LU2.h(this.b0);
                String str = (String) this.Y;
                String str2 = (String) this.Z;
                AbstractC5106jZ2.f((String) this.P, (String) this.Q, this.R, this.S, (InterfaceC0216Cb1) this.T, this.U, (C1854Rv0) this.V, (String) this.W, this.X, str, str2, (TO) obj, h, h2, this.c0);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.a0 | 1);
                int h4 = LU2.h(this.b0);
                String str3 = (String) this.Y;
                String str4 = (String) this.Z;
                AbstractC5106jZ2.f((String) this.P, (String) this.Q, this.R, this.S, (InterfaceC0216Cb1) this.T, this.U, (C1854Rv0) this.V, (String) this.W, this.X, str3, str4, (TO) obj, h3, h4, this.c0);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h5 = LU2.h(this.b0 | 1);
                int h6 = LU2.h(this.c0);
                C5939mu0 c5939mu0 = (C5939mu0) ((InterfaceC0543Ff0) this.W);
                C6189nu0 c6189nu0 = (C6189nu0) this.S;
                C6189nu0 c6189nu02 = (C6189nu0) ((InterfaceC0439Ef0) this.Y);
                C6468p1 c6468p1 = (C6468p1) ((InterfaceC0439Ef0) this.V);
                AbstractC4508hB0.e((C4363gb2) this.P, this.a0, this.R, this.U, this.X, (C1727Qp1) this.Q, c5939mu0, c6189nu0, c6189nu02, (InterfaceC0439Ef0) this.Z, (InterfaceC0439Ef0) this.T, c6468p1, (TO) obj, h5, h6);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IU1(String str, String str2, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, C1854Rv0 c1854Rv0, String str3, boolean z3, String str4, String str5, int i, int i2, int i3, int i4) {
        super(2);
        this.O = i4;
        this.P = str;
        this.Q = str2;
        this.R = z;
        this.S = interfaceC0439Ef0;
        this.T = interfaceC0216Cb1;
        this.U = z2;
        this.V = c1854Rv0;
        this.W = str3;
        this.X = z3;
        this.Y = str4;
        this.Z = str5;
        this.a0 = i;
        this.b0 = i2;
        this.c0 = i3;
    }
}
