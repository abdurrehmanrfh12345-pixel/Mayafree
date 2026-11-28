package defpackage;

/* renamed from: jS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5077jS1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC2607Zb1 T;
    public final /* synthetic */ InterfaceC2640Zj2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5077jS1(InterfaceC2607Zb1 interfaceC2607Zb1, InterfaceC2640Zj2 interfaceC2640Zj2, CS cs) {
        super(2, cs);
        this.T = interfaceC2607Zb1;
        this.U = interfaceC2640Zj2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5077jS1) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5077jS1 c5077jS1 = new C5077jS1(this.T, this.U, cs);
        c5077jS1.S = obj;
        return c5077jS1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            c0329Dd2.getClass();
            C4828iS1 c4828iS1 = new C4828iS1(this.T, new C3874ef(AbstractC4793iJ2.g(c0329Dd2).g0), this.U, null);
            this.R = 1;
            if (AbstractC4574hR2.b(c0329Dd2, c4828iS1, this) == enumC7579tT) {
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
