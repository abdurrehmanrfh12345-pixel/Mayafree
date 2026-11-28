package defpackage;

/* renamed from: b7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2987b7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8237w6 S;
    public final /* synthetic */ C8741y7 T;
    public final /* synthetic */ InterfaceC1974Sz0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2987b7(C8237w6 c8237w6, C8741y7 c8741y7, InterfaceC1974Sz0 interfaceC1974Sz0, CS cs) {
        super(2, cs);
        this.S = c8237w6;
        this.T = c8741y7;
        this.U = interfaceC1974Sz0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2987b7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2987b7(this.S, this.T, this.U, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x007b, code lost:
    
        if (r3.length() == 0) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d9 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {, blocks: (B:11:0x001c, B:13:0x0021, B:48:0x0029, B:50:0x0033, B:52:0x0049, B:54:0x0051, B:55:0x0056, B:57:0x005f, B:60:0x0080, B:62:0x0084, B:64:0x0087, B:65:0x008b, B:67:0x009f, B:69:0x00a3, B:73:0x00d9, B:75:0x00dd, B:77:0x00ad, B:80:0x00d3), top: B:10:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dd A[Catch: all -> 0x0026, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:11:0x001c, B:13:0x0021, B:48:0x0029, B:50:0x0033, B:52:0x0049, B:54:0x0051, B:55:0x0056, B:57:0x005f, B:60:0x0080, B:62:0x0084, B:64:0x0087, B:65:0x008b, B:67:0x009f, B:69:0x00a3, B:73:0x00d9, B:75:0x00dd, B:77:0x00ad, B:80:0x00d3), top: B:10:0x001c }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        String obj2;
        Object c7237s6;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        while (true) {
            C7987v6 c7987v6 = this.S.a;
            C8741y7 c8741y7 = this.T;
            synchronized (c7987v6) {
                if (c7987v6.k != null) {
                    c7237s6 = C6987r6.b;
                } else {
                    C7487t6 c7487t6 = (C7487t6) c7987v6.b.peekFirst();
                    if (c7487t6 != null) {
                        String str2 = c7487t6.a;
                        C6534pH1 c6534pH1 = AbstractC6427or0.a;
                        c7237s6 = Boolean.valueOf(AbstractC6427or0.c(c8741y7.J0(str2))).booleanValue() ? new C7237s6(c7487t6.a) : C6987r6.b;
                    } else {
                        C1116Ks1 c1116Ks1 = c7987v6.a;
                        C1727Qp1 f = c1116Ks1.f();
                        if (f != null) {
                            str = AbstractC1564Pa2.s0(((StringBuilder) c1116Ks1.d).substring(0, ((Number) f.N).intValue())).toString();
                        }
                        str = null;
                        if (str == null) {
                            c7237s6 = c7987v6.c ? C6987r6.b : C6987r6.a;
                        } else {
                            C6534pH1 c6534pH12 = AbstractC6427or0.a;
                            if (Boolean.valueOf(AbstractC6427or0.c(c8741y7.J0(str))).booleanValue()) {
                                C1116Ks1 c1116Ks12 = c7987v6.a;
                                C1727Qp1 f2 = c1116Ks12.f();
                                if (f2 != null) {
                                    int intValue = ((Number) f2.N).intValue();
                                    Z72 z72 = (Z72) f2.O;
                                    StringBuilder sb = (StringBuilder) c1116Ks12.d;
                                    obj2 = AbstractC1564Pa2.s0(sb.substring(0, intValue)).toString();
                                    sb.delete(0, intValue);
                                    if (obj2.length() != 0) {
                                        c1116Ks12.c = false;
                                        c1116Ks12.e = z72;
                                        if (obj2 != null) {
                                            c7237s6 = C6987r6.a;
                                        } else {
                                            c7987v6.b.addFirst(new C7487t6(obj2, c7987v6.e));
                                            c7237s6 = new C7237s6(obj2);
                                        }
                                    }
                                }
                                obj2 = null;
                                if (obj2 != null) {
                                }
                            } else {
                                c7237s6 = C6987r6.b;
                            }
                        }
                    }
                }
            }
            if (c7237s6.equals(C6987r6.a)) {
                this.R = 1;
                if (AbstractC4040fJ2.d(60L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (c7237s6.equals(C6987r6.b)) {
                    return C0589Fq2.a;
                }
                if (c7237s6 instanceof C7237s6) {
                    String J0 = this.T.J0(((C7237s6) c7237s6).a);
                    NL a = AbstractC6717q03.a();
                    C8741y7 c8741y72 = this.T;
                    F82 d = KX2.d(c8741y72.B, null, 2, new C2736a7(a, c8741y72, J0, null), 1);
                    BY V = this.U.V(new C1(3, d, a));
                    C7987v6 c7987v62 = this.S.a;
                    C1476Oe2 c1476Oe2 = new C1476Oe2(J0, a, d, V, 3);
                    synchronized (c7987v62) {
                        try {
                            C1476Oe2 c1476Oe22 = c7987v62.k;
                            if (c1476Oe22 != null) {
                                c1476Oe22.k();
                            }
                            c7987v62.k = c1476Oe2;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    d.d();
                    return C0589Fq2.a;
                }
            }
        }
    }
}
