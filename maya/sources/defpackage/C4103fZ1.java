package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: fZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4103fZ1 {
    public final C4625he1 a = SN2.a();
    public final CP b = new CP(10);
    public final C1774Rb0 c = new C1774Rb0(new AbstractC8122vd2(2, null), 1);

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.O).get());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        C3351cZ1 c3351cZ1;
        EnumC7579tT enumC7579tT;
        int i;
        C4625he1 c4625he1;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object l;
        try {
            if (cs instanceof C3351cZ1) {
                c3351cZ1 = (C3351cZ1) cs;
                int i2 = c3351cZ1.U;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c3351cZ1.U = i2 - Integer.MIN_VALUE;
                    Object obj = c3351cZ1.S;
                    enumC7579tT = EnumC7579tT.N;
                    i = c3351cZ1.U;
                    if (i != 0) {
                        LX2.c(obj);
                        c3351cZ1.Q = interfaceC0543Ff0;
                        c4625he1 = this.a;
                        c3351cZ1.R = c4625he1;
                        c3351cZ1.U = 1;
                        if (c4625he1.d(c3351cZ1, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = (InterfaceC3872ee1) c3351cZ1.Q;
                            try {
                                LX2.c(obj);
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        C4625he1 c4625he12 = c3351cZ1.R;
                        InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) c3351cZ1.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he12;
                        interfaceC0543Ff0 = interfaceC0543Ff02;
                    }
                    c3351cZ1.Q = c4625he1;
                    c3351cZ1.R = null;
                    c3351cZ1.U = 2;
                    l = interfaceC0543Ff0.l(c3351cZ1);
                    if (l != enumC7579tT) {
                        return enumC7579tT;
                    }
                    C4625he1 c4625he13 = c4625he1;
                    obj = l;
                    interfaceC3872ee1 = c4625he13;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return obj;
                }
            }
            c3351cZ1.Q = c4625he1;
            c3351cZ1.R = null;
            c3351cZ1.U = 2;
            l = interfaceC0543Ff0.l(c3351cZ1);
            if (l != enumC7579tT) {
            }
        } catch (Throwable th3) {
            C4625he1 c4625he14 = c4625he1;
            th = th3;
            interfaceC3872ee1 = c4625he14;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c3351cZ1 = new C3351cZ1(this, cs);
        Object obj2 = c3351cZ1.S;
        enumC7579tT = EnumC7579tT.N;
        i = c3351cZ1.U;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C3602dZ1 c3602dZ1;
        int i;
        C4625he1 c4625he1;
        Throwable th;
        boolean z;
        if (cs instanceof C3602dZ1) {
            c3602dZ1 = (C3602dZ1) cs;
            int i2 = c3602dZ1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3602dZ1.U = i2 - Integer.MIN_VALUE;
                Object obj = c3602dZ1.S;
                Object obj2 = EnumC7579tT.N;
                i = c3602dZ1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C4625he1 c4625he12 = this.a;
                    boolean e = c4625he12.e(null);
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        c3602dZ1.Q = c4625he12;
                        c3602dZ1.R = e;
                        c3602dZ1.U = 1;
                        Object j = interfaceC0959Jf0.j(valueOf, c3602dZ1);
                        if (j == obj2) {
                            return obj2;
                        }
                        c4625he1 = c4625he12;
                        obj = j;
                        z = e;
                    } catch (Throwable th2) {
                        c4625he1 = c4625he12;
                        th = th2;
                        z = e;
                        if (z) {
                            c4625he1.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = c3602dZ1.R;
                    c4625he1 = c3602dZ1.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    c4625he1.f(null);
                }
                return obj;
            }
        }
        c3602dZ1 = new C3602dZ1(this, cs);
        Object obj3 = c3602dZ1.S;
        Object obj22 = EnumC7579tT.N;
        i = c3602dZ1.U;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
