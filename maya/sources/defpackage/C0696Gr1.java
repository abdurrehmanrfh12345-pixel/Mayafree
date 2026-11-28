package defpackage;

/* renamed from: Gr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0696Gr1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1631Pr1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0696Gr1(C1631Pr1 c1631Pr1, CS cs) {
        super(2, cs);
        this.S = c1631Pr1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C0696Gr1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0696Gr1(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C1631Pr1 c1631Pr1 = this.S;
        if (i == 0) {
            LX2.c(obj);
            MF0 mf0 = MF0.a0;
            this.R = 1;
            if (c1631Pr1.m(mf0, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                throw new RuntimeException();
            }
            LX2.c(obj);
        }
        C3534dI1 v = C3534dI1.X.v(c1631Pr1.a);
        C5862mb c5862mb = new C5862mb(c1631Pr1, 6);
        this.R = 2;
        v.x.a(c5862mb, this);
        return enumC7579tT;
    }
}
