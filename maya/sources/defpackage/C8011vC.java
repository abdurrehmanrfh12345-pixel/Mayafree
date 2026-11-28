package defpackage;

/* renamed from: vC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8011vC extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C8261wC T;
    public final /* synthetic */ InterfaceC1151Lb0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8011vC(C8261wC c8261wC, InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        super(2, cs);
        this.T = c8261wC;
        this.U = interfaceC1151Lb0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8011vC) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8011vC c8011vC = new C8011vC(this.T, this.U, cs);
        c8011vC.S = obj;
        return c8011vC;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            Object obj2 = new Object();
            C8261wC c8261wC = this.T;
            InterfaceC1047Kb0 interfaceC1047Kb0 = c8261wC.Q;
            C7761uC c7761uC = new C7761uC(obj2, interfaceC7329sT, c8261wC, this.U, 0);
            this.R = 1;
            if (interfaceC1047Kb0.a(c7761uC, this) == enumC7579tT) {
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
