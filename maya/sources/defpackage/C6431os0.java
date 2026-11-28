package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: os0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6431os0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public long S;
    public Object T;
    public Object U;
    public String V;
    public QG1 W;
    public Object X;
    public Object Y;
    public C7680ts0 Z;
    public String a0;
    public Set b0;
    public int c0;
    public int d0;
    public final /* synthetic */ C7680ts0 e0;
    public final /* synthetic */ String f0;
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ Long h0;
    public final /* synthetic */ Set i0;
    public final /* synthetic */ int j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6431os0(C7680ts0 c7680ts0, String str, boolean z, Long l, Set set, int i, CS cs) {
        super(2, cs);
        this.e0 = c7680ts0;
        this.f0 = str;
        this.g0 = z;
        this.h0 = l;
        this.i0 = set;
        this.j0 = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6431os0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6431os0(this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0289 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x036c A[Catch: all -> 0x0343, TryCatch #1 {all -> 0x0343, blocks: (B:15:0x02b9, B:17:0x02d0, B:19:0x02da, B:21:0x02de, B:25:0x02e3, B:26:0x0318, B:28:0x0323, B:31:0x0351, B:32:0x0366, B:34:0x036c, B:36:0x0374, B:39:0x037c, B:41:0x038c, B:44:0x03a5, B:45:0x03b0, B:47:0x03c3, B:48:0x03cc, B:57:0x03e8, B:59:0x045d, B:68:0x02ed, B:70:0x02f8, B:72:0x0300, B:74:0x0306, B:77:0x0309), top: B:14:0x02b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03c3 A[Catch: all -> 0x0343, TryCatch #1 {all -> 0x0343, blocks: (B:15:0x02b9, B:17:0x02d0, B:19:0x02da, B:21:0x02de, B:25:0x02e3, B:26:0x0318, B:28:0x0323, B:31:0x0351, B:32:0x0366, B:34:0x036c, B:36:0x0374, B:39:0x037c, B:41:0x038c, B:44:0x03a5, B:45:0x03b0, B:47:0x03c3, B:48:0x03cc, B:57:0x03e8, B:59:0x045d, B:68:0x02ed, B:70:0x02f8, B:72:0x0300, B:74:0x0306, B:77:0x0309), top: B:14:0x02b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x045d A[Catch: all -> 0x0343, TRY_LEAVE, TryCatch #1 {all -> 0x0343, blocks: (B:15:0x02b9, B:17:0x02d0, B:19:0x02da, B:21:0x02de, B:25:0x02e3, B:26:0x0318, B:28:0x0323, B:31:0x0351, B:32:0x0366, B:34:0x036c, B:36:0x0374, B:39:0x037c, B:41:0x038c, B:44:0x03a5, B:45:0x03b0, B:47:0x03c3, B:48:0x03cc, B:57:0x03e8, B:59:0x045d, B:68:0x02ed, B:70:0x02f8, B:72:0x0300, B:74:0x0306, B:77:0x0309), top: B:14:0x02b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022e  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, UG1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        long nanoTime;
        C7680ts0 c7680ts0;
        Object obj2;
        EnumC7579tT enumC7579tT;
        long j;
        QG1 qg1;
        UG1 ug1;
        String str;
        UG1 ug12;
        long j2;
        long nanoTime2;
        float[] fArr;
        String str2;
        EnumC7579tT enumC7579tT2;
        long j3;
        InterfaceC5592lW interfaceC5592lW;
        Object e;
        QG1 qg12;
        String str3;
        UG1 ug13;
        long j4;
        long j5;
        Object J;
        UG1 ug14;
        UG1 ug15;
        InterfaceC5592lW interfaceC5592lW2;
        float[] fArr2;
        C7680ts0 c7680ts02;
        C4625he1 c4625he1;
        String str4;
        int i;
        Set set;
        Object obj3;
        QG1 qg13;
        UG1 ug16;
        long j6;
        UG1 ug17;
        QG1 qg14;
        UG1 ug18;
        UG1 ug19;
        UG1 ug110;
        Object obj4;
        UG1 ug111;
        UG1 ug112;
        UG1 ug113;
        InterfaceC5592lW interfaceC5592lW3;
        TG1 tg1;
        TG1 tg12;
        int i2;
        long j7;
        Object obj5;
        TG1 tg13;
        long j8;
        QG1 qg15;
        HashMap hashMap;
        Iterator it;
        QG1 qg16;
        Iterator it2;
        double[] dArr;
        String str5;
        Double d;
        int i3;
        double[] dArr2;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        int i4 = this.d0;
        try {
            if (i4 == 0) {
                LX2.c(obj);
                nanoTime = System.nanoTime();
                c7680ts0 = this.e0;
                C4625he1 c4625he12 = c7680ts0.j;
                this.T = c4625he12;
                this.U = c7680ts0;
                this.R = nanoTime;
                this.d0 = 1;
                Object d2 = c4625he12.d(this, null);
                obj2 = c4625he12;
                if (d2 == enumC7579tT3) {
                    return enumC7579tT3;
                }
            } else if (i4 == 1) {
                nanoTime = this.R;
                c7680ts0 = (C7680ts0) this.U;
                Object obj6 = (InterfaceC3872ee1) this.T;
                LX2.c(obj);
                obj2 = obj6;
            } else if (i4 == 2) {
                j4 = this.S;
                j5 = this.R;
                UG1 ug114 = (UG1) this.Y;
                InterfaceC5592lW interfaceC5592lW4 = (InterfaceC5592lW) this.X;
                qg12 = this.W;
                str3 = this.V;
                UG1 ug115 = (UG1) this.U;
                UG1 ug116 = (UG1) this.T;
                LX2.c(obj);
                ug13 = ug115;
                enumC7579tT = enumC7579tT3;
                interfaceC5592lW2 = interfaceC5592lW4;
                ug15 = ug114;
                J = obj;
                ug14 = ug116;
                fArr2 = (float[]) J;
                obj4 = interfaceC5592lW2;
                ug110 = ug15;
                ug19 = ug14;
                nanoTime2 = j4;
                nanoTime = j5;
                ug111 = ug13;
                str2 = str3;
                QG1 qg17 = qg12;
                ug110.N = fArr2;
                if (ug111.N == null) {
                }
                ug18 = ug111;
                qg14 = qg17;
                ug17 = ug19;
                long m = C2566Yr0.m(nanoTime2);
                if (ug18.N == null) {
                }
                this.e0.n();
                j = m;
                qg1 = qg14;
                j2 = nanoTime;
                str = str2;
                ug1 = ug18;
                ug12 = ug17;
                ?? obj7 = new Object();
                obj7.N = -1L;
                c7680ts02 = this.e0;
                c4625he1 = c7680ts02.j;
                str4 = this.f0;
                Set set2 = this.i0;
                i = this.j0;
                this.T = ug12;
                this.U = ug1;
                this.V = str;
                this.W = qg1;
                this.X = obj7;
                this.Y = c4625he1;
                this.Z = c7680ts02;
                this.a0 = str4;
                QG1 qg18 = qg1;
                this.b0 = set2;
                this.R = j2;
                this.S = j;
                this.c0 = i;
                this.d0 = 4;
                UG1 ug117 = ug1;
                if (c4625he1.d(this, null) != enumC7579tT) {
                }
            } else {
                if (i4 == 3) {
                    j4 = this.S;
                    j5 = this.R;
                    UG1 ug118 = (UG1) this.Y;
                    InterfaceC5592lW interfaceC5592lW5 = (InterfaceC5592lW) this.X;
                    qg12 = this.W;
                    str3 = this.V;
                    UG1 ug119 = (UG1) this.U;
                    UG1 ug120 = (UG1) this.T;
                    LX2.c(obj);
                    ug13 = ug119;
                    enumC7579tT = enumC7579tT3;
                    interfaceC5592lW3 = interfaceC5592lW5;
                    ug113 = ug118;
                    e = obj;
                    ug112 = ug120;
                    fArr2 = (float[]) e;
                    obj4 = interfaceC5592lW3;
                    ug110 = ug113;
                    ug19 = ug112;
                    nanoTime2 = j4;
                    nanoTime = j5;
                    ug111 = ug13;
                    str2 = str3;
                    QG1 qg172 = qg12;
                    ug110.N = fArr2;
                    if (ug111.N == null) {
                        C5004jA0 c5004jA0 = (C5004jA0) obj4;
                        if (!c5004jA0.d0()) {
                            qg172.N = true;
                            str2 = "late";
                            c5004jA0.V(new C7495t8(this.e0, C2566Yr0.m(nanoTime2), System.nanoTime()));
                        }
                    }
                    ug18 = ug111;
                    qg14 = qg172;
                    ug17 = ug19;
                    long m2 = C2566Yr0.m(nanoTime2);
                    if (ug18.N == null) {
                        ug17.N = UQ1.KEYWORD;
                    }
                    this.e0.n();
                    j = m2;
                    qg1 = qg14;
                    j2 = nanoTime;
                    str = str2;
                    ug1 = ug18;
                    ug12 = ug17;
                    ?? obj72 = new Object();
                    obj72.N = -1L;
                    c7680ts02 = this.e0;
                    c4625he1 = c7680ts02.j;
                    str4 = this.f0;
                    Set set22 = this.i0;
                    i = this.j0;
                    this.T = ug12;
                    this.U = ug1;
                    this.V = str;
                    this.W = qg1;
                    this.X = obj72;
                    this.Y = c4625he1;
                    this.Z = c7680ts02;
                    this.a0 = str4;
                    QG1 qg182 = qg1;
                    this.b0 = set22;
                    this.R = j2;
                    this.S = j;
                    this.c0 = i;
                    this.d0 = 4;
                    UG1 ug1172 = ug1;
                    if (c4625he1.d(this, null) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    set = set22;
                    obj3 = c4625he1;
                    qg13 = qg182;
                    ug16 = ug1172;
                    j6 = j2;
                    tg1 = obj72;
                    tg12 = tg1;
                    i2 = i;
                    j7 = j;
                    long nanoTime3 = System.nanoTime();
                    Map d3 = c7680ts02.l.d(AbstractC4403gl2.h(str4));
                    tg12.N = C2566Yr0.m(nanoTime3);
                    double[] dArr3 = {Double.NaN, Double.NaN};
                    C0497Et2 c0497Et2 = c7680ts02.m;
                    obj5 = ug16.N;
                    if (obj5 != null) {
                    }
                    tg13 = tg12;
                    j8 = j7;
                    qg15 = qg13;
                    hashMap = null;
                    ArrayList arrayList = new ArrayList(c7680ts02.k.size());
                    it = c7680ts02.k.values().iterator();
                    while (it.hasNext()) {
                    }
                    String str6 = str;
                    double[] dArr4 = dArr3;
                    qg16 = qg15;
                    C2893ak0 c2893ak0 = new C2893ak0(c7680ts02, 4);
                    HashSet hashSet = GC0.a;
                    TG1 tg14 = tg13;
                    WQ1 c = JU2.c(arrayList, (UQ1) ug12.N, dArr4[0], dArr4[1], i2, c7680ts02.t, GC0.c(str4, c7680ts02.l.n.size(), new U9(1, c7680ts02.l, C4921iq.class, "docFreq", "docFreq(Ljava/lang/String;)I", 0, 7), false, c2893ak0), GC0.c(str4, c7680ts02.l.n.size(), new U9(1, c7680ts02.l, C4921iq.class, "docFreq", "docFreq(Ljava/lang/String;)I", 0, 6), true, c2893ak0));
                    if (qg16.N) {
                    }
                    ((C4625he1) obj3).f(null);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.e0.d;
                    long m3 = C2566Yr0.m(j6);
                    long j9 = tg14.N;
                    int i5 = this.e0.s;
                    double d4 = c.e;
                    if (!Double.isNaN(d4)) {
                    }
                    boolean z = c.a;
                    String str7 = c.d.N;
                    int size = c.b.size();
                    int i6 = c.f;
                    StringBuilder f = AbstractC8232w42.f(m3, "MEMSEARCH query ms=", " kw_ms=");
                    f.append(j9);
                    YK1.f(f, " emb_ms=", j8, " qcache=");
                    AbstractC6454oy.h(i5, str6, " n=", " top_z=", f);
                    f.append(r8);
                    f.append(" found=");
                    f.append(z);
                    f.append(" mode=");
                    AbstractC6454oy.h(size, str7, " hits=", " pending=", f);
                    f.append(i6);
                    interfaceC0543Ff0.l(f.toString());
                    return c;
                }
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.c0;
                j = this.S;
                long j10 = this.R;
                set = this.b0;
                str4 = this.a0;
                c7680ts02 = this.Z;
                Object obj8 = (InterfaceC3872ee1) this.Y;
                TG1 tg15 = (TG1) this.X;
                qg13 = this.W;
                str = this.V;
                ug16 = (UG1) this.U;
                ug12 = (UG1) this.T;
                LX2.c(obj);
                j6 = j10;
                obj3 = obj8;
                tg1 = tg15;
                tg12 = tg1;
                i2 = i;
                j7 = j;
                try {
                    long nanoTime32 = System.nanoTime();
                    Map d32 = c7680ts02.l.d(AbstractC4403gl2.h(str4));
                    tg12.N = C2566Yr0.m(nanoTime32);
                    double[] dArr32 = {Double.NaN, Double.NaN};
                    C0497Et2 c0497Et22 = c7680ts02.m;
                    obj5 = ug16.N;
                    if (obj5 != null || c0497Et22 == null) {
                        tg13 = tg12;
                        j8 = j7;
                        qg15 = qg13;
                        hashMap = null;
                    } else {
                        try {
                            C1727Qp1 b = c0497Et22.b((float[]) obj5);
                            long[] jArr = (long[]) b.N;
                            double[] dArr5 = (double[]) b.O;
                            tg13 = tg12;
                            double d5 = 0.0d;
                            int i7 = 0;
                            for (double d6 : dArr5) {
                                if (!Double.isNaN(d6)) {
                                    i7++;
                                    d5 += d6;
                                }
                            }
                            if (i7 == 0) {
                                dArr2 = new double[]{Double.NaN, Double.NaN};
                                j8 = j7;
                                i3 = 2;
                            } else {
                                j8 = j7;
                                double d7 = i7;
                                double d8 = d5 / d7;
                                double d9 = 0.0d;
                                for (double d10 : dArr5) {
                                    if (!Double.isNaN(d10)) {
                                        double d11 = d10 - d8;
                                        d9 = (d11 * d11) + d9;
                                    }
                                }
                                i3 = 2;
                                dArr2 = new double[]{d8, Math.sqrt(d9 / d7)};
                            }
                            hashMap = new HashMap(jArr.length * i3);
                            int length = jArr.length;
                            int i8 = 0;
                            while (i8 < length) {
                                hashMap.put(new Long(jArr[i8]), new Double(dArr5[i8]));
                                i8++;
                                qg13 = qg13;
                                jArr = jArr;
                                dArr5 = dArr5;
                            }
                            qg15 = qg13;
                            dArr32 = dArr2;
                        } catch (Throwable th) {
                            th = th;
                            ((C4625he1) obj3).f(null);
                            throw th;
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(c7680ts02.k.size());
                    it = c7680ts02.k.values().iterator();
                    while (it.hasNext()) {
                        C2670Zr0 c2670Zr0 = (C2670Zr0) it.next();
                        if (set == null || set.contains(c2670Zr0.b)) {
                            QG1 qg19 = qg15;
                            long j11 = c2670Zr0.a;
                            T71 t71 = c2670Zr0.b;
                            int i9 = i2;
                            Set set3 = set;
                            long j12 = c2670Zr0.c;
                            if (hashMap != null) {
                                it2 = it;
                                d = (Double) hashMap.get(new Long(j11));
                                if (d != null) {
                                    str5 = str;
                                    dArr = dArr32;
                                    double doubleValue = d.doubleValue();
                                    Double d12 = (Double) d32.get(new Long(c2670Zr0.a));
                                    arrayList2.add(new C7930us0(j11, t71, j12, doubleValue, d12 == null ? d12.doubleValue() : 0.0d));
                                    qg15 = qg19;
                                    i2 = i9;
                                    set = set3;
                                    it = it2;
                                    str = str5;
                                    dArr32 = dArr;
                                }
                            } else {
                                it2 = it;
                            }
                            str5 = str;
                            dArr = dArr32;
                            d = new Double(Double.NaN);
                            double doubleValue2 = d.doubleValue();
                            Double d122 = (Double) d32.get(new Long(c2670Zr0.a));
                            arrayList2.add(new C7930us0(j11, t71, j12, doubleValue2, d122 == null ? d122.doubleValue() : 0.0d));
                            qg15 = qg19;
                            i2 = i9;
                            set = set3;
                            it = it2;
                            str = str5;
                            dArr32 = dArr;
                        }
                    }
                    String str62 = str;
                    double[] dArr42 = dArr32;
                    qg16 = qg15;
                    C2893ak0 c2893ak02 = new C2893ak0(c7680ts02, 4);
                    HashSet hashSet2 = GC0.a;
                    TG1 tg142 = tg13;
                    WQ1 c2 = JU2.c(arrayList2, (UQ1) ug12.N, dArr42[0], dArr42[1], i2, c7680ts02.t, GC0.c(str4, c7680ts02.l.n.size(), new U9(1, c7680ts02.l, C4921iq.class, "docFreq", "docFreq(Ljava/lang/String;)I", 0, 7), false, c2893ak02), GC0.c(str4, c7680ts02.l.n.size(), new U9(1, c7680ts02.l, C4921iq.class, "docFreq", "docFreq(Ljava/lang/String;)I", 0, 6), true, c2893ak02));
                    if (qg16.N) {
                        c2 = new WQ1(c2.a, c2.b, c2.c, c2.d, c2.e, c2.f, true);
                    }
                    ((C4625he1) obj3).f(null);
                    InterfaceC0543Ff0 interfaceC0543Ff02 = this.e0.d;
                    long m32 = C2566Yr0.m(j6);
                    long j92 = tg142.N;
                    int i52 = this.e0.s;
                    double d42 = c2.e;
                    String format = !Double.isNaN(d42) ? "na" : String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d42)}, 1));
                    boolean z2 = c2.a;
                    String str72 = c2.d.N;
                    int size2 = c2.b.size();
                    int i62 = c2.f;
                    StringBuilder f2 = AbstractC8232w42.f(m32, "MEMSEARCH query ms=", " kw_ms=");
                    f2.append(j92);
                    YK1.f(f2, " emb_ms=", j8, " qcache=");
                    AbstractC6454oy.h(i52, str62, " n=", " top_z=", f2);
                    f2.append(format);
                    f2.append(" found=");
                    f2.append(z2);
                    f2.append(" mode=");
                    AbstractC6454oy.h(size2, str72, " hits=", " pending=", f2);
                    f2.append(i62);
                    interfaceC0543Ff02.l(f2.toString());
                    return c2;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            C7680ts0.b(c7680ts0);
            c7680ts0.h(false);
            boolean z3 = c7680ts0.m != null;
            ((C4625he1) obj2).f(null);
            InterfaceC9186zt2 interfaceC9186zt2 = this.e0.v;
            if (interfaceC9186zt2 == null && z3) {
                this.e0.l();
            }
            ?? obj9 = new Object();
            boolean z4 = interfaceC9186zt2 != null && z3;
            int i10 = this.e0.s;
            UQ1 uq1 = (!z4 || (i10 != 0 && ((double) (i10 - this.e0.t)) / ((double) i10) < 0.8d)) ? UQ1.KEYWORD : UQ1.HYBRID;
            obj9.N = uq1;
            ?? obj10 = new Object();
            ?? obj11 = new Object();
            if (uq1 == UQ1.HYBRID) {
                nanoTime2 = System.nanoTime();
                C7680ts0 c7680ts03 = this.e0;
                String tag = interfaceC9186zt2.getTag();
                String str8 = this.f0;
                synchronized (c7680ts03.C) {
                    fArr = (float[]) c7680ts03.C.get(new C2925as0(tag, str8));
                }
                obj10.N = fArr;
                str2 = fArr != null ? "hit" : "miss";
                if (fArr == null && !this.g0) {
                    str2 = "skip";
                    enumC7579tT = enumC7579tT3;
                    ug18 = obj10;
                    qg14 = obj11;
                    ug17 = obj9;
                } else if (fArr == null) {
                    C7680ts0 c7680ts04 = this.e0;
                    String str9 = this.f0;
                    c7680ts04.getClass();
                    C2925as0 c2925as0 = new C2925as0(interfaceC9186zt2.getTag(), str9);
                    synchronized (c7680ts04.D) {
                        InterfaceC5592lW interfaceC5592lW6 = (InterfaceC5592lW) c7680ts04.D.get(c2925as0);
                        if (interfaceC5592lW6 != null) {
                            enumC7579tT2 = enumC7579tT3;
                            interfaceC5592lW = interfaceC5592lW6;
                            j3 = nanoTime2;
                        } else {
                            enumC7579tT2 = enumC7579tT3;
                            j3 = nanoTime2;
                            C5842mW b2 = KX2.b(c7680ts04.e, c7680ts04.f, new C3426cs0(interfaceC9186zt2, str9, c7680ts04, null), 2);
                            c7680ts04.D.put(c2925as0, b2);
                            b2.V(new A1(c7680ts04, c2925as0, b2, 27));
                            interfaceC5592lW = b2;
                        }
                    }
                    Long l = this.h0;
                    if (l == null) {
                        this.T = obj9;
                        this.U = obj10;
                        this.V = str2;
                        this.W = obj11;
                        this.X = interfaceC5592lW;
                        this.Y = obj10;
                        this.R = nanoTime;
                        long j13 = j3;
                        this.S = j13;
                        this.d0 = 2;
                        J = interfaceC5592lW.J(this);
                        enumC7579tT = enumC7579tT2;
                        if (J == enumC7579tT) {
                            return enumC7579tT;
                        }
                        qg12 = obj11;
                        str3 = str2;
                        ug13 = obj10;
                        long j14 = nanoTime;
                        j4 = j13;
                        j5 = j14;
                        interfaceC5592lW2 = interfaceC5592lW;
                        ug15 = obj10;
                        ug14 = obj9;
                        fArr2 = (float[]) J;
                        obj4 = interfaceC5592lW2;
                        ug110 = ug15;
                        ug19 = ug14;
                        nanoTime2 = j4;
                        nanoTime = j5;
                        ug111 = ug13;
                        str2 = str3;
                        QG1 qg1722 = qg12;
                        ug110.N = fArr2;
                        if (ug111.N == null) {
                        }
                        ug18 = ug111;
                        qg14 = qg1722;
                        ug17 = ug19;
                    } else {
                        enumC7579tT = enumC7579tT2;
                        long j15 = j3;
                        long longValue = l.longValue();
                        C6181ns0 c6181ns0 = new C6181ns0(interfaceC5592lW, null);
                        this.T = obj9;
                        this.U = obj10;
                        this.V = str2;
                        this.W = obj11;
                        this.X = interfaceC5592lW;
                        this.Y = obj10;
                        this.R = nanoTime;
                        this.S = j15;
                        this.d0 = 3;
                        e = AbstractC6067nP2.e(longValue, c6181ns0, this);
                        if (e == enumC7579tT) {
                            return enumC7579tT;
                        }
                        qg12 = obj11;
                        str3 = str2;
                        ug13 = obj10;
                        long j16 = nanoTime;
                        j4 = j15;
                        j5 = j16;
                        interfaceC5592lW3 = interfaceC5592lW;
                        ug113 = obj10;
                        ug112 = obj9;
                        fArr2 = (float[]) e;
                        obj4 = interfaceC5592lW3;
                        ug110 = ug113;
                        ug19 = ug112;
                        nanoTime2 = j4;
                        nanoTime = j5;
                        ug111 = ug13;
                        str2 = str3;
                        QG1 qg17222 = qg12;
                        ug110.N = fArr2;
                        if (ug111.N == null) {
                        }
                        ug18 = ug111;
                        qg14 = qg17222;
                        ug17 = ug19;
                    }
                } else {
                    enumC7579tT = enumC7579tT3;
                    ug18 = obj10;
                    qg14 = obj11;
                    ug17 = obj9;
                }
                long m22 = C2566Yr0.m(nanoTime2);
                if (ug18.N == null) {
                }
                this.e0.n();
                j = m22;
                qg1 = qg14;
                j2 = nanoTime;
                str = str2;
                ug1 = ug18;
                ug12 = ug17;
                ?? obj722 = new Object();
                obj722.N = -1L;
                c7680ts02 = this.e0;
                c4625he1 = c7680ts02.j;
                str4 = this.f0;
                Set set222 = this.i0;
                i = this.j0;
                this.T = ug12;
                this.U = ug1;
                this.V = str;
                this.W = qg1;
                this.X = obj722;
                this.Y = c4625he1;
                this.Z = c7680ts02;
                this.a0 = str4;
                QG1 qg1822 = qg1;
                this.b0 = set222;
                this.R = j2;
                this.S = j;
                this.c0 = i;
                this.d0 = 4;
                UG1 ug11722 = ug1;
                if (c4625he1.d(this, null) != enumC7579tT) {
                }
            } else {
                enumC7579tT = enumC7579tT3;
                j = 0;
                qg1 = obj11;
                long j17 = nanoTime;
                ug1 = obj10;
                str = "-";
                ug12 = obj9;
                j2 = j17;
                ?? obj7222 = new Object();
                obj7222.N = -1L;
                c7680ts02 = this.e0;
                c4625he1 = c7680ts02.j;
                str4 = this.f0;
                Set set2222 = this.i0;
                i = this.j0;
                this.T = ug12;
                this.U = ug1;
                this.V = str;
                this.W = qg1;
                this.X = obj7222;
                this.Y = c4625he1;
                this.Z = c7680ts02;
                this.a0 = str4;
                QG1 qg18222 = qg1;
                this.b0 = set2222;
                this.R = j2;
                this.S = j;
                this.c0 = i;
                this.d0 = 4;
                UG1 ug117222 = ug1;
                if (c4625he1.d(this, null) != enumC7579tT) {
                }
            }
        } catch (Throwable th3) {
            ((C4625he1) obj2).f(null);
            throw th3;
        }
    }
}
