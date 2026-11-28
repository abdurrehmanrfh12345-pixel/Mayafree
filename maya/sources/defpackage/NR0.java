package defpackage;

/* loaded from: classes.dex */
public final class NR0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1221Lt S;
    public final /* synthetic */ C3572dS T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NR0(C1221Lt c1221Lt, C3572dS c3572dS, CS cs) {
        super(2, cs);
        this.S = c1221Lt;
        this.T = c3572dS;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((NR0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new NR0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            C1221Lt c1221Lt = this.S;
            c1221Lt.getClass();
            Object h = KX2.h(AbstractC7349sY.b, new C0806Ht(c1221Lt, null), this);
            if (h != enumC7579tT) {
                h = c0589Fq2;
            }
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    LX2.c(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        this.R = 2;
        C3572dS c3572dS = this.T;
        c3572dS.getClass();
        Object h2 = KX2.h(AbstractC7349sY.b, new YR(c3572dS, null), this);
        if (h2 != enumC7579tT) {
            h2 = c0589Fq2;
        }
        return h2 == enumC7579tT ? enumC7579tT : c0589Fq2;
    }
}
