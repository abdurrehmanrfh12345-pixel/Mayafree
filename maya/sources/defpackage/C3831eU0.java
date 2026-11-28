package defpackage;

/* renamed from: eU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3831eU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4536hI0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3831eU0(C4536hI0 c4536hI0, CS cs) {
        super(2, cs);
        this.T = c4536hI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3831eU0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3831eU0 c3831eU0 = new C3831eU0(this.T, cs);
        c3831eU0.S = obj;
        return c3831eU0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C4536hI0 c4536hI0 = this.T;
                this.R = 1;
                if (c4536hI0.z(this) == enumC7579tT) {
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
