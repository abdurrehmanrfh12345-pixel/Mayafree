package defpackage;

/* renamed from: v7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7991v7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8741y7 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7991v7(C8741y7 c8741y7, CS cs) {
        super(2, cs);
        this.S = c8741y7;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7991v7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7991v7(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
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
        if (!this.S.t0) {
            this.S.k.e(12000L, 0L);
        }
        return C0589Fq2.a;
    }
}
