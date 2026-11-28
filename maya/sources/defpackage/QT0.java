package defpackage;

/* loaded from: classes.dex */
public final class QT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ C5129jf1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QT0(C0204By1 c0204By1, C5129jf1 c5129jf1, CS cs) {
        super(2, cs);
        this.T = c0204By1;
        this.U = c5129jf1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((QT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        QT0 qt0 = new QT0(this.T, this.U, cs);
        qt0.S = obj;
        return qt0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            KE1 ke1 = this.T.q;
            C5862mb c5862mb = new C5862mb(this.U, interfaceC7329sT);
            this.R = 1;
            if (ke1.N.a(c5862mb, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        throw new RuntimeException();
    }
}
