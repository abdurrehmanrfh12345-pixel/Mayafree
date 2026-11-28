package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Up0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2142Up0 implements E72 {
    public final InterfaceC7329sT N;
    public final InterfaceC7206ry2 O;
    public final InterfaceC0543Ff0 P;
    public final InterfaceC0543Ff0 Q;
    public final InterfaceC0543Ff0 R;
    public final InterfaceC0439Ef0 S;
    public final long T;
    public final InterfaceC0543Ff0 U;
    public final C4625he1 V;
    public final AtomicInteger W;
    public volatile TE1 X;
    public volatile boolean Y;
    public volatile long Z;
    public volatile String a0;

    public C2142Up0(InterfaceC7329sT interfaceC7329sT, InterfaceC7206ry2 interfaceC7206ry2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, C4230g41 c4230g41, int i) {
        P31 p31 = P31.U;
        C1518Op0 c1518Op0 = C1518Op0.V;
        InterfaceC0543Ff0 interfaceC0543Ff03 = (i & 128) != 0 ? C7652tl0.j0 : c4230g41;
        this.N = interfaceC7329sT;
        this.O = interfaceC7206ry2;
        this.P = interfaceC0543Ff0;
        this.Q = p31;
        this.R = interfaceC0543Ff02;
        this.S = c1518Op0;
        this.T = 1500L;
        this.U = interfaceC0543Ff03;
        this.V = SN2.a();
        this.W = new AtomicInteger();
        this.a0 = "";
    }

    public final String a() {
        return ((Number) this.S.a()).longValue() < this.Z ? this.a0 : "";
    }

    @Override // defpackage.E72
    public final void b() {
        if (this.Y) {
            return;
        }
        KX2.d(this.N, AbstractC7349sY.b, 0, new C2038Tp0(this, null), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, QG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0141 -> B:11:0x0146). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, CS cs, String str, String str2) {
        C1622Pp0 c1622Pp0;
        C2142Up0 c2142Up0;
        int i2;
        int i3;
        String str3;
        C1622Pp0 c1622Pp02;
        C2142Up0 c2142Up02;
        int i4;
        String str4;
        TE1 te1;
        Throwable th;
        C2142Up0 c2142Up03;
        String str5;
        QG1 qg1;
        int i5;
        String str6;
        int i6;
        if (cs instanceof C1622Pp0) {
            c1622Pp0 = (C1622Pp0) cs;
            int i7 = c1622Pp0.Y;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c1622Pp0.Y = i7 - Integer.MIN_VALUE;
                c2142Up0 = this;
                Object obj = c1622Pp0.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c1622Pp0.Y;
                TE1 te12 = null;
                int i8 = 2;
                int i9 = 1;
                if (i2 != 0) {
                    LX2.c(obj);
                    i3 = i;
                    str3 = str2;
                    c1622Pp02 = c1622Pp0;
                    c2142Up02 = c2142Up0;
                    i4 = 0;
                    str4 = str;
                    if (i4 < i8) {
                    }
                } else if (i2 == 1) {
                    i6 = c1622Pp0.V;
                    i5 = c1622Pp0.U;
                    qg1 = c1622Pp0.T;
                    str5 = c1622Pp0.S;
                    String str7 = c1622Pp0.R;
                    c2142Up02 = c1622Pp0.Q;
                    try {
                        LX2.c(obj);
                        str6 = str7;
                        c2142Up03 = c2142Up02;
                        C1548Ow2 c1548Ow2 = (C1548Ow2) obj;
                        c2142Up03.X = te12;
                        if (c2142Up03.W.get() != i5) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        te1 = null;
                        c2142Up02.X = te1;
                        throw th;
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i6 = c1622Pp0.V;
                    int i10 = c1622Pp0.U;
                    String str8 = c1622Pp0.S;
                    String str9 = c1622Pp0.R;
                    C2142Up0 c2142Up04 = c1622Pp0.Q;
                    LX2.c(obj);
                    int i11 = 1;
                    i3 = i10;
                    c2142Up02 = c2142Up04;
                    c1622Pp02 = c1622Pp0;
                    str4 = str9;
                    str5 = str8;
                    i4 = i6 + 1;
                    i9 = i11;
                    str3 = str5;
                    te12 = null;
                    if (i4 < i8) {
                        ?? obj2 = new Object();
                        long longValue = ((Number) c2142Up02.S.a()).longValue();
                        try {
                            LV lv = AbstractC7349sY.b;
                            C1830Rp0 c1830Rp0 = new C1830Rp0(c2142Up02, str4, i3, obj2, longValue, str3, null);
                            c1622Pp02.Q = c2142Up02;
                            c1622Pp02.R = str4;
                            c1622Pp02.S = str3;
                            c1622Pp02.T = obj2;
                            c1622Pp02.U = i3;
                            c1622Pp02.V = i4;
                            c1622Pp02.Y = i9;
                            Object h = KX2.h(lv, c1830Rp0, c1622Pp02);
                            if (h == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c2142Up03 = c2142Up02;
                            C1622Pp0 c1622Pp03 = c1622Pp02;
                            i5 = i3;
                            obj = h;
                            str6 = str4;
                            c1622Pp0 = c1622Pp03;
                            str5 = str3;
                            i6 = i4;
                            qg1 = obj2;
                            try {
                                C1548Ow2 c1548Ow22 = (C1548Ow2) obj;
                                c2142Up03.X = te12;
                                if (c2142Up03.W.get() != i5) {
                                    return C4115fc1.a;
                                }
                                if (c2142Up03.Y) {
                                    return new C4366gc1("closed");
                                }
                                C4115fc1 c4115fc1 = C4115fc1.c;
                                if (c1548Ow22 == null) {
                                    return qg1.N ? c4115fc1 : C4115fc1.b;
                                }
                                InterfaceC0543Ff0 interfaceC0543Ff0 = c2142Up03.Q;
                                String name = c2142Up03.O.getName();
                                int i12 = c1548Ow22.a;
                                boolean z = qg1.N;
                                String p0 = AbstractC1564Pa2.p0(120, c1548Ow22.b);
                                EnumC7579tT enumC7579tT2 = enumC7579tT;
                                StringBuilder g = AbstractC8232w42.g("VOICE ", name, " fault=");
                                g.append(AbstractC2628Zg2.y(i12));
                                g.append(" started=");
                                g.append(z);
                                g.append(" ");
                                g.append(p0);
                                interfaceC0543Ff0.l(g.toString());
                                if (qg1.N) {
                                    return c4115fc1;
                                }
                                int i13 = c1548Ow22.a;
                                if (i13 != 3 || i6 != 0) {
                                    boolean z2 = true;
                                    if (c1548Ow22.c > 0) {
                                        String str10 = AbstractC2628Zg2.y(i13) + ": " + AbstractC1564Pa2.p0(80, c1548Ow22.b);
                                        if (c2142Up03.a().length() != 0 && AbstractC2396Xa2.u(c2142Up03.a0, AbstractC2628Zg2.r(c1548Ow22.a), false)) {
                                            z2 = false;
                                        }
                                        c2142Up03.Z = ((Number) c2142Up03.S.a()).longValue() + c1548Ow22.c;
                                        c2142Up03.a0 = str10;
                                        if (z2) {
                                            InterfaceC0543Ff0 interfaceC0543Ff02 = c2142Up03.Q;
                                            StringBuilder n = AbstractC8195vw.n("VOICE ", c2142Up03.O.getName(), " standing down for ", c1548Ow22.c / 1000);
                                            n.append("s: ");
                                            n.append(str10);
                                            interfaceC0543Ff02.l(n.toString());
                                            try {
                                                c2142Up03.R.l(c1548Ow22);
                                            } catch (Throwable unused) {
                                            }
                                        }
                                    }
                                    int i14 = c1548Ow22.a;
                                    return new C4366gc1(AbstractC2628Zg2.y(i14) + ": " + AbstractC1564Pa2.p0(80, c1548Ow22.b));
                                }
                                long j = c2142Up03.T;
                                c1622Pp0.Q = c2142Up03;
                                c1622Pp0.R = str6;
                                c1622Pp0.S = str5;
                                c1622Pp0.T = null;
                                c1622Pp0.U = i5;
                                c1622Pp0.V = i6;
                                i8 = 2;
                                c1622Pp0.Y = 2;
                                enumC7579tT = enumC7579tT2;
                                if (AbstractC4040fJ2.d(j, c1622Pp0) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                i3 = i5;
                                c2142Up02 = c2142Up03;
                                c1622Pp02 = c1622Pp0;
                                str4 = str6;
                                i11 = 1;
                                i4 = i6 + 1;
                                i9 = i11;
                                str3 = str5;
                                te12 = null;
                                if (i4 < i8) {
                                    return new C4366gc1("gave up");
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                c2142Up02 = c2142Up03;
                                te1 = null;
                                c2142Up02.X = te1;
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            te1 = null;
                            c2142Up02.X = te1;
                            throw th;
                        }
                    }
                }
            }
        }
        c2142Up0 = this;
        c1622Pp0 = new C1622Pp0(c2142Up0, cs);
        Object obj3 = c1622Pp0.W;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        i2 = c1622Pp0.Y;
        TE1 te122 = null;
        int i82 = 2;
        int i92 = 1;
        if (i2 != 0) {
        }
    }

    @Override // defpackage.E72
    public final void close() {
        this.Y = true;
        TE1 te1 = this.X;
        if (te1 != null) {
            te1.d();
        }
    }

    @Override // defpackage.E72
    public final void g() {
        this.W.incrementAndGet();
        TE1 te1 = this.X;
        if (te1 != null) {
            te1.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0115 A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:12:0x003d, B:13:0x013e, B:16:0x010f, B:18:0x0115, B:20:0x011d, B:23:0x0128, B:30:0x0148), top: B:11:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0148 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #1 {all -> 0x0042, blocks: (B:12:0x003d, B:13:0x013e, B:16:0x010f, B:18:0x0115, B:20:0x011d, B:23:0x0128, B:30:0x0148), top: B:11:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:42:0x0074, B:44:0x0078, B:45:0x0085, B:49:0x0093, B:50:0x009a, B:52:0x00a8, B:53:0x00b7, B:55:0x00be, B:56:0x0104, B:59:0x00b3), top: B:41:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:42:0x0074, B:44:0x0078, B:45:0x0085, B:49:0x0093, B:50:0x009a, B:52:0x00a8, B:53:0x00b7, B:55:0x00be, B:56:0x0104, B:59:0x00b3), top: B:41:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x013b -> B:13:0x013e). Please report as a decompilation issue!!! */
    @Override // defpackage.E72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, CS cs) {
        C1934Sp0 c1934Sp0;
        int i;
        String str2;
        InterfaceC3872ee1 interfaceC3872ee1;
        C2142Up0 c2142Up0;
        InterfaceC3872ee1 interfaceC3872ee12;
        int i2;
        String str3;
        C2142Up0 c2142Up02;
        int i3;
        int i4;
        Iterator it;
        try {
            if (cs instanceof C1934Sp0) {
                c1934Sp0 = (C1934Sp0) cs;
                int i5 = c1934Sp0.Y;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    c1934Sp0.Y = i5 - Integer.MIN_VALUE;
                    Object obj = c1934Sp0.W;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c1934Sp0.Y;
                    AbstractC4617hc1 abstractC4617hc1 = C4115fc1.c;
                    C4115fc1 c4115fc1 = C4115fc1.a;
                    if (i != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he1 = this.V;
                        c1934Sp0.Q = this;
                        str2 = str;
                        c1934Sp0.R = str2;
                        c1934Sp0.S = c4625he1;
                        c1934Sp0.Y = 1;
                        if (c4625he1.d(c1934Sp0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                        c2142Up0 = this;
                    } else if (i == 1) {
                        InterfaceC3872ee1 interfaceC3872ee13 = c1934Sp0.S;
                        String str4 = c1934Sp0.R;
                        c2142Up0 = c1934Sp0.Q;
                        LX2.c(obj);
                        interfaceC3872ee1 = interfaceC3872ee13;
                        str2 = str4;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i3 = c1934Sp0.V;
                        i4 = c1934Sp0.U;
                        it = c1934Sp0.T;
                        interfaceC3872ee12 = c1934Sp0.S;
                        str3 = c1934Sp0.R;
                        c2142Up02 = c1934Sp0.Q;
                        try {
                            LX2.c(obj);
                            AbstractC4617hc1 abstractC4617hc12 = (AbstractC4617hc1) obj;
                            if (!TX2.b(abstractC4617hc12, abstractC4617hc1)) {
                                i4 = 1;
                                if (it.hasNext()) {
                                    String str5 = (String) it.next();
                                    if (i4 == 0 || c2142Up02.W.get() == i3) {
                                        c1934Sp0.Q = c2142Up02;
                                        c1934Sp0.R = str3;
                                        c1934Sp0.S = interfaceC3872ee12;
                                        c1934Sp0.T = it;
                                        c1934Sp0.U = i4;
                                        c1934Sp0.V = i3;
                                        c1934Sp0.Y = 2;
                                        obj = c2142Up02.c(i3, c1934Sp0, str5, str3);
                                        if (obj == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        AbstractC4617hc1 abstractC4617hc122 = (AbstractC4617hc1) obj;
                                        if (!TX2.b(abstractC4617hc122, abstractC4617hc1)) {
                                            if (TX2.b(abstractC4617hc122, c4115fc1) || i4 == 0) {
                                                abstractC4617hc1 = abstractC4617hc122;
                                            }
                                        }
                                    } else {
                                        abstractC4617hc1 = c4115fc1;
                                    }
                                }
                                interfaceC3872ee1 = interfaceC3872ee12;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return abstractC4617hc1;
                            }
                        } catch (Throwable th) {
                            th = th;
                            ((C4625he1) interfaceC3872ee12).f(null);
                            throw th;
                        }
                    }
                    if (c2142Up0.Y) {
                        String a = c2142Up0.a();
                        if (a.length() <= 0) {
                            a = null;
                        }
                        if (a != null) {
                            abstractC4617hc1 = new C4366gc1(a);
                        } else {
                            int i6 = c2142Up0.W.get();
                            List e = c2142Up0.O.c() > 0 ? ZZ2.e(c2142Up0.O.c(), str2) : Collections.singletonList(str2);
                            if (e.size() > 1) {
                                i2 = i6;
                                c2142Up0.Q.l("VOICE " + c2142Up0.O.getName() + " long line chars=" + str2.length() + " in " + e.size() + " requests first=" + ((String) e.get(0)).length());
                            } else {
                                i2 = i6;
                            }
                            Iterator it2 = e.iterator();
                            str3 = str2;
                            c2142Up02 = c2142Up0;
                            i3 = i2;
                            i4 = 0;
                            interfaceC3872ee12 = interfaceC3872ee1;
                            it = it2;
                            if (it.hasNext()) {
                            }
                            interfaceC3872ee1 = interfaceC3872ee12;
                        }
                    } else {
                        abstractC4617hc1 = new C4366gc1("closed");
                    }
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return abstractC4617hc1;
                }
            }
            if (c2142Up0.Y) {
            }
            ((C4625he1) interfaceC3872ee1).f(null);
            return abstractC4617hc1;
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee12 = interfaceC3872ee1;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
        c1934Sp0 = new C1934Sp0(this, cs);
        Object obj2 = c1934Sp0.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1934Sp0.Y;
        AbstractC4617hc1 abstractC4617hc13 = C4115fc1.c;
        C4115fc1 c4115fc12 = C4115fc1.a;
        if (i != 0) {
        }
    }
}
