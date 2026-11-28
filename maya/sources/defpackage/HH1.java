package defpackage;

/* loaded from: classes.dex */
public final class HH1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C3534dI1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HH1(CS cs, C3534dI1 c3534dI1, String str) {
        super(2, cs);
        this.S = str;
        this.T = c3534dI1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HH1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new HH1(cs, this.T, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            String str = this.S;
            if (str != null) {
                C5682ls1 s = this.T.s();
                this.R = 1;
                s.getClass();
                Object b = s.b(new C4909in(str, 16), this);
                if (b != enumC7579tT) {
                    b = c0589Fq2;
                }
                if (b == enumC7579tT) {
                    return enumC7579tT;
                }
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
