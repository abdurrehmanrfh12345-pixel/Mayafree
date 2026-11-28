package defpackage;

/* renamed from: bs2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3178bs2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C2360Wr2 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3178bs2(C2360Wr2 c2360Wr2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.T = c2360Wr2;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3178bs2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3178bs2 c3178bs2 = new C3178bs2(this.T, this.U, this.V, cs);
        c3178bs2.S = obj;
        return c3178bs2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C2360Wr2 c2360Wr2 = this.T;
                this.R = 1;
                obj = c2360Wr2.d(true, this);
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
        this.U.setValue(Boolean.valueOf(this.T.k));
        this.V.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
