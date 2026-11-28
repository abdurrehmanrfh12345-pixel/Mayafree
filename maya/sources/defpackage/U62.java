package defpackage;

/* loaded from: classes.dex */
public final class U62 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ X62 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U62(X62 x62, CS cs) {
        super(2, cs);
        this.S = x62;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((U62) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new U62(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(180000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        X62 x62 = this.S;
        x62.f();
        x62.g();
        return C0589Fq2.a;
    }
}
