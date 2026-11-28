package defpackage;

/* renamed from: Zx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2693Zx extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3699dy S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2693Zx(C3699dy c3699dy, CS cs) {
        super(2, cs);
        this.S = c3699dy;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2693Zx) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2693Zx(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C3699dy c3699dy = this.S;
        if (i == 0) {
            LX2.c(obj);
            HF1 hf1 = c3699dy.l;
            if (hf1 != null) {
                hf1.close();
                this.R = 1;
                if (AbstractC4040fJ2.d(500L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        c3699dy.l = null;
        c3699dy.e();
        return C0589Fq2.a;
    }
}
