package defpackage;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: tb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7614tb2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public ArrayList R;
    public Serializable S;
    public Serializable T;
    public Serializable U;
    public Object V;
    public Object W;
    public C4363gb2 X;
    public int Y;
    public int Z;
    public int a0;
    public int b0;
    public long c0;
    public long d0;
    public int e0;
    public final /* synthetic */ C9114zb2 f0;
    public final /* synthetic */ int g0;
    public final /* synthetic */ InterfaceC0959Jf0 h0;
    public final /* synthetic */ String i0;
    public final /* synthetic */ long j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7614tb2(C9114zb2 c9114zb2, int i, InterfaceC0959Jf0 interfaceC0959Jf0, String str, long j, CS cs) {
        super(2, cs);
        this.f0 = c9114zb2;
        this.g0 = i;
        this.h0 = interfaceC0959Jf0;
        this.i0 = str;
        this.j0 = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7614tb2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7614tb2(this.f0, this.g0, this.h0, this.i0, this.j0, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0124, code lost:
    
        r5 = defpackage.AbstractC8195vw.o("  SUBAGENT '", r7, "' [", r5, "] ");
        r5.append(r12);
        r5.append(" WAIT ");
        r5.append(r0);
        r5.append("ms (");
        r5.append(r9);
        r5.append("): ");
        r5.append(r2);
        r5.append(" — next");
        defpackage.W5.c(r5.toString());
        r7 = r37;
        r13 = r10;
        r2 = r17;
        r5 = r18;
        r0 = r21;
        r9 = r22;
        r12 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0124, code lost:
    
        r0 = defpackage.AbstractC8195vw.o("  SUBAGENT '", r0, "' [", r5, "] ");
        r0.append(r7);
        r0.append(" FAILED (");
        r0.append(r9);
        r0.append("): ");
        defpackage.AbstractC8195vw.z(r0, r2, " — next");
        r7 = r37;
        r13 = r10;
        r2 = r17;
        r5 = r18;
        r0 = r21;
        r9 = r22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0225  */
    /* JADX WARN: Type inference failed for: r11v1, types: [UG1] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:189:0x0566 -> B:8:0x056a). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        ArrayList arrayList;
        long j;
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        String str2;
        long j2;
        long j3;
        EnumC7579tT enumC7579tT;
        C4363gb2 c4363gb2;
        int i5;
        int i6;
        long j4;
        ArrayList arrayList2;
        UG1 ug1;
        long j5;
        Iterator it;
        int i7;
        int i8;
        ArrayList arrayList3;
        Long l;
        String str3;
        Object obj2;
        C5365kb2 c5365kb2;
        int i9;
        C3577dT0 a;
        Double j6;
        long longValue;
        int i10;
        int i11;
        long j7;
        long j8;
        String str4;
        C4363gb2 c4363gb22;
        int i12;
        UG1 ug12;
        Long l2;
        Iterator it2;
        int i13;
        ArrayList arrayList4;
        int i14;
        String str5;
        boolean z;
        List a2;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        int i15 = this.e0;
        if (i15 == 0) {
            LX2.c(obj);
            arrayList = new ArrayList();
            j = 0;
            str = "";
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 1;
            int i16 = i + i4;
            a2 = C9114zb2.a(this.f0, this.g0);
            if (a2.isEmpty()) {
            }
        } else if (i15 == 1) {
            int i17 = this.b0;
            int i18 = this.a0;
            long j9 = this.c0;
            int i19 = this.Z;
            int i20 = this.Y;
            C4363gb2 c4363gb23 = (C4363gb2) this.W;
            Iterator it3 = (Iterator) this.V;
            UG1 ug13 = (UG1) this.U;
            Long l3 = (Long) this.T;
            arrayList2 = (ArrayList) this.S;
            ArrayList arrayList5 = this.R;
            LX2.c(obj);
            i12 = i20;
            c4363gb22 = c4363gb23;
            ug12 = ug13;
            i10 = i18;
            i13 = i17;
            arrayList4 = arrayList5;
            i11 = i19;
            it2 = it3;
            j7 = j9;
            l2 = l3;
            String str6 = c4363gb22.b;
            EnumC7579tT enumC7579tT3 = enumC7579tT2;
            int i21 = i10;
            long currentTimeMillis = System.currentTimeMillis();
            InterfaceC0959Jf0 interfaceC0959Jf0 = this.h0;
            this.R = arrayList4;
            this.S = str6;
            this.T = arrayList2;
            this.U = l2;
            this.V = ug12;
            this.W = it2;
            this.X = c4363gb22;
            this.Y = i12;
            this.Z = i11;
            this.c0 = j7;
            this.a0 = i21;
            this.b0 = i13;
            int i22 = i13;
            Iterator it4 = it2;
            this.d0 = currentTimeMillis;
            ArrayList arrayList6 = arrayList4;
            this.e0 = 2;
            obj2 = interfaceC0959Jf0.j(c4363gb22, this);
            enumC7579tT2 = enumC7579tT3;
            if (obj2 != enumC7579tT2) {
            }
        } else if (i15 == 2) {
            j5 = this.d0;
            int i23 = this.b0;
            i7 = this.a0;
            long j10 = this.c0;
            int i24 = this.Z;
            int i25 = this.Y;
            C4363gb2 c4363gb24 = this.X;
            Iterator it5 = (Iterator) this.W;
            UG1 ug14 = (UG1) this.V;
            Long l4 = (Long) this.U;
            ArrayList arrayList7 = (ArrayList) this.T;
            String str7 = (String) this.S;
            ArrayList arrayList8 = this.R;
            LX2.c(obj);
            obj2 = obj;
            c4363gb2 = c4363gb24;
            i6 = i24;
            arrayList3 = arrayList8;
            i8 = i23;
            str3 = str7;
            it = it5;
            l = l4;
            ug1 = ug14;
            arrayList2 = arrayList7;
            i5 = i25;
            j4 = j10;
            c5365kb2 = (C5365kb2) obj2;
            String str8 = str3;
            String str9 = c5365kb2.b;
            int i26 = i8;
            if (c5365kb2.a == null) {
            }
        } else if (i15 == 3) {
            j3 = this.d0;
            int i27 = this.a0;
            j2 = this.c0;
            int i28 = this.Z;
            int i29 = this.Y;
            str2 = (String) this.S;
            ArrayList arrayList9 = this.R;
            LX2.c(obj);
            arrayList = arrayList9;
            enumC7579tT = enumC7579tT2;
            i = i27;
            i3 = i28;
            i2 = i29;
            enumC7579tT2 = enumC7579tT;
            j = j3 + j2;
            str = str2;
            i4 = 1;
            int i162 = i + i4;
            a2 = C9114zb2.a(this.f0, this.g0);
            if (a2.isEmpty()) {
            }
        } else {
            if (i15 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i30 = this.a0;
            long j11 = this.c0;
            int i31 = this.Z;
            int i32 = this.Y;
            String str10 = (String) this.S;
            ArrayList arrayList10 = this.R;
            LX2.c(obj);
            EnumC7579tT enumC7579tT4 = enumC7579tT2;
            String str11 = str10;
            arrayList = arrayList10;
            i = i30;
            i3 = i31;
            int i33 = 1;
            long j12 = j11;
            str = str11;
            i4 = i33;
            enumC7579tT2 = enumC7579tT4;
            j = j12;
            i2 = i32;
            int i1622 = i + i4;
            a2 = C9114zb2.a(this.f0, this.g0);
            if (a2.isEmpty()) {
                W5.c("  SUBAGENT: no enabled providers with a key");
                return new C5615lb2(null, str, SK.e0("koi provider configured nahi hai", arrayList), EnumC3257cC.V, 40);
            }
            ArrayList arrayList11 = new ArrayList();
            ug1 = new Object();
            it = a2.iterator();
            i32 = i2;
            i11 = i3;
            int i34 = 0;
            i10 = i1622;
            String str12 = str;
            long j13 = j;
            arrayList3 = arrayList;
            ArrayList arrayList12 = arrayList11;
            l = null;
            j7 = j13;
            if (it.hasNext()) {
                C4363gb2 c4363gb25 = (C4363gb2) it.next();
                C9114zb2 c9114zb2 = this.f0;
                HashMap hashMap = C9114zb2.d;
                c9114zb2.getClass();
                String n = C9114zb2.n(c4363gb25);
                this.R = arrayList3;
                this.S = arrayList12;
                this.T = l;
                this.U = ug1;
                this.V = it;
                this.W = c4363gb25;
                this.X = null;
                this.Y = i32;
                this.Z = i11;
                this.c0 = j7;
                this.a0 = i10;
                this.b0 = i34;
                this.e0 = 1;
                if (C9114zb2.d(c9114zb2, n, this) == enumC7579tT2) {
                    return enumC7579tT2;
                }
                c4363gb22 = c4363gb25;
                i13 = i34;
                i12 = i32;
                arrayList2 = arrayList12;
                arrayList4 = arrayList3;
                l2 = l;
                it2 = it;
                ug12 = ug1;
                String str62 = c4363gb22.b;
                EnumC7579tT enumC7579tT32 = enumC7579tT2;
                int i212 = i10;
                long currentTimeMillis2 = System.currentTimeMillis();
                InterfaceC0959Jf0 interfaceC0959Jf02 = this.h0;
                this.R = arrayList4;
                this.S = str62;
                this.T = arrayList2;
                this.U = l2;
                this.V = ug12;
                this.W = it2;
                this.X = c4363gb22;
                this.Y = i12;
                this.Z = i11;
                this.c0 = j7;
                this.a0 = i212;
                this.b0 = i13;
                int i222 = i13;
                Iterator it42 = it2;
                this.d0 = currentTimeMillis2;
                ArrayList arrayList62 = arrayList4;
                this.e0 = 2;
                obj2 = interfaceC0959Jf02.j(c4363gb22, this);
                enumC7579tT2 = enumC7579tT32;
                if (obj2 != enumC7579tT2) {
                    return enumC7579tT2;
                }
                i5 = i12;
                c4363gb2 = c4363gb22;
                i6 = i11;
                j4 = j7;
                j5 = currentTimeMillis2;
                l = l2;
                str3 = str62;
                i8 = i222;
                i7 = i212;
                arrayList3 = arrayList62;
                ug1 = ug12;
                it = it42;
                c5365kb2 = (C5365kb2) obj2;
                String str82 = str3;
                String str92 = c5365kb2.b;
                int i262 = i8;
                if (c5365kb2.a == null) {
                    C9114zb2 c9114zb22 = this.f0;
                    HashMap hashMap2 = C9114zb2.d;
                    c9114zb22.getClass();
                    String n2 = C9114zb2.n(c4363gb2);
                    HashMap hashMap3 = C9114zb2.d;
                    synchronized (hashMap3) {
                    }
                    File file = W5.a;
                    C4363gb2 c4363gb26 = c4363gb2;
                    String str13 = c4363gb26.b;
                    String str14 = c5365kb2.f;
                    if (str14 == null) {
                        str14 = C9114zb2.c(this.f0, c4363gb26);
                    }
                    String str15 = this.i0;
                    long currentTimeMillis3 = System.currentTimeMillis() - j5;
                    StringBuilder o = AbstractC8195vw.o("  SUBAGENT '", str13, "' [", str14, "] ");
                    o.append(str15);
                    o.append(" OK in ");
                    o.append(currentTimeMillis3);
                    o.append("ms");
                    W5.c(o.toString());
                    return new C5615lb2(c5365kb2.a, c4363gb26.b, arrayList3, null, 56);
                }
                C4363gb2 c4363gb27 = c4363gb2;
                C9114zb2 c9114zb23 = this.f0;
                HashMap hashMap4 = C9114zb2.d;
                c9114zb23.getClass();
                String lowerCase = (str92 == null ? "" : str92).toLowerCase(Locale.ROOT);
                int i35 = i7;
                int i36 = (AbstractC1564Pa2.x(lowerCase, "429", false) || AbstractC1564Pa2.x(lowerCase, "rate limit", false) || AbstractC1564Pa2.x(lowerCase, "rate_limit", false) || AbstractC1564Pa2.x(lowerCase, "quota", false) || AbstractC1564Pa2.x(lowerCase, "resource_exhausted", false) || AbstractC1564Pa2.x(lowerCase, "too many requests", false)) ? 1 : (AbstractC1564Pa2.x(lowerCase, "401", false) || AbstractC1564Pa2.x(lowerCase, "403", false) || AbstractC1564Pa2.x(lowerCase, "invalid api key", false) || AbstractC1564Pa2.x(lowerCase, "unauthorized", false)) ? 2 : (AbstractC1564Pa2.x(lowerCase, "exception", false) || AbstractC1564Pa2.x(lowerCase, "timeout", false) || AbstractC1564Pa2.x(lowerCase, "timed out", false) || AbstractC1564Pa2.x(lowerCase, "http 5", false) || AbstractC1564Pa2.x(lowerCase, "(5", false) || AbstractC1564Pa2.x(lowerCase, "overloaded", false) || AbstractC1564Pa2.x(lowerCase, "unavailable", false) || AbstractC1564Pa2.x(lowerCase, "empty content", false)) ? 3 : 4;
                EnumC3257cC enumC3257cC = c5365kb2.c;
                if (enumC3257cC == null) {
                    List list = EnumC3257cC.N;
                    if (i36 == 1) {
                        str4 = "RATE_LIMIT";
                    } else if (i36 == 2) {
                        str4 = "AUTH";
                    } else if (i36 == 3) {
                        str4 = "TRANSIENT";
                    } else {
                        if (i36 != 4) {
                            throw null;
                        }
                        str4 = "PERMANENT";
                    }
                    enumC3257cC = AbstractC5106jZ2.n(str4, str92);
                }
                arrayList2.add(enumC3257cC);
                Long l5 = c5365kb2.e;
                ArrayList arrayList13 = arrayList2;
                long j14 = j4;
                if (l5 != null) {
                    long longValue2 = l5.longValue();
                    Long l6 = (Long) ug1.N;
                    if (l6 != null) {
                        long longValue3 = l6.longValue();
                        i9 = i6;
                        j8 = longValue3;
                    } else {
                        i9 = i6;
                        j8 = Long.MAX_VALUE;
                    }
                    ug1.N = new Long(Math.min(j8, longValue2));
                } else {
                    i9 = i6;
                }
                String str16 = c4363gb27.b;
                String obj3 = AbstractC1564Pa2.s0(str16 + ": " + enumC3257cC + " " + AbstractC1564Pa2.p0(80, str92 == null ? "" : str92)).toString();
                if (!arrayList3.contains(obj3)) {
                    arrayList3.add(obj3);
                }
                Long l7 = c5365kb2.d;
                if (l7 == null) {
                    if (!c4363gb27.b() || !enumC3257cC.a()) {
                        this.f0.getClass();
                        int C = AbstractC8195vw.C(i36);
                        if (C == 0) {
                            Long valueOf = (str92 == null || (a = YV2.a(Pattern.compile("(?:try again|retry)[^\\d]{0,12}(\\d+(?:\\.\\d+)?)\\s*s", C0779Hm0.b(2)).matcher(str92), 0, str92)) == null || (j6 = AbstractC2188Va2.j((String) ((C3076bT0) a.a()).get(1))) == null) ? null : Long.valueOf(BU2.m((long) (j6.doubleValue() * 1000), 3000L, 300000L));
                            longValue = valueOf != null ? valueOf.longValue() : 60000L;
                        } else if (C == 1) {
                            longValue = 600000;
                        } else if (C == 2) {
                            longValue = 15000;
                        } else if (C != 3) {
                            throw new RuntimeException();
                        }
                        HashMap hashMap5 = C9114zb2.d;
                        synchronized (hashMap5) {
                            hashMap5.put(C9114zb2.n(c4363gb27), Long.valueOf(System.currentTimeMillis() + longValue));
                        }
                    }
                    if (i36 == 4 || enumC3257cC == EnumC3257cC.O) {
                        i32 = i5;
                    } else {
                        i32 = 1;
                        i262 = 1;
                    }
                    File file2 = W5.a;
                    String str17 = c4363gb27.b;
                    String c = C9114zb2.c(this.f0, c4363gb27);
                    String str18 = this.i0;
                    if (str92 == null) {
                    }
                    StringBuilder o2 = AbstractC8195vw.o("  SUBAGENT '", str17, "' [", c, "] ");
                    o2.append(str18);
                    o2.append(" FAILED (");
                    o2.append(enumC3257cC);
                    o2.append("): ");
                    AbstractC8195vw.z(o2, "null", " — next");
                    i10 = i35;
                    i11 = i9;
                    str12 = str82;
                    i34 = i262;
                    arrayList12 = arrayList13;
                    j7 = j14;
                } else {
                    l = new Long(Math.min(l != null ? l.longValue() : Long.MAX_VALUE, l7.longValue()));
                    File file3 = W5.a;
                    String str19 = c4363gb27.b;
                    String c2 = C9114zb2.c(this.f0, c4363gb27);
                    String str20 = this.i0;
                    if (str92 == null) {
                    }
                    StringBuilder o3 = AbstractC8195vw.o("  SUBAGENT '", str19, "' [", c2, "] ");
                    o3.append(str20);
                    o3.append(" WAIT ");
                    o3.append(l7);
                    o3.append("ms (");
                    o3.append(enumC3257cC);
                    o3.append("): ");
                    o3.append("null");
                    o3.append(" — next");
                    W5.c(o3.toString());
                    i10 = i35;
                    i11 = i9;
                    str12 = str82;
                    i34 = i262;
                    arrayList12 = arrayList13;
                    j7 = j14;
                    i32 = 1;
                }
                if (it.hasNext()) {
                }
            } else {
                if (l != null) {
                    long j15 = j7;
                    if (l.longValue() + j7 > this.j0 || i10 >= 12) {
                        i14 = i34;
                        enumC7579tT4 = enumC7579tT2;
                        j12 = j15;
                    } else {
                        j3 = BU2.f(l.longValue(), 500L);
                        File file4 = W5.a;
                        long j16 = this.j0;
                        StringBuilder f = AbstractC8232w42.f(j3, "  SUBAGENT: Gemini is pacing — waiting ", "ms, then the chain again (waited ");
                        enumC7579tT = enumC7579tT2;
                        f.append(j15);
                        f.append("ms of ");
                        f.append(j16);
                        f.append("ms)");
                        W5.c(f.toString());
                        this.R = arrayList3;
                        this.S = str12;
                        this.T = null;
                        this.U = null;
                        this.V = null;
                        this.W = null;
                        this.X = null;
                        this.Y = i32;
                        this.Z = i11;
                        this.c0 = j15;
                        this.a0 = i10;
                        this.d0 = j3;
                        this.e0 = 3;
                        if (AbstractC4040fJ2.d(j3, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str2 = str12;
                        arrayList = arrayList3;
                        i = i10;
                        i3 = i11;
                        i2 = i32;
                        j2 = j15;
                        enumC7579tT2 = enumC7579tT;
                        j = j3 + j2;
                        str = str2;
                        i4 = 1;
                        int i16222 = i + i4;
                        a2 = C9114zb2.a(this.f0, this.g0);
                        if (a2.isEmpty()) {
                        }
                    }
                } else {
                    i14 = i34;
                    enumC7579tT4 = enumC7579tT2;
                    j12 = j7;
                }
                if (i11 != 0 || i14 == 0 || i10 >= 12) {
                    List list2 = EnumC3257cC.N;
                    EnumC3257cC m = AbstractC5106jZ2.m(arrayList12);
                    File file5 = W5.a;
                    String str21 = this.i0;
                    Long l8 = (Long) ug1.N;
                    if (l8 == null || (str5 = AT0.e(l8.longValue(), " resetAt=")) == null) {
                        str5 = "";
                    }
                    W5.c("  SUBAGENT: " + str21 + " gave up — fault=" + m + str5);
                    if (i32 != 0 && m != EnumC3257cC.O) {
                        m.getClass();
                        if (m != EnumC3257cC.U && m != EnumC3257cC.V) {
                            z = true;
                            return new C5615lb2(null, str12, arrayList3, z, m, !m.a() ? (Long) ug1.N : null);
                        }
                    }
                    z = false;
                    return new C5615lb2(null, str12, arrayList3, z, m, !m.a() ? (Long) ug1.N : null);
                }
                W5.c("  SUBAGENT: whole chain failed transiently — retrying once in 2500ms");
                this.R = arrayList3;
                this.S = str12;
                this.T = null;
                this.U = null;
                this.V = null;
                this.W = null;
                this.X = null;
                this.Y = i32;
                i33 = 1;
                this.Z = 1;
                this.c0 = j12;
                this.a0 = i10;
                this.e0 = 4;
                if (AbstractC4040fJ2.d(2500L, this) == enumC7579tT4) {
                    return enumC7579tT4;
                }
                arrayList = arrayList3;
                str11 = str12;
                i = i10;
                i3 = 1;
                str = str11;
                i4 = i33;
                enumC7579tT2 = enumC7579tT4;
                j = j12;
                i2 = i32;
                int i162222 = i + i4;
                a2 = C9114zb2.a(this.f0, this.g0);
                if (a2.isEmpty()) {
                }
            }
        }
    }
}
