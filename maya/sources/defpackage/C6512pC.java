package defpackage;

/* renamed from: pC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6512pC extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ AbstractC6762qC T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6512pC(AbstractC6762qC abstractC6762qC, CS cs) {
        super(2, cs);
        this.T = abstractC6762qC;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6512pC) r((CS) obj2, (InterfaceC1151Lb0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6512pC c6512pC = new C6512pC(this.T, cs);
        c6512pC.S = obj;
        return c6512pC;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC1151Lb0 interfaceC1151Lb0 = (InterfaceC1151Lb0) this.S;
            this.R = 1;
            if (this.T.f(interfaceC1151Lb0, this) == enumC7579tT) {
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
