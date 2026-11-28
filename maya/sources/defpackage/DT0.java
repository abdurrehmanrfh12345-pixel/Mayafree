package defpackage;

/* loaded from: classes.dex */
public final class DT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public BU1 R;
    public int S;
    public final /* synthetic */ J92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DT0(InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new DT0((InterfaceC1367Nd1) this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        BU1 bu1;
        Object value;
        BU1 bu12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            BU1 bu13 = (BU1) this.T.getValue();
            if (bu13 == null) {
                return c0589Fq2;
            }
            this.R = bu13;
            this.S = 1;
            if (AbstractC4040fJ2.d(5000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
            bu1 = bu13;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bu1 = this.R;
            LX2.c(obj);
        }
        CU1 cu1 = CU1.a;
        long j = bu1.c;
        M92 m92 = CU1.b;
        do {
            value = m92.getValue();
            bu12 = (BU1) value;
            if (bu12 != null && bu12.c == j) {
                bu12 = null;
            }
        } while (!m92.h(value, bu12));
        return c0589Fq2;
    }
}
