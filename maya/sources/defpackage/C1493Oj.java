package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: Oj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1493Oj {
    public static final C1493Oj a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final C4625he1 c = SN2.a();
    public static final ET1 d = FT1.a(3);
    public static final InterfaceC3872ee1[] e;
    public static final C0454Ej f;
    public static final HashMap g;
    public static final AtomicBoolean h;
    public static final AtomicBoolean i;
    public static final Set j;
    public static final Set k;
    public static final Set l;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Oj] */
    static {
        InterfaceC3872ee1[] interfaceC3872ee1Arr = new InterfaceC3872ee1[32];
        for (int i2 = 0; i2 < 32; i2++) {
            interfaceC3872ee1Arr[i2] = SN2.a();
        }
        e = interfaceC3872ee1Arr;
        f = new C0454Ej(0);
        g = new HashMap();
        h = new AtomicBoolean(false);
        i = new AtomicBoolean(false);
        EnumC2533Yj enumC2533Yj = EnumC2533Yj.O;
        EnumC2533Yj enumC2533Yj2 = EnumC2533Yj.a0;
        EnumC2533Yj enumC2533Yj3 = EnumC2533Yj.b0;
        EnumC2533Yj enumC2533Yj4 = EnumC2533Yj.U;
        EnumC2533Yj enumC2533Yj5 = EnumC2533Yj.W;
        EnumC2533Yj enumC2533Yj6 = EnumC2533Yj.V;
        EnumC2533Yj enumC2533Yj7 = EnumC2533Yj.Y;
        EnumC2533Yj enumC2533Yj8 = EnumC2533Yj.Z;
        j = AbstractC7835uU1.h(enumC2533Yj, enumC2533Yj2, enumC2533Yj3, enumC2533Yj4, enumC2533Yj5, enumC2533Yj6, enumC2533Yj7, enumC2533Yj8);
        EnumC2533Yj enumC2533Yj9 = EnumC2533Yj.T;
        k = AbstractC7835uU1.h(enumC2533Yj, enumC2533Yj2, enumC2533Yj3, enumC2533Yj5, enumC2533Yj7, enumC2533Yj8, enumC2533Yj9);
        l = AbstractC7835uU1.h(EnumC2533Yj.c0, enumC2533Yj9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Context context, C6648pk c6648pk, MC2 mc2, CS cs) {
        C0766Hj c0766Hj;
        Object obj;
        Object obj2;
        int i2;
        MC2 mc22;
        C6648pk c6648pk2;
        InterfaceC3872ee1 interfaceC3872ee1;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee12;
        Context context2;
        C6648pk c6648pk3;
        C0558Fj c0558Fj;
        Context context3;
        C6648pk c6648pk4;
        C0558Fj c0558Fj2;
        Context context4;
        C0325Dc2 c0325Dc2;
        C4625he1 c4625he1;
        try {
            if (cs instanceof C0766Hj) {
                C0766Hj c0766Hj2 = (C0766Hj) cs;
                int i3 = c0766Hj2.W;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c0766Hj2.W = i3 - Integer.MIN_VALUE;
                    c0766Hj = c0766Hj2;
                    obj = c0766Hj.V;
                    obj2 = EnumC7579tT.N;
                    i2 = c0766Hj.W;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    C1493Oj c1493Oj = a;
                    C4625he1 c4625he12 = c;
                    if (i2 != 0) {
                        LX2.c(obj);
                        c0766Hj.Q = context;
                        c0766Hj.R = c6648pk;
                        c0766Hj.S = mc2;
                        c0766Hj.T = c4625he12;
                        c0766Hj.W = 1;
                        if (c4625he12.d(c0766Hj, null) == obj2) {
                            return obj2;
                        }
                        mc22 = mc2;
                        c6648pk2 = c6648pk;
                        interfaceC3872ee1 = c4625he12;
                    } else {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                interfaceC3872ee12 = (InterfaceC3872ee1) c0766Hj.S;
                                c6648pk3 = c0766Hj.R;
                                context2 = c0766Hj.Q;
                                try {
                                    LX2.c(obj);
                                    c0558Fj = (C0558Fj) obj;
                                    ((C4625he1) interfaceC3872ee12).f(null);
                                    if (c0558Fj != null) {
                                        C1260Mc2 c1260Mc2 = C1260Mc2.a;
                                        c0766Hj.Q = context2;
                                        c0766Hj.R = c6648pk3;
                                        c0766Hj.S = c0558Fj;
                                        c0766Hj.W = 3;
                                        Object c2 = c1260Mc2.c(context2, c0558Fj.a, c0766Hj);
                                        if (c2 == obj2) {
                                            return obj2;
                                        }
                                        obj = c2;
                                        context3 = context2;
                                        c6648pk4 = c6648pk3;
                                        c0558Fj2 = c0558Fj;
                                        C0325Dc2 c0325Dc22 = (C0325Dc2) obj;
                                        c0766Hj.Q = context3;
                                        c0766Hj.R = c6648pk4;
                                        c0766Hj.S = c0558Fj2;
                                        c0766Hj.T = c0325Dc22;
                                        c0766Hj.U = c4625he12;
                                        c0766Hj.W = 4;
                                        if (c4625he12.d(c0766Hj, null) != obj2) {
                                        }
                                    }
                                    return c0589Fq2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ((C4625he1) interfaceC3872ee12).f(null);
                                    throw th;
                                }
                            }
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                C4625he1 c4625he13 = c0766Hj.U;
                                c0325Dc2 = (C0325Dc2) c0766Hj.T;
                                c0558Fj2 = (C0558Fj) c0766Hj.S;
                                c6648pk4 = c0766Hj.R;
                                context4 = c0766Hj.Q;
                                LX2.c(obj);
                                c4625he1 = c4625he13;
                                try {
                                    d(context4, c6648pk4, c0558Fj2, c0325Dc2);
                                    return c0589Fq2;
                                } finally {
                                    c4625he1.f(null);
                                }
                            }
                            C0558Fj c0558Fj3 = (C0558Fj) c0766Hj.S;
                            C6648pk c6648pk5 = c0766Hj.R;
                            Context context5 = c0766Hj.Q;
                            LX2.c(obj);
                            c0558Fj2 = c0558Fj3;
                            context3 = context5;
                            c6648pk4 = c6648pk5;
                            C0325Dc2 c0325Dc222 = (C0325Dc2) obj;
                            c0766Hj.Q = context3;
                            c0766Hj.R = c6648pk4;
                            c0766Hj.S = c0558Fj2;
                            c0766Hj.T = c0325Dc222;
                            c0766Hj.U = c4625he12;
                            c0766Hj.W = 4;
                            if (c4625he12.d(c0766Hj, null) != obj2) {
                                return obj2;
                            }
                            context4 = context3;
                            c0325Dc2 = c0325Dc222;
                            c4625he1 = c4625he12;
                            d(context4, c6648pk4, c0558Fj2, c0325Dc2);
                            return c0589Fq2;
                        }
                        InterfaceC3872ee1 interfaceC3872ee13 = (InterfaceC3872ee1) c0766Hj.T;
                        MC2 mc23 = (MC2) c0766Hj.S;
                        C6648pk c6648pk6 = c0766Hj.R;
                        Context context6 = c0766Hj.Q;
                        LX2.c(obj);
                        mc22 = mc23;
                        c6648pk2 = c6648pk6;
                        interfaceC3872ee1 = interfaceC3872ee13;
                        context = context6;
                    }
                    c0766Hj.Q = context;
                    c0766Hj.R = c6648pk2;
                    c0766Hj.S = interfaceC3872ee1;
                    c0766Hj.T = null;
                    c0766Hj.W = 2;
                    obj = c1493Oj.c(context, c6648pk2, mc22, c0766Hj);
                    if (obj != obj2) {
                        return obj2;
                    }
                    C6648pk c6648pk7 = c6648pk2;
                    context2 = context;
                    interfaceC3872ee12 = interfaceC3872ee1;
                    c6648pk3 = c6648pk7;
                    c0558Fj = (C0558Fj) obj;
                    ((C4625he1) interfaceC3872ee12).f(null);
                    if (c0558Fj != null) {
                    }
                    return c0589Fq2;
                }
            }
            c0766Hj.Q = context;
            c0766Hj.R = c6648pk2;
            c0766Hj.S = interfaceC3872ee1;
            c0766Hj.T = null;
            c0766Hj.W = 2;
            obj = c1493Oj.c(context, c6648pk2, mc22, c0766Hj);
            if (obj != obj2) {
            }
        } catch (Throwable th3) {
            InterfaceC3872ee1 interfaceC3872ee14 = interfaceC3872ee1;
            th = th3;
            interfaceC3872ee12 = interfaceC3872ee14;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
        c0766Hj = new DS(cs);
        obj = c0766Hj.V;
        obj2 = EnumC7579tT.N;
        i2 = c0766Hj.W;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        C1493Oj c1493Oj2 = a;
        C4625he1 c4625he122 = c;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Context context, MC2 mc2, CS cs) {
        DS ds;
        int i2;
        int i3;
        Object obj;
        MC2 mc22;
        C6648pk c6648pk;
        boolean z;
        Locale locale;
        boolean z2;
        AbstractC3143bk abstractC3143bk;
        C0454Ej c0454Ej;
        Object next;
        String str;
        Context context2 = context;
        C1493Oj c1493Oj = a;
        if (cs instanceof C0870Ij) {
            C0870Ij c0870Ij = (C0870Ij) cs;
            int i4 = c0870Ij.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0870Ij.W = i4 - Integer.MIN_VALUE;
                ds = c0870Ij;
                C0870Ij c0870Ij2 = ds;
                Object obj2 = c0870Ij2.V;
                Object obj3 = EnumC7579tT.N;
                i2 = c0870Ij2.W;
                if (i2 != 0) {
                    LX2.c(obj2);
                    C6648pk G = C6648pk.b.G(context2);
                    h(context);
                    boolean o = G.o();
                    if (!o && !G.f()) {
                        return C0589Fq2.a;
                    }
                    if (o && i.compareAndSet(false, true)) {
                        C5496l8 c5496l8 = C5496l8.a;
                        C5496l8.i(context);
                    }
                    String str2 = o ? "SUPPORT" : "AUTOREPLY";
                    boolean z3 = mc2.e;
                    if (z3 && !mc2.f) {
                        C0454Ej c0454Ej2 = f;
                        String str3 = mc2.a;
                        synchronized (c0454Ej2) {
                            LinkedHashMap linkedHashMap = c0454Ej2.a;
                            String obj4 = AbstractC1564Pa2.s0(str3).toString();
                            locale = Locale.ROOT;
                            z2 = linkedHashMap.remove(obj4.toLowerCase(locale)) != null;
                        }
                        if (z2) {
                            String str4 = mc2.a;
                            HashMap hashMap = g;
                            synchronized (hashMap) {
                                InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) hashMap.remove(AbstractC1564Pa2.s0(str4).toString().toLowerCase(locale));
                                if (interfaceC1974Sz0 != null) {
                                    interfaceC1974Sz0.g(null);
                                }
                            }
                            File file = W5.a;
                            W5.c(str2.concat(" dropped why=owner_replied"));
                        }
                        return C0589Fq2.a;
                    }
                    String str5 = mc2.a;
                    String str6 = mc2.b;
                    long j2 = mc2.c;
                    c0870Ij2.Q = c1493Oj;
                    c0870Ij2.R = context2;
                    c0870Ij2.S = mc2;
                    c0870Ij2.T = G;
                    c0870Ij2.U = o;
                    c0870Ij2.W = 1;
                    i3 = 0;
                    Object g2 = c1493Oj.g(context, G, o, str5, str6, j2, z3, mc2, c0870Ij2);
                    if (g2 == obj3) {
                        return obj3;
                    }
                    obj = g2;
                    mc22 = mc2;
                    c6648pk = G;
                    z = o;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z4 = c0870Ij2.U;
                    C6648pk c6648pk2 = c0870Ij2.T;
                    mc22 = c0870Ij2.S;
                    Context context3 = c0870Ij2.R;
                    c1493Oj = c0870Ij2.Q;
                    LX2.c(obj2);
                    i3 = 0;
                    z = z4;
                    context2 = context3;
                    c6648pk = c6648pk2;
                    obj = obj2;
                }
                abstractC3143bk = (AbstractC3143bk) obj;
                if (abstractC3143bk instanceof C2637Zj) {
                    TX2.b(abstractC3143bk, C2892ak.a);
                } else {
                    EnumC2533Yj enumC2533Yj = ((C2637Zj) abstractC3143bk).a;
                    if (enumC2533Yj != EnumC2533Yj.X) {
                        String str7 = mc22.a;
                        String str8 = mc22.b;
                        c1493Oj.getClass();
                        e(c6648pk, z, str7, str8, enumC2533Yj);
                        return C0589Fq2.a;
                    }
                }
                c0454Ej = f;
                String str9 = mc22.a;
                String str10 = mc22.b;
                long j3 = mc22.c;
                synchronized (c0454Ej) {
                    String obj5 = AbstractC1564Pa2.s0(str10).toString();
                    if (obj5.length() != 0 && !AbstractC2396Xa2.p(str9)) {
                        String lowerCase = AbstractC1564Pa2.s0(str9).toString().toLowerCase(Locale.ROOT);
                        LinkedHashMap linkedHashMap2 = c0454Ej.a;
                        Object obj6 = linkedHashMap2.get(lowerCase);
                        if (obj6 == null) {
                            obj6 = new ArrayList();
                            linkedHashMap2.put(lowerCase, obj6);
                        }
                        ArrayList arrayList = (ArrayList) obj6;
                        if ((!arrayList.isEmpty()) && TX2.b(((C0350Dj) SK.S(arrayList)).b, obj5)) {
                            arrayList.size();
                        } else {
                            arrayList.add(new C0350Dj(j3, obj5));
                            while (arrayList.size() > 8) {
                                arrayList.remove(i3);
                            }
                            while (c0454Ej.a.size() > 40) {
                                Iterator it = c0454Ej.a.entrySet().iterator();
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (it.hasNext()) {
                                        C0350Dj c0350Dj = (C0350Dj) SK.T((List) ((Map.Entry) next).getValue());
                                        long j4 = c0350Dj != null ? c0350Dj.a : 0L;
                                        do {
                                            Object next2 = it.next();
                                            C0350Dj c0350Dj2 = (C0350Dj) SK.T((List) ((Map.Entry) next2).getValue());
                                            long j5 = c0350Dj2 != null ? c0350Dj2.a : 0L;
                                            if (j4 > j5) {
                                                next = next2;
                                                j4 = j5;
                                            }
                                        } while (it.hasNext());
                                    }
                                } else {
                                    next = null;
                                }
                                Map.Entry entry = (Map.Entry) next;
                                if (entry == null || (str = (String) entry.getKey()) == null || str.equals(lowerCase)) {
                                    break;
                                }
                                c0454Ej.a.remove(str);
                            }
                            arrayList.size();
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) c0454Ej.a.get(AbstractC1564Pa2.s0(str9).toString().toLowerCase(Locale.ROOT));
                    if (arrayList2 != null) {
                        arrayList2.size();
                    }
                }
                c1493Oj.getClass();
                f(context2, c6648pk, mc22);
                return C0589Fq2.a;
            }
        }
        ds = new DS(cs);
        C0870Ij c0870Ij22 = ds;
        Object obj22 = c0870Ij22.V;
        Object obj32 = EnumC7579tT.N;
        i2 = c0870Ij22.W;
        if (i2 != 0) {
        }
        abstractC3143bk = (AbstractC3143bk) obj;
        if (abstractC3143bk instanceof C2637Zj) {
        }
        c0454Ej = f;
        String str92 = mc22.a;
        String str102 = mc22.b;
        long j32 = mc22.c;
        synchronized (c0454Ej) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0227 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(Context context, C6648pk c6648pk, C0558Fj c0558Fj, C0325Dc2 c0325Dc2) {
        String str;
        String str2;
        boolean z;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String J;
        String str9;
        String str10;
        String str11;
        Object rk1;
        String str12;
        MC2 mc2 = c0558Fj.a;
        C2608Zb2 x = C2608Zb2.f.x(context);
        HE1 he1 = c0325Dc2.a;
        boolean z2 = he1 instanceof C0013Ac2;
        String str13 = c0558Fj.b;
        long j2 = c0325Dc2.b;
        if (z2) {
            File file = W5.a;
            W5.c("SUPPORT no_pack why=" + ((C0013Ac2) he1).b + " ms=" + j2);
            try {
                C2608Zb2.a(x, mc2.a, "", false, "", "no_pack");
            } catch (Throwable unused) {
            }
            c6648pk.j(mc2.a, str13, "", "NO_PACK", "");
            return;
        }
        if (he1 instanceof C0221Cc2) {
            File file2 = W5.a;
            C0221Cc2 c0221Cc2 = (C0221Cc2) he1;
            YK1.d("SUPPORT silent why=", c0221Cc2.b);
            if (TX2.b(c0221Cc2.b, "personal")) {
                try {
                    C2608Zb2.a(x, mc2.a, "personal", false, ((C0221Cc2) he1).c, "silent");
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            return;
        }
        if (he1 instanceof C0117Bc2) {
            C0117Bc2 c0117Bc2 = (C0117Bc2) he1;
            String str14 = c0117Bc2.b;
            EnumC7647tk enumC7647tk = c0117Bc2.f;
            String s = AbstractC5894mj.s("support:", enumC7647tk.N);
            int i2 = c0117Bc2.c;
            String a2 = AbstractC8232w42.a(i2);
            String str15 = c0117Bc2.e;
            String str16 = AbstractC2396Xa2.p(str15) ? "She replied, and says this chat needs you." : str15;
            File file3 = W5.a;
            String a3 = AbstractC8232w42.a(i2);
            String str17 = enumC7647tk.N;
            String str18 = c0117Bc2.g.N;
            StringBuilder g2 = AbstractC8232w42.g("SUPPORT written kind=", a3, " owner=");
            boolean z3 = c0117Bc2.d;
            AbstractC8195vw.t(z3 ? 1 : 0, " by=", str17, " ms=", g2);
            g2.append(j2);
            g2.append(" image=");
            g2.append(str18);
            W5.c(g2.toString());
            String str19 = c0117Bc2.h;
            str6 = str15;
            str5 = a2;
            str4 = "sent";
            z = z3 ? 1 : 0;
            str7 = str16;
            str = str19;
            str8 = str14;
            str3 = s;
        } else {
            if (!(he1 instanceof C9118zc2)) {
                throw new RuntimeException();
            }
            Set set = AbstractC7118rc2.a;
            C9118zc2 c9118zc2 = (C9118zc2) he1;
            String str20 = c9118zc2.c;
            String str21 = c9118zc2.d;
            String g3 = AbstractC7118rc2.g(str20, str21, "Maya");
            EnumC5369kc2 enumC5369kc2 = c9118zc2.b;
            String s2 = AbstractC5894mj.s("support:hold:", enumC5369kc2.N);
            String concat = "hold:".concat(enumC5369kc2.N);
            String str22 = enumC5369kc2.N;
            if (str22.equals("offline")) {
                str22 = "no internet";
            } else if (str22.equals("no_model")) {
                str22 = "no model is set up";
            } else if (str22.equals("timeout")) {
                str22 = "the model did not answer in time";
            } else if (str22.equals("failed")) {
                str22 = "the model could not be reached";
            } else if (str22.equals("empty")) {
                str22 = "the model answered with nothing";
            } else if (str22.equals("refused")) {
                str22 = "the model declined to write one";
            } else if (str22.equals("unsafe")) {
                str22 = "the reply carried a link or number that is not on the allowed list";
            } else if (str22.equals("unreadable")) {
                str22 = "the model did not answer in the expected format";
            }
            str = str21;
            String g4 = AbstractC1815Rl1.g("No reply could be written (", str22, "). The hold line was sent.");
            File file4 = W5.a;
            String str23 = enumC5369kc2.N;
            EnumC7647tk enumC7647tk2 = c9118zc2.e;
            if (enumC7647tk2 == null || (str2 = enumC7647tk2.N) == null) {
                str2 = "nobody";
            }
            StringBuilder o = AbstractC8195vw.o("SUPPORT hold why=", str23, " asked=", str2, " ms=");
            o.append(j2);
            W5.c(o.toString());
            z = true;
            str3 = s2;
            str4 = concat;
            str5 = "";
            str6 = str5;
            str7 = g4;
            str8 = g3;
        }
        Set set2 = AbstractC7118rc2.a;
        String obj = AbstractC1564Pa2.s0(str8).toString();
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        if (obj2.length() != 0) {
            if (obj.length() != 0) {
                obj = AbstractC3830eU.j(obj, "\n", obj2);
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
            String str24 = mc2.a;
            String str25 = mc2.a;
            J = C1310Mp0.J(context, str24, obj2);
            if (J != null) {
                try {
                    String str26 = str5;
                    str9 = str25;
                    try {
                        C2608Zb2.a(x, mc2.a, str26, z, str6, "not_sent:no_notification");
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable unused4) {
                    str9 = str25;
                }
                c6648pk.j(mc2.a, str13, obj2, "NO_NOTIFICATION", str3);
                W5.c("SUPPORT not sent why=no_notification");
                str10 = str9;
                str11 = str7;
            } else {
                String str27 = obj2;
                try {
                    str12 = str7;
                    try {
                        C2608Zb2.a(x, mc2.a, str5, z, str6, str4);
                    } catch (Throwable unused5) {
                    }
                } catch (Throwable unused6) {
                    str12 = str7;
                }
                str11 = str12;
                str10 = str25;
                c6648pk.j(J, str13, str27, null, str3);
                File file5 = W5.a;
                W5.c("SUPPORT sent msgs=" + c0558Fj.c);
            }
            if (z) {
                return;
            }
            try {
                rk1 = Boolean.valueOf(C6648pk.b(c6648pk, str10));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Boolean bool = Boolean.FALSE;
            boolean z4 = rk1 instanceof RK1;
            Object obj3 = rk1;
            if (z4) {
                obj3 = bool;
            }
            if (((Boolean) obj3).booleanValue()) {
                String j3 = AbstractC5894mj.j(str11, J == null ? " Not delivered: WhatsApp's reply button was gone." : "");
                Context applicationContext = context.getApplicationContext();
                try {
                    NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                    notificationManager.createNotificationChannel(new NotificationChannel("support", AbstractC8320wQ2.h(applicationContext, R.string.system_channel_support, new Object[0]), 3));
                    int hashCode = (AbstractC1564Pa2.s0(str10).toString().toLowerCase(Locale.ROOT).hashCode() & 32767) + 1398079488;
                    PendingIntent activity = PendingIntent.getActivity(applicationContext, hashCode, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "settings_autoreply").addFlags(335544320), 201326592);
                    C6888qh1 c6888qh1 = new C6888qh1(applicationContext, "support");
                    c6888qh1.v.icon = R.drawable.ic_stat_maya;
                    c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, R.string.system_support_title, AbstractC1564Pa2.p0(60, AbstractC1564Pa2.s0(str10).toString())));
                    c6888qh1.f = C6888qh1.c(j3);
                    C6510pB1 c6510pB1 = new C6510pB1(12);
                    c6510pB1.P = C6888qh1.c(j3);
                    c6888qh1.e(c6510pB1);
                    c6888qh1.d(8);
                    c6888qh1.d(16);
                    c6888qh1.g = activity;
                    HT2.d(applicationContext, c6888qh1, "support");
                    notificationManager.notify(hashCode, c6888qh1.b());
                    return;
                } catch (Throwable unused7) {
                    return;
                }
            }
            return;
        }
        obj2 = obj;
        InterfaceC0543Ff0 interfaceC0543Ff02 = MayaNotificationListener.N;
        String str242 = mc2.a;
        String str252 = mc2.a;
        J = C1310Mp0.J(context, str242, obj2);
        if (J != null) {
        }
        if (z) {
        }
    }

    public static void e(C6648pk c6648pk, boolean z, String str, String str2, EnumC2533Yj enumC2533Yj) {
        Set set = j;
        if (!z) {
            if (set.contains(enumC2533Yj)) {
                c6648pk.j(str, str2, "", enumC2533Yj.name(), "");
                File file = W5.a;
                W5.c("AUTOREPLY held why=".concat(enumC2533Yj.name().toLowerCase(Locale.ROOT)));
                return;
            }
            return;
        }
        if (set.contains(enumC2533Yj) || l.contains(enumC2533Yj)) {
            File file2 = W5.a;
            W5.c("SUPPORT held why=".concat(enumC2533Yj.name().toLowerCase(Locale.ROOT)));
        }
        if (k.contains(enumC2533Yj)) {
            c6648pk.j(str, str2, "", enumC2533Yj.name(), "");
        }
    }

    public static void f(Context context, C6648pk c6648pk, MC2 mc2) {
        String lowerCase = AbstractC1564Pa2.s0(mc2.a).toString().toLowerCase(Locale.ROOT);
        HashMap hashMap = g;
        synchronized (hashMap) {
            InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) hashMap.remove(lowerCase);
            if (interfaceC1974Sz0 != null) {
                interfaceC1974Sz0.g(null);
            }
            F82 d2 = KX2.d(b, null, 2, new C1078Kj(mc2, c6648pk, lowerCase, context, null), 1);
            hashMap.put(lowerCase, d2);
            d2.d();
        }
    }

    public static void h(Context context) {
        if (h.compareAndSet(false, true)) {
            KX2.d(b, null, 0, new C1389Nj(context.getApplicationContext(), null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, C6648pk c6648pk, MC2 mc2, CS cs) {
        C0662Gj c0662Gj;
        int i2;
        C0246Cj e2;
        String R;
        Context context2;
        C6648pk c6648pk2;
        Object obj;
        C1493Oj c1493Oj;
        MC2 mc22;
        boolean z;
        C0246Cj c0246Cj;
        String str;
        AbstractC3143bk abstractC3143bk;
        MC2 mc23;
        C0246Cj c0246Cj2;
        C6648pk c6648pk3;
        Context context3;
        DU2 du2;
        String concat;
        String str2;
        String str3;
        String J;
        MC2 mc24 = mc2;
        if (cs instanceof C0662Gj) {
            c0662Gj = (C0662Gj) cs;
            int i3 = c0662Gj.a0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0662Gj.a0 = i3 - Integer.MIN_VALUE;
                C0662Gj c0662Gj2 = c0662Gj;
                Object obj2 = c0662Gj2.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c0662Gj2.a0;
                if (i2 != 0) {
                    LX2.c(obj2);
                    C0454Ej c0454Ej = f;
                    String str4 = mc24.a;
                    synchronized (c0454Ej) {
                        ArrayList arrayList = (ArrayList) c0454Ej.a.remove(AbstractC1564Pa2.s0(str4).toString().toLowerCase(Locale.ROOT));
                        e2 = arrayList != null ? C0454Ej.e(arrayList) : null;
                    }
                    if (e2 == null) {
                        return null;
                    }
                    List list = e2.a;
                    if (list.size() == 1) {
                        R = AbstractC1564Pa2.p0(1200, (String) list.get(0));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = new C3076bT0(list).iterator();
                        int i4 = 0;
                        while (true) {
                            WK1 wk1 = (WK1) it;
                            if (!((ListIterator) wk1.O).hasPrevious()) {
                                break;
                            }
                            String str5 = (String) ((ListIterator) wk1.O).previous();
                            int length = str5.length() + 1;
                            if ((!arrayList2.isEmpty()) && i4 + length > 1200) {
                                break;
                            }
                            arrayList2.add(AbstractC1564Pa2.p0(1200, str5));
                            i4 += length;
                        }
                        R = SK.R(new XK1(arrayList2), "\n", null, null, null, 62);
                    }
                    String str6 = R;
                    long j2 = e2.c;
                    String str7 = mc24.a;
                    MC2 mc25 = new MC2(str7, str6, j2, mc24.d, mc24.e, mc24.f);
                    boolean o = c6648pk.o();
                    long j3 = e2.c;
                    c0662Gj2.Q = this;
                    c0662Gj2.R = context;
                    c0662Gj2.S = c6648pk;
                    c0662Gj2.T = mc24;
                    c0662Gj2.U = e2;
                    c0662Gj2.V = str6;
                    c0662Gj2.W = mc25;
                    c0662Gj2.X = o;
                    c0662Gj2.a0 = 1;
                    C0246Cj c0246Cj3 = e2;
                    Object g2 = g(context, c6648pk, o, str7, str6, j3, false, mc25, c0662Gj2);
                    if (g2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    context2 = context;
                    c6648pk2 = c6648pk;
                    obj = g2;
                    c1493Oj = this;
                    mc22 = mc25;
                    z = o;
                    c0246Cj = c0246Cj3;
                    str = str6;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mc23 = (MC2) c0662Gj2.U;
                        String str8 = (String) c0662Gj2.T;
                        C0246Cj c0246Cj4 = (C0246Cj) c0662Gj2.S;
                        C6648pk c6648pk4 = (C6648pk) c0662Gj2.R;
                        context3 = (Context) c0662Gj2.Q;
                        LX2.c(obj2);
                        c0246Cj2 = c0246Cj4;
                        str = str8;
                        c6648pk3 = c6648pk4;
                        C8397wk c8397wk = (C8397wk) obj2;
                        du2 = c8397wk.a;
                        if (!(du2 instanceof C2429Xj)) {
                            str3 = ((C2429Xj) du2).a;
                            EnumC7647tk enumC7647tk = c8397wk.b;
                            String str9 = enumC7647tk != null ? enumC7647tk.N : null;
                            if (str9 == null) {
                                str9 = "";
                            }
                            File file = W5.a;
                            W5.c("AUTOREPLY written by=" + str9 + " ms=" + c8397wk.c);
                            concat = str9;
                        } else {
                            if (!(du2 instanceof C2325Wj)) {
                                throw new RuntimeException();
                            }
                            Set set = AbstractC3393ck.a;
                            String h2 = AbstractC3393ck.h(c6648pk3.g());
                            C2325Wj c2325Wj = (C2325Wj) du2;
                            concat = "default:".concat(AbstractC5894mj.a(c2325Wj.a));
                            File file2 = W5.a;
                            String a2 = AbstractC5894mj.a(c2325Wj.a);
                            EnumC7647tk enumC7647tk2 = c8397wk.b;
                            if (enumC7647tk2 == null || (str2 = enumC7647tk2.N) == null) {
                                str2 = "nobody";
                            }
                            long j4 = c8397wk.c;
                            StringBuilder o2 = AbstractC8195vw.o("AUTOREPLY fallback why=", a2, " asked=", str2, " ms=");
                            o2.append(j4);
                            W5.c(o2.toString());
                            str3 = h2;
                        }
                        String h3 = AbstractC3393ck.h(str3);
                        String concat2 = h3.length() != 0 ? "- Maya (auto-reply)" : h3.concat("\n- Maya (auto-reply)");
                        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                        J = C1310Mp0.J(context3, mc23.a, concat2);
                        if (J != null) {
                            c6648pk3.j(mc23.a, str, concat2, "NO_NOTIFICATION", concat);
                            W5.c("AUTOREPLY not sent why=no_notification");
                            return null;
                        }
                        c6648pk3.j(J, str, concat2, null, concat);
                        W5.c("AUTOREPLY sent msgs=" + c0246Cj2.a.size());
                        return null;
                    }
                    boolean z2 = c0662Gj2.X;
                    mc22 = c0662Gj2.W;
                    String str10 = c0662Gj2.V;
                    C0246Cj c0246Cj5 = (C0246Cj) c0662Gj2.U;
                    MC2 mc26 = (MC2) c0662Gj2.T;
                    c6648pk2 = (C6648pk) c0662Gj2.S;
                    context2 = (Context) c0662Gj2.R;
                    c1493Oj = (C1493Oj) c0662Gj2.Q;
                    LX2.c(obj2);
                    z = z2;
                    mc24 = mc26;
                    c0246Cj = c0246Cj5;
                    str = str10;
                    obj = obj2;
                }
                abstractC3143bk = (AbstractC3143bk) obj;
                if (!(abstractC3143bk instanceof C2637Zj)) {
                    EnumC2533Yj enumC2533Yj = ((C2637Zj) abstractC3143bk).a;
                    if (enumC2533Yj != EnumC2533Yj.X) {
                        String str11 = mc22.a;
                        c1493Oj.getClass();
                        e(c6648pk2, z, str11, str, enumC2533Yj);
                        return null;
                    }
                    C0454Ej c0454Ej2 = f;
                    String str12 = mc22.a;
                    synchronized (c0454Ej2) {
                        try {
                            String lowerCase = AbstractC1564Pa2.s0(str12).toString().toLowerCase(Locale.ROOT);
                            Collection collection = (List) c0454Ej2.a.get(lowerCase);
                            if (collection == null) {
                                collection = H30.N;
                            }
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it2 = c0246Cj.a.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(new C0350Dj(c0246Cj.b, (String) it2.next()));
                            }
                            if (!arrayList3.isEmpty()) {
                                arrayList3.set(arrayList3.size() - 1, new C0350Dj(c0246Cj.c, ((C0350Dj) SK.S(arrayList3)).b));
                            }
                            arrayList3.addAll(collection);
                            while (arrayList3.size() > 8) {
                                arrayList3.remove(0);
                            }
                            if (!arrayList3.isEmpty()) {
                                c0454Ej2.a.put(lowerCase, arrayList3);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c1493Oj.getClass();
                    f(context2, c6648pk2, mc24);
                    return null;
                }
                TX2.b(abstractC3143bk, C2892ak.a);
                String str13 = mc22.a;
                long currentTimeMillis = System.currentTimeMillis();
                c6648pk2.m();
                JSONObject l2 = c6648pk2.l();
                String lowerCase2 = AbstractC1564Pa2.s0(str13).toString().toLowerCase(Locale.ROOT);
                JSONObject optJSONObject = l2.optJSONObject(lowerCase2);
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                optJSONObject.put("at", currentTimeMillis);
                optJSONObject.put("n", optJSONObject.optInt("n") + 1);
                l2.put(lowerCase2, optJSONObject);
                if (l2.length() > 80) {
                    Iterator it3 = SK.l0(SK.k0(XT1.m(XT1.d(l2.keys())), new C6398ok(1, l2)), l2.length() - 80).iterator();
                    while (it3.hasNext()) {
                        l2.remove((String) it3.next());
                    }
                }
                SharedPreferences sharedPreferences = c6648pk2.a;
                sharedPreferences.edit().putString("per_chat", l2.toString()).putInt("total_today", sharedPreferences.getInt("total_today", 0) + 1).apply();
                if (z) {
                    return new C0558Fj(mc22, str, c0246Cj.a.size());
                }
                C0562Fk c0562Fk = C0562Fk.a;
                c0662Gj2.Q = context2;
                c0662Gj2.R = c6648pk2;
                c0662Gj2.S = c0246Cj;
                c0662Gj2.T = str;
                c0662Gj2.U = mc22;
                c0662Gj2.V = null;
                c0662Gj2.W = null;
                c0662Gj2.a0 = 2;
                obj2 = c0562Fk.d(context2, c6648pk2, mc22, c0662Gj2);
                if (obj2 == enumC7579tT) {
                    return enumC7579tT;
                }
                mc23 = mc22;
                c0246Cj2 = c0246Cj;
                c6648pk3 = c6648pk2;
                context3 = context2;
                C8397wk c8397wk2 = (C8397wk) obj2;
                du2 = c8397wk2.a;
                if (!(du2 instanceof C2429Xj)) {
                }
                String h32 = AbstractC3393ck.h(str3);
                if (h32.length() != 0) {
                }
                InterfaceC0543Ff0 interfaceC0543Ff02 = MayaNotificationListener.N;
                J = C1310Mp0.J(context3, mc23.a, concat2);
                if (J != null) {
                }
            }
        }
        c0662Gj = new C0662Gj(this, cs);
        C0662Gj c0662Gj22 = c0662Gj;
        Object obj22 = c0662Gj22.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c0662Gj22.a0;
        if (i2 != 0) {
        }
        abstractC3143bk = (AbstractC3143bk) obj;
        if (!(abstractC3143bk instanceof C2637Zj)) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:1|(2:3|(26:5|6|(1:(1:9)(2:168|169))(4:170|(1:172)(1:177)|173|(1:175)(1:176))|10|11|12|13|(1:15)|16|17|18|(1:162)(1:22)|23|24|(1:26)|27|(2:30|(7:32|33|(1:159)(1:37)|38|(1:158)(1:40)|41|(2:43|44)(1:(2:47|48)(1:(2:50|51)(2:52|(2:152|153)(1:(2:57|58)(1:(2:63|(2:65|66)(2:67|(2:69|70)(3:71|(3:142|(3:145|(3:147|148|149)(1:150)|143)|151)|(2:76|77)(5:78|(2:80|(3:84|(4:87|(3:103|104|105)(3:89|90|(2:97|98)(1:99))|100|85)|106))|107|(4:109|(3:115|(3:118|(1:120)(1:121)|116)|122)|113|114)|(2:128|(2:130|131)(2:132|(2:134|135)(2:136|(2:138|139)(2:140|141))))(2:126|127)))))(2:61|62))))))))|160|33|(1:35)|159|38|(4:154|158|41|(0)(0))|40|41|(0)(0)))|178|6|(0)(0)|10|11|12|13|(0)|16|17|18|(1:20)|162|23|24|(0)|27|(2:30|(0))|160|33|(0)|159|38|(0)|40|41|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0150, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0151, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0125, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0126, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Context context, C6648pk c6648pk, boolean z, String str, String str2, long j2, boolean z2, MC2 mc2, CS cs) {
        C1182Lj c1182Lj;
        int i2;
        C1597Pj c1597Pj;
        String str3;
        String str4;
        MC2 mc22;
        boolean z3;
        long j3;
        Context context2;
        C6648pk c6648pk2;
        C1597Pj c1597Pj2;
        C1493Oj c1493Oj;
        boolean z4;
        Object rk1;
        boolean booleanValue;
        Object rk12;
        boolean z5;
        if (cs instanceof C1182Lj) {
            c1182Lj = (C1182Lj) cs;
            int i3 = c1182Lj.b0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1182Lj.b0 = i3 - Integer.MIN_VALUE;
                Object obj = c1182Lj.Z;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c1182Lj.b0;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (z) {
                        c6648pk.getClass();
                        Set set = AbstractC3393ck.a;
                        c1597Pj = new C1597Pj(c6648pk.a.getBoolean("support_enabled", false), false, M30.N, c6648pk.a(), 8000L, 40, 400, c6648pk.a.getBoolean("support_unsaved_only", true), 2);
                    } else {
                        c1597Pj = new C1597Pj(c6648pk.f(), c6648pk.a.getBoolean("only_asleep", true), C6648pk.d(c6648pk.a.getString("allow", null)), c6648pk.a(), 60000L, c6648pk.p().O, c6648pk.p().P, false, 1538);
                    }
                    C4536hI0 r = C4536hI0.w.r(context);
                    c1182Lj.Q = this;
                    c1182Lj.R = context;
                    c1182Lj.S = c6648pk;
                    str3 = str;
                    c1182Lj.T = str3;
                    str4 = str2;
                    c1182Lj.U = str4;
                    mc22 = mc2;
                    c1182Lj.V = mc22;
                    c1182Lj.W = c1597Pj;
                    c1182Lj.X = j2;
                    z3 = z2;
                    c1182Lj.Y = z3;
                    c1182Lj.b0 = 1;
                    Object t = r.t(c1182Lj);
                    if (t == enumC7579tT) {
                        return enumC7579tT;
                    }
                    j3 = j2;
                    context2 = context;
                    c6648pk2 = c6648pk;
                    c1597Pj2 = c1597Pj;
                    obj = t;
                    c1493Oj = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z6 = c1182Lj.Y;
                    j3 = c1182Lj.X;
                    c1597Pj2 = c1182Lj.W;
                    MC2 mc23 = c1182Lj.V;
                    str4 = c1182Lj.U;
                    String str5 = c1182Lj.T;
                    c6648pk2 = c1182Lj.S;
                    context2 = c1182Lj.R;
                    c1493Oj = c1182Lj.Q;
                    LX2.c(obj);
                    z3 = z6;
                    mc22 = mc23;
                    str3 = str5;
                }
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                z4 = c1597Pj2.a;
                boolean z7 = c1597Pj2.c;
                Set set2 = c1597Pj2.d;
                Set set3 = c1597Pj2.e;
                long j4 = j3;
                long j5 = c1597Pj2.f;
                int i4 = c1597Pj2.g;
                int i5 = c1597Pj2.h;
                long j6 = c1597Pj2.i;
                boolean z8 = c1597Pj2.j;
                boolean z9 = c1597Pj2.k;
                c1493Oj.getClass();
                rk1 = Boolean.valueOf(CJ1.f.p(context2).d(mc22.a));
                Object obj2 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj2;
                }
                booleanValue = ((Boolean) rk1).booleanValue();
                InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                C7041rJ1 p = C1310Mp0.p(mc22.a);
                rk12 = Boolean.valueOf(p == null && p.c);
                Object obj3 = Boolean.FALSE;
                if (rk12 instanceof RK1) {
                    rk12 = obj3;
                }
                boolean booleanValue3 = ((Boolean) rk12).booleanValue();
                if (!booleanValue && !booleanValue3) {
                    Set set4 = AbstractC3393ck.a;
                    if (!AbstractC3393ck.f(mc22.a, mc22.b)) {
                        z5 = false;
                        boolean z10 = ((Boolean) MayaForegroundService.u6.N.getValue()).booleanValue() && MayaForegroundService.E5.N.getValue() != EnumC5732m41.N;
                        String str6 = MayaForegroundService.v6;
                        boolean z11 = str6 != null && (AbstractC1564Pa2.x(str3, str6, true) || AbstractC1564Pa2.x(str6, str3, true));
                        Set set5 = AbstractC3393ck.a;
                        C1701Qj c2 = c6648pk2.c(str3);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (z4) {
                            return new C2637Zj(EnumC2533Yj.N);
                        }
                        if (!booleanValue2) {
                            return new C2637Zj(EnumC2533Yj.O);
                        }
                        if (z3) {
                            return new C2637Zj(EnumC2533Yj.R);
                        }
                        if (AbstractC2396Xa2.p(str4) || AbstractC2396Xa2.p(str3)) {
                            return new C2637Zj(EnumC2533Yj.S);
                        }
                        if (z11) {
                            return new C2637Zj(EnumC2533Yj.Q);
                        }
                        if (z7 && z10) {
                            return new C2637Zj(EnumC2533Yj.P);
                        }
                        if (currentTimeMillis - j4 > j6) {
                            return new C2637Zj(EnumC2533Yj.T);
                        }
                        if (AbstractC3393ck.e(str4, z8)) {
                            return new C2637Zj(EnumC2533Yj.a0);
                        }
                        String g2 = AbstractC3393ck.g(str4);
                        List list = AbstractC3393ck.d;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC1564Pa2.x(g2, (String) it.next(), false)) {
                                    return new C2637Zj(EnumC2533Yj.b0);
                                }
                            }
                        }
                        if (z5) {
                            return new C2637Zj(EnumC2533Yj.U);
                        }
                        boolean z12 = !set3.isEmpty();
                        Set set6 = AbstractC3393ck.a;
                        if (z12) {
                            Set<String> set7 = set3;
                            if (!(set7 instanceof Collection) || !set7.isEmpty()) {
                                for (String str7 : set7) {
                                    String g3 = AbstractC3393ck.g(str7);
                                    if (g3.length() != 0) {
                                        String g4 = AbstractC3393ck.g(str3);
                                        if (AbstractC1564Pa2.x(g4, g3, false) || AbstractC1564Pa2.x(g3, g4, false) || AbstractC3393ck.a(str7, str3)) {
                                            return new C2637Zj(EnumC2533Yj.W);
                                        }
                                    }
                                }
                            }
                        }
                        if (!set2.isEmpty()) {
                            Set set8 = set2;
                            if (!(set8 instanceof Collection) || !set8.isEmpty()) {
                                Iterator it2 = set8.iterator();
                                while (it2.hasNext()) {
                                    if (AbstractC3393ck.a((String) it2.next(), str3)) {
                                    }
                                }
                            }
                            return new C2637Zj(EnumC2533Yj.V);
                        }
                        return (!z9 || AbstractC3393ck.c(str3)) ? c2.c >= i5 ? new C2637Zj(EnumC2533Yj.Z) : c2.b >= i4 ? new C2637Zj(EnumC2533Yj.Y) : currentTimeMillis - c2.a < j5 ? new C2637Zj(EnumC2533Yj.X) : C2892ak.a : new C2637Zj(EnumC2533Yj.c0);
                    }
                }
                z5 = true;
                if (((Boolean) MayaForegroundService.u6.N.getValue()).booleanValue()) {
                }
                String str62 = MayaForegroundService.v6;
                if (str62 != null) {
                    Set set52 = AbstractC3393ck.a;
                    C1701Qj c22 = c6648pk2.c(str3);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (z4) {
                    }
                }
                Set set522 = AbstractC3393ck.a;
                C1701Qj c222 = c6648pk2.c(str3);
                long currentTimeMillis22 = System.currentTimeMillis();
                if (z4) {
                }
            }
        }
        c1182Lj = new C1182Lj(this, cs);
        Object obj4 = c1182Lj.Z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c1182Lj.b0;
        if (i2 != 0) {
        }
        boolean booleanValue22 = ((Boolean) obj4).booleanValue();
        z4 = c1597Pj2.a;
        boolean z72 = c1597Pj2.c;
        Set set22 = c1597Pj2.d;
        Set set32 = c1597Pj2.e;
        long j42 = j3;
        long j52 = c1597Pj2.f;
        int i42 = c1597Pj2.g;
        int i52 = c1597Pj2.h;
        long j62 = c1597Pj2.i;
        boolean z82 = c1597Pj2.j;
        boolean z92 = c1597Pj2.k;
        c1493Oj.getClass();
        rk1 = Boolean.valueOf(CJ1.f.p(context2).d(mc22.a));
        Object obj22 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        booleanValue = ((Boolean) rk1).booleanValue();
        InterfaceC0543Ff0 interfaceC0543Ff02 = MayaNotificationListener.N;
        C7041rJ1 p2 = C1310Mp0.p(mc22.a);
        rk12 = Boolean.valueOf(p2 == null && p2.c);
        Object obj32 = Boolean.FALSE;
        if (rk12 instanceof RK1) {
        }
        boolean booleanValue32 = ((Boolean) rk12).booleanValue();
        if (!booleanValue) {
            Set set42 = AbstractC3393ck.a;
            if (!AbstractC3393ck.f(mc22.a, mc22.b)) {
            }
        }
        z5 = true;
        if (((Boolean) MayaForegroundService.u6.N.getValue()).booleanValue()) {
        }
        String str622 = MayaForegroundService.v6;
        if (str622 != null) {
        }
        Set set5222 = AbstractC3393ck.a;
        C1701Qj c2222 = c6648pk2.c(str3);
        long currentTimeMillis222 = System.currentTimeMillis();
        if (z4) {
        }
    }
}
