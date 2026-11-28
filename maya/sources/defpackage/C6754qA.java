package defpackage;

/* renamed from: qA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6754qA extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int R;
    public /* synthetic */ C3299cM1 S;
    public /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6754qA(int i, int i2, CS cs) {
        super(i, cs);
        this.R = i2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C3299cM1 c3299cM1 = (C3299cM1) obj;
        String str = (String) obj2;
        CS cs = (CS) obj3;
        switch (this.R) {
            case 0:
                C6754qA c6754qA = new C6754qA(3, 0, cs);
                c6754qA.S = c3299cM1;
                c6754qA.T = str;
                return c6754qA.u(C0589Fq2.a);
            case 1:
                C6754qA c6754qA2 = new C6754qA(3, 1, cs);
                c6754qA2.S = c3299cM1;
                c6754qA2.T = str;
                return c6754qA2.u(C0589Fq2.a);
            case 2:
                C6754qA c6754qA3 = new C6754qA(3, 2, cs);
                c6754qA3.S = c3299cM1;
                c6754qA3.T = str;
                return c6754qA3.u(C0589Fq2.a);
            default:
                C6754qA c6754qA4 = new C6754qA(3, 3, cs);
                c6754qA4.S = c3299cM1;
                c6754qA4.T = str;
                return c6754qA4.u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                LX2.c(obj);
                return new C1727Qp1(this.S, this.T);
            case 1:
                LX2.c(obj);
                return new C1727Qp1(this.S, this.T);
            case 2:
                LX2.c(obj);
                return new C1727Qp1(this.S, this.T);
            default:
                LX2.c(obj);
                return new C1727Qp1(this.S, this.T);
        }
    }
}
