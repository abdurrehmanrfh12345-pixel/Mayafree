package defpackage;

import java.util.List;

/* renamed from: iV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4838iV implements FU {
    public final InterfaceC6361oa2 N;
    public final CT O;
    public final InterfaceC7329sT P;
    public final KE1 Q;
    public final C1774Rb0 R;
    public final C6262oC S;
    public final CP T;
    public final C1476Oe2 U;
    public final C0021Ae2 V;
    public final C0021Ae2 W;
    public final C1476Oe2 X;

    public C4838iV(C1283Mi1 c1283Mi1, List list, CT ct, InterfaceC7329sT interfaceC7329sT) {
        this.N = c1283Mi1;
        this.O = ct;
        this.P = interfaceC7329sT;
        C1774Rb0 c1774Rb0 = new C1774Rb0(new C3584dV(this, null), 1);
        H92 h92 = new H92(R10.a(), R10.a());
        C7866uc0 e = AbstractC9070zQ2.e(c1774Rb0, 0);
        C8601xY1 b = AbstractC4315gP2.b(0, e.b, e.c);
        R50 r50 = AbstractC4315gP2.a;
        int i = h92.equals(CY1.a) ? 1 : 4;
        C5116jc0 c5116jc0 = new C5116jc0(h92, (InterfaceC1047Kb0) e.d, b, r50, null);
        InterfaceC5580lT d = AbstractC6209nz0.d(interfaceC7329sT, (InterfaceC5580lT) e.e);
        M rf0 = i == 2 ? new RF0(d, c5116jc0) : new M(d, true);
        rf0.v0(i, rf0, c5116jc0);
        this.Q = new KE1(b);
        this.R = new C1774Rb0(new UU(this, null), 1);
        this.S = new C6262oC(new PU(this, null), F30.N, -2, 1);
        this.T = new CP(21);
        this.U = new C1476Oe2(this, list);
        this.V = new C0021Ae2(new KU(this, 1));
        this.W = new C0021Ae2(new KU(this, 0));
        this.X = new C1476Oe2(interfaceC7329sT, new I(this, 19), new C4085fV(this, null));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:1|(2:3|(12:5|6|(7:57|(1:(1:(1:61)(2:63|64))(3:65|66|67))(1:68)|62|17|(1:19)(1:23)|20|21)(4:8|9|10|(9:12|13|14|(1:24)|16|17|(0)(0)|20|21)(3:30|(1:32)(1:55)|(2:34|(2:36|(2:38|39))(2:47|48))(2:49|(2:51|52)(2:53|54))))|40|41|42|(1:44)|16|17|(0)(0)|20|21))|70|6|(0)(0)|40|41|42|(0)|16|17|(0)(0)|20|21|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c1, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0055  */
    /* JADX WARN: Type inference failed for: r9v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C4838iV c4838iV, C6002n91 c6002n91, CS cs) {
        QU qu;
        EnumC7579tT enumC7579tT;
        int i;
        ML ml;
        ML ml2;
        C4838iV c4838iV2;
        Object b;
        ML ml3;
        Throwable a;
        I92 s;
        c4838iV.getClass();
        if (cs instanceof QU) {
            qu = (QU) cs;
            int i2 = qu.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qu.V = i2 - Integer.MIN_VALUE;
                Object obj = qu.T;
                enumC7579tT = EnumC7579tT.N;
                i = qu.V;
                boolean z = true;
                if (i == 0) {
                    try {
                        if (i == 1) {
                            ml = (ML) qu.Q;
                        } else if (i == 2) {
                            ML ml4 = qu.S;
                            C4838iV c4838iV3 = qu.R;
                            C6002n91 c6002n912 = (C6002n91) qu.Q;
                            LX2.c(obj);
                            ml2 = ml4;
                            c4838iV2 = c4838iV3;
                            c6002n91 = c6002n912;
                        } else {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ml = (ML) qu.Q;
                        }
                        LX2.c(obj);
                        ml3 = ml;
                    } catch (Throwable th) {
                        th = th;
                        obj = new RK1(th);
                        ml3 = c4838iV;
                        a = SK1.a(obj);
                        NL nl = (NL) ml3;
                        if (a != null) {
                        }
                        return C0589Fq2.a;
                    }
                    a = SK1.a(obj);
                    NL nl2 = (NL) ml3;
                    if (a != null) {
                        nl2.h0(obj);
                    } else {
                        nl2.t0(a);
                    }
                    return C0589Fq2.a;
                }
                LX2.c(obj);
                ml2 = c6002n91.b;
                try {
                    s = c4838iV.T.s();
                } catch (Throwable th2) {
                    th = th2;
                    c4838iV = ml2;
                    obj = new RK1(th);
                    ml3 = c4838iV;
                    a = SK1.a(obj);
                    NL nl22 = (NL) ml3;
                    if (a != null) {
                    }
                    return C0589Fq2.a;
                }
                if (s instanceof AU) {
                    InterfaceC0959Jf0 interfaceC0959Jf0 = c6002n91.a;
                    InterfaceC5580lT interfaceC5580lT = c6002n91.d;
                    qu.Q = ml2;
                    qu.V = 1;
                    try {
                        b = c4838iV.f().b(new C2832aV(c4838iV, interfaceC5580lT, interfaceC0959Jf0, (CS) null), qu);
                        if (b == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ML ml5 = ml2;
                        obj = b;
                        ml3 = ml5;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        c4838iV = ml2;
                        obj = new RK1(th);
                        ml3 = c4838iV;
                        a = SK1.a(obj);
                        NL nl222 = (NL) ml3;
                        if (a != null) {
                        }
                        return C0589Fq2.a;
                    }
                    a = SK1.a(obj);
                    NL nl2222 = (NL) ml3;
                    if (a != null) {
                    }
                    return C0589Fq2.a;
                }
                if (!(s instanceof IE1)) {
                    z = s instanceof C8424wq2;
                }
                if (!z) {
                    if (s instanceof C2602Za0) {
                        throw ((C2602Za0) s).b;
                    }
                    throw new RuntimeException();
                }
                if (s != c6002n91.c) {
                    throw ((IE1) s).b;
                }
                qu.Q = c6002n91;
                qu.R = c4838iV;
                qu.S = ml2;
                qu.V = 2;
                Object g = c4838iV.g(qu);
                c4838iV2 = c4838iV;
                if (g == enumC7579tT) {
                    return enumC7579tT;
                }
                InterfaceC0959Jf0 interfaceC0959Jf02 = c6002n91.a;
                InterfaceC5580lT interfaceC5580lT2 = c6002n91.d;
                qu.Q = ml2;
                qu.R = null;
                qu.S = null;
                qu.V = 3;
                b = c4838iV2.f().b(new C2832aV(c4838iV2, interfaceC5580lT2, interfaceC0959Jf02, (CS) null), qu);
                if (b == enumC7579tT) {
                    return enumC7579tT;
                }
                ML ml52 = ml2;
                obj = b;
                ml3 = ml52;
                a = SK1.a(obj);
                NL nl22222 = (NL) ml3;
                if (a != null) {
                }
                return C0589Fq2.a;
            }
        }
        qu = new QU(c4838iV, cs);
        Object obj2 = qu.T;
        enumC7579tT = EnumC7579tT.N;
        i = qu.V;
        boolean z2 = true;
        if (i == 0) {
        }
        InterfaceC0959Jf0 interfaceC0959Jf022 = c6002n91.a;
        InterfaceC5580lT interfaceC5580lT22 = c6002n91.d;
        qu.Q = ml2;
        qu.R = null;
        qu.S = null;
        qu.V = 3;
        b = c4838iV2.f().b(new C2832aV(c4838iV2, interfaceC5580lT22, interfaceC0959Jf022, (CS) null), qu);
        if (b == enumC7579tT) {
        }
        ML ml522 = ml2;
        obj2 = b;
        ml3 = ml522;
        a = SK1.a(obj2);
        NL nl222222 = (NL) ml3;
        if (a != null) {
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(C4838iV c4838iV, boolean z, CS cs) {
        WU wu;
        int i;
        C4838iV c4838iV2;
        I92 i92;
        boolean z2;
        C4838iV c4838iV3;
        C1727Qp1 c1727Qp1;
        c4838iV.getClass();
        if (cs instanceof WU) {
            wu = (WU) cs;
            int i2 = wu.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wu.V = i2 - Integer.MIN_VALUE;
                Object obj = wu.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = wu.V;
                if (i != 0) {
                    LX2.c(obj);
                    I92 s = c4838iV.T.s();
                    if (!(!(s instanceof C8424wq2))) {
                        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
                    }
                    C4103fZ1 f = c4838iV.f();
                    wu.Q = c4838iV;
                    wu.R = s;
                    wu.S = z;
                    wu.V = 1;
                    Integer a = f.a();
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4838iV2 = c4838iV;
                    i92 = s;
                    obj = a;
                } else if (i == 1) {
                    z = wu.S;
                    i92 = wu.R;
                    c4838iV2 = wu.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4838iV3 = wu.Q;
                        LX2.c(obj);
                        c1727Qp1 = (C1727Qp1) obj;
                        I92 i922 = (I92) c1727Qp1.N;
                        if (((Boolean) c1727Qp1.O).booleanValue()) {
                            return i922;
                        }
                        c4838iV3.T.G(i922);
                        return i922;
                    }
                    c4838iV3 = wu.Q;
                    LX2.c(obj);
                    c1727Qp1 = (C1727Qp1) obj;
                    I92 i9222 = (I92) c1727Qp1.N;
                    if (((Boolean) c1727Qp1.O).booleanValue()) {
                    }
                }
                int intValue = ((Number) obj).intValue();
                z2 = i92 instanceof AU;
                int i3 = !z2 ? i92.a : -1;
                if (!z2 && intValue == i3) {
                    return i92;
                }
                if (z) {
                    C4103fZ1 f2 = c4838iV2.f();
                    XU xu = new XU(c4838iV2, i3, null);
                    wu.Q = c4838iV2;
                    wu.R = null;
                    wu.V = 3;
                    obj = f2.c(xu, wu);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4838iV3 = c4838iV2;
                    c1727Qp1 = (C1727Qp1) obj;
                    I92 i92222 = (I92) c1727Qp1.N;
                    if (((Boolean) c1727Qp1.O).booleanValue()) {
                    }
                } else {
                    C4103fZ1 f3 = c4838iV2.f();
                    Z6 z6 = new Z6(c4838iV2, null);
                    wu.Q = c4838iV2;
                    wu.R = null;
                    wu.V = 2;
                    obj = f3.b(z6, wu);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4838iV3 = c4838iV2;
                    c1727Qp1 = (C1727Qp1) obj;
                    I92 i922222 = (I92) c1727Qp1.N;
                    if (((Boolean) c1727Qp1.O).booleanValue()) {
                    }
                }
            }
        }
        wu = new WU(c4838iV, cs);
        Object obj2 = wu.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = wu.V;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = i92 instanceof AU;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(2:3|(4:5|6|7|8))|80|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0062, code lost:
    
        r11 = e;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0023. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0142 A[Catch: all -> 0x016f, TryCatch #2 {all -> 0x016f, blocks: (B:27:0x0130, B:29:0x0142, B:33:0x014a), top: B:26:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x014a A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #2 {all -> 0x016f, blocks: (B:27:0x0130, B:29:0x0142, B:33:0x014a), top: B:26:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a2 A[Catch: BT -> 0x0062, TryCatch #0 {BT -> 0x0062, blocks: (B:37:0x005d, B:38:0x0103, B:42:0x006b, B:43:0x00e5, B:61:0x0088, B:63:0x00a2, B:64:0x00a8, B:71:0x0091, B:75:0x00d2), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, SG1, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, UG1, java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(C4838iV c4838iV, boolean z, CS cs) {
        YU yu;
        C4838iV c4838iV2;
        boolean z2;
        UG1 ug1;
        BT bt;
        UG1 ug12;
        BT bt2;
        Object b;
        SG1 sg1;
        UG1 ug13;
        Integer a;
        C4838iV c4838iV3;
        int i;
        Object obj;
        c4838iV.getClass();
        if (cs instanceof YU) {
            yu = (YU) cs;
            int i2 = yu.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yu.Y = i2 - Integer.MIN_VALUE;
                Object obj2 = yu.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                CS cs2 = null;
                switch (yu.Y) {
                    case 0:
                        LX2.c(obj2);
                        if (!z) {
                            C4103fZ1 f = c4838iV.f();
                            yu.Q = c4838iV;
                            yu.U = z;
                            yu.Y = 3;
                            obj2 = f.a();
                            if (obj2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            int intValue = ((Number) obj2).intValue();
                            C4103fZ1 f2 = c4838iV.f();
                            ZU zu = new ZU(c4838iV, intValue, null);
                            yu.Q = c4838iV;
                            yu.U = z;
                            yu.Y = 4;
                            obj2 = f2.c(zu, yu);
                            if (obj2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            return (AU) obj2;
                        }
                        yu.Q = c4838iV;
                        yu.U = z;
                        yu.Y = 1;
                        obj2 = c4838iV.h(yu);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        int hashCode = obj2 == null ? obj2.hashCode() : 0;
                        C4103fZ1 f3 = c4838iV.f();
                        yu.Q = c4838iV;
                        yu.R = obj2;
                        yu.U = z;
                        yu.V = hashCode;
                        yu.Y = 2;
                        a = f3.a();
                        if (a != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4838iV3 = c4838iV;
                        i = hashCode;
                        obj = obj2;
                        obj2 = a;
                        return new AU(obj, i, ((Number) obj2).intValue());
                    case 1:
                        z = yu.U;
                        c4838iV = (C4838iV) yu.Q;
                        LX2.c(obj2);
                        if (obj2 == null) {
                        }
                        C4103fZ1 f32 = c4838iV.f();
                        yu.Q = c4838iV;
                        yu.R = obj2;
                        yu.U = z;
                        yu.V = hashCode;
                        yu.Y = 2;
                        a = f32.a();
                        if (a != enumC7579tT) {
                        }
                        break;
                    case 2:
                        i = yu.V;
                        z = yu.U;
                        obj = yu.R;
                        c4838iV3 = (C4838iV) yu.Q;
                        try {
                            LX2.c(obj2);
                            return new AU(obj, i, ((Number) obj2).intValue());
                        } catch (BT e) {
                            e = e;
                            c4838iV = c4838iV3;
                            ?? obj3 = new Object();
                            CT ct = c4838iV.O;
                            yu.Q = c4838iV;
                            yu.R = e;
                            yu.S = obj3;
                            yu.T = obj3;
                            yu.U = z;
                            yu.Y = 5;
                            Object b2 = ct.b(e);
                            if (b2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c4838iV2 = c4838iV;
                            z2 = z;
                            ug1 = obj3;
                            bt = e;
                            obj2 = b2;
                            ug12 = obj3;
                            ug1.N = obj2;
                            ?? obj4 = new Object();
                            try {
                                C2832aV c2832aV = new C2832aV(ug12, c4838iV2, (SG1) obj4, (CS) null);
                                yu.Q = bt;
                                yu.R = ug12;
                                yu.S = obj4;
                                yu.T = null;
                                yu.Y = 6;
                                if (z2) {
                                }
                                if (b != enumC7579tT) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                bt2 = bt;
                                AbstractC4817iP2.c(bt2, th);
                                throw bt2;
                            }
                        }
                        break;
                    case 3:
                        z = yu.U;
                        c4838iV = (C4838iV) yu.Q;
                        LX2.c(obj2);
                        int intValue2 = ((Number) obj2).intValue();
                        C4103fZ1 f22 = c4838iV.f();
                        ZU zu2 = new ZU(c4838iV, intValue2, null);
                        yu.Q = c4838iV;
                        yu.U = z;
                        yu.Y = 4;
                        obj2 = f22.c(zu2, yu);
                        if (obj2 == enumC7579tT) {
                        }
                        return (AU) obj2;
                    case 4:
                        boolean z3 = yu.U;
                        LX2.c(obj2);
                        return (AU) obj2;
                    case 5:
                        z2 = yu.U;
                        ug1 = yu.T;
                        UG1 ug14 = (UG1) yu.S;
                        bt = (BT) yu.R;
                        c4838iV2 = (C4838iV) yu.Q;
                        LX2.c(obj2);
                        ug12 = ug14;
                        ug1.N = obj2;
                        ?? obj42 = new Object();
                        C2832aV c2832aV2 = new C2832aV(ug12, c4838iV2, (SG1) obj42, (CS) null);
                        yu.Q = bt;
                        yu.R = ug12;
                        yu.S = obj42;
                        yu.T = null;
                        yu.Y = 6;
                        if (z2) {
                            b = c4838iV2.f().b(new YE(c2832aV2, cs2, 2), yu);
                        } else {
                            c4838iV2.getClass();
                            b = c2832aV2.l(yu);
                        }
                        if (b != enumC7579tT) {
                            return enumC7579tT;
                        }
                        sg1 = obj42;
                        ug13 = ug12;
                        Object obj5 = ug13.N;
                        return new AU(obj5, obj5 != null ? obj5.hashCode() : 0, sg1.N);
                    case 6:
                        sg1 = (SG1) yu.S;
                        ug13 = (UG1) yu.R;
                        bt2 = (BT) yu.Q;
                        try {
                            LX2.c(obj2);
                            Object obj52 = ug13.N;
                            return new AU(obj52, obj52 != null ? obj52.hashCode() : 0, sg1.N);
                        } catch (Throwable th2) {
                            th = th2;
                            AbstractC4817iP2.c(bt2, th);
                            throw bt2;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        yu = new YU(c4838iV, cs);
        Object obj22 = yu.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        CS cs22 = null;
        switch (yu.Y) {
        }
    }

    @Override // defpackage.FU
    public final Object a(InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C2568Yr2 c2568Yr2 = (C2568Yr2) cs.h().P(UG.c0);
        if (c2568Yr2 != null) {
            c2568Yr2.a(this);
        }
        return KX2.h(new C2568Yr2(c2568Yr2, this), new C3834eV(this, interfaceC0959Jf0, null), cs);
    }

    @Override // defpackage.FU
    public final InterfaceC1047Kb0 c() {
        return this.S;
    }

    public final C4103fZ1 f() {
        return (C4103fZ1) this.W.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(CS cs) {
        VU vu;
        Object obj;
        int i;
        C4838iV c4838iV;
        int intValue;
        int i2;
        Throwable th;
        C4838iV c4838iV2;
        C1476Oe2 c1476Oe2;
        try {
            if (cs instanceof VU) {
                vu = (VU) cs;
                int i3 = vu.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    vu.U = i3 - Integer.MIN_VALUE;
                    Object obj2 = vu.S;
                    obj = EnumC7579tT.N;
                    i = vu.U;
                    if (i != 0) {
                        LX2.c(obj2);
                        C4103fZ1 f = f();
                        vu.Q = this;
                        vu.U = 1;
                        obj2 = f.a();
                        if (obj2 == obj) {
                            return obj;
                        }
                        c4838iV = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i2 = vu.R;
                            c4838iV2 = vu.Q;
                            try {
                                LX2.c(obj2);
                                return C0589Fq2.a;
                            } catch (Throwable th2) {
                                th = th2;
                                c4838iV2.T.G(new IE1(i2, th));
                                throw th;
                            }
                        }
                        c4838iV = vu.Q;
                        LX2.c(obj2);
                    }
                    intValue = ((Number) obj2).intValue();
                    c1476Oe2 = c4838iV.U;
                    vu.Q = c4838iV;
                    vu.R = intValue;
                    vu.U = 2;
                    if (c1476Oe2.y(vu) == obj) {
                        return obj;
                    }
                    return C0589Fq2.a;
                }
            }
            c1476Oe2 = c4838iV.U;
            vu.Q = c4838iV;
            vu.R = intValue;
            vu.U = 2;
            if (c1476Oe2.y(vu) == obj) {
            }
            return C0589Fq2.a;
        } catch (Throwable th3) {
            i2 = intValue;
            th = th3;
            c4838iV2 = c4838iV;
            c4838iV2.T.G(new IE1(i2, th));
            throw th;
        }
        vu = new VU(this, cs);
        Object obj22 = vu.S;
        obj = EnumC7579tT.N;
        i = vu.U;
        if (i != 0) {
        }
        intValue = ((Number) obj22).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [pa2, vd2] */
    public final Object h(CS cs) {
        return ((C1595Pi1) this.V.getValue()).a(new AbstractC8122vd2(3, null), cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object, SG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, CS cs) {
        C4336gV c4336gV;
        int i;
        SG1 sg1;
        if (cs instanceof C4336gV) {
            c4336gV = (C4336gV) cs;
            int i2 = c4336gV.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4336gV.T = i2 - Integer.MIN_VALUE;
                Object obj2 = c4336gV.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4336gV.T;
                if (i != 0) {
                    LX2.c(obj2);
                    ?? obj3 = new Object();
                    C1595Pi1 c1595Pi1 = (C1595Pi1) this.V.getValue();
                    C4587hV c4587hV = new C4587hV(obj3, this, obj, z, null);
                    c4336gV.Q = obj3;
                    c4336gV.T = 1;
                    if (c1595Pi1.b(c4587hV, c4336gV) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    sg1 = obj3;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sg1 = c4336gV.Q;
                    LX2.c(obj2);
                }
                return new Integer(sg1.N);
            }
        }
        c4336gV = new C4336gV(this, cs);
        Object obj22 = c4336gV.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4336gV.T;
        if (i != 0) {
        }
        return new Integer(sg1.N);
    }
}
