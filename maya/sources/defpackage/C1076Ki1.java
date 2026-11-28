package defpackage;

import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Ki1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1076Ki1 implements YG {
    public final AbstractC8108va0 a;
    public final C5173jq1 b;
    public final C7363sb1 c;
    public final C4804iM1 d;

    public C1076Ki1(MA0 ma0, C5173jq1 c5173jq1) {
        C7363sb1 c7363sb1 = C7363sb1.n0;
        this.a = ma0;
        this.b = c5173jq1;
        this.c = c7363sb1;
        this.d = new C4804iM1(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0086 A[Catch: FileNotFoundException -> 0x0087, TRY_ENTER, TRY_LEAVE, TryCatch #3 {FileNotFoundException -> 0x0087, blocks: (B:15:0x0086, B:49:0x0046), top: B:48:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(C1076Ki1 c1076Ki1, CS cs) {
        C0972Ji1 c0972Ji1;
        int i;
        Throwable th;
        C1076Ki1 c1076Ki12;
        PE1 pe1;
        if (cs instanceof C0972Ji1) {
            c0972Ji1 = (C0972Ji1) cs;
            int i2 = c0972Ji1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0972Ji1.U = i2 - Integer.MIN_VALUE;
                Object obj = c0972Ji1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0972Ji1.U;
                th = null;
                if (i != 0) {
                    LX2.c(obj);
                    if (!(!((AtomicBoolean) c1076Ki1.d.O).get())) {
                        throw new IllegalStateException("This scope has already been closed.".toString());
                    }
                    try {
                        PE1 pe12 = new PE1(c1076Ki1.a.h(c1076Ki1.b));
                        try {
                            C7363sb1 c7363sb1 = c1076Ki1.c;
                            c0972Ji1.Q = c1076Ki1;
                            c0972Ji1.R = pe12;
                            c0972Ji1.U = 1;
                            obj = c7363sb1.r(pe12);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c1076Ki12 = c1076Ki1;
                            pe1 = pe12;
                        } catch (Throwable th2) {
                            th = th2;
                            c1076Ki12 = c1076Ki1;
                            pe1 = pe12;
                            if (pe1 != null) {
                                try {
                                    pe1.close();
                                } catch (Throwable th3) {
                                    try {
                                        AbstractC4817iP2.c(th, th3);
                                    } catch (FileNotFoundException e) {
                                        e = e;
                                        if (!c1076Ki12.a.d(c1076Ki12.b)) {
                                        }
                                    }
                                }
                            }
                            c1076Ki1 = c1076Ki12;
                            th = th;
                            obj = null;
                            if (th != null) {
                            }
                        }
                    } catch (FileNotFoundException e2) {
                        c1076Ki12 = c1076Ki1;
                        e = e2;
                        if (!c1076Ki12.a.d(c1076Ki12.b)) {
                            throw e;
                        }
                        c1076Ki12.c.getClass();
                        return new C0224Cd1(true);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pe1 = c0972Ji1.R;
                    c1076Ki12 = c0972Ji1.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        if (pe1 != null) {
                        }
                        c1076Ki1 = c1076Ki12;
                        th = th;
                        obj = null;
                        if (th != null) {
                        }
                    }
                }
                if (pe1 != null) {
                    try {
                        pe1.close();
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                c1076Ki1 = c1076Ki12;
                if (th != null) {
                    return obj;
                }
                throw th;
            }
        }
        c0972Ji1 = new C0972Ji1(c1076Ki1, cs);
        Object obj2 = c0972Ji1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0972Ji1.U;
        th = null;
        if (i != 0) {
        }
        if (pe1 != null) {
        }
        c1076Ki1 = c1076Ki12;
        if (th != null) {
        }
    }

    @Override // defpackage.YG
    public final void close() {
        ((AtomicBoolean) this.d.O).set(true);
    }
}
