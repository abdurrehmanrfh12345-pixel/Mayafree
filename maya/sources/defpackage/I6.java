package defpackage;

/* loaded from: classes.dex */
public final class I6 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ ML S;
    public final /* synthetic */ C8741y7 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I6(ML ml, C8741y7 c8741y7, CS cs) {
        super(2, cs);
        this.S = ml;
        this.T = c8741y7;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((I6) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new I6(this.S, this.T, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            MR1 mr1 = new MR1(this.O);
            NL nl = (NL) this.S;
            nl.getClass();
            C4253gA0 c4253gA0 = C4253gA0.V;
            AbstractC1416Np2.h(3, c4253gA0);
            C4504hA0 c4504hA0 = C4504hA0.V;
            AbstractC1416Np2.h(3, c4504hA0);
            mr1.g(new KR1(mr1, nl, c4253gA0, c4504hA0, null, new AbstractC8122vd2(2, null), null), false);
            mr1.f(this.T.d0.t(), new AbstractC8122vd2(2, null));
            this.R = 1;
            obj = MR1.S.get(mr1) instanceof KR1 ? mr1.c(this) : mr1.d(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
