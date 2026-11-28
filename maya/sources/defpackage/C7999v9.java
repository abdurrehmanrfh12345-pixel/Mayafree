package defpackage;

/* renamed from: v9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7999v9 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int R = 1;
    public int S;
    public /* synthetic */ Object T;
    public /* synthetic */ Object U;

    public /* synthetic */ C7999v9(int i, CS cs) {
        super(i, cs);
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.R) {
            case 0:
                O00 o00 = (O00) ((InterfaceC0959Jf0) this.U);
                return new C7999v9((C4275gF2) this.T, o00, (CS) obj3).u(C0589Fq2.a);
            default:
                C7999v9 c7999v9 = new C7999v9(3, (CS) obj3);
                c7999v9.T = (InterfaceC1151Lb0) obj;
                c7999v9.U = (Object[]) obj2;
                return c7999v9.u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        NQ nq;
        NQ nq2;
        switch (this.R) {
            case 0:
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i = this.S;
                if (i == 0) {
                    LX2.c(obj);
                    C8249w9 c8249w9 = (C8249w9) ((C4275gF2) this.T).O;
                    this.S = 1;
                    if (((InterfaceC0959Jf0) this.U).j(c8249w9, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            default:
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    InterfaceC1151Lb0 interfaceC1151Lb0 = (InterfaceC1151Lb0) this.T;
                    NQ[] nqArr = (NQ[]) ((Object[]) this.U);
                    int length = nqArr.length;
                    int i3 = 0;
                    while (true) {
                        nq = LQ.a;
                        if (i3 < length) {
                            nq2 = nqArr[i3];
                            if (!(!TX2.b(nq2, nq))) {
                                i3++;
                            }
                        } else {
                            nq2 = null;
                        }
                    }
                    if (nq2 != null) {
                        nq = nq2;
                    }
                    this.S = 1;
                    if (interfaceC1151Lb0.n(nq, this) == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7999v9(C4275gF2 c4275gF2, O00 o00, CS cs) {
        super(3, cs);
        this.T = c4275gF2;
        this.U = o00;
    }
}
