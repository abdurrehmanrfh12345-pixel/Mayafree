package defpackage;

/* renamed from: wf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8379wf1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0439Ef0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8379wf1(InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.T = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8379wf1) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8379wf1 c8379wf1 = new C8379wf1(this.T, cs);
        c8379wf1.S = obj;
        return c8379wf1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C7741u7 c7741u7 = new C7741u7(this.T, 8);
            this.R = 1;
            if (AbstractC3380cg2.d(c0329Dd2, null, c7741u7, this, 7) == enumC7579tT) {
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
