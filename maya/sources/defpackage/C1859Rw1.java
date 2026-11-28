package defpackage;

/* renamed from: Rw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1859Rw1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C4628hf0 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1859Rw1(C0204By1 c0204By1, String str, C4628hf0 c4628hf0, String str2, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c0204By1;
        this.T = str;
        this.U = c4628hf0;
        this.V = str2;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1859Rw1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1859Rw1(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C4628hf0 c4628hf0 = this.U;
            String str = c4628hf0 != null ? c4628hf0.b : null;
            if (str == null) {
                str = "";
            }
            C5756mA1 c5756mA1 = new C5756mA1(this.T, str);
            this.R = 1;
            C0555Fi0 c0555Fi0 = C0204By1.Y;
            obj = this.S.I(c5756mA1, this.V, null, this);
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
        this.W.setValue((abstractC4701hx1 instanceof C4199fx1) ^ true ? abstractC4701hx1 : null);
        return C0589Fq2.a;
    }
}
