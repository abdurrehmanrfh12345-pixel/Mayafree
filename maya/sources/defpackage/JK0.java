package defpackage;

/* loaded from: classes.dex */
public final class JK0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ C0623Fz0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JK0(C0204By1 c0204By1, C0623Fz0 c0623Fz0, CS cs) {
        super(2, cs);
        this.S = c0204By1;
        this.T = c0623Fz0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((JK0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new JK0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str = this.T.a;
            this.R = 1;
            if (this.S.j(str, this) == enumC7579tT) {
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
