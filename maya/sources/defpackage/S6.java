package defpackage;

/* loaded from: classes.dex */
public final class S6 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8741y7 S;
    public final /* synthetic */ C5738m6 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S6(C8741y7 c8741y7, C5738m6 c5738m6, CS cs) {
        super(2, cs);
        this.S = c8741y7;
        this.T = c5738m6;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((S6) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new S6(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(12000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C8741y7 c8741y7 = this.S;
        Object obj2 = c8741y7.C;
        C5738m6 c5738m6 = this.T;
        synchronized (obj2) {
            if (c8741y7.Y != c5738m6) {
                z = false;
            }
            if (z) {
                c8741y7.Y = null;
            }
        }
        if (z) {
            this.S.d0(this.T, "expired", "");
        }
        return C0589Fq2.a;
    }
}
