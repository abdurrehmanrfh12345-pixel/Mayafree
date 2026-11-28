package defpackage;

/* renamed from: do2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3662do2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public Object S;
    public C5166jo2 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ BT1 W;
    public final /* synthetic */ String X;
    public final /* synthetic */ C5166jo2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3662do2(ET1 et1, String str, C5166jo2 c5166jo2, CS cs) {
        super(2, cs);
        this.W = et1;
        this.X = str;
        this.Y = c5166jo2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3662do2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3662do2 c3662do2 = new C3662do2((ET1) this.W, this.X, this.Y, cs);
        c3662do2.V = obj;
        return c3662do2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:1|(1:(1:(1:(13:6|7|8|9|10|11|(1:13)|14|(1:16)|17|(1:19)(1:23)|20|21)(2:36|37))(10:38|39|40|41|42|(1:44)|45|(3:47|48|(1:50)(9:51|9|10|11|(0)|14|(0)|17|(0)(0)))|20|21))(1:59))(2:68|(1:70)(1:71))|60|61|(1:63)(8:64|41|42|(0)|45|(0)|20|21)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0092, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0093, code lost:
    
        r9 = r4;
        r4 = r11;
        r11 = r3;
        r3 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e9 A[Catch: all -> 0x00f9, TRY_LEAVE, TryCatch #3 {all -> 0x00f9, blocks: (B:11:0x00d0, B:14:0x00d5, B:17:0x00da, B:23:0x00e9, B:42:0x009d, B:45:0x00a3, B:58:0x0097), top: B:57:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v5, types: [BT1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        ET1 et1;
        String str;
        C5166jo2 c5166jo2;
        BT1 bt1;
        String str2;
        Object rk1;
        U42 u42;
        String str3;
        BT1 bt12;
        U42 u422;
        Throwable th;
        Object g;
        Object rk12;
        U42 u423;
        C7634tg2 e;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        C1727Qp1 c1727Qp1 = null;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.V;
            this.V = interfaceC7329sT;
            BT1 bt13 = this.W;
            this.R = bt13;
            String str4 = this.X;
            this.S = str4;
            C5166jo2 c5166jo22 = this.Y;
            this.T = c5166jo22;
            this.U = 1;
            et1 = (ET1) bt13;
            if (et1.a(this) == enumC7579tT) {
                return enumC7579tT;
            }
            str = str4;
            c5166jo2 = c5166jo22;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    u422 = (U42) this.S;
                    str3 = (String) this.R;
                    bt12 = (BT1) this.V;
                    try {
                        LX2.c(obj);
                        rk12 = (U42) obj;
                        bt1 = bt12;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            bt1 = bt12;
                            rk12 = new RK1(th);
                            if (rk12 instanceof RK1) {
                            }
                            u423 = (U42) rk12;
                            if (u423 == null) {
                            }
                            e = AbstractC7098rX2.e((C5040jJ0) u422.j, u423.f, u423.g);
                            if (e == null) {
                            }
                            ((ET1) bt1).c();
                            return c1727Qp1;
                        } catch (Throwable th3) {
                            th = th3;
                            bt1 = bt12;
                            ((ET1) bt1).c();
                            throw th;
                        }
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    u423 = (U42) rk12;
                    if (u423 == null) {
                        u423 = u422;
                    }
                    e = AbstractC7098rX2.e((C5040jJ0) u422.j, u423.f, u423.g);
                    if (e == null) {
                        c1727Qp1 = new C1727Qp1(str3, new C1727Qp1(u423, e));
                    }
                    ((ET1) bt1).c();
                    return c1727Qp1;
                }
                c5166jo2 = this.T;
                str2 = (String) this.S;
                bt1 = (BT1) this.R;
                try {
                    LX2.c(obj);
                    rk1 = (U42) obj;
                } catch (Throwable th4) {
                    Throwable th5 = th4;
                    try {
                        rk1 = new RK1(th5);
                        if (rk1 instanceof RK1) {
                        }
                        u42 = (U42) rk1;
                        if (u42 != null) {
                        }
                        ((ET1) bt1).c();
                        return c1727Qp1;
                    } catch (Throwable th6) {
                        th = th6;
                        ((ET1) bt1).c();
                        throw th;
                    }
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                u42 = (U42) rk1;
                if (u42 != null) {
                    try {
                        QP0 qp0 = c5166jo2.f;
                        this.V = bt1;
                        this.R = str2;
                        this.S = u42;
                        this.T = null;
                        this.U = 3;
                        g = qp0.g(str2, this);
                    } catch (Throwable th7) {
                        str3 = str2;
                        bt12 = bt1;
                        u422 = u42;
                        th = th7;
                        bt1 = bt12;
                        rk12 = new RK1(th);
                        if (rk12 instanceof RK1) {
                        }
                        u423 = (U42) rk12;
                        if (u423 == null) {
                        }
                        e = AbstractC7098rX2.e((C5040jJ0) u422.j, u423.f, u423.g);
                        if (e == null) {
                        }
                        ((ET1) bt1).c();
                        return c1727Qp1;
                    }
                    if (g == enumC7579tT) {
                        return enumC7579tT;
                    }
                    u422 = u42;
                    obj = g;
                    str3 = str2;
                    bt12 = bt1;
                    rk12 = (U42) obj;
                    bt1 = bt12;
                    if (rk12 instanceof RK1) {
                    }
                    u423 = (U42) rk12;
                    if (u423 == null) {
                    }
                    e = AbstractC7098rX2.e((C5040jJ0) u422.j, u423.f, u423.g);
                    if (e == null) {
                    }
                }
                ((ET1) bt1).c();
                return c1727Qp1;
            }
            c5166jo2 = this.T;
            str = (String) this.S;
            ?? r6 = (BT1) this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.V;
            LX2.c(obj);
            et1 = r6;
        }
        QP0 qp02 = c5166jo2.f;
        this.V = interfaceC7329sT;
        this.R = et1;
        this.S = str;
        this.T = c5166jo2;
        this.U = 2;
        Object d = qp02.d(str, "6mo", this);
        if (d == enumC7579tT) {
            return enumC7579tT;
        }
        String str5 = str;
        bt1 = et1;
        obj = d;
        str2 = str5;
        rk1 = (U42) obj;
        if (rk1 instanceof RK1) {
        }
        u42 = (U42) rk1;
        if (u42 != null) {
        }
        ((ET1) bt1).c();
        return c1727Qp1;
    }
}
