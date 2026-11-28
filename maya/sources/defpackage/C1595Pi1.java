package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Pi1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1595Pi1 implements YG {
    public final AbstractC8108va0 a;
    public final C5173jq1 b;
    public final C4103fZ1 c;
    public final InterfaceC0439Ef0 d;
    public final C4804iM1 e = new C4804iM1(8);
    public final C4625he1 f = SN2.a();

    public C1595Pi1(MA0 ma0, C5173jq1 c5173jq1, C4103fZ1 c4103fZ1, C1180Li1 c1180Li1) {
        this.a = ma0;
        this.b = c5173jq1;
        this.c = c4103fZ1;
        this.d = c1180Li1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(8:5|6|7|(1:(3:10|11|12)(2:32|33))(2:34|(6:36|37|38|39|40|(1:42)(1:43))(2:53|54))|13|14|15|(2:(1:18)|19)(1:21)))|56|6|7|(0)(0)|13|14|15|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0081 A[Catch: all -> 0x0082, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0082, blocks: (B:21:0x0081, B:31:0x008f, B:28:0x0092, B:27:0x008a), top: B:7:0x0020, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r0v10, types: [Pi1] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2, types: [Ni1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [Pi1] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [pa2] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C6611pa2 c6611pa2, CS cs) {
        ?? r0;
        int i;
        C1076Ki1 c1076Ki1;
        Throwable th;
        C1595Pi1 c1595Pi1;
        boolean z;
        try {
            if (cs instanceof C1387Ni1) {
                C1387Ni1 c1387Ni1 = (C1387Ni1) cs;
                int i2 = c1387Ni1.V;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c1387Ni1.V = i2 - Integer.MIN_VALUE;
                    r0 = c1387Ni1;
                    Object obj = r0.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = r0.V;
                    if (i != 0) {
                        LX2.c(obj);
                        if (!(!((AtomicBoolean) this.e.O).get())) {
                            throw new IllegalStateException("StorageConnection has already been disposed.".toString());
                        }
                        boolean e = this.f.e(null);
                        try {
                            C1076Ki1 c1076Ki12 = new C1076Ki1((MA0) this.a, this.b);
                            try {
                                Boolean valueOf = Boolean.valueOf(e);
                                r0.Q = this;
                                r0.R = c1076Ki12;
                                r0.S = e;
                                r0.V = 1;
                                Object i3 = c6611pa2.i(c1076Ki12, valueOf, r0);
                                if (i3 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c1595Pi1 = this;
                                c1076Ki1 = c1076Ki12;
                                obj = i3;
                                z = e;
                            } catch (Throwable th2) {
                                r0 = this;
                                c1076Ki1 = c1076Ki12;
                                th = th2;
                                c6611pa2 = e;
                                c1076Ki1.close();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            r0 = this;
                            th = th3;
                            c6611pa2 = e;
                            if (c6611pa2 != 0) {
                                r0.f.f(null);
                            }
                            throw th;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c6611pa2 = r0.S;
                        c1076Ki1 = r0.R;
                        r0 = r0.Q;
                        try {
                            LX2.c(obj);
                            c1595Pi1 = r0;
                            z = c6611pa2;
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                c1076Ki1.close();
                            } catch (Throwable th5) {
                                AbstractC4817iP2.c(th, th5);
                            }
                            throw th;
                        }
                    }
                    c1076Ki1.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (z) {
                        c1595Pi1.f.f(null);
                    }
                    return obj;
                }
            }
            if (i != 0) {
            }
            c1076Ki1.close();
            th = null;
            if (th == null) {
            }
        } catch (Throwable th6) {
            th = th6;
        }
        r0 = new C1387Ni1(this, cs);
        Object obj2 = r0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = r0.V;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f4 A[Catch: all -> 0x0104, IOException -> 0x0107, TRY_ENTER, TryCatch #9 {IOException -> 0x0107, all -> 0x0104, blocks: (B:18:0x00f4, B:20:0x00fc, B:24:0x0114, B:34:0x0120, B:31:0x0123), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0114 A[Catch: all -> 0x0104, IOException -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x0107, all -> 0x0104, blocks: (B:18:0x00f4, B:20:0x00fc, B:24:0x0114, B:34:0x0120, B:31:0x0123), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(C4587hV c4587hV, CS cs) {
        C1491Oi1 c1491Oi1;
        Object obj;
        EnumC7579tT enumC7579tT;
        ?? r2;
        C1595Pi1 c1595Pi1;
        C5173jq1 c5173jq1;
        C5173jq1 c;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        C1076Ki1 c1076Ki1;
        Throwable th;
        YG yg;
        C5173jq1 c5173jq12;
        C1595Pi1 c1595Pi12;
        InterfaceC3872ee1 interfaceC3872ee12;
        try {
            try {
                try {
                    try {
                        if (cs instanceof C1491Oi1) {
                            C1491Oi1 c1491Oi12 = (C1491Oi1) cs;
                            int i = c1491Oi12.W;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                c1491Oi12.W = i - Integer.MIN_VALUE;
                                c1491Oi1 = c1491Oi12;
                                obj = c1491Oi1.U;
                                enumC7579tT = EnumC7579tT.N;
                                r2 = c1491Oi1.W;
                                if (r2 != 0) {
                                    LX2.c(obj);
                                    if (!(!((AtomicBoolean) this.e.O).get())) {
                                        throw new IllegalStateException("StorageConnection has already been disposed.".toString());
                                    }
                                    c = this.b.c();
                                    if (c == null) {
                                        throw new IllegalStateException("must have a parent path".toString());
                                    }
                                    AbstractC8108va0 abstractC8108va0 = this.a;
                                    abstractC8108va0.getClass();
                                    C3886ei c3886ei = new C3886ei();
                                    for (C5173jq1 c5173jq13 = c; c5173jq13 != null && !abstractC8108va0.d(c5173jq13); c5173jq13 = c5173jq13.c()) {
                                        c3886ei.f(c5173jq13);
                                    }
                                    Iterator<E> it = c3886ei.iterator();
                                    while (it.hasNext()) {
                                        abstractC8108va0.b((C5173jq1) it.next());
                                    }
                                    c1491Oi1.Q = this;
                                    c1491Oi1.R = c4587hV;
                                    c1491Oi1.S = c;
                                    C4625he1 c4625he1 = this.f;
                                    c1491Oi1.T = c4625he1;
                                    c1491Oi1.W = 1;
                                    if (c4625he1.d(c1491Oi1, null) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c1595Pi1 = this;
                                    interfaceC0959Jf0 = c4587hV;
                                    interfaceC3872ee1 = c4625he1;
                                } else {
                                    if (r2 != 1) {
                                        if (r2 != 2) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        yg = (YG) c1491Oi1.T;
                                        c5173jq12 = c1491Oi1.S;
                                        interfaceC3872ee12 = (InterfaceC3872ee1) c1491Oi1.R;
                                        c1595Pi12 = c1491Oi1.Q;
                                        try {
                                            LX2.c(obj);
                                            try {
                                                yg.close();
                                                th = null;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                            if (th == null) {
                                                throw th;
                                            }
                                            if (c1595Pi12.a.d(c5173jq12)) {
                                                c1595Pi12.a.a(c5173jq12, c1595Pi12.b);
                                            }
                                            ((C4625he1) interfaceC3872ee12).f(null);
                                            return C0589Fq2.a;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            try {
                                                yg.close();
                                            } catch (Throwable th4) {
                                                AbstractC4817iP2.c(th, th4);
                                            }
                                            throw th;
                                        }
                                    }
                                    InterfaceC3872ee1 interfaceC3872ee13 = (InterfaceC3872ee1) c1491Oi1.T;
                                    c = c1491Oi1.S;
                                    InterfaceC0959Jf0 interfaceC0959Jf02 = (InterfaceC0959Jf0) c1491Oi1.R;
                                    c1595Pi1 = c1491Oi1.Q;
                                    LX2.c(obj);
                                    interfaceC3872ee1 = interfaceC3872ee13;
                                    interfaceC0959Jf0 = interfaceC0959Jf02;
                                }
                                StringBuilder sb = new StringBuilder();
                                C5173jq1 c5173jq14 = c1595Pi1.b;
                                AbstractC8108va0 abstractC8108va02 = c1595Pi1.a;
                                sb.append(c5173jq14.b());
                                sb.append(".tmp");
                                c5173jq1 = c.e(sb.toString());
                                abstractC8108va02.c(c5173jq1);
                                c1076Ki1 = new C1076Ki1((MA0) abstractC8108va02, c5173jq1);
                                c1491Oi1.Q = c1595Pi1;
                                c1491Oi1.R = interfaceC3872ee1;
                                c1491Oi1.S = c5173jq1;
                                c1491Oi1.T = c1076Ki1;
                                c1491Oi1.W = 2;
                                if (interfaceC0959Jf0.j(c1076Ki1, c1491Oi1) != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c5173jq12 = c5173jq1;
                                yg = c1076Ki1;
                                c1595Pi12 = c1595Pi1;
                                interfaceC3872ee12 = interfaceC3872ee1;
                                yg.close();
                                th = null;
                                if (th == null) {
                                }
                            }
                        }
                        c1491Oi1.Q = c1595Pi1;
                        c1491Oi1.R = interfaceC3872ee1;
                        c1491Oi1.S = c5173jq1;
                        c1491Oi1.T = c1076Ki1;
                        c1491Oi1.W = 2;
                        if (interfaceC0959Jf0.j(c1076Ki1, c1491Oi1) != enumC7579tT) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        yg = c1076Ki1;
                        yg.close();
                        throw th;
                    }
                    abstractC8108va02.c(c5173jq1);
                    c1076Ki1 = new C1076Ki1((MA0) abstractC8108va02, c5173jq1);
                } catch (IOException e) {
                    e = e;
                    if (c1595Pi1.a.d(c5173jq1)) {
                        try {
                            c1595Pi1.a.c(c5173jq1);
                        } catch (IOException unused) {
                        }
                    }
                    throw e;
                }
                if (r2 != 0) {
                }
                StringBuilder sb2 = new StringBuilder();
                C5173jq1 c5173jq142 = c1595Pi1.b;
                AbstractC8108va0 abstractC8108va022 = c1595Pi1.a;
                sb2.append(c5173jq142.b());
                sb2.append(".tmp");
                c5173jq1 = c.e(sb2.toString());
            } catch (Throwable th6) {
                th = th6;
                ((C4625he1) obj).f(null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            c1595Pi1 = c1491Oi1;
            c5173jq1 = enumC7579tT;
        } catch (Throwable th7) {
            th = th7;
            obj = r2;
            ((C4625he1) obj).f(null);
            throw th;
        }
        c1491Oi1 = new C1491Oi1(this, cs);
        obj = c1491Oi1.U;
        enumC7579tT = EnumC7579tT.N;
        r2 = c1491Oi1.W;
    }

    @Override // defpackage.YG
    public final void close() {
        ((AtomicBoolean) this.e.O).set(true);
        this.d.a();
    }
}
