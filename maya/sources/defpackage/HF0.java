package defpackage;

/* loaded from: classes.dex */
public final class HF0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ JF0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HF0(JF0 jf0, CS cs) {
        super(2, cs);
        this.S = jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HF0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new HF0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C6620pd c6620pd = this.S.w;
            Float f = new Float(0.0f);
            C8498x82 o = AbstractC4833iT2.o(0.0f, 400.0f, new Float(0.5f), 1);
            this.R = 1;
            if (AbstractC1416Np2.d(c6620pd, f, o, true, null, this, 8) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
