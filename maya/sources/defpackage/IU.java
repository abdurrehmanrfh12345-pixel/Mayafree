package defpackage;

/* loaded from: classes.dex */
public final class IU {
    public final /* synthetic */ InterfaceC3872ee1 a;
    public final /* synthetic */ QG1 b;
    public final /* synthetic */ UG1 c;
    public final /* synthetic */ C4838iV d;

    public IU(InterfaceC3872ee1 interfaceC3872ee1, QG1 qg1, UG1 ug1, C4838iV c4838iV) {
        this.a = interfaceC3872ee1;
        this.b = qg1;
        this.c = ug1;
        this.d = c4838iV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:27:0x0050, B:28:0x00ac, B:30:0x00b4), top: B:26:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0094 A[Catch: all -> 0x00d4, TRY_LEAVE, TryCatch #0 {all -> 0x00d4, blocks: (B:40:0x008f, B:42:0x0094, B:46:0x00d7, B:47:0x00e2), top: B:39:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7 A[Catch: all -> 0x00d4, TRY_ENTER, TryCatch #0 {all -> 0x00d4, blocks: (B:40:0x008f, B:42:0x0094, B:46:0x00d7, B:47:0x00e2), top: B:39:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r8v3, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(DU du, CS cs) {
        HU hu;
        int i;
        QG1 qg1;
        UG1 ug1;
        C4838iV c4838iV;
        C4625he1 c4625he1;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC3872ee1 interfaceC3872ee12;
        C4838iV c4838iV2;
        Object obj;
        UG1 ug12;
        try {
            if (cs instanceof HU) {
                hu = (HU) cs;
                int i2 = hu.X;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    hu.X = i2 - Integer.MIN_VALUE;
                    Object obj2 = hu.V;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = hu.X;
                    if (i != 0) {
                        LX2.c(obj2);
                        hu.Q = du;
                        InterfaceC3872ee1 interfaceC3872ee13 = this.a;
                        hu.R = interfaceC3872ee13;
                        qg1 = this.b;
                        hu.S = qg1;
                        ug1 = this.c;
                        hu.T = ug1;
                        c4838iV = this.d;
                        hu.U = c4838iV;
                        hu.X = 1;
                        c4625he1 = (C4625he1) interfaceC3872ee13;
                        interfaceC0959Jf0 = du;
                        if (c4625he1.d(hu, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                obj = hu.S;
                                ug12 = (UG1) hu.R;
                                interfaceC3872ee1 = (InterfaceC3872ee1) hu.Q;
                                try {
                                    LX2.c(obj2);
                                    ug12.N = obj;
                                    ug1 = ug12;
                                    Object obj3 = ug1.N;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    throw th;
                                }
                            }
                            c4838iV2 = (C4838iV) hu.S;
                            ug1 = (UG1) hu.R;
                            interfaceC3872ee12 = (InterfaceC3872ee1) hu.Q;
                            try {
                                LX2.c(obj2);
                                if (!TX2.b(obj2, ug1.N)) {
                                    interfaceC3872ee1 = interfaceC3872ee12;
                                    Object obj32 = ug1.N;
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return obj32;
                                }
                                hu.Q = interfaceC3872ee12;
                                hu.R = ug1;
                                hu.S = obj2;
                                hu.X = 3;
                                if (c4838iV2.i(obj2, false, hu) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                obj = obj2;
                                ug12 = ug1;
                                interfaceC3872ee1 = interfaceC3872ee12;
                                ug12.N = obj;
                                ug1 = ug12;
                                Object obj322 = ug1.N;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return obj322;
                            } catch (Throwable th2) {
                                th = th2;
                                interfaceC3872ee1 = interfaceC3872ee12;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        C4838iV c4838iV3 = hu.U;
                        ug1 = hu.T;
                        qg1 = (QG1) hu.S;
                        ?? r8 = (InterfaceC3872ee1) hu.R;
                        InterfaceC0959Jf0 interfaceC0959Jf02 = (InterfaceC0959Jf0) hu.Q;
                        LX2.c(obj2);
                        c4625he1 = r8;
                        c4838iV = c4838iV3;
                        interfaceC0959Jf0 = interfaceC0959Jf02;
                    }
                    if (true ^ qg1.N) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.".toString());
                    }
                    Object obj4 = ug1.N;
                    hu.Q = c4625he1;
                    hu.R = ug1;
                    hu.S = c4838iV;
                    hu.T = null;
                    hu.U = null;
                    hu.X = 2;
                    Object j = interfaceC0959Jf0.j(obj4, hu);
                    if (j == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee12 = c4625he1;
                    obj2 = j;
                    c4838iV2 = c4838iV;
                    if (!TX2.b(obj2, ug1.N)) {
                    }
                }
            }
            if (true ^ qg1.N) {
            }
        } catch (Throwable th3) {
            th = th3;
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        hu = new HU(this, cs);
        Object obj22 = hu.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = hu.X;
        if (i != 0) {
        }
    }
}
