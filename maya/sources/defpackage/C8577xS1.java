package defpackage;

/* renamed from: xS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8577xS1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C8827yS1 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8577xS1(C8827yS1 c8827yS1, C2822aS1 c2822aS1, CS cs) {
        super(2, cs);
        this.T = c8827yS1;
        this.U = c2822aS1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8577xS1) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8577xS1 c8577xS1 = new C8577xS1(this.T, (C2822aS1) this.U, cs);
        c8577xS1.S = obj;
        return c8577xS1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C7741u7 c7741u7 = new C7741u7((C2822aS1) this.U, 11);
            this.R = 1;
            this.T.getClass();
            Object b = AbstractC4574hR2.b(c0329Dd2, new C8077vS1(c7741u7, null), this);
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
