package defpackage;

/* renamed from: mC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5762mC extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ AbstractC6012nC T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5762mC(AbstractC6012nC abstractC6012nC, CS cs) {
        super(2, cs);
        this.T = abstractC6012nC;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5762mC) r((CS) obj2, (TC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5762mC c5762mC = new C5762mC(this.T, cs);
        c5762mC.S = obj;
        return c5762mC;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            TC1 tc1 = (TC1) this.S;
            this.R = 1;
            if (this.T.c(tc1, this) == enumC7579tT) {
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
