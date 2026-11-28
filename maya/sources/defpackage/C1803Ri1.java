package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Ri1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1803Ri1 extends C1076Ki1 {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0098 A[Catch: all -> 0x008c, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x008c, blocks: (B:25:0x0098, B:46:0x0088, B:43:0x0083), top: B:42:0x0083, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(CS cs, Object obj) {
        C1699Qi1 c1699Qi1;
        int i;
        LA0 la0;
        Throwable th;
        Throwable th2;
        OE1 oe1;
        LA0 la02;
        if (cs instanceof C1699Qi1) {
            c1699Qi1 = (C1699Qi1) cs;
            int i2 = c1699Qi1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1699Qi1.V = i2 - Integer.MIN_VALUE;
                Object obj2 = c1699Qi1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1699Qi1.V;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                Throwable th3 = null;
                if (i != 0) {
                    LX2.c(obj2);
                    if (!(!((AtomicBoolean) this.d.O).get())) {
                        throw new IllegalStateException("This scope has already been closed.".toString());
                    }
                    LA0 g = this.a.g(this.b);
                    try {
                        OE1 oe12 = new OE1(LA0.c(g));
                        try {
                            C7363sb1 c7363sb1 = this.c;
                            c1699Qi1.Q = g;
                            c1699Qi1.R = g;
                            c1699Qi1.S = oe12;
                            c1699Qi1.V = 1;
                            c7363sb1.v(obj, oe12);
                            if (c0589Fq2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            la0 = g;
                            la02 = la0;
                            oe1 = oe12;
                        } catch (Throwable th4) {
                            la0 = g;
                            th2 = th4;
                            oe1 = oe12;
                            if (oe1 != null) {
                            }
                            if (th2 == null) {
                            }
                        }
                    } catch (Throwable th5) {
                        la0 = g;
                        th = th5;
                        if (la0 != null) {
                            try {
                                la0.close();
                            } catch (Throwable th6) {
                                AbstractC4817iP2.c(th, th6);
                            }
                        }
                        th3 = th;
                        if (th3 == null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    oe1 = c1699Qi1.S;
                    la02 = c1699Qi1.R;
                    la0 = c1699Qi1.Q;
                    try {
                        LX2.c(obj2);
                    } catch (Throwable th7) {
                        th2 = th7;
                        if (oe1 != null) {
                            try {
                                try {
                                    oe1.close();
                                } catch (Throwable th8) {
                                    AbstractC4817iP2.c(th2, th8);
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                if (la0 != null) {
                                }
                                th3 = th;
                                if (th3 == null) {
                                }
                            }
                        }
                        if (th2 == null) {
                        }
                    }
                }
                la02.flush();
                if (oe1 != null) {
                    try {
                        oe1.close();
                    } catch (Throwable th10) {
                        th2 = th10;
                    }
                }
                th2 = null;
                if (th2 == null) {
                    throw th2;
                }
                if (la0 != null) {
                    try {
                        la0.close();
                    } catch (Throwable th11) {
                        th3 = th11;
                    }
                }
                if (th3 == null) {
                    return c0589Fq2;
                }
                throw th3;
            }
        }
        c1699Qi1 = new C1699Qi1(this, cs);
        Object obj22 = c1699Qi1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1699Qi1.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        Throwable th32 = null;
        if (i != 0) {
        }
        la02.flush();
        if (oe1 != null) {
        }
        th2 = null;
        if (th2 == null) {
        }
    }
}
