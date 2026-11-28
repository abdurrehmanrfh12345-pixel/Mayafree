package defpackage;

/* renamed from: Vb0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2190Vb0 implements InterfaceC1047Kb0 {
    public final /* synthetic */ InterfaceC1047Kb0 N;
    public final /* synthetic */ InterfaceC1063Kf0 O;

    public C2190Vb0(C2398Xb0 c2398Xb0, MU mu) {
        this.N = c2398Xb0;
        this.O = mu;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // defpackage.InterfaceC1047Kb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        C2086Ub0 c2086Ub0;
        EnumC7579tT enumC7579tT;
        int i;
        C2190Vb0 c2190Vb0;
        C1089Kl2 c1089Kl2;
        InterfaceC1063Kf0 interfaceC1063Kf0;
        OM1 om1;
        Throwable th;
        OM1 om12;
        InterfaceC1063Kf0 interfaceC1063Kf02;
        try {
            if (cs instanceof C2086Ub0) {
                c2086Ub0 = (C2086Ub0) cs;
                int i2 = c2086Ub0.R;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c2086Ub0.R = i2 - Integer.MIN_VALUE;
                    Object obj = c2086Ub0.Q;
                    enumC7579tT = EnumC7579tT.N;
                    i = c2086Ub0.R;
                    if (i != 0) {
                        LX2.c(obj);
                        try {
                            InterfaceC1047Kb0 interfaceC1047Kb0 = this.N;
                            c2086Ub0.T = this;
                            c2086Ub0.U = interfaceC1151Lb0;
                            c2086Ub0.R = 1;
                            if (interfaceC1047Kb0.a(interfaceC1151Lb0, c2086Ub0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c2190Vb0 = this;
                        } catch (Throwable th2) {
                            th = th2;
                            c2190Vb0 = this;
                            c1089Kl2 = new C1089Kl2(th);
                            interfaceC1063Kf0 = c2190Vb0.O;
                            c2086Ub0.T = th;
                            c2086Ub0.U = null;
                            c2086Ub0.R = 2;
                            if (AbstractC8320wQ2.a(c1089Kl2, (MU) interfaceC1063Kf0, th, c2086Ub0) != enumC7579tT) {
                                return enumC7579tT;
                            }
                            throw th;
                        }
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th3 = (Throwable) c2086Ub0.T;
                                LX2.c(obj);
                                throw th3;
                            }
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            om12 = (OM1) c2086Ub0.T;
                            try {
                                LX2.c(obj);
                                om12.w();
                                return C0589Fq2.a;
                            } catch (Throwable th4) {
                                th = th4;
                                om12.w();
                                throw th;
                            }
                        }
                        interfaceC1151Lb0 = c2086Ub0.U;
                        c2190Vb0 = (C2190Vb0) c2086Ub0.T;
                        try {
                            LX2.c(obj);
                        } catch (Throwable th5) {
                            th = th5;
                            c1089Kl2 = new C1089Kl2(th);
                            interfaceC1063Kf0 = c2190Vb0.O;
                            c2086Ub0.T = th;
                            c2086Ub0.U = null;
                            c2086Ub0.R = 2;
                            if (AbstractC8320wQ2.a(c1089Kl2, (MU) interfaceC1063Kf0, th, c2086Ub0) != enumC7579tT) {
                            }
                        }
                    }
                    om1 = new OM1(interfaceC1151Lb0, c2086Ub0.O);
                    interfaceC1063Kf02 = c2190Vb0.O;
                    c2086Ub0.T = om1;
                    c2086Ub0.U = null;
                    c2086Ub0.R = 3;
                    if (interfaceC1063Kf02.i(om1, null, c2086Ub0) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    om12 = om1;
                    om12.w();
                    return C0589Fq2.a;
                }
            }
            interfaceC1063Kf02 = c2190Vb0.O;
            c2086Ub0.T = om1;
            c2086Ub0.U = null;
            c2086Ub0.R = 3;
            if (interfaceC1063Kf02.i(om1, null, c2086Ub0) != enumC7579tT) {
            }
        } catch (Throwable th6) {
            th = th6;
            om12 = om1;
            om12.w();
            throw th;
        }
        c2086Ub0 = new C2086Ub0(this, cs);
        Object obj2 = c2086Ub0.Q;
        enumC7579tT = EnumC7579tT.N;
        i = c2086Ub0.R;
        if (i != 0) {
        }
        om1 = new OM1(interfaceC1151Lb0, c2086Ub0.O);
    }
}
