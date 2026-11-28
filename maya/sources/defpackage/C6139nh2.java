package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.termux.live.TerminalStopReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: nh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6139nh2 {
    public static final C6139nh2 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final ArrayList c = new ArrayList();
    public static final AtomicInteger d = new AtomicInteger(0);
    public static final LinkedHashMap e = new LinkedHashMap();
    public static volatile Context f;
    public static final M92 g;
    public static final M92 h;
    public static final M92 i;
    public static final M92 j;
    public static final M92 k;
    public static final M92 l;
    public static final C8601xY1 m;
    public static final C8601xY1 n;
    public static volatile boolean o;
    public static volatile boolean p;
    public static final AtomicBoolean q;
    public static final C4181ft r;
    public static volatile long s;
    public static volatile boolean t;
    public static volatile long u;
    public static final HashSet v;
    public static volatile long w;
    public static final ArrayList x;
    public static final AtomicInteger y;

    /* JADX WARN: Type inference failed for: r0v0, types: [nh2, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(0L);
        g = b2;
        h = b2;
        M92 b3 = AbstractC8066vP2.b(0);
        i = b3;
        j = b3;
        M92 b4 = AbstractC8066vP2.b(Boolean.FALSE);
        k = b4;
        l = b4;
        C8601xY1 c2 = AbstractC4315gP2.c(0, 8, 0, 5);
        m = c2;
        n = c2;
        q = new AtomicBoolean(false);
        r = AbstractC5607lZ2.a(-1, 0, 6);
        v = new HashSet();
        x = new ArrayList();
        y = new AtomicInteger(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0091 -> B:11:0x0033). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C2420Xg2 c2420Xg2, CS cs) {
        C3885eh2 c3885eh2;
        int i2;
        Context context;
        int i3;
        int i4;
        int i5;
        C2420Xg2 c2420Xg22;
        Context context2;
        if (cs instanceof C3885eh2) {
            C3885eh2 c3885eh22 = (C3885eh2) cs;
            int i6 = c3885eh22.V;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c3885eh22.V = i6 - Integer.MIN_VALUE;
                c3885eh2 = c3885eh22;
                Object obj = c3885eh2.U;
                Object obj2 = EnumC7579tT.N;
                i2 = c3885eh2.V;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i2 != 0) {
                    LX2.c(obj);
                    context = f;
                    if (context != null && AbstractC1177Lh2.a()) {
                        i3 = 6;
                        i4 = 0;
                        if (i4 < i3) {
                        }
                    }
                    return c0589Fq2;
                }
                if (i2 == 1) {
                    i5 = c3885eh2.T;
                    i3 = c3885eh2.S;
                    context2 = c3885eh2.R;
                    c2420Xg22 = c3885eh2.Q;
                    LX2.c(obj);
                    if (!c2420Xg22.q) {
                    }
                    return c0589Fq2;
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i5 = c3885eh2.T;
                i3 = c3885eh2.S;
                context2 = c3885eh2.R;
                c2420Xg22 = c3885eh2.Q;
                LX2.c(obj);
                context = context2;
                i4 = i5 + 1;
                c2420Xg2 = c2420Xg22;
                if (i4 < i3 && !c2420Xg2.q) {
                    q13 q13Var = q13.b0;
                    List singletonList = Collections.singletonList(c2420Xg2);
                    c3885eh2.Q = c2420Xg2;
                    c3885eh2.R = context;
                    c3885eh2.S = i3;
                    c3885eh2.T = i4;
                    c3885eh2.V = 1;
                    if (q13Var.A(context, singletonList, c3885eh2) != obj2) {
                        return obj2;
                    }
                    c2420Xg22 = c2420Xg2;
                    i5 = i4;
                    context2 = context;
                    if (!c2420Xg22.q) {
                        c3885eh2.Q = c2420Xg22;
                        c3885eh2.R = context2;
                        c3885eh2.S = i3;
                        c3885eh2.T = i5;
                        c3885eh2.V = 2;
                        if (AbstractC4040fJ2.d(300L, c3885eh2) == obj2) {
                            return obj2;
                        }
                        context = context2;
                        i4 = i5 + 1;
                        c2420Xg2 = c2420Xg22;
                        if (i4 < i3) {
                            q13 q13Var2 = q13.b0;
                            List singletonList2 = Collections.singletonList(c2420Xg2);
                            c3885eh2.Q = c2420Xg2;
                            c3885eh2.R = context;
                            c3885eh2.S = i3;
                            c3885eh2.T = i4;
                            c3885eh2.V = 1;
                            if (q13Var2.A(context, singletonList2, c3885eh2) != obj2) {
                            }
                        }
                    }
                }
                return c0589Fq2;
            }
        }
        c3885eh2 = new DS(cs);
        Object obj3 = c3885eh2.U;
        Object obj22 = EnumC7579tT.N;
        i2 = c3885eh2.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C2420Xg2 c2420Xg2, CS cs) {
        C4387gh2 c4387gh2;
        EnumC7579tT enumC7579tT;
        int i2;
        C2420Xg2 c2420Xg22;
        C0973Ji2 c0973Ji2;
        boolean d0;
        C4638hh2 c4638hh2;
        C6139nh2 c6139nh2 = a;
        if (cs instanceof C4387gh2) {
            C4387gh2 c4387gh22 = (C4387gh2) cs;
            int i3 = c4387gh22.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4387gh22.U = i3 - Integer.MIN_VALUE;
                c4387gh2 = c4387gh22;
                Object obj = c4387gh2.T;
                enumC7579tT = EnumC7579tT.N;
                i2 = c4387gh2.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    c2420Xg22 = c2420Xg2;
                    c0973Ji2 = c2420Xg2.g;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0973Ji2 = c4387gh2.S;
                    C2420Xg2 c2420Xg23 = c4387gh2.R;
                    C6139nh2 c6139nh22 = c4387gh2.Q;
                    LX2.c(obj);
                    c2420Xg22 = c2420Xg23;
                    c6139nh2 = c6139nh22;
                }
                do {
                    d0 = c0973Ji2.e.d0();
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (d0) {
                        C4395gj2 c4395gj2 = C4395gj2.a;
                        if (C4395gj2.g(c0973Ji2)) {
                            c4638hh2 = new C4638hh2(c0973Ji2, null);
                            c4387gh2.Q = c6139nh2;
                            c4387gh2.R = c2420Xg22;
                            c4387gh2.S = c0973Ji2;
                            c4387gh2.U = 1;
                        } else if (!c0973Ji2.e.d0()) {
                            c6139nh2.getClass();
                            f(c2420Xg22, true);
                            return c0589Fq2;
                        }
                    }
                    c6139nh2.getClass();
                    f(c2420Xg22, false);
                    return c0589Fq2;
                } while (AbstractC6067nP2.e(15000L, c4638hh2, c4387gh2) != enumC7579tT);
                return enumC7579tT;
            }
        }
        c4387gh2 = new DS(cs);
        Object obj2 = c4387gh2.T;
        enumC7579tT = EnumC7579tT.N;
        i2 = c4387gh2.U;
        if (i2 != 0) {
        }
        do {
            d0 = c0973Ji2.e.d0();
            C0589Fq2 c0589Fq22 = C0589Fq2.a;
            if (d0) {
            }
            c6139nh2.getClass();
            f(c2420Xg22, false);
            return c0589Fq22;
        } while (AbstractC6067nP2.e(15000L, c4638hh2, c4387gh2) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:136|(1:137)|138|139|(1:141)(1:161)|142|(1:144)(1:160)|145|(1:147)(1:159)|148|(1:150)(1:158)|151|152|153|154) */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x03cd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x03ce, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0405  */
    /* JADX WARN: Type inference failed for: r0v13, types: [vd2, Jf0] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52, types: [int] */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r10v6, types: [q13] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kh2] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r9v16, types: [H30] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20, types: [H30] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0465 -> B:11:0x0467). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(CS cs) {
        ?? r2;
        int i2;
        int i3;
        ArrayList arrayList;
        Context context;
        C1588Pg2 c1588Pg2;
        List list;
        int i4;
        C5389kh2 c5389kh2;
        ?? r0;
        C6139nh2 c6139nh2;
        C5389kh2 c5389kh22;
        EnumC7579tT enumC7579tT;
        int i5;
        List list2;
        long i6;
        Object next;
        C2420Xg2 c2420Xg2;
        String b2;
        C6139nh2 c6139nh22;
        ArrayList arrayList2;
        List list3;
        C5389kh2 c5389kh23;
        int i7;
        C5389kh2 c5389kh24;
        List q0;
        ?? r9;
        boolean isEmpty;
        Object rk1;
        C6139nh2 c6139nh23 = a;
        if (cs instanceof C5389kh2) {
            C5389kh2 c5389kh25 = (C5389kh2) cs;
            int i8 = c5389kh25.X;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c5389kh25.X = i8 - Integer.MIN_VALUE;
                r2 = c5389kh25;
                Object obj = r2.W;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i2 = r2.X;
                Object obj2 = null;
                boolean z = false;
                boolean z2 = false;
                boolean z3 = true;
                z3 = true;
                if (i2 != 0) {
                    LX2.c(obj);
                    i3 = 0;
                    c5389kh24 = r2;
                    context = f;
                    if (context == null) {
                    }
                } else if (i2 == 1) {
                    i7 = r2.V;
                    i3 = r2.U;
                    List list4 = (List) r2.T;
                    arrayList2 = r2.S;
                    context = r2.R;
                    c6139nh22 = r2.Q;
                    LX2.c(obj);
                    c5389kh23 = r2;
                    list3 = list4;
                    ArrayList arrayList3 = arrayList2;
                    c1588Pg2 = (C1588Pg2) obj;
                    r0 = i7;
                    c6139nh23 = c6139nh22;
                    arrayList = arrayList3;
                    c5389kh2 = c5389kh23;
                    i4 = z2;
                    list = list3;
                    c6139nh23.getClass();
                    if (c1588Pg2.b) {
                    }
                    if (!c1588Pg2.a) {
                    }
                    e();
                    if (r0 != 0) {
                    }
                    c6139nh2 = c6139nh23;
                    c5389kh22 = c5389kh2;
                    enumC7579tT = enumC7579tT2;
                    i5 = i3;
                    list2 = list;
                    if (KJ2.c) {
                    }
                    if (!m()) {
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i9 = r2.U;
                    C6139nh2 c6139nh24 = r2.Q;
                    LX2.c(obj);
                    int i10 = i9;
                    boolean z4 = false;
                    Object obj3 = null;
                    C5389kh2 c5389kh26 = r2;
                    boolean z5 = true;
                    EnumC7579tT enumC7579tT3 = enumC7579tT2;
                    char c2 = 2;
                    obj2 = obj3;
                    z = z4;
                    c6139nh23 = c6139nh24;
                    i3 = i10;
                    C5389kh2 c5389kh27 = c5389kh26;
                    z3 = z5;
                    c5389kh24 = c5389kh27;
                    enumC7579tT2 = enumC7579tT3;
                    context = f;
                    if (context == null) {
                        return C0589Fq2.a;
                    }
                    c6139nh23.getClass();
                    ArrayList arrayList4 = c;
                    synchronized (arrayList4) {
                        q0 = SK.q0(arrayList4);
                    }
                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                    boolean z6 = (MainActivity.l0 || p) ? z3 ? 1 : 0 : z;
                    boolean z7 = ((o && MainActivity.l0) || p) ? z3 ? 1 : 0 : z;
                    arrayList = new ArrayList();
                    for (Object obj4 : q0) {
                        if (((C2420Xg2) obj4).b()) {
                            arrayList.add(obj4);
                        }
                    }
                    if (((arrayList.isEmpty() ? 1 : 0) ^ (z3 ? 1 : 0)) != 0 && !z6 && AbstractC1177Lh2.a()) {
                        NotificationManager notificationManager = new C0136Bh1(context).a;
                        if (AbstractC9137zh1.a(notificationManager)) {
                            try {
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            rk1 = AbstractC0032Ah1.i(notificationManager, "maya_terminal");
                            if (rk1 instanceof RK1) {
                                rk1 = obj2;
                            }
                            NotificationChannel notificationChannel = (NotificationChannel) rk1;
                            if (notificationChannel == null || notificationChannel.getImportance() != 0) {
                                r0 = z3 ? 1 : 0;
                                if (!AbstractC1177Lh2.a()) {
                                    r9 = H30.N;
                                } else if (z7) {
                                    r9 = new ArrayList();
                                    for (Object obj5 : q0) {
                                        C2420Xg2 c2420Xg22 = (C2420Xg2) obj5;
                                        if (c2420Xg22.a() || !c2420Xg22.q) {
                                            r9.add(obj5);
                                        }
                                    }
                                } else {
                                    r9 = r0 != 0 ? arrayList : H30.N;
                                }
                                c1588Pg2 = new C1588Pg2(false, false, false, null, 15);
                                isEmpty = r9.isEmpty();
                                c5389kh2 = c5389kh24;
                                i4 = z;
                                list = r9;
                                if (((isEmpty ? 1 : 0) ^ (z3 ? 1 : 0)) != 0) {
                                    ?? r10 = q13.b0;
                                    c5389kh24.Q = c6139nh23;
                                    c5389kh24.R = context;
                                    c5389kh24.S = arrayList;
                                    c5389kh24.T = r9;
                                    c5389kh24.U = i3;
                                    c5389kh24.V = r0;
                                    c5389kh24.X = z3 ? 1 : 0;
                                    Object A = r10.A(context, r9, c5389kh24);
                                    if (A == enumC7579tT2) {
                                        return enumC7579tT2;
                                    }
                                    C6139nh2 c6139nh25 = c6139nh23;
                                    i7 = r0;
                                    obj = A;
                                    arrayList2 = arrayList;
                                    c6139nh22 = c6139nh25;
                                    c5389kh23 = c5389kh24;
                                    z2 = z;
                                    list3 = r9;
                                    ArrayList arrayList32 = arrayList2;
                                    c1588Pg2 = (C1588Pg2) obj;
                                    r0 = i7;
                                    c6139nh23 = c6139nh22;
                                    arrayList = arrayList32;
                                    c5389kh2 = c5389kh23;
                                    i4 = z2;
                                    list = list3;
                                }
                                c6139nh23.getClass();
                                if (c1588Pg2.b) {
                                    if (!t) {
                                        t = z3;
                                        u = SystemClock.elapsedRealtime();
                                        File file = W5.a;
                                        YK1.d("TERMINAL feed failed why=", c1588Pg2.d);
                                    }
                                    M92 m92 = k;
                                    Boolean bool = Boolean.TRUE;
                                    m92.getClass();
                                    m92.j(obj2, bool);
                                } else if (c1588Pg2.c) {
                                    if (t) {
                                        t = i4;
                                        File file2 = W5.a;
                                        W5.c("TERMINAL feed ok again after " + (SystemClock.elapsedRealtime() - u) + "ms");
                                    }
                                    M92 m922 = k;
                                    Boolean bool2 = Boolean.FALSE;
                                    m922.getClass();
                                    m922.j(obj2, bool2);
                                }
                                if (!c1588Pg2.a || c1588Pg2.b || ((list.isEmpty() ? 1 : 0) ^ z3) != 0) {
                                    e();
                                }
                                if (r0 != 0 || arrayList.isEmpty()) {
                                    c6139nh2 = c6139nh23;
                                    c5389kh22 = c5389kh2;
                                    enumC7579tT = enumC7579tT2;
                                    i5 = i3;
                                    list2 = list;
                                    if (KJ2.c) {
                                        KJ2.c = false;
                                        KJ2.e = "";
                                        new C0136Bh1(context).a.cancel(null, 7361);
                                    }
                                } else {
                                    Iterator it = arrayList.iterator();
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (it.hasNext()) {
                                            long j2 = ((C2420Xg2) next).j;
                                            List list5 = list;
                                            while (true) {
                                                Object next2 = it.next();
                                                list2 = list5;
                                                long j3 = ((C2420Xg2) next2).j;
                                                if (j2 < j3) {
                                                    j2 = j3;
                                                    next = next2;
                                                }
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                list5 = list2;
                                            }
                                            c2420Xg2 = (C2420Xg2) next;
                                            if (c2420Xg2 != null) {
                                                synchronized (c2420Xg2) {
                                                    b2 = c2420Xg2.k.i(SystemClock.elapsedRealtime() - c2420Xg2.j).b();
                                                }
                                                String str = (String) SK.M((List) c2420Xg2.A.getValue());
                                                if (str == null) {
                                                    str = "";
                                                }
                                                String h2 = IZ2.h(80, str);
                                                String h3 = IZ2.h(120, b2);
                                                boolean z8 = c2420Xg2.o == EnumC2883ah2.Q ? true : i4;
                                                String str2 = c2420Xg2.a + "|" + h2 + "|" + h3 + "|" + z8 + "|" + arrayList.size();
                                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                                long j4 = elapsedRealtime - KJ2.d;
                                                if ((!KJ2.c || !TX2.b(str2, KJ2.e) || j4 >= 30000) && (!KJ2.c || j4 >= 1000)) {
                                                    int size = arrayList.size();
                                                    NotificationManager notificationManager2 = (NotificationManager) context.getSystemService("notification");
                                                    enumC7579tT = enumC7579tT2;
                                                    c6139nh2 = c6139nh23;
                                                    c5389kh22 = c5389kh2;
                                                    NotificationChannel notificationChannel2 = new NotificationChannel("maya_terminal", AbstractC8320wQ2.h(context, R.string.toolsui_term_channel, new Object[i4]), 2);
                                                    notificationChannel2.setSound(null, null);
                                                    notificationChannel2.enableVibration(false);
                                                    notificationChannel2.setShowBadge(false);
                                                    notificationManager2.createNotificationChannel(notificationChannel2);
                                                    PendingIntent activity = PendingIntent.getActivity(context, 61, new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "terminal").addFlags(335544320), 201326592);
                                                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 62, new Intent(context, (Class<?>) TerminalStopReceiver.class).putExtra("terminal_seq", c2420Xg2.a).putExtra("terminal_force", z8), 201326592);
                                                    i5 = i3;
                                                    String j5 = AbstractC5894mj.j(AbstractC8320wQ2.h(context, R.string.toolsui_term_notice_title, new Object[0]), size > 1 ? AbstractC5894mj.i(" (", size, ")") : "");
                                                    String j6 = h3.length() > 0 ? AbstractC3830eU.j(h2, "\n", h3) : h2;
                                                    C6888qh1 c6888qh1 = new C6888qh1(context, "maya_terminal");
                                                    c6888qh1.v.icon = R.drawable.ic_stat_maya;
                                                    c6888qh1.e = C6888qh1.c(j5);
                                                    c6888qh1.f = C6888qh1.c(h3.length() > 0 ? h3 : h2);
                                                    C6510pB1 c6510pB1 = new C6510pB1(12);
                                                    c6510pB1.P = C6888qh1.c(j6);
                                                    c6888qh1.e(c6510pB1);
                                                    c6888qh1.j = -1;
                                                    c6888qh1.d(8);
                                                    c6888qh1.w = true;
                                                    c6888qh1.d(2);
                                                    c6888qh1.k = false;
                                                    c6888qh1.t = 90000L;
                                                    c6888qh1.g = activity;
                                                    c6888qh1.a(0, AbstractC8320wQ2.h(context, R.string.toolsui_term_notice_open, new Object[0]), activity);
                                                    c6888qh1.a(0, AbstractC8320wQ2.h(context, z8 ? R.string.toolsui_term_force : R.string.toolsui_term_notice_stop, new Object[0]), broadcast);
                                                    HT2.d(context, c6888qh1, "maya_terminal");
                                                    notificationManager2.notify(7361, c6888qh1.b());
                                                    Object rk12 = C0589Fq2.a;
                                                    KJ2.c = !(rk12 instanceof RK1);
                                                    KJ2.e = str2;
                                                    KJ2.d = elapsedRealtime;
                                                }
                                            }
                                            c6139nh2 = c6139nh23;
                                            c5389kh22 = c5389kh2;
                                            enumC7579tT = enumC7579tT2;
                                            i5 = i3;
                                        }
                                    } else {
                                        next = obj2;
                                    }
                                    list2 = list;
                                    c2420Xg2 = (C2420Xg2) next;
                                    if (c2420Xg2 != null) {
                                    }
                                    c6139nh2 = c6139nh23;
                                    c5389kh22 = c5389kh2;
                                    enumC7579tT = enumC7579tT2;
                                    i5 = i3;
                                }
                                if (!m()) {
                                    KJ2.c = false;
                                    KJ2.e = "";
                                    try {
                                        new C0136Bh1(context).a.cancel(null, 7361);
                                    } catch (Throwable unused) {
                                    }
                                    return C0589Fq2.a;
                                }
                                z4 = false;
                                int i11 = c1588Pg2.a ? 0 : i5 + 1;
                                if (c1588Pg2.b || list2.isEmpty()) {
                                    i6 = 5000;
                                    z5 = true;
                                } else {
                                    z5 = true;
                                    i6 = BU2.i(((i11 / 3) + 1) * 700, 2800L);
                                }
                                c2 = 2;
                                obj3 = null;
                                ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                                C6139nh2 c6139nh26 = c6139nh2;
                                c5389kh26 = c5389kh22;
                                c5389kh26.Q = c6139nh26;
                                c5389kh26.R = null;
                                c5389kh26.S = null;
                                c5389kh26.T = null;
                                c5389kh26.U = i11;
                                c5389kh26.X = 2;
                                Object e2 = AbstractC6067nP2.e(i6, abstractC8122vd2, c5389kh26);
                                enumC7579tT3 = enumC7579tT;
                                if (e2 == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                i10 = i11;
                                c6139nh24 = c6139nh26;
                                obj2 = obj3;
                                z = z4;
                                c6139nh23 = c6139nh24;
                                i3 = i10;
                                C5389kh2 c5389kh272 = c5389kh26;
                                z3 = z5;
                                c5389kh24 = c5389kh272;
                                enumC7579tT2 = enumC7579tT3;
                                context = f;
                                if (context == null) {
                                }
                            }
                        }
                    }
                    r0 = z;
                    if (!AbstractC1177Lh2.a()) {
                    }
                    c1588Pg2 = new C1588Pg2(false, false, false, null, 15);
                    isEmpty = r9.isEmpty();
                    c5389kh2 = c5389kh24;
                    i4 = z;
                    list = r9;
                    if (((isEmpty ? 1 : 0) ^ (z3 ? 1 : 0)) != 0) {
                    }
                    c6139nh23.getClass();
                    if (c1588Pg2.b) {
                    }
                    if (!c1588Pg2.a) {
                    }
                    e();
                    if (r0 != 0) {
                    }
                    c6139nh2 = c6139nh23;
                    c5389kh22 = c5389kh2;
                    enumC7579tT = enumC7579tT2;
                    i5 = i3;
                    list2 = list;
                    if (KJ2.c) {
                    }
                    if (!m()) {
                    }
                }
            }
        }
        r2 = new DS(cs);
        Object obj6 = r2.W;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i2 = r2.X;
        Object obj22 = null;
        boolean z9 = false;
        boolean z22 = false;
        boolean z32 = true;
        z32 = true;
        if (i2 != 0) {
        }
    }

    public static void d(Context context, C0973Ji2 c0973Ji2, LJ0 lj0, int i2, boolean z, C5411kn0 c5411kn0, int i3) {
        String str;
        String str2;
        String str3;
        Object obj;
        C5411kn0 c5411kn02 = (i3 & 64) != 0 ? null : c5411kn0;
        f = context.getApplicationContext();
        if (z) {
            str = c0973Ji2.b;
            str2 = "/data/data/com.termux/files/home/.maya/live/";
            str3 = ".log";
        } else {
            str = c0973Ji2.b;
            str2 = "/data/data/com.termux/files/home/.maya/jobs/";
            str3 = ".log";
        }
        C2420Xg2 c2420Xg2 = new C2420Xg2(d.incrementAndGet(), c0973Ji2.b, lj0.a, lj0.b, lj0.c, i2, AbstractC1815Rl1.g(str2, str, str3), z, c0973Ji2, true, System.currentTimeMillis());
        c2420Xg2.y = c5411kn02;
        ArrayList arrayList = c;
        synchronized (arrayList) {
            arrayList.add(c2420Xg2);
            while (true) {
                ArrayList arrayList2 = c;
                if (arrayList2.size() <= 8) {
                    break;
                }
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (!((C2420Xg2) obj).a()) {
                            break;
                        }
                    }
                }
                C2420Xg2 c2420Xg22 = (C2420Xg2) obj;
                if (c2420Xg22 == null) {
                    c2420Xg22 = (C2420Xg2) SK.K(arrayList2);
                }
                arrayList2.remove(c2420Xg22);
            }
        }
        File file = W5.a;
        String str4 = lj0.a.N;
        String b2 = AbstractC8232w42.b(i2);
        String str5 = z ? "y" : "n";
        int i4 = c2420Xg2.a;
        StringBuilder o2 = AbstractC8195vw.o("TERMINAL run start place=", str4, " kind=", b2, " framed=");
        o2.append(str5);
        o2.append(" seq=");
        o2.append(i4);
        W5.c(o2.toString());
        AS as = b;
        KX2.d(as, null, 0, new C3384ch2(c2420Xg2, null), 3);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (s == 0 || elapsedRealtime - s >= 21600000) {
            s = elapsedRealtime;
            KX2.d(as, null, 0, new C3635dh2(context.getApplicationContext(), null), 3);
        }
        e();
        m.o(Integer.valueOf(c2420Xg2.a));
        i();
    }

    public static void e() {
        Object value;
        Integer valueOf;
        M92 m92 = g;
        do {
            value = m92.getValue();
        } while (!m92.h(value, Long.valueOf(((Number) value).longValue() + 1)));
        M92 m922 = i;
        ArrayList arrayList = c;
        synchronized (arrayList) {
            try {
                int i2 = 0;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((C2420Xg2) it.next()).b() && (i2 = i2 + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                valueOf = Integer.valueOf(i2);
            } catch (Throwable th) {
                throw th;
            }
        }
        m922.getClass();
        m922.j(null, valueOf);
    }

    public static void f(C2420Xg2 c2420Xg2, boolean z) {
        Integer c2;
        C3791eK0 c3791eK0;
        int i2;
        Long l2;
        C0973Ji2 c0973Ji2 = c2420Xg2.g;
        synchronized (c2420Xg2) {
            try {
                if (c2420Xg2.a()) {
                    if (z) {
                        c2 = null;
                    } else {
                        C4395gj2 c4395gj2 = C4395gj2.a;
                        c2 = C4395gj2.c(c0973Ji2);
                    }
                    KJ0 kj0 = c2420Xg2.l.d;
                    if (c2 == null) {
                        c2 = kj0 != null ? kj0.b : null;
                    }
                    c2420Xg2.m = c2;
                    Long valueOf = c0973Ji2.f > 0 ? Long.valueOf(c0973Ji2.f - c0973Ji2.d) : null;
                    if (kj0 != null && (l2 = kj0.c) != null) {
                        valueOf = Long.valueOf(l2.longValue() / 1000);
                    }
                    c2420Xg2.n = valueOf;
                    c2420Xg2.p = c0973Ji2.f > 0 ? c0973Ji2.f : SystemClock.elapsedRealtime();
                    LinkedHashMap linkedHashMap = e;
                    synchronized (linkedHashMap) {
                        c3791eK0 = (C3791eK0) linkedHashMap.get(c2420Xg2.b);
                    }
                    if (c2420Xg2.m == null) {
                        i2 = 5;
                    } else {
                        long j2 = c2420Xg2.p;
                        MZ2 mz2 = C4293gK0.a;
                        if (c3791eK0 != null && c3791eK0.a <= j2) {
                            mz2 = new C4544hK0(c3791eK0.b);
                        }
                        i2 = mz2 instanceof C4544hK0 ? 4 : 3;
                    }
                    c2420Xg2.C = i2;
                    if (c2420Xg2.o == EnumC2883ah2.Q || c2420Xg2.o == EnumC2883ah2.O) {
                        c2420Xg2.o = EnumC2883ah2.N;
                    }
                    File file = W5.a;
                    String str = c2420Xg2.c.N;
                    String b2 = AbstractC8232w42.b(c2420Xg2.B);
                    String lowerCase = AbstractC2628Zg2.m(c2420Xg2.C).toLowerCase(Locale.ROOT);
                    Object obj = c2420Xg2.m;
                    if (obj == null) {
                        obj = "-";
                    }
                    Object obj2 = c2420Xg2.n;
                    if (obj2 == null) {
                        obj2 = "-";
                    }
                    int i3 = c2420Xg2.u;
                    long j3 = c2420Xg2.v;
                    int i4 = c2420Xg2.a;
                    StringBuilder o2 = AbstractC8195vw.o("TERMINAL run end place=", str, " kind=", b2, " status=");
                    o2.append(lowerCase);
                    o2.append(" rc=");
                    o2.append(obj);
                    o2.append(" ms=");
                    o2.append(obj2);
                    o2.append(" reads=");
                    o2.append(i3);
                    o2.append(" bytes=");
                    o2.append(j3);
                    o2.append(" seq=");
                    o2.append(i4);
                    W5.c(o2.toString());
                    e();
                    i();
                    KX2.d(b, null, 0, new C4136fh2(c2420Xg2, null), 3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static C2420Xg2 g(String str) {
        Object obj;
        C2420Xg2 c2420Xg2;
        ArrayList arrayList = c;
        synchronized (arrayList) {
            try {
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    if (TX2.b(((C2420Xg2) obj).b, str)) {
                        break;
                    }
                }
                c2420Xg2 = (C2420Xg2) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2420Xg2;
    }

    public static void h(String str, boolean z, boolean z2) {
        C2420Xg2 g2 = g(str);
        if (g2 != null && z && g2.C == 1 && !z2) {
            g2.h = false;
            g2.C = 2;
            e();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [vd2, Jf0] */
    public static void i() {
        if (q.compareAndSet(false, true)) {
            KX2.d(b, null, 0, new AbstractC8122vd2(2, null), 3);
        } else {
            r.o(C0589Fq2.a);
        }
    }

    public static void j(String str) {
        C2420Xg2 g2 = g(str);
        if (g2 != null && g2.a()) {
            C0973Ji2 c0973Ji2 = g2.g;
            if (c0973Ji2.e.d0()) {
                return;
            }
            C4395gj2 c4395gj2 = C4395gj2.a;
            if (C4395gj2.g(c0973Ji2)) {
                return;
            }
            f(g2, true);
        }
    }

    public static Integer k(String str, double d2) {
        List<C2420Xg2> q0;
        if (!AbstractC1177Lh2.a()) {
            return null;
        }
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = c;
        synchronized (arrayList) {
            q0 = SK.q0(arrayList);
        }
        if (!q0.isEmpty()) {
            Iterator it = q0.iterator();
            while (it.hasNext()) {
                if (((C2420Xg2) it.next()).b()) {
                    break;
                }
            }
        }
        if (!q0.isEmpty()) {
            for (C2420Xg2 c2420Xg2 : q0) {
                if (!c2420Xg2.a() && c2420Xg2.p > 0 && elapsedRealtime - c2420Xg2.p < 15000) {
                    String replace = SK.R(AbstractC1564Pa2.d0(obj, new char[]{'\n'}, 0, 6), "\n", null, null, new C6428or1(new Object(), 18), 30).replace('\n', ' ');
                    int incrementAndGet = y.incrementAndGet();
                    ArrayList arrayList2 = x;
                    synchronized (arrayList2) {
                        arrayList2.add(new C2524Yg2(incrementAndGet, q(replace, d2), elapsedRealtime, replace));
                        while (true) {
                            ArrayList arrayList3 = x;
                            if (arrayList3.size() > 40) {
                                arrayList3.remove(0);
                            }
                        }
                    }
                    e();
                    return Integer.valueOf(incrementAndGet);
                }
            }
        }
        return null;
    }

    public static void l(int i2, double d2) {
        boolean z;
        ArrayList arrayList = x;
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                z = false;
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (((C2524Yg2) it.next()).a == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    ArrayList arrayList2 = x;
                    C2524Yg2 c2524Yg2 = (C2524Yg2) arrayList2.get(i3);
                    int q2 = q(c2524Yg2.b, d2);
                    if (q2 != c2524Yg2.d) {
                        arrayList2.set(i3, new C2524Yg2(c2524Yg2.a, q2, c2524Yg2.c, c2524Yg2.b));
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            e();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        if (com.getmaya.android.MainActivity.l0 == false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m() {
        List<C2420Xg2> q0;
        boolean z;
        ArrayList arrayList = c;
        synchronized (arrayList) {
            q0 = SK.q0(arrayList);
        }
        if (o) {
            C1310Mp0 c1310Mp0 = MainActivity.k0;
        }
        if (!p) {
            z = false;
            if (!q0.isEmpty()) {
                Iterator it = q0.iterator();
                while (it.hasNext()) {
                    if (((C2420Xg2) it.next()).C == 1) {
                        return true;
                    }
                }
            }
            if (z && !q0.isEmpty()) {
                for (C2420Xg2 c2420Xg2 : q0) {
                    if (c2420Xg2.a() || !c2420Xg2.q) {
                        return true;
                    }
                }
            }
            return !KJ2.c;
        }
        z = true;
        if (!q0.isEmpty()) {
        }
        if (z) {
            while (r0.hasNext()) {
            }
        }
        if (!KJ2.c) {
        }
    }

    public static void n(Context context) {
        boolean z;
        f = context.getApplicationContext();
        ArrayList arrayList = c;
        synchronized (arrayList) {
            z = false;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((C2420Xg2) it.next()).b()) {
                        z = true;
                        break;
                    }
                }
            }
        }
        if (z || KJ2.c) {
            i();
        }
    }

    public static void o(Context context, boolean z) {
        f = context.getApplicationContext();
        if (o && !z) {
            w = SystemClock.elapsedRealtime();
        }
        o = z;
        if (z) {
            i();
        } else {
            r.o(C0589Fq2.a);
        }
    }

    public static boolean p(String str) {
        String str2;
        boolean add;
        if (!((Boolean) AbstractC1177Lh2.c.getValue()).booleanValue()) {
            str2 = "user";
        } else if (!((Boolean) AbstractC1177Lh2.d.getValue()).booleanValue()) {
            str2 = "server";
        } else {
            if (str.length() <= 102400) {
                return true;
            }
            str2 = "too_big";
        }
        HashSet hashSet = v;
        synchronized (hashSet) {
            add = hashSet.add(str2);
        }
        if (!add) {
            return false;
        }
        File file = W5.a;
        W5.c("TERMINAL capture off why=".concat(str2));
        return false;
    }

    public static int q(String str, double d2) {
        if (d2 >= 1.0d) {
            return str.length();
        }
        int length = (int) (str.length() * BU2.j(d2, 0.0d, 1.0d));
        if (length <= 0) {
            return 0;
        }
        if (length >= str.length()) {
            return str.length();
        }
        if (!AbstractC5857mZ2.c(str.charAt(length))) {
            int i2 = length - 1;
            while (i2 >= 0 && !AbstractC5857mZ2.c(str.charAt(i2))) {
                i2--;
            }
            if (i2 >= 0) {
                length = i2;
            } else {
                int i3 = 0;
                while (true) {
                    if (i3 >= str.length()) {
                        break;
                    }
                    if (AbstractC5857mZ2.c(str.charAt(i3))) {
                        length = 0;
                        break;
                    }
                    i3++;
                }
            }
        }
        return length;
    }

    public static void r(int i2, Context context, boolean z) {
        Object obj;
        C2420Xg2 c2420Xg2;
        f = context.getApplicationContext();
        ArrayList arrayList = c;
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (((C2420Xg2) obj).a == i2) {
                            break;
                        }
                    }
                }
                c2420Xg2 = (C2420Xg2) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2420Xg2 != null && c2420Xg2.a()) {
            C3791eK0 c3791eK0 = new C3791eK0(SystemClock.elapsedRealtime(), z);
            LinkedHashMap linkedHashMap = e;
            synchronized (linkedHashMap) {
                linkedHashMap.put(c2420Xg2.b, c3791eK0);
                while (true) {
                    LinkedHashMap linkedHashMap2 = e;
                    if (linkedHashMap2.size() <= 32) {
                        break;
                    } else {
                        linkedHashMap2.remove(SK.J(linkedHashMap2.keySet()));
                    }
                }
            }
            c2420Xg2.o = z ? EnumC2883ah2.R : EnumC2883ah2.O;
            e();
            KX2.d(b, null, 0, new C5889mh2(z, c2420Xg2, c3791eK0, null), 3);
        }
    }

    public static void s(Context context) {
        Context applicationContext = context.getApplicationContext();
        KJ2.c = false;
        KJ2.e = "";
        try {
            new C0136Bh1(applicationContext).a.cancel(null, 7361);
        } catch (Throwable unused) {
        }
        e();
    }

    public static MZ2 t(C0973Ji2 c0973Ji2) {
        C3791eK0 c3791eK0;
        LinkedHashMap linkedHashMap = e;
        synchronized (linkedHashMap) {
            c3791eK0 = (C3791eK0) linkedHashMap.get(c0973Ji2.b);
        }
        if (c3791eK0 == null) {
            return C4293gK0.a;
        }
        long j2 = c0973Ji2.f;
        Long valueOf = Long.valueOf(j2);
        if (j2 <= 0) {
            valueOf = null;
        }
        return c3791eK0.a > (valueOf != null ? valueOf.longValue() : SystemClock.elapsedRealtime()) ? C4293gK0.a : new C4544hK0(c3791eK0.b);
    }

    public static ArrayList u() {
        List<C2420Xg2> q0;
        boolean z;
        C3134bh2 c3134bh2;
        ArrayList arrayList;
        long j2;
        ArrayList arrayList2;
        Iterator it;
        long j3;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList3 = c;
        synchronized (arrayList3) {
            q0 = SK.q0(arrayList3);
        }
        ArrayList arrayList4 = new ArrayList(UK.t(q0, 10));
        for (C2420Xg2 c2420Xg2 : q0) {
            arrayList4.add(new C1727Qp1(Long.valueOf(c2420Xg2.j), Long.valueOf(c2420Xg2.a() ? elapsedRealtime : Math.max(c2420Xg2.p, c2420Xg2.j))));
        }
        ArrayList arrayList5 = new ArrayList(UK.t(q0, 10));
        Iterator it2 = q0.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                TK.s();
                throw null;
            }
            C2420Xg2 c2420Xg22 = (C2420Xg2) next;
            Iterable k2 = TK.k(arrayList4);
            if (!(k2 instanceof Collection) || !((Collection) k2).isEmpty()) {
                C8954yy0 it3 = k2.iterator();
                while (it3.P) {
                    int a2 = it3.a();
                    if (a2 != i2 && ((Number) ((C1727Qp1) arrayList4.get(a2)).N).longValue() < ((Number) ((C1727Qp1) arrayList4.get(i2)).O).longValue() && ((Number) ((C1727Qp1) arrayList4.get(i2)).N).longValue() < ((Number) ((C1727Qp1) arrayList4.get(a2)).O).longValue()) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            synchronized (c2420Xg22) {
                int i4 = c2420Xg22.a;
                String str = c2420Xg22.x;
                List list = (List) c2420Xg22.A.getValue();
                int i5 = c2420Xg22.C;
                Integer num = c2420Xg22.m;
                Long l2 = c2420Xg22.n;
                if (c2420Xg22.a()) {
                    arrayList2 = arrayList4;
                    it = it2;
                    arrayList = arrayList5;
                    j2 = elapsedRealtime;
                } else {
                    arrayList = arrayList5;
                    j2 = c2420Xg22.p;
                    arrayList2 = arrayList4;
                    it = it2;
                }
                j3 = elapsedRealtime;
                c3134bh2 = new C3134bh2(i4, str, list, i5, num, l2, j2 - c2420Xg22.j, c2420Xg22.o, c2420Xg22.k.i(elapsedRealtime - c2420Xg22.j), c2420Xg22.l.e, c2420Xg22.t, z, (List) ((C1727Qp1) c2420Xg22.z.getValue()).O, c2420Xg22.j);
            }
            ArrayList arrayList6 = arrayList;
            arrayList6.add(c3134bh2);
            arrayList5 = arrayList6;
            i2 = i3;
            arrayList4 = arrayList2;
            it2 = it;
            elapsedRealtime = j3;
        }
        return arrayList5;
    }
}
