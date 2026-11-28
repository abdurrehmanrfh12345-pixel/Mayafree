package defpackage;

/* loaded from: classes.dex */
public final class KG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6029nG0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KG0(C6029nG0 c6029nG0, CS cs) {
        super(2, cs);
        this.S = c6029nG0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((KG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new KG0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            C6029nG0 c6029nG0 = this.S;
            c6029nG0.getClass();
            Object h = KX2.h(AbstractC7349sY.b, new C4277gG0(c6029nG0, null), this);
            if (h != enumC7579tT) {
                h = c0589Fq2;
            }
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
