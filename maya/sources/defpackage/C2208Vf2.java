package defpackage;

/* renamed from: Vf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2208Vf2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC1063Kf0 S;
    public final /* synthetic */ QB1 T;
    public final /* synthetic */ OA1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2208Vf2(InterfaceC1063Kf0 interfaceC1063Kf0, QB1 qb1, OA1 oa1, CS cs) {
        super(2, cs);
        this.S = interfaceC1063Kf0;
        this.T = qb1;
        this.U = oa1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2208Vf2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2208Vf2(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C7891ui1 c7891ui1 = new C7891ui1(this.U.c);
            this.R = 1;
            if (this.S.i(this.T, c7891ui1, this) == enumC7579tT) {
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
