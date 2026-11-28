package defpackage;

/* renamed from: jJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5041jJ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public UG1 R;
    public UG1 S;
    public int T;
    public final /* synthetic */ BI0 U;
    public final /* synthetic */ EnumC6037nI0 V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ InterfaceC0959Jf0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5041jJ1(BI0 bi0, EnumC6037nI0 enumC6037nI0, InterfaceC7329sT interfaceC7329sT, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.U = bi0;
        this.V = enumC6037nI0;
        this.W = interfaceC7329sT;
        this.X = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5041jJ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5041jJ1(this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, UG1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        UG1 ug1;
        UG1 ug12;
        EnumC5787mI0 enumC5787mI0;
        EnumC5787mI0 enumC5787mI02;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        InterfaceC8286wI0 interfaceC8286wI0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        BI0 bi0 = this.U;
        if (i == 0) {
            LX2.c(obj);
            if (bi0.d == EnumC6037nI0.N) {
                return c0589Fq2;
            }
            ?? obj2 = new Object();
            ?? obj3 = new Object();
            try {
                EnumC6037nI0 enumC6037nI0 = this.V;
                InterfaceC7329sT interfaceC7329sT = this.W;
                InterfaceC0959Jf0 interfaceC0959Jf0 = this.X;
                this.R = obj2;
                this.S = obj3;
                this.T = 1;
                C1865Ry c1865Ry = new C1865Ry(1, UX2.b(this));
                c1865Ry.w();
                EnumC5787mI0.Companion.getClass();
                int ordinal = enumC6037nI0.ordinal();
                EnumC5787mI0 enumC5787mI03 = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : EnumC5787mI0.ON_RESUME : EnumC5787mI0.ON_START : EnumC5787mI0.ON_CREATE;
                int ordinal2 = enumC6037nI0.ordinal();
                if (ordinal2 == 2) {
                    enumC5787mI0 = EnumC5787mI0.ON_DESTROY;
                } else if (ordinal2 == 3) {
                    enumC5787mI0 = EnumC5787mI0.ON_STOP;
                } else if (ordinal2 != 4) {
                    enumC5787mI02 = null;
                    C4792iJ1 c4792iJ1 = new C4792iJ1(enumC5787mI03, obj2, interfaceC7329sT, enumC5787mI02, c1865Ry, SN2.a(), interfaceC0959Jf0);
                    obj3.N = c4792iJ1;
                    bi0.a(c4792iJ1);
                    if (c1865Ry.u() != enumC7579tT) {
                        return enumC7579tT;
                    }
                    ug1 = obj2;
                    ug12 = obj3;
                } else {
                    enumC5787mI0 = EnumC5787mI0.ON_PAUSE;
                }
                enumC5787mI02 = enumC5787mI0;
                C4792iJ1 c4792iJ12 = new C4792iJ1(enumC5787mI03, obj2, interfaceC7329sT, enumC5787mI02, c1865Ry, SN2.a(), interfaceC0959Jf0);
                obj3.N = c4792iJ12;
                bi0.a(c4792iJ12);
                if (c1865Ry.u() != enumC7579tT) {
                }
            } catch (Throwable th) {
                th = th;
                ug1 = obj2;
                ug12 = obj3;
                interfaceC1974Sz0 = (InterfaceC1974Sz0) ug1.N;
                if (interfaceC1974Sz0 != null) {
                    interfaceC1974Sz0.g(null);
                }
                interfaceC8286wI0 = (InterfaceC8286wI0) ug12.N;
                if (interfaceC8286wI0 != null) {
                    bi0.f(interfaceC8286wI0);
                }
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ug12 = this.S;
            ug1 = this.R;
            try {
                LX2.c(obj);
            } catch (Throwable th2) {
                th = th2;
                interfaceC1974Sz0 = (InterfaceC1974Sz0) ug1.N;
                if (interfaceC1974Sz0 != null) {
                }
                interfaceC8286wI0 = (InterfaceC8286wI0) ug12.N;
                if (interfaceC8286wI0 != null) {
                }
                throw th;
            }
        }
        InterfaceC1974Sz0 interfaceC1974Sz02 = (InterfaceC1974Sz0) ug1.N;
        if (interfaceC1974Sz02 != null) {
            interfaceC1974Sz02.g(null);
        }
        InterfaceC8286wI0 interfaceC8286wI02 = (InterfaceC8286wI0) ug12.N;
        if (interfaceC8286wI02 != null) {
            bi0.f(interfaceC8286wI02);
        }
        return c0589Fq2;
    }
}
