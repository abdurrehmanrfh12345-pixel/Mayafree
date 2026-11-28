package defpackage;

/* renamed from: Rb0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1774Rb0 implements InterfaceC1047Kb0 {
    public final /* synthetic */ int N;
    public final Object O;

    public /* synthetic */ C1774Rb0(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    @Override // defpackage.InterfaceC1047Kb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        P p;
        int i;
        Throwable th;
        OM1 om1;
        switch (this.N) {
            case 0:
                Object n = interfaceC1151Lb0.n(this.O, cs);
                return n == EnumC7579tT.N ? n : C0589Fq2.a;
            case 1:
                if (cs instanceof P) {
                    p = (P) cs;
                    int i2 = p.T;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        p.T = i2 - Integer.MIN_VALUE;
                        Object obj = p.R;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i = p.T;
                        C0589Fq2 c0589Fq2 = C0589Fq2.a;
                        if (i != 0) {
                            LX2.c(obj);
                            OM1 om12 = new OM1(interfaceC1151Lb0, p.O);
                            try {
                                p.Q = om12;
                                p.T = 1;
                                Object j = ((InterfaceC0959Jf0) this.O).j(om12, p);
                                if (j != enumC7579tT) {
                                    j = c0589Fq2;
                                }
                                if (j == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                om1 = om12;
                            } catch (Throwable th2) {
                                th = th2;
                                om1 = om12;
                                om1.w();
                                throw th;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            om1 = p.Q;
                            try {
                                LX2.c(obj);
                            } catch (Throwable th3) {
                                th = th3;
                                om1.w();
                                throw th;
                            }
                        }
                        om1.w();
                        return c0589Fq2;
                    }
                }
                p = new P(this, cs);
                Object obj2 = p.R;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = p.T;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                if (i != 0) {
                }
                om1.w();
                return c0589Fq22;
            default:
                InterfaceC1047Kb0[] interfaceC1047Kb0Arr = (InterfaceC1047Kb0[]) this.O;
                Object h = AbstractC5967n03.h(cs, interfaceC1151Lb0, new C0185Bt2(interfaceC1047Kb0Arr, 2), new C7999v9(3, null), interfaceC1047Kb0Arr);
                return h == EnumC7579tT.N ? h : C0589Fq2.a;
        }
    }

    public C1774Rb0() {
        this.N = 0;
        this.O = BY1.N;
    }
}
