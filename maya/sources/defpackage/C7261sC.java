package defpackage;

/* renamed from: sC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7261sC extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8261wC S;
    public final /* synthetic */ InterfaceC1151Lb0 T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7261sC(C8261wC c8261wC, InterfaceC1151Lb0 interfaceC1151Lb0, Object obj, CS cs) {
        super(2, cs);
        this.S = c8261wC;
        this.T = interfaceC1151Lb0;
        this.U = obj;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7261sC) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7261sC(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC1063Kf0 interfaceC1063Kf0 = this.S.R;
            this.R = 1;
            if (interfaceC1063Kf0.i(this.T, this.U, this) == enumC7579tT) {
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
