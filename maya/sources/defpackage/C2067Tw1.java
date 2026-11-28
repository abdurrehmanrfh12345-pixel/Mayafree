package defpackage;

/* renamed from: Tw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2067Tw1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2067Tw1(C0204By1 c0204By1, String str, String str2, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.S = c0204By1;
        this.T = str;
        this.U = str2;
        this.V = z;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
        this.Y = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2067Tw1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2067Tw1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = this.S.H(this.T, this.U, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) obj;
        this.W.setValue(Boolean.FALSE);
        boolean z = abstractC4701hx1 instanceof C4199fx1;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Y;
        if (z) {
            if (this.V) {
                this.X.setValue("");
            }
            abstractC4701hx1 = null;
        }
        interfaceC1367Nd1.setValue(abstractC4701hx1);
        return C0589Fq2.a;
    }
}
