package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class U22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1974Sz0 R;
    public LinkedHashSet S;
    public Iterator T;
    public C0263Cn0 U;
    public long V;
    public int W;
    public int X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ List a0;
    public final /* synthetic */ C2723a32 b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ boolean d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U22(List list, C2723a32 c2723a32, String str, boolean z, CS cs) {
        super(2, cs);
        this.a0 = list;
        this.b0 = c2723a32;
        this.c0 = str;
        this.d0 = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((U22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        U22 u22 = new U22(this.a0, this.b0, this.c0, this.d0, cs);
        u22.Z = obj;
        return u22;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:56|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|(1:74)(1:78)|(1:76)(11:77|9|10|11|12|13|(0)|16|(0)(0)|19|(10:21|(1:23)(1:47)|24|(1:26)(1:46)|27|(4:33|34|35|(1:37))|40|(1:42)|43|44)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0152, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0156, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0157, code lost:
    
        r29 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x015a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x015b, code lost:
    
        r29 = r2;
        r24 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0150, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014d, code lost:
    
        r2 = r29;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0261 A[Catch: all -> 0x0264, TRY_LEAVE, TryCatch #1 {all -> 0x0264, blocks: (B:108:0x025d, B:110:0x0261), top: B:107:0x025d }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x017c A[Catch: all -> 0x018f, CancellationException -> 0x0197, TRY_LEAVE, TryCatch #19 {CancellationException -> 0x0197, all -> 0x018f, blocks: (B:13:0x0167, B:16:0x016c, B:18:0x0172, B:148:0x017c), top: B:12:0x0167 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0172 A[Catch: all -> 0x018f, CancellationException -> 0x0197, TryCatch #19 {CancellationException -> 0x0197, all -> 0x018f, blocks: (B:13:0x0167, B:16:0x016c, B:18:0x0172, B:148:0x017c), top: B:12:0x0167 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0112 A[Catch: all -> 0x0150, TryCatch #9 {all -> 0x0150, blocks: (B:72:0x0107, B:74:0x0112, B:78:0x0115), top: B:71:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0138 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0115 A[Catch: all -> 0x0150, TRY_LEAVE, TryCatch #9 {all -> 0x0150, blocks: (B:72:0x0107, B:74:0x0112, B:78:0x0115), top: B:71:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0139 -> B:9:0x013b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0165 -> B:11:0x013d). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1974Sz0 interfaceC1974Sz0;
        LinkedHashSet linkedHashSet;
        String str;
        String str2;
        int i;
        int i2;
        InterfaceC7329sT interfaceC7329sT;
        Iterator it;
        long j;
        String str3;
        String str4;
        int i3;
        int i4;
        LinkedHashSet linkedHashSet2;
        InterfaceC1974Sz0 interfaceC1974Sz02;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        Iterator it2;
        C0263Cn0 c0263Cn0;
        long j2;
        InterfaceC7329sT interfaceC7329sT2;
        Throwable th;
        Object rk1;
        Object h;
        long j3;
        C0263Cn0 c0263Cn02;
        InterfaceC1974Sz0 interfaceC1974Sz03;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i5 = this.Y;
        String str5 = "";
        String str6 = " stopped=";
        if (i5 == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT3 = (InterfaceC7329sT) this.Z;
            interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC7329sT3.i().P(C1779Rc1.S);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            linkedHashSet = new LinkedHashSet();
            try {
                interfaceC7329sT = interfaceC7329sT3;
                it = this.a0.iterator();
                j = elapsedRealtime;
                i = 0;
                i2 = 0;
                if (it.hasNext()) {
                }
            } catch (CancellationException e) {
                e = e;
                str = "";
                str2 = " stopped=";
                i2 = 0;
                throw e;
            } catch (Throwable th2) {
                th = th2;
                str = "";
                str2 = " stopped=";
                i = 0;
                i2 = 0;
                Z12 z12 = new Z12(this.c0, i2, SK.q0(linkedHashSet), i != 0);
                File file = W5.a;
                AbstractC8452wx2.k(AbstractC5894mj.p(i2, linkedHashSet.size(), "HOME pattern end switched=", " failed=", str2), i != 0);
                if (this.b0.F != interfaceC1974Sz0) {
                    interfaceC0543Ff0 = this.b0.H;
                    if (interfaceC0543Ff0 != null) {
                    }
                }
                if (!TX2.b(this.b0.G, this.c0)) {
                }
            }
        } else if (i5 == 1) {
            i = this.X;
            i2 = this.W;
            j3 = this.V;
            c0263Cn02 = this.U;
            it = this.T;
            linkedHashSet = this.S;
            interfaceC1974Sz0 = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.Z;
            try {
                LX2.c(obj);
                interfaceC7329sT2 = interfaceC7329sT;
                it2 = it;
                InterfaceC1974Sz0 interfaceC1974Sz04 = interfaceC1974Sz0;
                c0263Cn0 = c0263Cn02;
                long j4 = j3;
                i4 = i;
                i3 = i2;
                linkedHashSet2 = linkedHashSet;
                interfaceC1974Sz02 = interfaceC1974Sz04;
                j2 = j4;
                C2723a32 c2723a32 = this.b0;
                str4 = str5;
                String str7 = c0263Cn0.b;
                str3 = str6;
                String str8 = c0263Cn0.c;
                this.Z = interfaceC7329sT2;
                this.R = interfaceC1974Sz02;
                this.S = linkedHashSet2;
                this.T = it2;
                this.U = c0263Cn0;
                this.V = j2;
                this.W = i3;
                this.X = i4;
                InterfaceC7329sT interfaceC7329sT4 = interfaceC7329sT2;
                this.Y = 2;
                c2723a32.getClass();
                C1727Qp1 R = C2723a32.R(str7);
                if (R == null) {
                }
                if (h == enumC7579tT) {
                }
            } catch (CancellationException e2) {
                e = e2;
                str = str5;
                str2 = str6;
                throw e;
            } catch (Throwable th3) {
                th = th3;
                str = str5;
                str2 = str6;
                Z12 z122 = new Z12(this.c0, i2, SK.q0(linkedHashSet), i != 0);
                File file2 = W5.a;
                AbstractC8452wx2.k(AbstractC5894mj.p(i2, linkedHashSet.size(), "HOME pattern end switched=", " failed=", str2), i != 0);
                if (this.b0.F != interfaceC1974Sz0) {
                }
                if (!TX2.b(this.b0.G, this.c0)) {
                }
            }
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = this.X;
            i3 = this.W;
            j2 = this.V;
            c0263Cn0 = this.U;
            it2 = this.T;
            linkedHashSet2 = this.S;
            interfaceC1974Sz02 = this.R;
            InterfaceC7329sT interfaceC7329sT5 = (InterfaceC7329sT) this.Z;
            try {
                LX2.c(obj);
                h = obj;
                str4 = "";
                str3 = " stopped=";
                interfaceC7329sT2 = interfaceC7329sT5;
            } catch (Throwable th4) {
                th = th4;
                str4 = "";
                str3 = " stopped=";
                interfaceC7329sT2 = interfaceC7329sT5;
                try {
                    rk1 = new RK1(th);
                    Iterator it3 = it2;
                    interfaceC7329sT = interfaceC7329sT2;
                    interfaceC1974Sz03 = interfaceC1974Sz02;
                    i = i4;
                    linkedHashSet = linkedHashSet2;
                    i2 = i3;
                    j = j2;
                    it = it3;
                    if (rk1 instanceof RK1) {
                    }
                    if (((T12) rk1) instanceof S12) {
                    }
                    if (it.hasNext()) {
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    interfaceC1974Sz0 = interfaceC1974Sz02;
                    linkedHashSet = linkedHashSet2;
                    i2 = i3;
                    str = str4;
                    str2 = str3;
                    try {
                        throw e;
                    } catch (Throwable th5) {
                        th = th5;
                        i = 1;
                        Z12 z1222 = new Z12(this.c0, i2, SK.q0(linkedHashSet), i != 0);
                        File file22 = W5.a;
                        AbstractC8452wx2.k(AbstractC5894mj.p(i2, linkedHashSet.size(), "HOME pattern end switched=", " failed=", str2), i != 0);
                        if (this.b0.F != interfaceC1974Sz0 && (this.d0 || (!linkedHashSet.isEmpty()))) {
                            try {
                                interfaceC0543Ff0 = this.b0.H;
                                if (interfaceC0543Ff0 != null) {
                                    interfaceC0543Ff0.l(z1222);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        if (!TX2.b(this.b0.G, this.c0)) {
                            throw th;
                        }
                        this.b0.G = str;
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    interfaceC1974Sz0 = interfaceC1974Sz02;
                    linkedHashSet = linkedHashSet2;
                    i = i4;
                    i2 = i3;
                    str = str4;
                    str2 = str3;
                    Z12 z12222 = new Z12(this.c0, i2, SK.q0(linkedHashSet), i != 0);
                    File file222 = W5.a;
                    AbstractC8452wx2.k(AbstractC5894mj.p(i2, linkedHashSet.size(), "HOME pattern end switched=", " failed=", str2), i != 0);
                    if (this.b0.F != interfaceC1974Sz0) {
                    }
                    if (!TX2.b(this.b0.G, this.c0)) {
                    }
                }
            }
            try {
                try {
                } catch (Throwable th7) {
                    th = th7;
                    rk1 = new RK1(th);
                    Iterator it32 = it2;
                    interfaceC7329sT = interfaceC7329sT2;
                    interfaceC1974Sz03 = interfaceC1974Sz02;
                    i = i4;
                    linkedHashSet = linkedHashSet2;
                    i2 = i3;
                    j = j2;
                    it = it32;
                    if (rk1 instanceof RK1) {
                    }
                    if (((T12) rk1) instanceof S12) {
                    }
                    if (it.hasNext()) {
                    }
                }
                rk1 = (T12) h;
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                if (((T12) rk1) instanceof S12) {
                    linkedHashSet.add(this.b0.A(c0263Cn0.b));
                    interfaceC1974Sz0 = interfaceC1974Sz03;
                    str5 = str4;
                    str6 = str3;
                } else {
                    i2++;
                    interfaceC1974Sz0 = interfaceC1974Sz03;
                    str5 = str4;
                    str6 = str3;
                }
                if (it.hasNext()) {
                    try {
                        c0263Cn02 = (C0263Cn0) it.next();
                        EnumC7579tT enumC7579tT2 = enumC7579tT;
                        long elapsedRealtime2 = (c0263Cn02.a + j) - SystemClock.elapsedRealtime();
                        if (elapsedRealtime2 > 0) {
                            this.Z = interfaceC7329sT;
                            this.R = interfaceC1974Sz0;
                            this.S = linkedHashSet;
                            this.T = it;
                            this.U = c0263Cn02;
                            this.V = j;
                            this.W = i2;
                            this.X = i;
                            long j5 = j;
                            this.Y = 1;
                            enumC7579tT = enumC7579tT2;
                            if (AbstractC4040fJ2.d(elapsedRealtime2, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            try {
                                j3 = j5;
                                C2723a32 c2723a322 = this.b0;
                                str4 = str5;
                                String str72 = c0263Cn0.b;
                                str3 = str6;
                                String str82 = c0263Cn0.c;
                                this.Z = interfaceC7329sT2;
                                this.R = interfaceC1974Sz02;
                                this.S = linkedHashSet2;
                                this.T = it2;
                                this.U = c0263Cn0;
                                this.V = j2;
                                this.W = i3;
                                this.X = i4;
                                InterfaceC7329sT interfaceC7329sT42 = interfaceC7329sT2;
                                this.Y = 2;
                                c2723a322.getClass();
                                C1727Qp1 R2 = C2723a32.R(str72);
                                h = R2 == null ? P12.a : KX2.h(AbstractC7349sY.b, new C6475p22(c2723a322, (String) R2.N, str82, ((Number) R2.O).intValue(), null), this);
                                if (h == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                interfaceC7329sT2 = interfaceC7329sT42;
                                rk1 = (T12) h;
                                Iterator it322 = it2;
                                interfaceC7329sT = interfaceC7329sT2;
                                interfaceC1974Sz03 = interfaceC1974Sz02;
                                i = i4;
                                linkedHashSet = linkedHashSet2;
                                i2 = i3;
                                j = j2;
                                it = it322;
                                if (rk1 instanceof RK1) {
                                }
                                if (((T12) rk1) instanceof S12) {
                                }
                                if (it.hasNext()) {
                                    String str9 = str5;
                                    String str10 = str6;
                                    Z12 z123 = new Z12(this.c0, i2, SK.q0(linkedHashSet), i != 0);
                                    File file3 = W5.a;
                                    AbstractC8452wx2.k(AbstractC5894mj.p(i2, linkedHashSet.size(), "HOME pattern end switched=", " failed=", str10), i != 0);
                                    if (this.b0.F != interfaceC1974Sz0 && (this.d0 || (!linkedHashSet.isEmpty()))) {
                                        try {
                                            InterfaceC0543Ff0 interfaceC0543Ff02 = this.b0.H;
                                            if (interfaceC0543Ff02 != null) {
                                                interfaceC0543Ff02.l(z123);
                                            }
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (TX2.b(this.b0.G, this.c0)) {
                                        this.b0.G = str9;
                                    }
                                    return C0589Fq2.a;
                                }
                            } catch (CancellationException e4) {
                                e = e4;
                                str4 = str5;
                                str3 = str6;
                                interfaceC1974Sz0 = interfaceC1974Sz02;
                                linkedHashSet = linkedHashSet2;
                                i2 = i3;
                                str = str4;
                                str2 = str3;
                                throw e;
                            } catch (Throwable th8) {
                                th = th8;
                                str4 = str5;
                                str3 = str6;
                                interfaceC1974Sz0 = interfaceC1974Sz02;
                                linkedHashSet = linkedHashSet2;
                                i = i4;
                                i2 = i3;
                                str = str4;
                                str2 = str3;
                                Z12 z122222 = new Z12(this.c0, i2, SK.q0(linkedHashSet), i != 0);
                                File file2222 = W5.a;
                                AbstractC8452wx2.k(AbstractC5894mj.p(i2, linkedHashSet.size(), "HOME pattern end switched=", " failed=", str2), i != 0);
                                if (this.b0.F != interfaceC1974Sz0) {
                                }
                                if (!TX2.b(this.b0.G, this.c0)) {
                                }
                            }
                            interfaceC7329sT2 = interfaceC7329sT;
                            it2 = it;
                            InterfaceC1974Sz0 interfaceC1974Sz042 = interfaceC1974Sz0;
                            c0263Cn0 = c0263Cn02;
                            long j42 = j3;
                            i4 = i;
                            i3 = i2;
                            linkedHashSet2 = linkedHashSet;
                            interfaceC1974Sz02 = interfaceC1974Sz042;
                            j2 = j42;
                        } else {
                            long j6 = j;
                            enumC7579tT = enumC7579tT2;
                            i4 = i;
                            i3 = i2;
                            linkedHashSet2 = linkedHashSet;
                            interfaceC1974Sz02 = interfaceC1974Sz0;
                            interfaceC7329sT2 = interfaceC7329sT;
                            c0263Cn0 = c0263Cn02;
                            it2 = it;
                            j2 = j6;
                            C2723a32 c2723a3222 = this.b0;
                            str4 = str5;
                            String str722 = c0263Cn0.b;
                            str3 = str6;
                            String str822 = c0263Cn0.c;
                            this.Z = interfaceC7329sT2;
                            this.R = interfaceC1974Sz02;
                            this.S = linkedHashSet2;
                            this.T = it2;
                            this.U = c0263Cn0;
                            this.V = j2;
                            this.W = i3;
                            this.X = i4;
                            InterfaceC7329sT interfaceC7329sT422 = interfaceC7329sT2;
                            this.Y = 2;
                            c2723a3222.getClass();
                            C1727Qp1 R22 = C2723a32.R(str722);
                            if (R22 == null) {
                            }
                            if (h == enumC7579tT) {
                            }
                        }
                    } catch (CancellationException e5) {
                        e = e5;
                        str4 = str5;
                        str3 = str6;
                        str = str4;
                        str2 = str3;
                        throw e;
                    } catch (Throwable th9) {
                        th = th9;
                        str4 = str5;
                        str3 = str6;
                        str = str4;
                        str2 = str3;
                        Z12 z1222222 = new Z12(this.c0, i2, SK.q0(linkedHashSet), i != 0);
                        File file22222 = W5.a;
                        AbstractC8452wx2.k(AbstractC5894mj.p(i2, linkedHashSet.size(), "HOME pattern end switched=", " failed=", str2), i != 0);
                        if (this.b0.F != interfaceC1974Sz0) {
                        }
                        if (!TX2.b(this.b0.G, this.c0)) {
                        }
                    }
                }
            } catch (CancellationException e6) {
                e = e6;
                interfaceC1974Sz0 = interfaceC1974Sz03;
                str = str4;
                str2 = str3;
                throw e;
            } catch (Throwable th10) {
                th = th10;
                interfaceC1974Sz0 = interfaceC1974Sz03;
                str = str4;
                str2 = str3;
                Z12 z12222222 = new Z12(this.c0, i2, SK.q0(linkedHashSet), i != 0);
                File file222222 = W5.a;
                AbstractC8452wx2.k(AbstractC5894mj.p(i2, linkedHashSet.size(), "HOME pattern end switched=", " failed=", str2), i != 0);
                if (this.b0.F != interfaceC1974Sz0) {
                }
                if (!TX2.b(this.b0.G, this.c0)) {
                }
            }
            Iterator it3222 = it2;
            interfaceC7329sT = interfaceC7329sT2;
            interfaceC1974Sz03 = interfaceC1974Sz02;
            i = i4;
            linkedHashSet = linkedHashSet2;
            i2 = i3;
            j = j2;
            it = it3222;
        }
    }
}
