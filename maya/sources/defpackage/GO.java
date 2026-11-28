package defpackage;

/* loaded from: classes.dex */
public final class GO extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public boolean R;
    public int S;
    public /* synthetic */ float T;
    public final /* synthetic */ HO U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GO(HO ho, CS cs) {
        super(2, cs);
        this.U = ho;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GO) r((CS) obj2, Float.valueOf(((Number) obj).floatValue()))).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        GO go = new GO(this.U, cs);
        go.T = ((Number) obj).floatValue();
        return go;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            float f = this.T;
            HO ho = this.U;
            C7581tT1 c7581tT1 = ho.a;
            InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) AbstractC2851aZ2.b(c7581tT1.d, AbstractC6082nT1.e);
            if (interfaceC0959Jf0 == null) {
                EX2.f("Required value was null.");
                throw null;
            }
            boolean z2 = ((PP1) ho.a.d.e(C8581xT1.p)).c;
            if (z2) {
                f = -f;
            }
            C7891ui1 c7891ui1 = new C7891ui1(HO2.a(0.0f, f));
            this.R = z2;
            this.S = 1;
            obj = interfaceC0959Jf0.j(c7891ui1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            z = z2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = this.R;
            LX2.c(obj);
        }
        float f2 = C7891ui1.f(((C7891ui1) obj).a);
        if (z) {
            f2 = -f2;
        }
        return new Float(f2);
    }
}
