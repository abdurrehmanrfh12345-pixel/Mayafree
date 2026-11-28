package defpackage;

/* renamed from: Xb0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2398Xb0 implements InterfaceC1047Kb0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ InterfaceC1047Kb0 O;
    public final /* synthetic */ InterfaceC0959Jf0 P;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C2398Xb0(InterfaceC2206Vf0 interfaceC2206Vf0, AbstractC8122vd2 abstractC8122vd2, int i) {
        this.N = i;
        this.O = interfaceC2206Vf0;
        this.P = (InterfaceC0959Jf0) abstractC8122vd2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    @Override // defpackage.InterfaceC1047Kb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        C2294Wb0 c2294Wb0;
        EnumC7579tT enumC7579tT;
        int i;
        Throwable th;
        OM1 om1;
        C2398Xb0 c2398Xb0;
        InterfaceC1151Lb0 interfaceC1151Lb02;
        InterfaceC1047Kb0 interfaceC1047Kb0;
        C2606Zb0 c2606Zb0;
        int i2;
        C3112bc0 c3112bc0;
        switch (this.N) {
            case 0:
                if (cs instanceof C2294Wb0) {
                    c2294Wb0 = (C2294Wb0) cs;
                    int i3 = c2294Wb0.R;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c2294Wb0.R = i3 - Integer.MIN_VALUE;
                        Object obj = c2294Wb0.Q;
                        enumC7579tT = EnumC7579tT.N;
                        i = c2294Wb0.R;
                        if (i != 0) {
                            LX2.c(obj);
                            OM1 om12 = new OM1(interfaceC1151Lb0, c2294Wb0.O);
                            try {
                                InterfaceC0959Jf0 interfaceC0959Jf0 = this.P;
                                c2294Wb0.T = this;
                                c2294Wb0.U = interfaceC1151Lb0;
                                c2294Wb0.V = om12;
                                c2294Wb0.R = 1;
                                if (interfaceC0959Jf0.j(om12, c2294Wb0) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c2398Xb0 = this;
                                interfaceC1151Lb02 = interfaceC1151Lb0;
                                om1 = om12;
                            } catch (Throwable th2) {
                                th = th2;
                                om1 = om12;
                                om1.w();
                                throw th;
                            }
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                LX2.c(obj);
                                return C0589Fq2.a;
                            }
                            om1 = c2294Wb0.V;
                            interfaceC1151Lb02 = c2294Wb0.U;
                            c2398Xb0 = c2294Wb0.T;
                            try {
                                LX2.c(obj);
                            } catch (Throwable th3) {
                                th = th3;
                                om1.w();
                                throw th;
                            }
                        }
                        om1.w();
                        interfaceC1047Kb0 = c2398Xb0.O;
                        c2294Wb0.T = null;
                        c2294Wb0.U = null;
                        c2294Wb0.V = null;
                        c2294Wb0.R = 2;
                        if (interfaceC1047Kb0.a(interfaceC1151Lb02, c2294Wb0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return C0589Fq2.a;
                    }
                }
                c2294Wb0 = new C2294Wb0(this, cs);
                Object obj2 = c2294Wb0.Q;
                enumC7579tT = EnumC7579tT.N;
                i = c2294Wb0.R;
                if (i != 0) {
                }
                om1.w();
                interfaceC1047Kb0 = c2398Xb0.O;
                c2294Wb0.T = null;
                c2294Wb0.U = null;
                c2294Wb0.V = null;
                c2294Wb0.R = 2;
                if (interfaceC1047Kb0.a(interfaceC1151Lb02, c2294Wb0) == enumC7579tT) {
                }
                return C0589Fq2.a;
            case 1:
                Object a = this.O.a(new C6000n9(new Object(), interfaceC1151Lb0, this.P, 3), cs);
                return a == EnumC7579tT.N ? a : C0589Fq2.a;
            default:
                if (cs instanceof C2606Zb0) {
                    c2606Zb0 = (C2606Zb0) cs;
                    int i4 = c2606Zb0.R;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c2606Zb0.R = i4 - Integer.MIN_VALUE;
                        Object obj3 = c2606Zb0.Q;
                        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                        i2 = c2606Zb0.R;
                        if (i2 != 0) {
                            LX2.c(obj3);
                            InterfaceC1047Kb0 interfaceC1047Kb02 = this.O;
                            C3112bc0 c3112bc02 = new C3112bc0(0, this.P, interfaceC1151Lb0);
                            try {
                                c2606Zb0.T = c3112bc02;
                                c2606Zb0.R = 1;
                                if (interfaceC1047Kb02.a(c3112bc02, c2606Zb0) == enumC7579tT2) {
                                    return enumC7579tT2;
                                }
                            } catch (C6712q e) {
                                e = e;
                                c3112bc0 = c3112bc02;
                                if (e.N != c3112bc0) {
                                    throw e;
                                }
                                return C0589Fq2.a;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c3112bc0 = c2606Zb0.T;
                            try {
                                LX2.c(obj3);
                            } catch (C6712q e2) {
                                e = e2;
                                if (e.N != c3112bc0) {
                                }
                                return C0589Fq2.a;
                            }
                        }
                        return C0589Fq2.a;
                    }
                }
                c2606Zb0 = new C2606Zb0(this, cs);
                Object obj32 = c2606Zb0.Q;
                EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
                i2 = c2606Zb0.R;
                if (i2 != 0) {
                }
                return C0589Fq2.a;
        }
    }

    public C2398Xb0(LU lu, InterfaceC1047Kb0 interfaceC1047Kb0) {
        this.N = 0;
        this.P = lu;
        this.O = interfaceC1047Kb0;
    }
}
