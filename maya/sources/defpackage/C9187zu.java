package defpackage;

/* renamed from: zu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9187zu extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ S82 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9187zu(S82 s82, CS cs) {
        super(2, cs);
        this.T = s82;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9187zu) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C9187zu c9187zu = new C9187zu(this.T, cs);
        c9187zu.S = obj;
        return c9187zu;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        try {
            if (i == 0) {
                LX2.c(obj);
                S82 s82 = this.T;
                this.R = 1;
                s82.getClass();
                Object h = KX2.h(AbstractC7349sY.b, new R82(s82, null), this);
                if (h != enumC7579tT) {
                    h = c0589Fq2;
                }
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable unused) {
        }
        return c0589Fq2;
    }
}
