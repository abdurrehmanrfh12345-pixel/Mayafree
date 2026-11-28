package defpackage;

/* renamed from: Cc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0218Cc extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ AbstractC0530Fc T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0218Cc(boolean z, AbstractC0530Fc abstractC0530Fc, long j, CS cs) {
        super(2, cs);
        this.S = z;
        this.T = abstractC0530Fc;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0218Cc) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0218Cc(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            boolean z = this.S;
            AbstractC0530Fc abstractC0530Fc = this.T;
            if (z) {
                C1583Pf1 c1583Pf1 = abstractC0530Fc.N;
                this.R = 2;
                if (c1583Pf1.a(this.U, 0L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                C1583Pf1 c1583Pf12 = abstractC0530Fc.N;
                this.R = 1;
                if (c1583Pf12.a(0L, this.U, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
