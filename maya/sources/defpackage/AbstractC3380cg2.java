package defpackage;

import java.util.List;

/* renamed from: cg2 */
/* loaded from: classes.dex */
public abstract class AbstractC3380cg2 {
    public static final M00 a = new M00(3, 3, null);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004d A[LOOP:0: B:11:0x004b->B:12:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C0017Ad2 c0017Ad2, CS cs) {
        C0649Gf2 c0649Gf2;
        int i;
        int size;
        int i2;
        int i3;
        int size2;
        if (cs instanceof C0649Gf2) {
            C0649Gf2 c0649Gf22 = (C0649Gf2) cs;
            int i4 = c0649Gf22.S;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0649Gf22.S = i4 - Integer.MIN_VALUE;
                c0649Gf2 = c0649Gf22;
                Object obj = c0649Gf2.R;
                Object obj2 = EnumC7579tT.N;
                i = c0649Gf2.S;
                if (i != 0) {
                    LX2.c(obj);
                    c0649Gf2.Q = c0017Ad2;
                    c0649Gf2.S = 1;
                    obj = c0017Ad2.b(IA1.O, c0649Gf2);
                    c0017Ad2 = c0017Ad2;
                    if (obj == obj2) {
                    }
                    HA1 ha1 = (HA1) obj;
                    List list = ha1.a;
                    size = list.size();
                    i2 = 0;
                    while (i3 < size) {
                    }
                    List list2 = ha1.a;
                    size2 = list2.size();
                    while (i2 < size2) {
                    }
                    return C0589Fq2.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C0017Ad2 c0017Ad22 = c0649Gf2.Q;
                LX2.c(obj);
                c0017Ad2 = c0017Ad22;
                HA1 ha12 = (HA1) obj;
                List list3 = ha12.a;
                size = list3.size();
                i2 = 0;
                for (i3 = 0; i3 < size; i3++) {
                    ((OA1) list3.get(i3)).a();
                }
                List list22 = ha12.a;
                size2 = list22.size();
                while (i2 < size2) {
                    if (((OA1) list22.get(i2)).d) {
                        c0649Gf2.Q = c0017Ad2;
                        c0649Gf2.S = 1;
                        obj = c0017Ad2.b(IA1.O, c0649Gf2);
                        c0017Ad2 = c0017Ad2;
                        if (obj == obj2) {
                            return obj2;
                        }
                        HA1 ha122 = (HA1) obj;
                        List list32 = ha122.a;
                        size = list32.size();
                        i2 = 0;
                        while (i3 < size) {
                        }
                        List list222 = ha122.a;
                        size2 = list222.size();
                        while (i2 < size2) {
                        }
                    } else {
                        i2++;
                    }
                }
                return C0589Fq2.a;
            }
        }
        c0649Gf2 = new DS(cs);
        Object obj3 = c0649Gf2.R;
        Object obj22 = EnumC7579tT.N;
        i = c0649Gf2.S;
        if (i != 0) {
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0048 -> B:10:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object b(defpackage.C0017Ad2 r10, boolean r11, defpackage.IA1 r12, defpackage.CS r13) {
        /*
            boolean r0 = r13 instanceof defpackage.C0441Ef2
            if (r0 == 0) goto L13
            r0 = r13
            Ef2 r0 = (defpackage.C0441Ef2) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            Ef2 r0 = new Ef2
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.T
            tT r1 = defpackage.EnumC7579tT.N
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            boolean r10 = r0.S
            IA1 r11 = r0.R
            Ad2 r12 = r0.Q
            defpackage.LX2.c(r13)
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r9
            goto L4b
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            defpackage.LX2.c(r13)
        L3c:
            r0.Q = r10
            r0.R = r12
            r0.S = r11
            r0.U = r3
            java.lang.Object r13 = r10.b(r12, r0)
            if (r13 != r1) goto L4b
            return r1
        L4b:
            HA1 r13 = (defpackage.HA1) r13
            java.util.List r2 = r13.a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L55:
            if (r6 >= r4) goto L7c
            java.lang.Object r7 = r2.get(r6)
            OA1 r7 = (defpackage.OA1) r7
            if (r11 == 0) goto L71
            boolean r8 = r7.b()
            if (r8 != 0) goto L6f
            boolean r8 = r7.h
            if (r8 != 0) goto L6f
            boolean r7 = r7.d
            if (r7 == 0) goto L6f
            r7 = r3
            goto L75
        L6f:
            r7 = r5
            goto L75
        L71:
            boolean r7 = defpackage.AbstractC2827aT2.a(r7)
        L75:
            if (r7 != 0) goto L79
            r2 = r5
            goto L7d
        L79:
            int r6 = r6 + 1
            goto L55
        L7c:
            r2 = r3
        L7d:
            if (r2 == 0) goto L3c
            java.util.List r10 = r13.a
            java.lang.Object r10 = r10.get(r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC3380cg2.b(Ad2, boolean, IA1, CS):java.lang.Object");
    }

    public static /* synthetic */ Object c(C0017Ad2 c0017Ad2, IA1 ia1, CS cs, int i) {
        boolean z = (i & 1) != 0;
        if ((i & 2) != 0) {
            ia1 = IA1.O;
        }
        return b(c0017Ad2, z, ia1, cs);
    }

    public static Object d(C0329Dd2 c0329Dd2, C2965b12 c2965b12, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs, int i) {
        InterfaceC1063Kf0 interfaceC1063Kf0 = c2965b12;
        if ((i & 4) != 0) {
            interfaceC1063Kf0 = a;
        }
        Object c = AbstractC5815mP0.c(new C2879ag2(c0329Dd2, interfaceC1063Kf0, null, null, interfaceC0543Ff0, null), cs);
        return c == EnumC7579tT.N ? c : C0589Fq2.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007b, code lost:
    
        r0 = r12.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        if (r9 >= r0) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r10 = (defpackage.OA1) r12.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        if (r10.b() != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:
    
        if (defpackage.AbstractC2827aT2.g(r10, r8.R.j0, r8.e()) == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a1, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a2, code lost:
    
        r0 = defpackage.IA1.P;
        r1.Q = r8;
        r1.R = r3;
        r1.T = 2;
        r0 = r8.b(r0, r1);
        r1 = r1;
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00af, code lost:
    
        if (r0 != r2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
    
        return r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00af -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(C0017Ad2 c0017Ad2, IA1 ia1, CS cs) {
        C3130bg2 c3130bg2;
        int i;
        C0017Ad2 c0017Ad22;
        C3130bg2 c3130bg22;
        IA1 ia12;
        C0017Ad2 c0017Ad23;
        IA1 ia13;
        C3130bg2 c3130bg23;
        HA1 ha1;
        int size;
        int i2;
        Object b;
        if (cs instanceof C3130bg2) {
            C3130bg2 c3130bg24 = (C3130bg2) cs;
            int i3 = c3130bg24.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3130bg24.T = i3 - Integer.MIN_VALUE;
                c3130bg2 = c3130bg24;
                Object obj = c3130bg2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3130bg2.T;
                if (i != 0) {
                    LX2.c(obj);
                    c0017Ad22 = c0017Ad2;
                    c3130bg22 = c3130bg2;
                    ia12 = ia1;
                    c3130bg22.Q = c0017Ad22;
                    c3130bg22.R = ia12;
                    c3130bg22.T = 1;
                    b = c0017Ad22.b(ia12, c3130bg22);
                    if (b != enumC7579tT) {
                    }
                } else if (i == 1) {
                    ia13 = c3130bg2.R;
                    C0017Ad2 c0017Ad24 = c3130bg2.Q;
                    LX2.c(obj);
                    c3130bg23 = c3130bg2;
                    c0017Ad23 = c0017Ad24;
                    ha1 = (HA1) obj;
                    List list = ha1.a;
                    size = list.size();
                    i2 = 0;
                    while (true) {
                        List list2 = ha1.a;
                        if (i2 >= size) {
                        }
                        i2++;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ia13 = c3130bg2.R;
                    C0017Ad2 c0017Ad25 = c3130bg2.Q;
                    LX2.c(obj);
                    C3130bg2 c3130bg25 = c3130bg2;
                    C0017Ad2 c0017Ad26 = c0017Ad25;
                    IA1 ia14 = ia13;
                    c3130bg22 = c3130bg25;
                    ia12 = ia14;
                    List list3 = ((HA1) obj).a;
                    int size2 = list3.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        if (((OA1) list3.get(i4)).b()) {
                            return null;
                        }
                    }
                    c0017Ad22 = c0017Ad26;
                    c3130bg22.Q = c0017Ad22;
                    c3130bg22.R = ia12;
                    c3130bg22.T = 1;
                    b = c0017Ad22.b(ia12, c3130bg22);
                    if (b != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0017Ad23 = c0017Ad22;
                    obj = b;
                    C3130bg2 c3130bg26 = c3130bg22;
                    ia13 = ia12;
                    c3130bg23 = c3130bg26;
                    ha1 = (HA1) obj;
                    List list4 = ha1.a;
                    size = list4.size();
                    i2 = 0;
                    while (true) {
                        List list22 = ha1.a;
                        if (i2 >= size) {
                            return list22.get(0);
                        }
                        if (!AbstractC2827aT2.b((OA1) list4.get(i2))) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        c3130bg2 = new DS(cs);
        Object obj2 = c3130bg2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3130bg2.T;
        if (i != 0) {
        }
    }
}
