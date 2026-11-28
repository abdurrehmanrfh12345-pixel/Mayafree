package defpackage;

/* loaded from: classes.dex */
public final class D extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ H S;
    public final /* synthetic */ SB1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(H h, SB1 sb1, CS cs) {
        super(2, cs);
        this.S = h;
        this.T = sb1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((D) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new D(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C7121rd1 c7121rd1 = this.S.c0;
            if (c7121rd1 != null) {
                TB1 tb1 = new TB1(this.T);
                this.R = 1;
                if (c7121rd1.a(tb1, this) == enumC7579tT) {
                    return enumC7579tT;
                }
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
