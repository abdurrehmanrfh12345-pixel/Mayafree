package defpackage;

/* renamed from: z51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8985z51 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C51 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8985z51(C51 c51, CS cs) {
        super(2, cs);
        this.T = c51;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8985z51) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8985z51 c8985z51 = new C8985z51(this.T, cs);
        c8985z51.S = obj;
        return c8985z51;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C2360Wr2 q = C2360Wr2.m.q(this.T.a);
                this.R = 1;
                obj = q.d(true, this);
                if (obj == enumC7579tT) {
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
        return C0589Fq2.a;
    }
}
