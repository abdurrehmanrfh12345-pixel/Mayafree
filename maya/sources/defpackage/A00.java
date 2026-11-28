package defpackage;

/* loaded from: classes.dex */
public final class A00 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ G00 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A00(G00 g00, CS cs) {
        super(2, cs);
        this.T = g00;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((A00) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        A00 a00 = new A00(this.T, cs);
        a00.S = obj;
        return a00;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            E7 e7 = new E7(5);
            G00 g00 = this.T;
            C8713y00 c8713y00 = new C8713y00(g00, c0329Dd2, new C3726e4(6, g00, e7), new C1(23, e7, g00), new C8963z00(g00, 0), new C8963z00(g00, 1), new K8(11, e7, g00), null);
            this.R = 1;
            if (AbstractC5815mP0.c(c8713y00, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
