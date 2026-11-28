package defpackage;

import java.util.List;

/* renamed from: x00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8463x00 {
    public static final float a = ((float) 0.125d) / 18;

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b5, code lost:
    
        if ((!defpackage.C7891ui1.c(defpackage.AbstractC2827aT2.i(r7, true), 0)) != false) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object, TG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0057 -> B:10:0x005a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(long j, CS cs, C0017Ad2 c0017Ad2) {
        C5964n00 c5964n00;
        int i;
        TG1 tg1;
        C0017Ad2 c0017Ad22;
        C0017Ad2 c0017Ad23;
        int size;
        int i2;
        Object obj;
        OA1 oa1;
        Object obj2;
        if (cs instanceof C5964n00) {
            C5964n00 c5964n002 = (C5964n00) cs;
            int i3 = c5964n002.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5964n002.T = i3 - Integer.MIN_VALUE;
                c5964n00 = c5964n002;
                Object obj3 = c5964n00.S;
                Object obj4 = EnumC7579tT.N;
                i = c5964n00.T;
                if (i != 0) {
                    LX2.c(obj3);
                    if (f(c0017Ad2.R.f0, j)) {
                        return null;
                    }
                    ?? obj5 = new Object();
                    obj5.N = j;
                    tg1 = obj5;
                    c0017Ad22 = c0017Ad2;
                    c5964n00.Q = c0017Ad22;
                    c5964n00.R = tg1;
                    c5964n00.T = 1;
                    obj3 = c0017Ad22.b(IA1.O, c5964n00);
                    c0017Ad23 = c0017Ad22;
                    if (obj3 == obj4) {
                    }
                    HA1 ha1 = (HA1) obj3;
                    List list = ha1.a;
                    size = list.size();
                    int i4 = 0;
                    i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                        }
                        i2++;
                    }
                    oa1 = (OA1) obj;
                    if (oa1 == null) {
                    }
                    return oa1 == null ? null : null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tg1 = c5964n00.R;
                C0017Ad2 c0017Ad24 = c5964n00.Q;
                LX2.c(obj3);
                c0017Ad23 = c0017Ad24;
                HA1 ha12 = (HA1) obj3;
                List list2 = ha12.a;
                size = list2.size();
                int i42 = 0;
                i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list2.get(i2);
                    if (NA1.a(((OA1) obj).a, tg1.N)) {
                        break;
                    }
                    i2++;
                }
                oa1 = (OA1) obj;
                if (oa1 == null) {
                    if (AbstractC2827aT2.c(oa1)) {
                        List list3 = ha12.a;
                        int size2 = list3.size();
                        while (true) {
                            if (i42 >= size2) {
                                obj2 = null;
                                break;
                            }
                            obj2 = list3.get(i42);
                            if (((OA1) obj2).d) {
                                break;
                            }
                            i42++;
                        }
                        OA1 oa12 = (OA1) obj2;
                        if (oa12 != null) {
                            tg1.N = oa12.a;
                            c0017Ad22 = c0017Ad23;
                            c5964n00.Q = c0017Ad22;
                            c5964n00.R = tg1;
                            c5964n00.T = 1;
                            obj3 = c0017Ad22.b(IA1.O, c5964n00);
                            c0017Ad23 = c0017Ad22;
                            if (obj3 == obj4) {
                                return obj4;
                            }
                        }
                    } else {
                        c0017Ad22 = c0017Ad23;
                    }
                    HA1 ha122 = (HA1) obj3;
                    List list22 = ha122.a;
                    size = list22.size();
                    int i422 = 0;
                    i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                        }
                        i2++;
                    }
                    oa1 = (OA1) obj;
                    if (oa1 == null) {
                        oa1 = null;
                    }
                }
                if (oa1 == null && !oa1.b()) {
                    return oa1;
                }
            }
        }
        c5964n00 = new DS(cs);
        Object obj32 = c5964n00.S;
        Object obj42 = EnumC7579tT.N;
        i = c5964n00.T;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2, types: [TG1] */
    /* JADX WARN: Type inference failed for: r10v4, types: [TG1] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [CS, o00] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v1, types: [Ad2] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2, types: [Ad2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [Ad2] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0139 -> B:11:0x013d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C0017Ad2 c0017Ad2, long j, int i, K k, CS cs) {
        ?? r3;
        int i2;
        ?? r5;
        float g;
        ?? obj;
        T72 t72;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        int size;
        int i3;
        OA1 oa1;
        OA1 oa12;
        Object obj2;
        int i4;
        if (cs instanceof C6214o00) {
            C6214o00 c6214o00 = (C6214o00) cs;
            int i5 = c6214o00.X;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c6214o00.X = i5 - Integer.MIN_VALUE;
                r3 = c6214o00;
                Object obj3 = r3.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = r3.X;
                int i6 = 1;
                OA1 oa13 = null;
                if (i2 != 0) {
                    LX2.c(obj3);
                    EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.O;
                    r5 = c0017Ad2;
                    if (f(r5.R.f0, j)) {
                        return null;
                    }
                    g = g(c0017Ad2.g(), i);
                    obj = new Object();
                    obj.N = j;
                    t72 = new T72(enumC2135Un1);
                    interfaceC0959Jf0 = k;
                    r3.Q = interfaceC0959Jf0;
                    r3.R = r5;
                    r3.S = obj;
                    r3.T = t72;
                    r3.U = oa13;
                    r3.V = g;
                    r3.X = i6;
                    obj3 = r5.b(IA1.O, r3);
                    r5 = r5;
                    obj = obj;
                    if (obj3 == enumC7579tT) {
                    }
                    HA1 ha1 = (HA1) obj3;
                    List list = ha1.a;
                    size = list.size();
                    i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                        }
                        i3 = i4 + 1;
                    }
                    oa12 = oa1;
                    if (oa12 != null) {
                    }
                    return null;
                }
                if (i2 == 1) {
                    float f = r3.V;
                    t72 = r3.T;
                    TG1 tg1 = r3.S;
                    C0017Ad2 c0017Ad22 = r3.R;
                    InterfaceC0959Jf0 interfaceC0959Jf02 = r3.Q;
                    LX2.c(obj3);
                    g = f;
                    interfaceC0959Jf0 = interfaceC0959Jf02;
                    obj = tg1;
                    r5 = c0017Ad22;
                    HA1 ha12 = (HA1) obj3;
                    List list2 = ha12.a;
                    size = list2.size();
                    i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                        }
                        i3 = i4 + 1;
                    }
                    oa12 = oa1;
                    if (oa12 != null) {
                    }
                    return null;
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                float f2 = r3.V;
                OA1 oa14 = r3.U;
                T72 t722 = r3.T;
                TG1 tg12 = r3.S;
                C0017Ad2 c0017Ad23 = r3.R;
                InterfaceC0959Jf0 interfaceC0959Jf03 = r3.Q;
                LX2.c(obj3);
                TG1 tg13 = tg12;
                g = f2;
                interfaceC0959Jf0 = interfaceC0959Jf03;
                if (!oa14.b()) {
                    t72 = t722;
                    r5 = c0017Ad23;
                    i6 = 1;
                    oa13 = null;
                    obj = tg13;
                    r3.Q = interfaceC0959Jf0;
                    r3.R = r5;
                    r3.S = obj;
                    r3.T = t72;
                    r3.U = oa13;
                    r3.V = g;
                    r3.X = i6;
                    obj3 = r5.b(IA1.O, r3);
                    r5 = r5;
                    obj = obj;
                    if (obj3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    HA1 ha122 = (HA1) obj3;
                    List list22 = ha122.a;
                    size = list22.size();
                    i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            oa1 = 0;
                            break;
                        }
                        oa1 = list22.get(i3);
                        i4 = i3;
                        if (NA1.a(((OA1) oa1).a, obj.N)) {
                            break;
                        }
                        i3 = i4 + 1;
                    }
                    oa12 = oa1;
                    if (oa12 != null && !oa12.b()) {
                        if (AbstractC2827aT2.c(oa12)) {
                            List list3 = ha122.a;
                            int size2 = list3.size();
                            int i7 = 0;
                            while (true) {
                                if (i7 >= size2) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = list3.get(i7);
                                if (((OA1) obj2).d) {
                                    break;
                                }
                                i7++;
                            }
                            OA1 oa15 = (OA1) obj2;
                            if (oa15 != null) {
                                obj.N = oa15.a;
                                i6 = 1;
                                oa13 = null;
                            }
                        } else {
                            C7891ui1 a2 = t72.a(oa12, g);
                            if (a2 != null) {
                                interfaceC0959Jf0.j(oa12, new Float(C7891ui1.e(a2.a)));
                                if (oa12.b()) {
                                    return oa12;
                                }
                                t72.N = 0L;
                                i6 = 1;
                                oa13 = null;
                            } else {
                                IA1 ia1 = IA1.P;
                                r3.Q = interfaceC0959Jf0;
                                r3.R = r5;
                                r3.S = obj;
                                r3.T = t72;
                                r3.U = oa12;
                                r3.V = g;
                                r3.X = 2;
                                if (r5.b(ia1, r3) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                tg13 = obj;
                                c0017Ad23 = r5;
                                t722 = t72;
                                oa14 = oa12;
                                if (!oa14.b()) {
                                }
                            }
                        }
                        r3.Q = interfaceC0959Jf0;
                        r3.R = r5;
                        r3.S = obj;
                        r3.T = t72;
                        r3.U = oa13;
                        r3.V = g;
                        r3.X = i6;
                        obj3 = r5.b(IA1.O, r3);
                        r5 = r5;
                        obj = obj;
                        if (obj3 == enumC7579tT) {
                        }
                        HA1 ha1222 = (HA1) obj3;
                        List list222 = ha1222.a;
                        size = list222.size();
                        i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                            }
                            i3 = i4 + 1;
                        }
                        oa12 = oa1;
                        if (oa12 != null) {
                            if (AbstractC2827aT2.c(oa12)) {
                            }
                            r3.Q = interfaceC0959Jf0;
                            r3.R = r5;
                            r3.S = obj;
                            r3.T = t72;
                            r3.U = oa13;
                            r3.V = g;
                            r3.X = i6;
                            obj3 = r5.b(IA1.O, r3);
                            r5 = r5;
                            obj = obj;
                            if (obj3 == enumC7579tT) {
                            }
                            HA1 ha12222 = (HA1) obj3;
                            List list2222 = ha12222.a;
                            size = list2222.size();
                            i3 = 0;
                            while (true) {
                                if (i3 >= size) {
                                }
                                i3 = i4 + 1;
                            }
                            oa12 = oa1;
                            if (oa12 != null) {
                            }
                        }
                    }
                }
                return null;
            }
        }
        r3 = new DS(cs);
        Object obj32 = r3.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = r3.X;
        int i62 = 1;
        OA1 oa132 = null;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(long j, CS cs, C0017Ad2 c0017Ad2) {
        C6464p00 c6464p00;
        int i;
        Object obj;
        OA1 oa1;
        try {
            if (cs instanceof C6464p00) {
                C6464p00 c6464p002 = (C6464p00) cs;
                int i2 = c6464p002.T;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c6464p002.T = i2 - Integer.MIN_VALUE;
                    c6464p00 = c6464p002;
                    Object obj2 = c6464p00.S;
                    Object obj3 = EnumC7579tT.N;
                    i = c6464p00.T;
                    if (i != 0) {
                        LX2.c(obj2);
                        if (f(c0017Ad2.R.f0, j)) {
                            return null;
                        }
                        List list = c0017Ad2.R.f0.a;
                        int size = list.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                obj = null;
                                break;
                            }
                            obj = list.get(i3);
                            if (NA1.a(((OA1) obj).a, j)) {
                                break;
                            }
                            i3++;
                        }
                        oa1 = (OA1) obj;
                        if (oa1 == null) {
                            return null;
                        }
                        ?? obj4 = new Object();
                        ?? obj5 = new Object();
                        obj5.N = oa1;
                        long c = c0017Ad2.g().c();
                        InterfaceC0959Jf0 c6714q00 = new C6714q00(obj5, obj4, null);
                        c6464p00.Q = oa1;
                        c6464p00.R = obj4;
                        c6464p00.T = 1;
                        Object i4 = c0017Ad2.i(c, c6714q00, c6464p00);
                        j = i4;
                        if (i4 == obj3) {
                            return obj3;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        UG1 ug1 = c6464p00.R;
                        oa1 = c6464p00.Q;
                        LX2.c(obj2);
                        j = ug1;
                    }
                    return null;
                }
            }
            if (i != 0) {
            }
            return null;
        } catch (JA1 unused) {
            OA1 oa12 = (OA1) j.N;
            return oa12 == null ? oa1 : oa12;
        }
        c6464p00 = new DS(cs);
        Object obj22 = c6464p00.S;
        Object obj32 = EnumC7579tT.N;
        i = c6464p00.T;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0042 -> B:10:0x0045). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(C0017Ad2 c0017Ad2, long j, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        C7963v00 c7963v00;
        int i;
        OA1 oa1;
        if (cs instanceof C7963v00) {
            C7963v00 c7963v002 = (C7963v00) cs;
            int i2 = c7963v002.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7963v002.T = i2 - Integer.MIN_VALUE;
                c7963v00 = c7963v002;
                Object obj = c7963v00.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7963v00.T;
                if (i != 0) {
                    LX2.c(obj);
                    c7963v00.Q = c0017Ad2;
                    c7963v00.R = interfaceC0543Ff0;
                    c7963v00.T = 1;
                    obj = a(j, c7963v00, c0017Ad2);
                    if (obj == enumC7579tT) {
                    }
                    oa1 = (OA1) obj;
                    if (oa1 == null) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff02 = c7963v00.R;
                    C0017Ad2 c0017Ad22 = c7963v00.Q;
                    LX2.c(obj);
                    interfaceC0543Ff0 = interfaceC0543Ff02;
                    c0017Ad2 = c0017Ad22;
                    oa1 = (OA1) obj;
                    if (oa1 == null) {
                        if (AbstractC2827aT2.c(oa1)) {
                            return Boolean.TRUE;
                        }
                        interfaceC0543Ff0.l(oa1);
                        j = oa1.a;
                        c7963v00.Q = c0017Ad2;
                        c7963v00.R = interfaceC0543Ff0;
                        c7963v00.T = 1;
                        obj = a(j, c7963v00, c0017Ad2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        oa1 = (OA1) obj;
                        if (oa1 == null) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
        }
        c7963v00 = new DS(cs);
        Object obj2 = c7963v00.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7963v00.T;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f9, code lost:
    
        if ((!((r8 != null ? r8 == defpackage.EnumC2135Un1.N ? defpackage.C7891ui1.f(r0) : defpackage.C7891ui1.e(r0) : defpackage.C7891ui1.d(r0)) == 0.0f)) != false) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:39:0x00b5, B:51:0x00d8], limit reached: 72 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r10v3, types: [Ff0] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r1v2, types: [w00] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0079 -> B:10:0x007f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(C0017Ad2 c0017Ad2, long j, C7463t00 c7463t00, CS cs) {
        ?? r1;
        int i;
        C0017Ad2 c0017Ad22;
        long j2;
        C8213w00 c8213w00;
        EnumC2135Un1 enumC2135Un1;
        C7463t00 c7463t002;
        OA1 oa1;
        TG1 tg1;
        EnumC2135Un1 enumC2135Un12;
        C0017Ad2 c0017Ad23;
        C8213w00 c8213w002;
        Object b;
        C8213w00 c8213w003;
        EnumC7579tT enumC7579tT;
        Object obj;
        Object obj2;
        if (cs instanceof C8213w00) {
            C8213w00 c8213w004 = (C8213w00) cs;
            int i2 = c8213w004.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8213w004.W = i2 - Integer.MIN_VALUE;
                r1 = c8213w004;
                Object obj3 = r1.V;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = r1.W;
                if (i != 0) {
                    LX2.c(obj3);
                    EnumC2135Un1 enumC2135Un13 = EnumC2135Un1.O;
                    c0017Ad22 = c0017Ad2;
                    j2 = j;
                    if (!f(c0017Ad22.R.f0, j2)) {
                        c8213w00 = r1;
                        enumC2135Un1 = enumC2135Un13;
                        c7463t002 = c7463t00;
                        ?? obj4 = new Object();
                        obj4.N = j2;
                        enumC2135Un12 = enumC2135Un1;
                        c8213w002 = c8213w00;
                        c0017Ad23 = c0017Ad22;
                        tg1 = obj4;
                        c8213w002.Q = c7463t002;
                        c8213w002.R = c0017Ad22;
                        c8213w002.S = enumC2135Un12;
                        c8213w002.T = c0017Ad23;
                        c8213w002.U = tg1;
                        c8213w002.W = 1;
                        b = c0017Ad23.b(IA1.O, c8213w002);
                        if (b == enumC7579tT2) {
                        }
                    }
                    oa1 = null;
                    return Boolean.valueOf(oa1 != null);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TG1 tg12 = r1.U;
                C0017Ad2 c0017Ad24 = r1.T;
                enumC2135Un12 = r1.S;
                C0017Ad2 c0017Ad25 = r1.R;
                InterfaceC0543Ff0 interfaceC0543Ff0 = r1.Q;
                LX2.c(obj3);
                TG1 tg13 = tg12;
                c0017Ad22 = c0017Ad25;
                C8213w00 c8213w005 = r1;
                C0017Ad2 c0017Ad26 = c0017Ad24;
                ?? r10 = interfaceC0543Ff0;
                HA1 ha1 = (HA1) obj3;
                List list = ha1.a;
                int size = list.size();
                int i3 = 0;
                C8213w00 c8213w006 = c8213w005;
                while (true) {
                    if (i3 < size) {
                        c8213w003 = c8213w006;
                        enumC7579tT = enumC7579tT2;
                        obj = null;
                        break;
                    }
                    obj = list.get(i3);
                    c8213w003 = c8213w006;
                    enumC7579tT = enumC7579tT2;
                    if (NA1.a(((OA1) obj).a, tg13.N)) {
                        break;
                    }
                    i3++;
                    c8213w006 = c8213w003;
                    enumC7579tT2 = enumC7579tT;
                }
                OA1 oa12 = (OA1) obj;
                if (oa12 == null) {
                    if (AbstractC2827aT2.c(oa12)) {
                        List list2 = ha1.a;
                        int size2 = list2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                obj2 = null;
                                break;
                            }
                            obj2 = list2.get(i4);
                            if (((OA1) obj2).d) {
                                break;
                            }
                            i4++;
                        }
                        OA1 oa13 = (OA1) obj2;
                        if (oa13 != null) {
                            tg13.N = oa13.a;
                            c8213w002 = c8213w003;
                            c7463t002 = r10;
                            enumC7579tT2 = enumC7579tT;
                            tg1 = tg13;
                            c0017Ad23 = c0017Ad26;
                            c8213w002.Q = c7463t002;
                            c8213w002.R = c0017Ad22;
                            c8213w002.S = enumC2135Un12;
                            c8213w002.T = c0017Ad23;
                            c8213w002.U = tg1;
                            c8213w002.W = 1;
                            b = c0017Ad23.b(IA1.O, c8213w002);
                            if (b == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            TG1 tg14 = tg1;
                            r10 = c7463t002;
                            obj3 = b;
                            tg13 = tg14;
                            c8213w005 = c8213w002;
                            c0017Ad26 = c0017Ad23;
                            HA1 ha12 = (HA1) obj3;
                            List list3 = ha12.a;
                            int size3 = list3.size();
                            int i32 = 0;
                            C8213w00 c8213w0062 = c8213w005;
                            while (true) {
                                if (i32 < size3) {
                                }
                                i32++;
                                c8213w0062 = c8213w003;
                                enumC7579tT2 = enumC7579tT;
                            }
                            OA1 oa122 = (OA1) obj;
                            if (oa122 == null) {
                                oa122 = null;
                            }
                        }
                    } else {
                        long i5 = AbstractC2827aT2.i(oa122, true);
                    }
                }
                if (oa122 != null && !oa122.b()) {
                    if (AbstractC2827aT2.c(oa122)) {
                        oa1 = oa122;
                        return Boolean.valueOf(oa1 != null);
                    }
                    r10.l(oa122);
                    c8213w00 = c8213w003;
                    enumC7579tT2 = enumC7579tT;
                    enumC2135Un1 = enumC2135Un12;
                    j2 = oa122.a;
                    c7463t002 = r10;
                    ?? obj42 = new Object();
                    obj42.N = j2;
                    enumC2135Un12 = enumC2135Un1;
                    c8213w002 = c8213w00;
                    c0017Ad23 = c0017Ad22;
                    tg1 = obj42;
                    c8213w002.Q = c7463t002;
                    c8213w002.R = c0017Ad22;
                    c8213w002.S = enumC2135Un12;
                    c8213w002.T = c0017Ad23;
                    c8213w002.U = tg1;
                    c8213w002.W = 1;
                    b = c0017Ad23.b(IA1.O, c8213w002);
                    if (b == enumC7579tT2) {
                    }
                }
                oa1 = null;
                return Boolean.valueOf(oa1 != null);
            }
        }
        r1 = new DS(cs);
        Object obj32 = r1.V;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = r1.W;
        if (i != 0) {
        }
    }

    public static final boolean f(HA1 ha1, long j) {
        Object obj;
        List list = ha1.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (NA1.a(((OA1) obj).a, j)) {
                break;
            }
            i++;
        }
        OA1 oa1 = (OA1) obj;
        if (oa1 != null && oa1.d) {
            z = true;
        }
        return true ^ z;
    }

    public static final float g(InterfaceC5194jv2 interfaceC5194jv2, int i) {
        return AbstractC5333kT2.j(i, 2) ? interfaceC5194jv2.d() * a : interfaceC5194jv2.d();
    }
}
