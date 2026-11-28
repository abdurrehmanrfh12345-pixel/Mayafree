package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;

/* renamed from: d42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3479d42 {
    public static final C3479d42 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static final C4625he1 c = SN2.a();
    public static volatile boolean d;
    public static volatile Context e;
    public static final M92 f;
    public static final ME1 g;
    public static final M92 h;
    public static final ME1 i;
    public static final C7866uc0 j;
    public static F82 k;
    public static volatile long l;
    public static final Set m;
    public static String n;
    public static long o;
    public static volatile boolean p;
    public static volatile Set q;
    public static final ConcurrentLinkedQueue r;

    /* JADX WARN: Type inference failed for: r0v0, types: [d42, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(null);
        f = b2;
        g = new ME1(b2);
        M92 b3 = AbstractC8066vP2.b(new T32(false, null, 0L));
        h = b3;
        i = new ME1(b3);
        j = new C7866uc0(3);
        m = Collections.synchronizedSet(new HashSet());
        q = M30.N;
        r = new ConcurrentLinkedQueue();
    }

    public static final void a(C4950ix1 c4950ix1) {
        C5756mA1 c5756mA1;
        String str;
        A42 a42;
        C3479d42 c3479d42 = a;
        Context context = e;
        String str2 = null;
        C0204By1 n2 = context != null ? C0204By1.Y.n(context) : null;
        if (n2 == null || (c5756mA1 = ((C0308Cy1) n2.e.N.getValue()).a) == null || (str = c5756mA1.a) == null) {
            return;
        }
        C3299cM1 c3299cM1 = c4950ix1.b;
        if (c3299cM1 == null || !TX2.b(c3299cM1.b, "snakes")) {
            n = null;
            return;
        }
        C7482t42 d2 = AbstractC4214g03.d(c3299cM1, str);
        if (d2 == null) {
            return;
        }
        if (!TX2.b(n, d2.a)) {
            j.c();
            r.clear();
            if (d2.b()) {
                c(true);
            }
            n = d2.a;
            p = d2.b();
            q = d2.r;
        } else if (!p && d2.b()) {
            c(true);
        }
        p = d2.b();
        PX2 px2 = c4950ix1.a;
        if (px2 instanceof SL1) {
            OL1 ol1 = ((SL1) px2).a;
            boolean remove = m.remove(c3299cM1.a + "#" + ol1.a);
            String str3 = ol1.b;
            Integer num = d2.d;
            if (num != null) {
                int intValue = num.intValue();
                C6534pH1 c6534pH1 = Q42.a;
                str2 = String.valueOf(intValue);
            }
            boolean b2 = TX2.b(str3, str2);
            if (!b2) {
                try {
                    C5520lE c5520lE = C5520lE.a;
                    InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.y;
                    if (interfaceC0439Ef0 != null) {
                        interfaceC0439Ef0.a();
                    }
                } catch (Throwable unused) {
                }
            }
            int size = d2.g.size();
            int i2 = size - 1;
            C3857ea2 c3857ea2 = (C3857ea2) SK.N(i2, d2.g);
            if (!remove && c3857ea2 != null) {
                if (i2 == 0) {
                    int i3 = d2.c;
                    C5229k32 c5229k32 = C5229k32.c;
                    ArrayList arrayList = new ArrayList(i3);
                    for (int i4 = 0; i4 < i3; i4++) {
                        arrayList.add(0);
                    }
                    a42 = new A42(i3, arrayList, 0, 0, null, c5229k32, M30.N);
                } else {
                    a42 = ((C3857ea2) d2.g.get(size - 2)).j;
                }
                j.a(c3857ea2, a42, j(d2), ol1.e && b2);
                c3479d42.k();
            }
            if (d2.b()) {
                c(false);
            }
        } else if ((px2 instanceof TL1) && d2.b() && !d2.a()) {
            Iterator it = SK.j0(AbstractC7835uU1.e(d2.r, q)).iterator();
            while (it.hasNext()) {
                int intValue2 = ((Number) it.next()).intValue();
                Integer num2 = d2.d;
                if (num2 == null || intValue2 != num2.intValue()) {
                    r.add("[SYSTEM EVENT - Saanp seedhi dost ke saath] " + FZ2.d(d2.c(intValue2)) + " game chhod ke chala gaya: ab uski baari nahi aayegi, baaki khiladi khelte rahenge. Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Chaho to ek chhoti line bolo, apne andaaz me, warna chup. Koi tool mat chalao.");
                    c3479d42.k();
                }
            }
        }
        q = d2.r;
    }

    public static boolean b() {
        C7482t42 c7482t42 = (C7482t42) f.getValue();
        return (c7482t42 == null || !c7482t42.b() || c7482t42.a()) ? false : true;
    }

    public static void c(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (z || currentTimeMillis - o >= 60000) {
            o = currentTimeMillis;
            try {
                C0261Cm2 c0261Cm2 = C0261Cm2.a;
                C0261Cm2.a(N32.s);
            } catch (Throwable unused) {
            }
        }
    }

    public static S32 d(ZZ2 zz2, C6483p42 c6483p42) {
        M92 m92 = h;
        T32 a2 = T32.a((T32) m92.getValue(), false, zz2, System.currentTimeMillis(), 1);
        m92.getClass();
        m92.j(null, a2);
        return new S32(zz2, c6483p42);
    }

    public static String f(ZZ2 zz2) {
        if (zz2 instanceof Q32) {
            return YK1.i(((Q32) zz2).a).toLowerCase(Locale.ROOT);
        }
        if (zz2 instanceof R32) {
            return ((R32) zz2).a;
        }
        if (zz2.equals(P32.a)) {
            return "offline";
        }
        if (zz2.equals(P32.c)) {
            return "timeout";
        }
        if (zz2.equals(P32.b)) {
            return "roll_unknown";
        }
        throw new RuntimeException();
    }

    public static Object i(String str, CS cs) {
        Context context = e;
        C0204By1 n2 = context != null ? C0204By1.Y.n(context) : null;
        if (n2 == null) {
            return C3948ex1.a;
        }
        C3299cM1 c3299cM1 = (C3299cM1) n2.i.N.getValue();
        return c3299cM1 == null ? new C3697dx1("room_closed") : n2.K(str, c3299cM1.a, cs);
    }

    public static ArrayList j(C7482t42 c7482t42) {
        int i2 = c7482t42.c;
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        while (i3 < i2) {
            Integer num = c7482t42.d;
            arrayList.add((num != null && i3 == num.intValue()) ? new C5824mR1(1) : new C5824mR1(3, c7482t42.c(i3)));
            i3++;
        }
        return arrayList;
    }

    public static void l(String str) {
        try {
            File file = W5.a;
            W5.c("PLAY snakes " + str);
        } catch (Throwable unused) {
        }
    }

    public final void g(Context context) {
        if (d) {
            return;
        }
        synchronized (this) {
            if (d) {
                return;
            }
            d = true;
            e = context.getApplicationContext();
            C3204bz1.a.a("snakes", C3249cA.e);
            C0204By1 n2 = C0204By1.Y.n(context.getApplicationContext());
            AS as = b;
            KX2.d(as, null, 0, new W32(n2, null), 3);
            KX2.d(as, null, 0, new X32(n2, null), 3);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(2:3|(4:5|6|7|8))|7|8) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(2:3|(4:5|6|7|8))|314|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x04b3, code lost:
    
        if (defpackage.TX2.b(r2.b, "turn_left") != false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x06e4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0307, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x00b7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x013d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0048. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0492 A[Catch: all -> 0x06b3, TryCatch #17 {all -> 0x06b3, blocks: (B:98:0x048e, B:100:0x0492, B:102:0x04a3, B:104:0x04ad), top: B:97:0x048e }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04be A[Catch: all -> 0x05a1, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x05a1, blocks: (B:95:0x048a, B:109:0x04be), top: B:94:0x048a }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x036a A[Catch: all -> 0x06c3, TryCatch #4 {all -> 0x06c3, blocks: (B:123:0x0366, B:125:0x036a, B:126:0x0370, B:129:0x0379, B:221:0x0313, B:223:0x0317, B:225:0x0326, B:236:0x0349), top: B:220:0x0313 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0379 A[Catch: all -> 0x06c3, TRY_LEAVE, TryCatch #4 {all -> 0x06c3, blocks: (B:123:0x0366, B:125:0x036a, B:126:0x0370, B:129:0x0379, B:221:0x0313, B:223:0x0317, B:225:0x0326, B:236:0x0349), top: B:220:0x0313 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0383 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c4 A[Catch: all -> 0x0307, TRY_ENTER, TryCatch #7 {all -> 0x0307, blocks: (B:200:0x02fd, B:208:0x02c4, B:214:0x02e0, B:228:0x032d, B:234:0x0344), top: B:7:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0313 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x05e5 A[Catch: all -> 0x0587, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x0587, blocks: (B:17:0x0580, B:18:0x05aa, B:24:0x05e5, B:38:0x05b0, B:40:0x05b4, B:41:0x05be, B:44:0x05c9, B:47:0x05d4, B:49:0x05d8), top: B:16:0x0580 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x01f4 A[Catch: all -> 0x0222, TryCatch #2 {all -> 0x0222, blocks: (B:192:0x06cf, B:193:0x06df, B:196:0x06ec, B:242:0x070c, B:247:0x072f, B:251:0x074a, B:255:0x076c, B:263:0x01f0, B:265:0x01f4, B:267:0x0202, B:268:0x0209, B:270:0x0217, B:274:0x0225, B:276:0x0231, B:281:0x024f, B:282:0x025b, B:292:0x0238, B:296:0x0248), top: B:262:0x01f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0202 A[Catch: all -> 0x0222, TryCatch #2 {all -> 0x0222, blocks: (B:192:0x06cf, B:193:0x06df, B:196:0x06ec, B:242:0x070c, B:247:0x072f, B:251:0x074a, B:255:0x076c, B:263:0x01f0, B:265:0x01f4, B:267:0x0202, B:268:0x0209, B:270:0x0217, B:274:0x0225, B:276:0x0231, B:281:0x024f, B:282:0x025b, B:292:0x0238, B:296:0x0248), top: B:262:0x01f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0209 A[Catch: all -> 0x0222, TryCatch #2 {all -> 0x0222, blocks: (B:192:0x06cf, B:193:0x06df, B:196:0x06ec, B:242:0x070c, B:247:0x072f, B:251:0x074a, B:255:0x076c, B:263:0x01f0, B:265:0x01f4, B:267:0x0202, B:268:0x0209, B:270:0x0217, B:274:0x0225, B:276:0x0231, B:281:0x024f, B:282:0x025b, B:292:0x0238, B:296:0x0248), top: B:262:0x01f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x05b0 A[Catch: all -> 0x0587, TryCatch #8 {all -> 0x0587, blocks: (B:17:0x0580, B:18:0x05aa, B:24:0x05e5, B:38:0x05b0, B:40:0x05b4, B:41:0x05be, B:44:0x05c9, B:47:0x05d4, B:49:0x05d8), top: B:16:0x0580 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x04f6 A[Catch: all -> 0x0594, TryCatch #18 {all -> 0x0594, blocks: (B:65:0x04e6, B:67:0x04f6, B:69:0x0503, B:71:0x052f), top: B:64:0x04e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v100 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [ee1] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v88 */
    /* JADX WARN: Type inference failed for: r7v9, types: [ee1] */
    /* JADX WARN: Type inference failed for: r7v98 */
    /* JADX WARN: Type inference failed for: r7v99 */
    /* JADX WARN: Type inference failed for: r8v0, types: [P32] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v4, types: [M92] */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v55 */
    /* JADX WARN: Type inference failed for: r8v56 */
    /* JADX WARN: Type inference failed for: r8v65 */
    /* JADX WARN: Type inference failed for: r8v66 */
    /* JADX WARN: Type inference failed for: r8v67 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, boolean z2, CS cs) {
        Y32 y32;
        ?? r7;
        Object obj;
        boolean z3;
        C3948ex1 c3948ex1;
        boolean z4;
        Context context;
        ZZ2 zz2;
        C0204By1 c0204By1;
        String str;
        P32 p32;
        C3299cM1 c3299cM1;
        int c2;
        String str2;
        String str3;
        String j2;
        Set set;
        String str4;
        Integer i2;
        boolean z5;
        Integer num;
        String str5;
        int intValue;
        InterfaceC3872ee1 interfaceC3872ee1;
        C0204By1 c0204By12;
        M92 m92;
        S32 d2;
        AbstractC4701hx1 abstractC4701hx1;
        M92 m922;
        T32 a2;
        boolean z6;
        Integer num2;
        int intValue2;
        Integer num3;
        boolean z7;
        Integer num4;
        InterfaceC3872ee1 interfaceC3872ee12;
        InterfaceC3872ee1 interfaceC3872ee13;
        String str6;
        boolean z8;
        String str7;
        AbstractC2961b03 d3;
        InterfaceC3872ee1 interfaceC3872ee14;
        C6483p42 c6483p42;
        String sb;
        Set set2;
        String str8;
        int f2;
        String str9;
        String str10;
        boolean z9;
        String str11;
        C0740Hc1 c0740Hc1;
        String str12;
        boolean z10;
        C0204By1 c0204By13;
        M92 m923;
        P32 p322;
        String str13;
        Set set3;
        int i3;
        C3948ex1 c3948ex12;
        EnumC7579tT enumC7579tT;
        C0204By1 c0204By14;
        C3948ex1 c3948ex13;
        Object J;
        boolean z11;
        InterfaceC3872ee1 interfaceC3872ee15;
        String str14;
        boolean z12;
        int i4;
        String str15;
        C0204By1 c0204By15;
        C3299cM1 c3299cM12;
        C6483p42 c6483p422;
        InterfaceC3872ee1 interfaceC3872ee16;
        InterfaceC3872ee1 interfaceC3872ee17;
        InterfaceC3872ee1 interfaceC3872ee18;
        Integer num5;
        AbstractC4701hx1 abstractC4701hx12;
        C3948ex1 c3948ex14;
        String str16;
        boolean z13;
        String str17;
        InterfaceC3872ee1 interfaceC3872ee19;
        AbstractC4701hx1 abstractC4701hx13;
        int i5;
        InterfaceC3872ee1 interfaceC3872ee110;
        C0204By1 c0204By16;
        String str18;
        InterfaceC3872ee1 interfaceC3872ee111;
        ?? r8;
        String str19;
        C6483p42 c6483p423;
        int i6;
        ZZ2 r32;
        String str20;
        String str21;
        try {
            if (cs instanceof Y32) {
                y32 = (Y32) cs;
                int i7 = y32.b0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    y32.b0 = i7 - Integer.MIN_VALUE;
                    Object obj2 = y32.Z;
                    EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                    r7 = y32.b0;
                    ?? r82 = P32.b;
                    P32 p323 = P32.c;
                    C3948ex1 c3948ex15 = C3948ex1.b;
                    C3948ex1 c3948ex16 = C3948ex1.a;
                    Set set4 = m;
                    P32 p324 = P32.a;
                    M92 m924 = h;
                    C3479d42 c3479d42 = a;
                    C3948ex1 c3948ex17 = c3948ex16;
                    switch (r7) {
                        case 0:
                            LX2.c(obj2);
                            C4625he1 c4625he1 = c;
                            y32.S = c4625he1;
                            y32.Q = z;
                            y32.R = z2;
                            y32.b0 = 1;
                            if (c4625he1.d(y32, null) == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            z3 = z;
                            r7 = c4625he1;
                            c3948ex1 = c3948ex15;
                            z4 = z2;
                            try {
                                context = e;
                                if (context == null) {
                                    zz2 = r82;
                                    c0204By1 = C0204By1.Y.n(context);
                                } else {
                                    zz2 = r82;
                                    c0204By1 = null;
                                }
                                if (c0204By1 != null) {
                                    d2 = d(p324, null);
                                    interfaceC3872ee14 = r7;
                                } else {
                                    C5756mA1 c5756mA1 = ((C0308Cy1) c0204By1.e.N.getValue()).a;
                                    str = c5756mA1 != null ? c5756mA1.a : null;
                                    if (str == null) {
                                        str = "";
                                    }
                                    p32 = p324;
                                    c3299cM1 = (C3299cM1) c0204By1.i.N.getValue();
                                    if (z3) {
                                        c2 = AbstractC3211c03.c(c3299cM1, str);
                                        if (c2 == 0) {
                                            c2 = c3299cM1.d() ? 7 : 0;
                                        }
                                    } else {
                                        c2 = AbstractC3211c03.c(c3299cM1, str);
                                    }
                                    str2 = " turn=";
                                    int i8 = c2;
                                    if (i8 != 0) {
                                        d2 = d(new Q32(i8), null);
                                        interfaceC3872ee14 = r7;
                                    } else {
                                        String str22 = c3299cM1.a;
                                        str3 = "resend after turn_left seq=";
                                        j2 = c3299cM1.j(str);
                                        set = set4;
                                        T32 a3 = T32.a((T32) m924.getValue(), true, null, 0L, 6);
                                        m924.getClass();
                                        str4 = "#";
                                        m924.j(null, a3);
                                        try {
                                            i2 = c3299cM1.i(j2);
                                        } catch (Throwable th) {
                                            th = th;
                                            r82 = m924;
                                            r82.i(T32.a((T32) r82.getValue(), false, null, 0L, 6));
                                            throw th;
                                        }
                                        if (i2 != null) {
                                            str5 = " seq=";
                                            intValue = i2.intValue();
                                            interfaceC3872ee1 = r7;
                                            c0204By12 = c0204By1;
                                            m92 = m924;
                                            str6 = str;
                                            z8 = z3;
                                            if (i2 == null) {
                                                try {
                                                    int i9 = c3299cM1.f + 1;
                                                    StringBuilder sb2 = new StringBuilder("resumed a drawn roll ");
                                                    sb2.append(intValue);
                                                    str7 = str5;
                                                    sb2.append(str7);
                                                    sb2.append(i9);
                                                    l(sb2.toString());
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    r82 = m92;
                                                    r82.i(T32.a((T32) r82.getValue(), false, null, 0L, 6));
                                                    throw th;
                                                }
                                            } else {
                                                str7 = str5;
                                            }
                                            try {
                                                C3299cM1 c3299cM13 = (C3299cM1) c0204By12.i.N.getValue();
                                                d3 = AbstractC3211c03.d(c3299cM13, str6, intValue, z8);
                                                if (d3 instanceof C6733q42) {
                                                    m924 = m92;
                                                    try {
                                                        c6483p42 = (C6483p42) d3;
                                                        String str23 = c6483p42.a;
                                                        int i10 = c6483p42.b;
                                                        StringBuilder sb3 = new StringBuilder();
                                                        sb3.append(str23);
                                                        String str24 = str4;
                                                        sb3.append(str24);
                                                        sb3.append(i10);
                                                        sb = sb3.toString();
                                                        if (z4) {
                                                            set2 = set;
                                                            try {
                                                                set2.add(sb);
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                            }
                                                        } else {
                                                            set2 = set;
                                                        }
                                                        str8 = c6483p42.a;
                                                        f2 = c6483p42.f();
                                                        m92 = m924;
                                                        str9 = c6483p42.c;
                                                        str10 = c6483p42.d;
                                                        z9 = c6483p42.h;
                                                        str11 = str7;
                                                        c0740Hc1 = c6483p42.f;
                                                        str12 = c6483p42.e;
                                                        y32.S = interfaceC3872ee1;
                                                        y32.T = str6;
                                                        y32.U = c0204By12;
                                                        y32.V = sb;
                                                        y32.W = c6483p42;
                                                        y32.X = c3299cM13;
                                                        y32.Q = z8;
                                                        y32.R = z4;
                                                        y32.Y = intValue;
                                                        z10 = z4;
                                                        y32.b0 = 5;
                                                        c0204By13 = c0204By12;
                                                        m923 = m92;
                                                        p322 = p32;
                                                        str13 = str24;
                                                        set3 = set2;
                                                        i3 = intValue;
                                                        c3948ex12 = c3948ex1;
                                                        enumC7579tT = enumC7579tT2;
                                                        c0204By14 = c0204By12;
                                                        c3948ex13 = c3948ex17;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        r82 = m924;
                                                    }
                                                    try {
                                                        J = c0204By13.J(str8, f2, str9, str10, z9, c0740Hc1, str12, y32);
                                                        if (J == enumC7579tT) {
                                                            return enumC7579tT;
                                                        }
                                                        z11 = z10;
                                                        interfaceC3872ee15 = interfaceC3872ee1;
                                                        str14 = str6;
                                                        z12 = z8;
                                                        i4 = i3;
                                                        str15 = sb;
                                                        c0204By15 = c0204By14;
                                                        c3299cM12 = c3299cM13;
                                                        c6483p422 = c6483p42;
                                                        try {
                                                            abstractC4701hx12 = (AbstractC4701hx1) J;
                                                            c3948ex14 = c3948ex12;
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                        }
                                                        try {
                                                            if (abstractC4701hx12 instanceof C3697dx1) {
                                                                str16 = str13;
                                                                c3948ex17 = c3948ex13;
                                                            } else {
                                                                C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx12;
                                                                c3948ex17 = c3948ex13;
                                                                str16 = str13;
                                                                if (TX2.b(c3697dx1.a, "bad_request")) {
                                                                    if (!TX2.b(c3697dx1.c, "turn_left")) {
                                                                        break;
                                                                    }
                                                                    z13 = true;
                                                                    if (z13) {
                                                                        C2727a42 c2727a42 = new C2727a42(c0204By15, c3299cM12, null);
                                                                        y32.S = interfaceC3872ee15;
                                                                        y32.T = str14;
                                                                        y32.U = c0204By15;
                                                                        y32.V = str15;
                                                                        y32.W = abstractC4701hx12;
                                                                        y32.X = c6483p422;
                                                                        y32.Q = z12;
                                                                        y32.R = z11;
                                                                        y32.Y = i4;
                                                                        y32.b0 = 6;
                                                                        if (AbstractC6067nP2.e(2000L, c2727a42, y32) == enumC7579tT) {
                                                                            return enumC7579tT;
                                                                        }
                                                                        abstractC4701hx13 = abstractC4701hx12;
                                                                        i5 = i4;
                                                                        interfaceC3872ee110 = interfaceC3872ee15;
                                                                        c0204By16 = c0204By15;
                                                                        str18 = str14;
                                                                        try {
                                                                            AbstractC2961b03 d4 = AbstractC3211c03.d((C3299cM1) c0204By16.i.getValue(), str18, i5, z12);
                                                                            r8 = d4 instanceof C6483p42;
                                                                            int i11 = r8;
                                                                            try {
                                                                                if (r8 != 0) {
                                                                                    int f3 = ((C6483p42) d4).f();
                                                                                    i11 = f3;
                                                                                    if (f3 == c6483p422.f()) {
                                                                                        set3.remove(str15);
                                                                                        C6483p42 c6483p424 = (C6483p42) d4;
                                                                                        str19 = c6483p424.a + str16 + c6483p424.f();
                                                                                        if (z11) {
                                                                                            try {
                                                                                                set3.add(str19);
                                                                                            } catch (Throwable th6) {
                                                                                                th = th6;
                                                                                                r82 = m923;
                                                                                            }
                                                                                        }
                                                                                        int f4 = c6483p424.f();
                                                                                        String str25 = c6483p424.e;
                                                                                        StringBuilder sb4 = new StringBuilder(str3);
                                                                                        sb4.append(f4);
                                                                                        String str26 = str2;
                                                                                        sb4.append(str26);
                                                                                        sb4.append(str25);
                                                                                        l(sb4.toString());
                                                                                        String str27 = c6483p424.a;
                                                                                        int f5 = c6483p424.f();
                                                                                        String str28 = c6483p424.c;
                                                                                        String str29 = c6483p424.d;
                                                                                        boolean z14 = c6483p424.h;
                                                                                        C0740Hc1 c0740Hc12 = c6483p424.f;
                                                                                        String str30 = c6483p424.e;
                                                                                        y32.S = interfaceC3872ee110;
                                                                                        y32.T = str19;
                                                                                        y32.U = c6483p424;
                                                                                        interfaceC3872ee111 = interfaceC3872ee110;
                                                                                        try {
                                                                                            y32.V = null;
                                                                                            y32.W = null;
                                                                                            y32.X = null;
                                                                                            y32.Y = i5;
                                                                                            y32.b0 = 7;
                                                                                            str17 = str26;
                                                                                            Object J2 = c0204By16.J(str27, f5, str28, str29, z14, c0740Hc12, str30, y32);
                                                                                            if (J2 == enumC7579tT) {
                                                                                                return enumC7579tT;
                                                                                            }
                                                                                            c6483p423 = c6483p424;
                                                                                            i6 = i5;
                                                                                            obj2 = J2;
                                                                                            interfaceC3872ee19 = interfaceC3872ee111;
                                                                                            str21 = str27;
                                                                                            try {
                                                                                                abstractC4701hx12 = (AbstractC4701hx1) obj2;
                                                                                                i4 = i6;
                                                                                                c6483p422 = c6483p423;
                                                                                                str15 = str19;
                                                                                                r82 = str21;
                                                                                                if (abstractC4701hx12 instanceof C4199fx1) {
                                                                                                    r32 = null;
                                                                                                } else if (abstractC4701hx12 instanceof C3697dx1) {
                                                                                                    r32 = new R32(((C3697dx1) abstractC4701hx12).a);
                                                                                                } else if (TX2.b(abstractC4701hx12, c3948ex17)) {
                                                                                                    r32 = p322;
                                                                                                } else if (TX2.b(abstractC4701hx12, c3948ex14)) {
                                                                                                    r32 = p323;
                                                                                                } else {
                                                                                                    if (!(abstractC4701hx12 instanceof C4450gx1)) {
                                                                                                        throw new TL();
                                                                                                    }
                                                                                                    r32 = new R32(((C4450gx1) abstractC4701hx12).a);
                                                                                                }
                                                                                                if (r32 != null) {
                                                                                                    set3.remove(str15);
                                                                                                    l("move refused " + f(r32) + str11 + c6483p422.f() + " by_maya=" + c6483p422.h);
                                                                                                    d2 = d(r32, c6483p422);
                                                                                                    m923.i(T32.a((T32) m923.getValue(), false, null, 0L, 6));
                                                                                                } else {
                                                                                                    M92 m925 = m923;
                                                                                                    m925.i(T32.a((T32) m925.getValue(), false, null, 0L, 5));
                                                                                                    c(false);
                                                                                                    int f6 = c6483p422.f();
                                                                                                    String str31 = c6483p422.e;
                                                                                                    boolean z15 = c6483p422.h;
                                                                                                    C0740Hc1 c0740Hc13 = c6483p422.f;
                                                                                                    if (c0740Hc13 == null || (str20 = c0740Hc13.b) == null) {
                                                                                                        str20 = "-";
                                                                                                    }
                                                                                                    l("move sent seq=" + f6 + " roll=" + i4 + str17 + str31 + " by_maya=" + z15 + " end=" + str20);
                                                                                                    d2 = new S32(null, c6483p422);
                                                                                                    m925.i(T32.a((T32) m925.getValue(), false, null, 0L, 6));
                                                                                                }
                                                                                                interfaceC3872ee14 = interfaceC3872ee19;
                                                                                            } catch (Throwable th7) {
                                                                                                th = th7;
                                                                                                r82 = m923;
                                                                                            }
                                                                                        } catch (Throwable th8) {
                                                                                            th = th8;
                                                                                            r82 = m923;
                                                                                            r82.i(T32.a((T32) r82.getValue(), false, null, 0L, 6));
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (abstractC4701hx12 instanceof C4199fx1) {
                                                                                }
                                                                                if (r32 != null) {
                                                                                }
                                                                                interfaceC3872ee14 = interfaceC3872ee19;
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                            }
                                                                            InterfaceC3872ee1 interfaceC3872ee112 = interfaceC3872ee110;
                                                                            str17 = str2;
                                                                            i4 = i5;
                                                                            abstractC4701hx12 = abstractC4701hx13;
                                                                            interfaceC3872ee19 = interfaceC3872ee112;
                                                                            r82 = i11;
                                                                        } catch (Throwable th10) {
                                                                            th = th10;
                                                                            interfaceC3872ee111 = interfaceC3872ee110;
                                                                        }
                                                                    } else {
                                                                        str17 = str2;
                                                                        interfaceC3872ee19 = interfaceC3872ee15;
                                                                        r82 = str14;
                                                                        if (abstractC4701hx12 instanceof C4199fx1) {
                                                                        }
                                                                        if (r32 != null) {
                                                                        }
                                                                        interfaceC3872ee14 = interfaceC3872ee19;
                                                                    }
                                                                }
                                                            }
                                                            z13 = false;
                                                            if (z13) {
                                                            }
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            r82 = m923;
                                                            r82.i(T32.a((T32) r82.getValue(), false, null, 0L, 6));
                                                            throw th;
                                                        }
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        r82 = m923;
                                                        r82.i(T32.a((T32) r82.getValue(), false, null, 0L, 6));
                                                        throw th;
                                                    }
                                                } else {
                                                    try {
                                                        d2 = d(new Q32(((C6733q42) d3).a), null);
                                                        try {
                                                            T32 a4 = T32.a((T32) m92.getValue(), false, null, 0L, 6);
                                                            m92.getClass();
                                                            m92.j(null, a4);
                                                            interfaceC3872ee14 = interfaceC3872ee1;
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            obj = interfaceC3872ee1;
                                                            ((C4625he1) obj).f(null);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                        m924 = m92;
                                                    }
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                r82 = m92;
                                            }
                                            r82 = m924;
                                            r82.i(T32.a((T32) r82.getValue(), false, null, 0L, 6));
                                            throw th;
                                        }
                                        y32.S = r7;
                                        y32.T = str;
                                        y32.U = c0204By1;
                                        y32.V = c3299cM1;
                                        y32.W = j2;
                                        y32.X = i2;
                                        y32.Q = z3;
                                        y32.R = z4;
                                        y32.b0 = 2;
                                        Object E = c0204By1.E(str22, y32);
                                        if (E == enumC7579tT2) {
                                            return enumC7579tT2;
                                        }
                                        z5 = z4;
                                        obj2 = E;
                                        num = i2;
                                        r7 = r7;
                                        abstractC4701hx1 = (AbstractC4701hx1) obj2;
                                        m92 = m924;
                                        if (abstractC4701hx1 instanceof C4199fx1) {
                                            try {
                                                if (abstractC4701hx1 instanceof C3697dx1) {
                                                    str5 = " seq=";
                                                    if (TX2.b(((C3697dx1) abstractC4701hx1).a, "already")) {
                                                        JSONObject jSONObject = ((C3697dx1) abstractC4701hx1).d;
                                                        if (jSONObject != null) {
                                                            Integer num6 = new Integer(jSONObject.optInt("value", 0));
                                                            int intValue3 = num6.intValue();
                                                            if (1 > intValue3 || intValue3 >= 7) {
                                                                num6 = null;
                                                            }
                                                            if (num6 != null) {
                                                                intValue2 = num6.intValue();
                                                                interfaceC3872ee17 = r7;
                                                                num3 = new Integer(intValue2);
                                                                z4 = z5;
                                                                interfaceC3872ee16 = interfaceC3872ee17;
                                                                i2 = num;
                                                                r7 = interfaceC3872ee16;
                                                                if (num3 != null) {
                                                                }
                                                            }
                                                        }
                                                        y32.S = r7;
                                                        y32.T = str;
                                                        y32.U = c0204By1;
                                                        y32.V = c3299cM1;
                                                        y32.W = num;
                                                        y32.X = null;
                                                        y32.Q = z3;
                                                        y32.R = z5;
                                                        y32.b0 = 4;
                                                        obj2 = c3479d42.m(c0204By1, j2, y32);
                                                        if (obj2 == enumC7579tT2) {
                                                            return enumC7579tT2;
                                                        }
                                                        z6 = z3;
                                                        num2 = num;
                                                        interfaceC3872ee18 = r7;
                                                        num5 = (Integer) obj2;
                                                        if (num5 == null) {
                                                            intValue2 = num5.intValue();
                                                            num = num2;
                                                            z3 = z6;
                                                            interfaceC3872ee17 = interfaceC3872ee18;
                                                            num3 = new Integer(intValue2);
                                                            z4 = z5;
                                                            interfaceC3872ee16 = interfaceC3872ee17;
                                                            i2 = num;
                                                            r7 = interfaceC3872ee16;
                                                            if (num3 != null) {
                                                            }
                                                        } else {
                                                            m922 = m92;
                                                            d2 = d(zz2, null);
                                                            a2 = T32.a((T32) m922.getValue(), false, null, 0L, 6);
                                                            interfaceC3872ee13 = interfaceC3872ee18;
                                                        }
                                                    } else {
                                                        m922 = m92;
                                                        d2 = d(new R32(((C3697dx1) abstractC4701hx1).a), null);
                                                        a2 = T32.a((T32) m922.getValue(), false, null, 0L, 6);
                                                        interfaceC3872ee13 = r7;
                                                    }
                                                } else {
                                                    C3948ex1 c3948ex18 = c3948ex1;
                                                    P32 p325 = p32;
                                                    m922 = m92;
                                                    if (TX2.b(abstractC4701hx1, c3948ex17)) {
                                                        d2 = d(p325, null);
                                                        a2 = T32.a((T32) m922.getValue(), false, null, 0L, 6);
                                                        interfaceC3872ee13 = r7;
                                                    } else if (TX2.b(abstractC4701hx1, c3948ex18)) {
                                                        d2 = d(p323, null);
                                                        a2 = T32.a((T32) m922.getValue(), false, null, 0L, 6);
                                                        interfaceC3872ee13 = r7;
                                                    } else {
                                                        if (!(abstractC4701hx1 instanceof C4450gx1)) {
                                                            throw new TL();
                                                        }
                                                        d2 = d(new R32(((C4450gx1) abstractC4701hx1).a), null);
                                                        a2 = T32.a((T32) m922.getValue(), false, null, 0L, 6);
                                                        interfaceC3872ee13 = r7;
                                                    }
                                                }
                                                m922.i(a2);
                                                interfaceC3872ee14 = interfaceC3872ee13;
                                            } catch (Throwable th16) {
                                                th = th16;
                                                r82 = m92;
                                                r82.i(T32.a((T32) r82.getValue(), false, null, 0L, 6));
                                                throw th;
                                            }
                                        } else {
                                            num3 = new Integer(((C4199fx1) abstractC4701hx1).a.optInt("value", 0));
                                            int intValue4 = num3.intValue();
                                            if (1 > intValue4 || intValue4 >= 7) {
                                                num3 = null;
                                            }
                                            if (num3 == null) {
                                                y32.S = r7;
                                                y32.T = str;
                                                y32.U = c0204By1;
                                                y32.V = c3299cM1;
                                                y32.W = num;
                                                y32.X = null;
                                                y32.Q = z3;
                                                y32.R = z5;
                                                y32.b0 = 3;
                                                obj2 = c3479d42.m(c0204By1, j2, y32);
                                                if (obj2 == enumC7579tT2) {
                                                    return enumC7579tT2;
                                                }
                                                z7 = z3;
                                                num4 = num;
                                                interfaceC3872ee12 = r7;
                                                num3 = (Integer) obj2;
                                                z4 = z5;
                                                str5 = " seq=";
                                                i2 = num4;
                                                z3 = z7;
                                                r7 = interfaceC3872ee12;
                                                if (num3 != null) {
                                                    intValue = num3.intValue();
                                                    interfaceC3872ee1 = r7;
                                                    c0204By12 = c0204By1;
                                                    str6 = str;
                                                    z8 = z3;
                                                    if (i2 == null) {
                                                    }
                                                    C3299cM1 c3299cM132 = (C3299cM1) c0204By12.i.N.getValue();
                                                    d3 = AbstractC3211c03.d(c3299cM132, str6, intValue, z8);
                                                    if (d3 instanceof C6733q42) {
                                                    }
                                                    r82 = m924;
                                                    r82.i(T32.a((T32) r82.getValue(), false, null, 0L, 6));
                                                    throw th;
                                                }
                                                m922 = m92;
                                                d2 = d(zz2, null);
                                                a2 = T32.a((T32) m922.getValue(), false, null, 0L, 6);
                                                interfaceC3872ee13 = r7;
                                                m922.i(a2);
                                                interfaceC3872ee14 = interfaceC3872ee13;
                                            } else {
                                                z4 = z5;
                                                str5 = " seq=";
                                                interfaceC3872ee16 = r7;
                                                i2 = num;
                                                r7 = interfaceC3872ee16;
                                                if (num3 != null) {
                                                }
                                            }
                                        }
                                    }
                                }
                                ((C4625he1) interfaceC3872ee14).f(null);
                                return d2;
                            } catch (Throwable th17) {
                                th = th17;
                                obj = r7;
                                ((C4625he1) obj).f(null);
                                throw th;
                            }
                        case 1:
                            boolean z16 = y32.R;
                            z3 = y32.Q;
                            InterfaceC3872ee1 interfaceC3872ee113 = y32.S;
                            LX2.c(obj2);
                            z4 = z16;
                            c3948ex1 = c3948ex15;
                            r7 = interfaceC3872ee113;
                            context = e;
                            if (context == null) {
                            }
                            if (c0204By1 != null) {
                            }
                            ((C4625he1) interfaceC3872ee14).f(null);
                            return d2;
                        case 2:
                            boolean z17 = y32.R;
                            z3 = y32.Q;
                            Integer num7 = (Integer) y32.X;
                            String str32 = (String) y32.W;
                            C3299cM1 c3299cM14 = (C3299cM1) y32.V;
                            C0204By1 c0204By17 = (C0204By1) y32.U;
                            String str33 = y32.T;
                            InterfaceC3872ee1 interfaceC3872ee114 = y32.S;
                            LX2.c(obj2);
                            str4 = "#";
                            str2 = " turn=";
                            set = set4;
                            z5 = z17;
                            num = num7;
                            c3948ex1 = c3948ex15;
                            str = str33;
                            str3 = "resend after turn_left seq=";
                            j2 = str32;
                            zz2 = r82;
                            c0204By1 = c0204By17;
                            p32 = p324;
                            c3299cM1 = c3299cM14;
                            r7 = interfaceC3872ee114;
                            abstractC4701hx1 = (AbstractC4701hx1) obj2;
                            m92 = m924;
                            if (abstractC4701hx1 instanceof C4199fx1) {
                            }
                            break;
                        case 3:
                            boolean z18 = y32.R;
                            z7 = y32.Q;
                            num4 = (Integer) y32.W;
                            C3299cM1 c3299cM15 = (C3299cM1) y32.V;
                            C0204By1 c0204By18 = (C0204By1) y32.U;
                            String str34 = y32.T;
                            InterfaceC3872ee1 interfaceC3872ee115 = y32.S;
                            LX2.c(obj2);
                            str4 = "#";
                            str3 = "resend after turn_left seq=";
                            str2 = " turn=";
                            m92 = m924;
                            p32 = p324;
                            set = set4;
                            z5 = z18;
                            c3299cM1 = c3299cM15;
                            c3948ex1 = c3948ex15;
                            str = str34;
                            zz2 = r82;
                            c0204By1 = c0204By18;
                            interfaceC3872ee12 = interfaceC3872ee115;
                            num3 = (Integer) obj2;
                            z4 = z5;
                            str5 = " seq=";
                            i2 = num4;
                            z3 = z7;
                            r7 = interfaceC3872ee12;
                            if (num3 != null) {
                            }
                            break;
                        case 4:
                            boolean z19 = y32.R;
                            z6 = y32.Q;
                            num2 = (Integer) y32.W;
                            C3299cM1 c3299cM16 = (C3299cM1) y32.V;
                            C0204By1 c0204By19 = (C0204By1) y32.U;
                            String str35 = y32.T;
                            InterfaceC3872ee1 interfaceC3872ee116 = y32.S;
                            LX2.c(obj2);
                            str4 = "#";
                            str5 = " seq=";
                            str3 = "resend after turn_left seq=";
                            str2 = " turn=";
                            m92 = m924;
                            p32 = p324;
                            set = set4;
                            z5 = z19;
                            c3299cM1 = c3299cM16;
                            c3948ex1 = c3948ex15;
                            str = str35;
                            zz2 = r82;
                            c0204By1 = c0204By19;
                            interfaceC3872ee18 = interfaceC3872ee116;
                            num5 = (Integer) obj2;
                            if (num5 == null) {
                            }
                            break;
                        case 5:
                            int i12 = y32.Y;
                            boolean z20 = y32.R;
                            boolean z21 = y32.Q;
                            C3299cM1 c3299cM17 = (C3299cM1) y32.X;
                            C6483p42 c6483p425 = (C6483p42) y32.W;
                            String str36 = (String) y32.V;
                            C0204By1 c0204By110 = (C0204By1) y32.U;
                            String str37 = y32.T;
                            InterfaceC3872ee1 interfaceC3872ee117 = y32.S;
                            LX2.c(obj2);
                            str11 = " seq=";
                            str3 = "resend after turn_left seq=";
                            str2 = " turn=";
                            c3948ex12 = c3948ex15;
                            c3948ex13 = c3948ex17;
                            c0204By15 = c0204By110;
                            c3299cM12 = c3299cM17;
                            m923 = m924;
                            i4 = i12;
                            str15 = str36;
                            p322 = p324;
                            interfaceC3872ee15 = interfaceC3872ee117;
                            enumC7579tT = enumC7579tT2;
                            c6483p422 = c6483p425;
                            z12 = z21;
                            str14 = str37;
                            J = obj2;
                            str13 = "#";
                            set3 = set4;
                            z11 = z20;
                            abstractC4701hx12 = (AbstractC4701hx1) J;
                            c3948ex14 = c3948ex12;
                            if (abstractC4701hx12 instanceof C3697dx1) {
                            }
                            z13 = false;
                            if (z13) {
                            }
                            break;
                        case 6:
                            int i13 = y32.Y;
                            boolean z22 = y32.R;
                            boolean z23 = y32.Q;
                            C6483p42 c6483p426 = (C6483p42) y32.X;
                            AbstractC4701hx1 abstractC4701hx14 = (AbstractC4701hx1) y32.W;
                            String str38 = (String) y32.V;
                            C0204By1 c0204By111 = (C0204By1) y32.U;
                            String str39 = y32.T;
                            InterfaceC3872ee1 interfaceC3872ee118 = y32.S;
                            LX2.c(obj2);
                            i5 = i13;
                            str16 = "#";
                            str11 = " seq=";
                            str3 = "resend after turn_left seq=";
                            interfaceC3872ee110 = interfaceC3872ee118;
                            str2 = " turn=";
                            set3 = set4;
                            abstractC4701hx13 = abstractC4701hx14;
                            enumC7579tT = enumC7579tT2;
                            z11 = z22;
                            z12 = z23;
                            c6483p422 = c6483p426;
                            c0204By16 = c0204By111;
                            str18 = str39;
                            str15 = str38;
                            m923 = m924;
                            p322 = p324;
                            c3948ex14 = c3948ex15;
                            AbstractC2961b03 d42 = AbstractC3211c03.d((C3299cM1) c0204By16.i.getValue(), str18, i5, z12);
                            r8 = d42 instanceof C6483p42;
                            int i112 = r8;
                            if (r8 != 0) {
                            }
                            InterfaceC3872ee1 interfaceC3872ee1122 = interfaceC3872ee110;
                            str17 = str2;
                            i4 = i5;
                            abstractC4701hx12 = abstractC4701hx13;
                            interfaceC3872ee19 = interfaceC3872ee1122;
                            r82 = i112;
                            if (abstractC4701hx12 instanceof C4199fx1) {
                            }
                            if (r32 != null) {
                            }
                            interfaceC3872ee14 = interfaceC3872ee19;
                            ((C4625he1) interfaceC3872ee14).f(null);
                            return d2;
                        case 7:
                            int i14 = y32.Y;
                            C6483p42 c6483p427 = (C6483p42) y32.U;
                            String str40 = y32.T;
                            interfaceC3872ee19 = y32.S;
                            try {
                                LX2.c(obj2);
                                str11 = " seq=";
                                str17 = " turn=";
                                m923 = m924;
                                p322 = p324;
                                c3948ex14 = c3948ex15;
                                str19 = str40;
                                c6483p423 = c6483p427;
                                i6 = i14;
                                set3 = set4;
                                str21 = r82;
                                abstractC4701hx12 = (AbstractC4701hx1) obj2;
                                i4 = i6;
                                c6483p422 = c6483p423;
                                str15 = str19;
                                r82 = str21;
                                if (abstractC4701hx12 instanceof C4199fx1) {
                                }
                                if (r32 != null) {
                                }
                                interfaceC3872ee14 = interfaceC3872ee19;
                                ((C4625he1) interfaceC3872ee14).f(null);
                                return d2;
                            } catch (Throwable th18) {
                                th = th18;
                                break;
                            }
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (r7) {
            }
        } catch (Throwable th19) {
            th = th19;
            obj = y32;
        }
        y32 = new Y32(this, cs);
        Object obj22 = y32.Z;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        r7 = y32.b0;
        ?? r822 = P32.b;
        P32 p3232 = P32.c;
        C3948ex1 c3948ex152 = C3948ex1.b;
        C3948ex1 c3948ex162 = C3948ex1.a;
        Set set42 = m;
        P32 p3242 = P32.a;
        M92 m9242 = h;
        C3479d42 c3479d422 = a;
        C3948ex1 c3948ex172 = c3948ex162;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [vd2, Jf0] */
    public final synchronized void k() {
        l = System.nanoTime();
        F82 f82 = k;
        if (f82 == null || !f82.c()) {
            k = KX2.d(b, null, 0, new AbstractC8122vd2(2, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0075 -> B:10:0x0078). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(C0204By1 c0204By1, String str, CS cs) {
        C3228c42 c3228c42;
        int i2;
        int i3;
        C0204By1 c0204By12;
        int i4;
        C3228c42 c3228c422;
        String str2;
        Integer i5;
        if (cs instanceof C3228c42) {
            c3228c42 = (C3228c42) cs;
            int i6 = c3228c42.W;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c3228c42.W = i6 - Integer.MIN_VALUE;
                Object obj = c3228c42.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c3228c42.W;
                if (i2 != 0) {
                    LX2.c(obj);
                    i3 = 15;
                    c0204By12 = c0204By1;
                    i4 = 0;
                    c3228c422 = c3228c42;
                    str2 = str;
                    if (i4 >= i3) {
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = c3228c42.T;
                    int i7 = c3228c42.S;
                    String str3 = c3228c42.R;
                    C0204By1 c0204By13 = c3228c42.Q;
                    LX2.c(obj);
                    i3 = i7;
                    c0204By12 = c0204By13;
                    c3228c422 = c3228c42;
                    str2 = str3;
                    i4++;
                    if (i4 >= i3) {
                        return null;
                    }
                    C3299cM1 c3299cM1 = (C3299cM1) c0204By12.i.N.getValue();
                    if (c3299cM1 != null && (i5 = c3299cM1.i(str2)) != null) {
                        return new Integer(i5.intValue());
                    }
                    c3228c422.Q = c0204By12;
                    c3228c422.R = str2;
                    c3228c422.S = i3;
                    c3228c422.T = i4;
                    c3228c422.W = 1;
                    if (AbstractC4040fJ2.d(100L, c3228c422) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i4++;
                    if (i4 >= i3) {
                    }
                }
            }
        }
        c3228c42 = new C3228c42(this, cs);
        Object obj2 = c3228c42.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3228c42.W;
        if (i2 != 0) {
        }
    }
}
