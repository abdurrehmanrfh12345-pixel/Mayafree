package defpackage;

/* renamed from: mQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5820mQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0959Jf0 T;
    public final /* synthetic */ FQ1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5820mQ1(E00 e00, FQ1 fq1, CS cs) {
        super(2, cs);
        this.T = e00;
        this.U = fq1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5820mQ1) r((CS) obj2, (CQ1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5820mQ1 c5820mQ1 = new C5820mQ1((E00) this.T, this.U, cs);
        c5820mQ1.S = obj;
        return c5820mQ1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C6916qo1 c6916qo1 = new C6916qo1(11, (CQ1) this.S, this.U);
            this.R = 1;
            if (this.T.j(c6916qo1, this) == enumC7579tT) {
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
