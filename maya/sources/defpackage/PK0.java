package defpackage;

/* loaded from: classes.dex */
public final class PK0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ C2663Zp1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PK0(C0204By1 c0204By1, String str, InterfaceC0439Ef0 interfaceC0439Ef0, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = c0204By1;
        this.T = str;
        this.U = interfaceC0439Ef0;
        this.V = c2663Zp1;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((PK0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new PK0(this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
    
        if (defpackage.TX2.b(r0.a, r2) != false) goto L21;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        AbstractC4701hx1 abstractC4701hx1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0204By1 c0204By1 = this.S;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            int h = this.V.h();
            this.R = 1;
            obj = c0204By1.A(h, this, this.T);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C3447cx1 c3447cx1 = (C3447cx1) obj;
        this.W.setValue(Boolean.FALSE);
        C3299cM1 c3299cM1 = (C3299cM1) c0204By1.i.N.getValue();
        if (c3299cM1 != null) {
            if (c3299cM1.h == EnumC3550dM1.S) {
                String str = c3447cx1.b;
                if (str != null) {
                }
                abstractC4701hx1 = c3447cx1.a;
                if ((abstractC4701hx1 instanceof C4199fx1) || (c3447cx1.b == null && !z)) {
                    this.X.setValue(abstractC4701hx1);
                } else {
                    this.U.a();
                }
                return C0589Fq2.a;
            }
        }
        z = false;
        abstractC4701hx1 = c3447cx1.a;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
        this.X.setValue(abstractC4701hx1);
        return C0589Fq2.a;
    }
}
