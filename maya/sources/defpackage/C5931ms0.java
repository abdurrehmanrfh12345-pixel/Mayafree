package defpackage;

/* renamed from: ms0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5931ms0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C7680ts0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5931ms0(C7680ts0 c7680ts0, CS cs) {
        super(2, cs);
        this.T = c7680ts0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5931ms0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5931ms0 c5931ms0 = new C5931ms0(this.T, cs);
        c5931ms0.S = obj;
        return c5931ms0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.S = (InterfaceC7329sT) this.S;
            this.R = 1;
            if (AbstractC4040fJ2.d(1500L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        C7680ts0 c7680ts0 = this.T;
        this.S = null;
        this.R = 2;
        if (c7680ts0.g(this) == enumC7579tT) {
            return enumC7579tT;
        }
        return C0589Fq2.a;
    }
}
