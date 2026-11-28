package defpackage;

/* renamed from: z60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8988z60 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0439Ef0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8988z60(C2824aT c2824aT, CS cs) {
        super(2, cs);
        this.T = c2824aT;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8988z60) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8988z60 c8988z60 = new C8988z60((C2824aT) this.T, cs);
        c8988z60.S = obj;
        return c8988z60;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C8738y60 c8738y60 = new C8738y60((C2824aT) this.T, null);
            this.R = 1;
            if (AbstractC4574hR2.b(c0329Dd2, c8738y60, this) == enumC7579tT) {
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
