package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: By1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0204By1 {
    public static final C0555Fi0 Y = new Object();
    public static final C5744m71 Z;
    public static volatile C0204By1 a0;
    public final C0021Ae2 A;
    public final C0021Ae2 B;
    public volatile boolean C;
    public boolean D;
    public C3271cF1 E;
    public boolean F;
    public int G;
    public int H;
    public InterfaceC1974Sz0 I;
    public F82 J;
    public F82 K;
    public InterfaceC1974Sz0 L;
    public Network M;
    public FX N;
    public int O;
    public String P;
    public String Q;
    public long R;
    public final AtomicInteger S;
    public final ConcurrentHashMap T;
    public volatile boolean U;
    public final HashSet V;
    public final M92 W;
    public final ME1 X;
    public final Context a;
    public final M92 b;
    public final ME1 c;
    public final M92 d;
    public final ME1 e;
    public final M92 f;
    public final ME1 g;
    public final M92 h;
    public final ME1 i;
    public final M92 j;
    public final ME1 k;
    public final C8601xY1 l;
    public final KE1 m;
    public final M92 n;
    public final ME1 o;
    public final C8601xY1 p;
    public final KE1 q;
    public final C3874ef r;
    public volatile int s;
    public volatile String t;
    public final AbstractC5830mT u;
    public final AS v;
    public final AS w;
    public final C0021Ae2 x;
    public final C6502p91 y;
    public final C0021Ae2 z;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Fi0] */
    static {
        Pattern pattern = C5744m71.d;
        Z = AbstractC7583tU.c("application/json");
    }

    public C0204By1(Context context) {
        this.a = context;
        M92 b = AbstractC8066vP2.b(new C2379Ww1(1, 6, 0L, null));
        this.b = b;
        this.c = new ME1(b);
        M92 b2 = AbstractC8066vP2.b(new C0308Cy1());
        this.d = b2;
        this.e = new ME1(b2);
        H30 h30 = H30.N;
        M92 b3 = AbstractC8066vP2.b(h30);
        this.f = b3;
        this.g = new ME1(b3);
        M92 b4 = AbstractC8066vP2.b(null);
        this.h = b4;
        this.i = new ME1(b4);
        M92 b5 = AbstractC8066vP2.b(h30);
        this.j = b5;
        this.k = new ME1(b5);
        C8601xY1 c = AbstractC4315gP2.c(0, 64, 0, 5);
        this.l = c;
        this.m = new KE1(c);
        M92 b6 = AbstractC8066vP2.b(VS0.a);
        this.n = b6;
        this.o = new ME1(b6);
        C8601xY1 c2 = AbstractC4315gP2.c(0, 4, 0, 5);
        this.p = c2;
        this.q = new KE1(c2);
        this.r = new C3874ef(8, (byte) 0);
        LV lv = AbstractC7349sY.b;
        lv.getClass();
        AbstractC5830mT v0 = C0901Iq2.O.v0(1);
        this.u = v0;
        this.v = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), v0));
        this.w = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), lv));
        this.x = new C0021Ae2(new C7878uf0(this, 8));
        this.y = new C6502p91(1);
        this.z = new C0021Ae2(new C7878uf0(this, 6));
        this.A = new C0021Ae2(C6864qb1.m0);
        this.B = new C0021Ae2(C6864qb1.n0);
        this.P = "";
        this.S = new AtomicInteger(0);
        this.T = new ConcurrentHashMap();
        this.V = new HashSet();
        M92 b7 = AbstractC8066vP2.b(null);
        this.W = b7;
        this.X = new ME1(b7);
    }

    public static AbstractC5952mx1 L(int i, String str) {
        Object rk1;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (i == 200 && jSONObject != null) {
            String optString = jSONObject.optString("token");
            if (optString.length() == 0) {
                return new C5702lx1("no token");
            }
            long m = BU2.m(jSONObject.optLong("expires_in", 43200L), 60L, 604800L) * 1000;
            List list = C2954az1.a;
            return new C5452kx1(optString, m, C2954az1.m(jSONObject.opt("me")));
        }
        String optString2 = jSONObject != null ? jSONObject.optString("error") : null;
        if (optString2 == null) {
            optString2 = "";
        }
        if (i == 503 || optString2.equals("site_unreachable")) {
            if (optString2.length() == 0) {
                optString2 = "HTTP 503";
            }
            return new C5702lx1(optString2);
        }
        if (i != 403 && i != 401) {
            return new C5702lx1(AbstractC4244g8.j("HTTP ", i));
        }
        if (optString2.length() == 0) {
            optString2 = AbstractC4244g8.j("HTTP ", i);
        }
        return new C5201jx1(optString2);
    }

    public static void S(String str) {
        try {
            File file = W5.a;
            W5.c("PLAY " + str);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(6:5|6|(1:(1:(28:10|11|12|13|14|15|16|17|(2:64|(19:68|20|(2:22|23)|25|(2:28|26)|29|30|(2:32|(1:34)(1:35))|36|37|38|39|40|(1:42)(1:51)|(1:44)(1:50)|45|46|47|48))|19|20|(0)|25|(1:26)|29|30|(0)|36|37|38|39|40|(0)(0)|(0)(0)|45|46|47|48)(2:73|74))(4:75|76|77|78))(2:89|(2:91|92)(2:93|(2:95|96)(2:97|(5:101|(2:118|(3:122|104|(2:106|(2:108|109)(3:110|111|(1:114)(1:113)))(17:117|25|(1:26)|29|30|(0)|36|37|38|39|40|(0)(0)|(0)(0)|45|46|47|48)))|103|104|(0)(0))(2:123|124))))|79|80|(1:83)(25:82|14|15|16|17|(0)|19|20|(0)|25|(1:26)|29|30|(0)|36|37|38|39|40|(0)(0)|(0)(0)|45|46|47|48)))|125|6|(0)(0)|79|80|(0)(0)|(2:(0)|(1:56))) */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0126, code lost:
    
        r0 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017c A[LOOP:0: B:26:0x0176->B:28:0x017c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01dd A[Catch: all -> 0x01e2, TryCatch #2 {all -> 0x01e2, blocks: (B:40:0x01d7, B:42:0x01dd, B:45:0x01ea), top: B:39:0x01d7, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C0204By1 c0204By1, CS cs) {
        C6956qy1 c6956qy1;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        String concat;
        String b;
        String str;
        C0204By1 c0204By12;
        String str2;
        String str3;
        String str4;
        q13 q13Var;
        String str5;
        Context context;
        C5744m71 c5744m71;
        String y;
        long j;
        c0204By1.getClass();
        if (cs instanceof C6956qy1) {
            c6956qy1 = (C6956qy1) cs;
            int i2 = c6956qy1.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6956qy1.X = i2 - Integer.MIN_VALUE;
                obj = c6956qy1.V;
                enumC7579tT = EnumC7579tT.N;
                i = c6956qy1.X;
                String str6 = "";
                if (i != 0) {
                    LX2.c(obj);
                    String g = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
                    if (g.length() == 0) {
                        return new C5201jx1("no_relay");
                    }
                    concat = g.concat("/play/v1/session");
                    int[] iArr = C1099Ko0.a;
                    if (!C1099Ko0.b(concat)) {
                        return new C5201jx1("host");
                    }
                    C5744m71 c5744m712 = C2586Yw0.a;
                    b = C2586Yw0.b(c0204By1.a);
                    if (b.length() == 0 || b.equals("unknown")) {
                        return new C5702lx1("bad_device");
                    }
                    q13 q13Var2 = q13.Q;
                    long j2 = q13.S;
                    if (j2 > 0) {
                        long currentTimeMillis = System.currentTimeMillis() - j2;
                        if (currentTimeMillis >= 0 && currentTimeMillis <= 240000) {
                            str = q13.R;
                            if (str.length() == 0) {
                                String str7 = str;
                                c0204By12 = c0204By1;
                                str2 = str7;
                                C5744m71 c5744m713 = C2586Yw0.a;
                                String l = C2586Yw0.l(c0204By12.a, b, str2, false);
                                OJ1 g2 = AbstractC4244g8.g(concat);
                                while (r2.hasNext()) {
                                }
                                c5744m71 = Z;
                                Charset charset = GC.a;
                                if (c5744m71 != null) {
                                }
                                byte[] bytes = l.getBytes(charset);
                                int length = bytes.length;
                                AbstractC1013Js2.c(bytes.length, 0, length);
                                g2.d("POST", new RJ1(c5744m71, length, bytes, 0));
                                JK1 f = ((C0868Ii1) c0204By12.A.getValue()).b(g2.a()).f();
                                int i3 = f.Q;
                                YE1 ye1 = f.T;
                                if (ye1 == null) {
                                }
                                if (y == null) {
                                }
                                AbstractC5952mx1 L = L(i3, str6);
                                PZ2.s(f, null);
                                return L;
                            }
                            if (!c0204By1.r().s()) {
                                return new C5201jx1("licence_required");
                            }
                            try {
                                Context context2 = c0204By1.a;
                                C4536hI0 r = c0204By1.r();
                                c6956qy1.Q = c0204By1;
                                c6956qy1.R = concat;
                                c6956qy1.S = b;
                                c6956qy1.T = context2;
                                c6956qy1.U = q13Var2;
                                c6956qy1.X = 1;
                                Object q = r.q(c6956qy1);
                                if (q == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c0204By12 = c0204By1;
                                q13Var = q13Var2;
                                str5 = concat;
                                obj = q;
                                context = context2;
                            } catch (Throwable unused) {
                                c0204By12 = c0204By1;
                                str3 = concat;
                                str4 = b;
                            }
                        }
                    }
                    str = "";
                    if (str.length() == 0) {
                    }
                } else if (i == 1) {
                    q13Var = c6956qy1.U;
                    Context context3 = c6956qy1.T;
                    String str8 = c6956qy1.S;
                    str5 = c6956qy1.R;
                    c0204By12 = c6956qy1.Q;
                    try {
                        LX2.c(obj);
                        context = context3;
                        b = str8;
                    } catch (Throwable unused2) {
                        str4 = str8;
                        str3 = str5;
                        b = str4;
                        concat = str3;
                        j = q13.S;
                        if (j > 0) {
                        }
                        str2 = "";
                        if (str2.length() == 0) {
                        }
                        C5744m71 c5744m7132 = C2586Yw0.a;
                        String l2 = C2586Yw0.l(c0204By12.a, b, str2, false);
                        OJ1 g22 = AbstractC4244g8.g(concat);
                        while (r2.hasNext()) {
                        }
                        c5744m71 = Z;
                        Charset charset2 = GC.a;
                        if (c5744m71 != null) {
                        }
                        byte[] bytes2 = l2.getBytes(charset2);
                        int length2 = bytes2.length;
                        AbstractC1013Js2.c(bytes2.length, 0, length2);
                        g22.d("POST", new RJ1(c5744m71, length2, bytes2, 0));
                        JK1 f2 = ((C0868Ii1) c0204By12.A.getValue()).b(g22.a()).f();
                        int i32 = f2.Q;
                        YE1 ye12 = f2.T;
                        if (ye12 == null) {
                        }
                        if (y == null) {
                        }
                        AbstractC5952mx1 L2 = L(i32, str6);
                        PZ2.s(f2, null);
                        return L2;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str4 = c6956qy1.S;
                    str3 = c6956qy1.R;
                    C0204By1 c0204By13 = c6956qy1.Q;
                    try {
                        LX2.c(obj);
                        c0204By12 = c0204By13;
                        try {
                        } catch (Throwable unused3) {
                        }
                    } catch (Throwable unused4) {
                        c0204By12 = c0204By13;
                    }
                    b = str4;
                    concat = str3;
                    j = q13.S;
                    try {
                        try {
                            if (j > 0) {
                                long currentTimeMillis2 = System.currentTimeMillis() - j;
                                if (currentTimeMillis2 >= 0 && currentTimeMillis2 <= 240000) {
                                    str2 = q13.R;
                                    if (str2.length() == 0) {
                                        return new C5702lx1("no lease");
                                    }
                                    C5744m71 c5744m71322 = C2586Yw0.a;
                                    String l22 = C2586Yw0.l(c0204By12.a, b, str2, false);
                                    OJ1 g222 = AbstractC4244g8.g(concat);
                                    for (Map.Entry entry : C2586Yw0.j(System.currentTimeMillis(), b, l22).entrySet()) {
                                        g222.c((String) entry.getKey(), (String) entry.getValue());
                                    }
                                    c5744m71 = Z;
                                    Charset charset22 = GC.a;
                                    if (c5744m71 != null) {
                                        Charset a = c5744m71.a(null);
                                        if (a == null) {
                                            Pattern pattern = C5744m71.d;
                                            c5744m71 = AbstractC8195vw.c(c5744m71, "; charset=utf-8");
                                        } else {
                                            charset22 = a;
                                        }
                                    }
                                    byte[] bytes22 = l22.getBytes(charset22);
                                    int length22 = bytes22.length;
                                    AbstractC1013Js2.c(bytes22.length, 0, length22);
                                    g222.d("POST", new RJ1(c5744m71, length22, bytes22, 0));
                                    JK1 f22 = ((C0868Ii1) c0204By12.A.getValue()).b(g222.a()).f();
                                    int i322 = f22.Q;
                                    YE1 ye122 = f22.T;
                                    y = ye122 == null ? ye122.y() : null;
                                    if (y == null) {
                                        str6 = y;
                                    }
                                    AbstractC5952mx1 L22 = L(i322, str6);
                                    PZ2.s(f22, null);
                                    return L22;
                                }
                            }
                            int i3222 = f22.Q;
                            YE1 ye1222 = f22.T;
                            if (ye1222 == null) {
                            }
                            if (y == null) {
                            }
                            AbstractC5952mx1 L222 = L(i3222, str6);
                            PZ2.s(f22, null);
                            return L222;
                        } finally {
                        }
                        JK1 f222 = ((C0868Ii1) c0204By12.A.getValue()).b(g222.a()).f();
                    } catch (Exception e) {
                        return new C5702lx1(e.getClass().getSimpleName());
                    }
                    str2 = "";
                    if (str2.length() == 0) {
                    }
                    C5744m71 c5744m713222 = C2586Yw0.a;
                    String l222 = C2586Yw0.l(c0204By12.a, b, str2, false);
                    OJ1 g2222 = AbstractC4244g8.g(concat);
                    while (r2.hasNext()) {
                    }
                    c5744m71 = Z;
                    Charset charset222 = GC.a;
                    if (c5744m71 != null) {
                    }
                    byte[] bytes222 = l222.getBytes(charset222);
                    int length222 = bytes222.length;
                    AbstractC1013Js2.c(bytes222.length, 0, length222);
                    g2222.d("POST", new RJ1(c5744m71, length222, bytes222, 0));
                }
                c6956qy1.Q = c0204By12;
                c6956qy1.R = str5;
                c6956qy1.S = b;
                c6956qy1.T = null;
                c6956qy1.U = null;
                c6956qy1.X = 2;
                obj = q13Var.f(c6956qy1, context, (String) obj);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                str4 = b;
                str3 = str5;
                b = str4;
                concat = str3;
                j = q13.S;
                if (j > 0) {
                }
                str2 = "";
                if (str2.length() == 0) {
                }
                C5744m71 c5744m7132222 = C2586Yw0.a;
                String l2222 = C2586Yw0.l(c0204By12.a, b, str2, false);
                OJ1 g22222 = AbstractC4244g8.g(concat);
                while (r2.hasNext()) {
                }
                c5744m71 = Z;
                Charset charset2222 = GC.a;
                if (c5744m71 != null) {
                }
                byte[] bytes2222 = l2222.getBytes(charset2222);
                int length2222 = bytes2222.length;
                AbstractC1013Js2.c(bytes2222.length, 0, length2222);
                g22222.d("POST", new RJ1(c5744m71, length2222, bytes2222, 0));
                JK1 f2222 = ((C0868Ii1) c0204By12.A.getValue()).b(g22222.a()).f();
                int i32222 = f2222.Q;
                YE1 ye12222 = f2222.T;
                if (ye12222 == null) {
                }
                if (y == null) {
                }
                AbstractC5952mx1 L2222 = L(i32222, str6);
                PZ2.s(f2222, null);
                return L2222;
            }
        }
        c6956qy1 = new C6956qy1(c0204By1, cs);
        obj = c6956qy1.V;
        enumC7579tT = EnumC7579tT.N;
        i = c6956qy1.X;
        String str62 = "";
        if (i != 0) {
        }
        c6956qy1.Q = c0204By12;
        c6956qy1.R = str5;
        c6956qy1.S = b;
        c6956qy1.T = null;
        c6956qy1.U = null;
        c6956qy1.X = 2;
        obj = q13Var.f(c6956qy1, context, (String) obj);
        if (obj != enumC7579tT) {
        }
    }

    public static /* synthetic */ Object i(C0204By1 c0204By1, long j, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return c0204By1.h(10000L, j, interfaceC0543Ff0, cs);
    }

    public static AbstractC4100fY2 s(AbstractC4701hx1 abstractC4701hx1) {
        C1727Qp1 c1727Qp1;
        if (abstractC4701hx1 instanceof C4199fx1) {
            List list = C2954az1.a;
            JSONObject jSONObject = ((C4199fx1) abstractC4701hx1).a;
            return new C6005nA0(C2954az1.i("waiting", jSONObject), C2954az1.i("online", jSONObject));
        }
        if (!(abstractC4701hx1 instanceof C3697dx1)) {
            if (TX2.b(abstractC4701hx1, C3948ex1.a)) {
                return C5755mA0.b;
            }
            if (TX2.b(abstractC4701hx1, C3948ex1.b)) {
                return C5755mA0.a;
            }
            if (abstractC4701hx1 instanceof C4450gx1) {
                return new C6255oA0(((C4450gx1) abstractC4701hx1).a);
            }
            throw new RuntimeException();
        }
        C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx1;
        JSONObject jSONObject2 = c3697dx1.d;
        if (jSONObject2 != null) {
            List list2 = C2954az1.a;
            c1727Qp1 = new C1727Qp1(C2954az1.i("waiting", jSONObject2), C2954az1.i("online", jSONObject2));
        } else {
            c1727Qp1 = new C1727Qp1(null, null);
        }
        S("queue join refused " + c3697dx1.a + "/" + c3697dx1.b + "/" + c3697dx1.c);
        return new C5505lA0(c3697dx1.a, c3697dx1.b, c3697dx1.c, (Integer) c1727Qp1.N, (Integer) c1727Qp1.O);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(int i, CS cs, String str) {
        C2591Yx1 c2591Yx1;
        int i2;
        C0204By1 c0204By1;
        AbstractC4701hx1 abstractC4701hx1;
        String str2;
        int i3 = 1;
        if (cs instanceof C2591Yx1) {
            c2591Yx1 = (C2591Yx1) cs;
            int i4 = c2591Yx1.U;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2591Yx1.U = i4 - Integer.MIN_VALUE;
                Object obj = c2591Yx1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c2591Yx1.U;
                String str3 = null;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (!TX2.b(str, "ludo") && !TX2.b(str, "snakes")) {
                        return new C3447cx1(new C4450gx1("unknown_game"), null);
                    }
                    if (2 > i || i >= 5) {
                        return new C3447cx1(new C4450gx1("size"), null);
                    }
                    S("room open " + str + " size=" + i);
                    C1447Nx1 c1447Nx1 = new C1447Nx1(str, i, i3);
                    c2591Yx1.Q = this;
                    c2591Yx1.U = 1;
                    obj = i(this, 8000L, c1447Nx1, c2591Yx1, 1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str2 = c2591Yx1.R;
                        abstractC4701hx1 = (AbstractC4701hx1) c2591Yx1.Q;
                        LX2.c(obj);
                        return new C3447cx1(abstractC4701hx1, str2);
                    }
                    c0204By1 = (C0204By1) c2591Yx1.Q;
                    LX2.c(obj);
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                    if (abstractC4701hx1 instanceof C3697dx1) {
                        C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx1;
                        StringBuilder g = AbstractC8232w42.g("room open refused ", c3697dx1.a, "/");
                        g.append(c3697dx1.b);
                        g.append("/");
                        g.append(c3697dx1.c);
                        String sb = g.toString();
                        c0204By1.getClass();
                        S(sb);
                    }
                    return new C3447cx1(abstractC4701hx1, null);
                }
                List list = C2954az1.a;
                JSONObject jSONObject = ((C4199fx1) abstractC4701hx1).a;
                String u = C2954az1.u("room", jSONObject);
                if (u == null) {
                    JSONObject optJSONObject = jSONObject.optJSONObject("room");
                    if (optJSONObject != null) {
                        String u2 = C2954az1.u("room", optJSONObject);
                        str3 = u2 == null ? C2954az1.u("id", optJSONObject) : u2;
                    }
                } else {
                    str3 = u;
                }
                C5982n41 c5982n41 = new C5982n41(20, (C4199fx1) abstractC4701hx1, c0204By1);
                c2591Yx1.Q = abstractC4701hx1;
                c2591Yx1.R = str3;
                c2591Yx1.U = 2;
                if (c0204By1.y(c5982n41, c2591Yx1) == enumC7579tT) {
                    return enumC7579tT;
                }
                str2 = str3;
                return new C3447cx1(abstractC4701hx1, str2);
            }
        }
        c2591Yx1 = new C2591Yx1(this, cs);
        Object obj2 = c2591Yx1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c2591Yx1.U;
        String str32 = null;
        if (i2 != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
    }

    public final void B(String str) {
        Object rk1;
        String g = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        String j = AbstractC5894mj.j(AbstractC2396Xa2.t(AbstractC2396Xa2.t(g, "https://", "wss://"), "http://", "ws://"), "/play/v1/ws");
        int[] iArr = C1099Ko0.a;
        if (!C1099Ko0.b(g.concat("/play/v1/ws"))) {
            C2379Ww1 c2379Ww1 = new C2379Ww1(9, 2, 0L, "host");
            M92 m92 = this.b;
            m92.getClass();
            m92.j(null, c2379Ww1);
            return;
        }
        int i = this.G + 1;
        this.G = i;
        this.F = false;
        try {
            Object systemService = this.a.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            rk1 = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        this.M = (Network) (rk1 instanceof RK1 ? null : rk1);
        C0868Ii1 c0868Ii1 = (C0868Ii1) this.B.getValue();
        OJ1 oj1 = new OJ1();
        oj1.f(j);
        this.E = c0868Ii1.c(oj1.a(), new C3197bx1(this, i, str));
    }

    public final void C() {
        Long valueOf;
        C6502p91 c6502p91 = this.y;
        List q0 = SK.q0(c6502p91.a.values());
        M92 m92 = this.f;
        m92.getClass();
        m92.j(null, q0);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Collection values = c6502p91.a.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            if (!((C0623Fz0) obj).f.O) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            C0623Fz0 c0623Fz0 = (C0623Fz0) it.next();
            boolean z = c0623Fz0.c;
            long j = c0623Fz0.i;
            if (z) {
                j += 5000;
            }
            valueOf = Long.valueOf(j - elapsedRealtime);
            while (it.hasNext()) {
                C0623Fz0 c0623Fz02 = (C0623Fz0) it.next();
                boolean z2 = c0623Fz02.c;
                long j2 = c0623Fz02.i;
                if (z2) {
                    j2 += 5000;
                }
                Long valueOf2 = Long.valueOf(j2 - elapsedRealtime);
                if (valueOf.compareTo(valueOf2) > 0) {
                    valueOf = valueOf2;
                }
            }
        } else {
            valueOf = null;
        }
        Long valueOf3 = valueOf != null ? Long.valueOf(BU2.f(valueOf.longValue(), 0L)) : null;
        F82 f82 = this.J;
        if (f82 != null) {
            f82.g(null);
        }
        if (valueOf3 == null) {
            return;
        }
        this.J = KX2.d(this.v, null, 0, new C2695Zx1(valueOf3, this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(String str, CS cs) {
        C3701dy1 c3701dy1;
        int i;
        C0204By1 c0204By1;
        AbstractC4701hx1 abstractC4701hx1;
        AbstractC4701hx1 abstractC4701hx12;
        if (cs instanceof C3701dy1) {
            c3701dy1 = (C3701dy1) cs;
            int i2 = c3701dy1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3701dy1.U = i2 - Integer.MIN_VALUE;
                Object obj = c3701dy1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3701dy1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C3334cV0 c3334cV0 = new C3334cV0(str, 15);
                    c3701dy1.Q = this;
                    c3701dy1.R = str;
                    c3701dy1.U = 1;
                    obj = i(this, 0L, c3334cV0, c3701dy1, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC4701hx12 = (AbstractC4701hx1) c3701dy1.Q;
                        LX2.c(obj);
                        return abstractC4701hx12;
                    }
                    str = c3701dy1.R;
                    c0204By1 = (C0204By1) c3701dy1.Q;
                    LX2.c(obj);
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                    return abstractC4701hx1;
                }
                C6702px1 c6702px1 = new C6702px1(c0204By1, str, 8);
                c3701dy1.Q = abstractC4701hx1;
                c3701dy1.R = null;
                c3701dy1.U = 2;
                if (c0204By1.y(c6702px1, c3701dy1) == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC4701hx12 = abstractC4701hx1;
                return abstractC4701hx12;
            }
        }
        c3701dy1 = new C3701dy1(this, cs);
        Object obj2 = c3701dy1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3701dy1.U;
        if (i != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(String str, CS cs) {
        C3952ey1 c3952ey1;
        int i;
        C0204By1 c0204By1;
        int intValue;
        if (cs instanceof C3952ey1) {
            c3952ey1 = (C3952ey1) cs;
            int i2 = c3952ey1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3952ey1.U = i2 - Integer.MIN_VALUE;
                C3952ey1 c3952ey12 = c3952ey1;
                Object obj = c3952ey12.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3952ey12.U;
                if (i != 0) {
                    LX2.c(obj);
                    C4203fy1 c4203fy1 = new C4203fy1(this, str, null);
                    c3952ey12.Q = this;
                    c3952ey12.R = str;
                    c3952ey12.U = 1;
                    obj = KX2.h(this.u, c4203fy1, c3952ey12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c3952ey12.R;
                    c0204By1 = c3952ey12.Q;
                    LX2.c(obj);
                }
                intValue = ((Number) obj).intValue();
                if (intValue > 0) {
                    return new C3697dx1("room_closed");
                }
                C1447Nx1 c1447Nx1 = new C1447Nx1(str, intValue, 3);
                c3952ey12.Q = null;
                c3952ey12.R = null;
                c3952ey12.U = 2;
                obj = i(c0204By1, 0L, c1447Nx1, c3952ey12, 3);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c3952ey1 = new C3952ey1(this, cs);
        C3952ey1 c3952ey122 = c3952ey1;
        Object obj2 = c3952ey122.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3952ey122.U;
        if (i != 0) {
        }
        intValue = ((Number) obj2).intValue();
        if (intValue > 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(String str, String str2, CS cs) {
        C4454gy1 c4454gy1;
        int i;
        C0204By1 c0204By1;
        int a;
        if (cs instanceof C4454gy1) {
            c4454gy1 = (C4454gy1) cs;
            int i2 = c4454gy1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4454gy1.V = i2 - Integer.MIN_VALUE;
                C4454gy1 c4454gy12 = c4454gy1;
                Object obj = c4454gy12.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4454gy12.V;
                if (i != 0) {
                    LX2.c(obj);
                    C4705hy1 c4705hy1 = new C4705hy1(this, str, null);
                    c4454gy12.Q = this;
                    c4454gy12.R = str;
                    c4454gy12.S = str2;
                    c4454gy12.V = 1;
                    obj = KX2.h(this.u, c4705hy1, c4454gy12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c4454gy12.S;
                    str = c4454gy12.R;
                    c0204By1 = c4454gy12.Q;
                    LX2.c(obj);
                }
                C7420sp2 c7420sp2 = (C7420sp2) obj;
                a = LC.a(str2, (C3299cM1) c7420sp2.N, ((Boolean) c7420sp2.O).booleanValue(), ((Boolean) c7420sp2.P).booleanValue());
                if (a == 1) {
                    return new C4450gx1("chat_".concat(AbstractC6454oy.k(a).toLowerCase(Locale.ROOT)));
                }
                C5621ld0 c5621ld0 = new C5621ld0(str, 3, str2);
                c4454gy12.Q = null;
                c4454gy12.R = null;
                c4454gy12.S = null;
                c4454gy12.V = 2;
                obj = i(c0204By1, 0L, c5621ld0, c4454gy12, 3);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c4454gy1 = new C4454gy1(this, cs);
        C4454gy1 c4454gy122 = c4454gy1;
        Object obj2 = c4454gy122.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4454gy122.V;
        if (i != 0) {
        }
        C7420sp2 c7420sp22 = (C7420sp2) obj2;
        a = LC.a(str2, (C3299cM1) c7420sp22.N, ((Boolean) c7420sp22.O).booleanValue(), ((Boolean) c7420sp22.P).booleanValue());
        if (a == 1) {
        }
    }

    public final void G() {
        if (this.C) {
            int i = this.H;
            int i2 = i + 1;
            this.H = i2;
            long[] jArr = BO2.a;
            long j = i2 <= 0 ? jArr[0] : i < 4 ? jArr[i] : 300000L;
            M92 m92 = this.b;
            C2379Ww1 c2379Ww1 = new C2379Ww1(7, 4, SystemClock.elapsedRealtime() + j, null);
            m92.getClass();
            m92.j(null, c2379Ww1);
            InterfaceC1974Sz0 interfaceC1974Sz0 = this.I;
            if (interfaceC1974Sz0 != null) {
                interfaceC1974Sz0.g(null);
            }
            this.I = KX2.d(this.v, null, 0, new C4954iy1(j, this, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(String str, String str2, CS cs) {
        C5205jy1 c5205jy1;
        int i;
        C0204By1 c0204By1;
        String str3;
        String str4;
        AbstractC4701hx1 abstractC4701hx1;
        if (cs instanceof C5205jy1) {
            c5205jy1 = (C5205jy1) cs;
            int i2 = c5205jy1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5205jy1.V = i2 - Integer.MIN_VALUE;
                C5205jy1 c5205jy12 = c5205jy1;
                Object obj = c5205jy12.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5205jy12.V;
                if (i != 0) {
                    LX2.c(obj);
                    C0308Cy1 c0308Cy1 = (C0308Cy1) this.d.getValue();
                    List list = LC.a;
                    int b = c0308Cy1.c(str) ? 6 : !c0308Cy1.d(str) ? 5 : LC.b(str2);
                    if (b != 1) {
                        return new C4450gx1("chat_".concat(AbstractC6454oy.k(b).toLowerCase(Locale.ROOT)));
                    }
                    String obj2 = AbstractC1564Pa2.s0(str2).toString();
                    C5621ld0 c5621ld0 = new C5621ld0(str, 4, obj2);
                    c5205jy12.Q = this;
                    c5205jy12.R = str;
                    c5205jy12.S = obj2;
                    c5205jy12.V = 1;
                    obj = i(this, 0L, c5621ld0, c5205jy12, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                    str3 = str;
                    str4 = obj2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4701hx1 abstractC4701hx12 = (AbstractC4701hx1) c5205jy12.Q;
                        LX2.c(obj);
                        return abstractC4701hx12;
                    }
                    String str5 = c5205jy12.S;
                    String str6 = c5205jy12.R;
                    c0204By1 = (C0204By1) c5205jy12.Q;
                    LX2.c(obj);
                    str4 = str5;
                    str3 = str6;
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                    return abstractC4701hx1;
                }
                List list2 = C2954az1.a;
                Long l = new Long(C2954az1.d(((C4199fx1) abstractC4701hx1).a.optLong("ts", 0L)));
                if (l.longValue() <= 0) {
                    l = null;
                }
                QG0 qg0 = new QG0(1, l != null ? l.longValue() : System.currentTimeMillis(), c0204By1, str3, str4, (C4199fx1) abstractC4701hx1);
                c5205jy12.Q = abstractC4701hx1;
                c5205jy12.R = null;
                c5205jy12.S = null;
                c5205jy12.V = 2;
                return c0204By1.y(qg0, c5205jy12) == enumC7579tT ? enumC7579tT : abstractC4701hx1;
            }
        }
        c5205jy1 = new C5205jy1(this, cs);
        C5205jy1 c5205jy122 = c5205jy1;
        Object obj3 = c5205jy122.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5205jy122.V;
        if (i != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj3;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I(C5756mA1 c5756mA1, String str, String str2, CS cs) {
        C6206ny1 c6206ny1;
        int i;
        String str3;
        Object h;
        C0204By1 c0204By1;
        C5756mA1 c5756mA12;
        String str4;
        String str5;
        Serializable serializable;
        int i2;
        Object i3;
        String str6;
        C6614pb1 c6614pb1;
        AbstractC4701hx1 abstractC4701hx1;
        C0204By1 c0204By12;
        UG1 ug1;
        String str7;
        AbstractC4701hx1 abstractC4701hx12;
        if (cs instanceof C6206ny1) {
            c6206ny1 = (C6206ny1) cs;
            int i4 = c6206ny1.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c6206ny1.W = i4 - Integer.MIN_VALUE;
                C6206ny1 c6206ny12 = c6206ny1;
                Object obj = c6206ny12.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6206ny12.W;
                if (i != 0) {
                    LX2.c(obj);
                    if (!C3204bz1.b.contains(str)) {
                        return new C4450gx1("unknown_game");
                    }
                    if (!((C0308Cy1) this.d.getValue()).d(c5756mA1.a)) {
                        return new C3697dx1("not_friends");
                    }
                    C6456oy1 c6456oy1 = new C6456oy1(this, c5756mA1, str, str2, null);
                    c6206ny12.Q = this;
                    c6206ny12.R = c5756mA1;
                    c6206ny12.S = str;
                    str3 = str2;
                    c6206ny12.T = str3;
                    c6206ny12.W = 1;
                    h = KX2.h(this.u, c6456oy1, c6206ny12);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                    c5756mA12 = c5756mA1;
                    str4 = str;
                } else if (i == 1) {
                    String str8 = c6206ny12.T;
                    str4 = (String) c6206ny12.S;
                    c5756mA12 = (C5756mA1) c6206ny12.R;
                    c0204By1 = (C0204By1) c6206ny12.Q;
                    LX2.c(obj);
                    h = obj;
                    str3 = str8;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            abstractC4701hx12 = (AbstractC4701hx1) c6206ny12.Q;
                            LX2.c(obj);
                            return abstractC4701hx12;
                        }
                        UG1 ug12 = (UG1) c6206ny12.S;
                        abstractC4701hx1 = (AbstractC4701hx1) c6206ny12.R;
                        c0204By12 = (C0204By1) c6206ny12.Q;
                        LX2.c(obj);
                        serializable = null;
                        ug1 = ug12;
                        str7 = (String) ug1.N;
                        if (str7 != null) {
                            return abstractC4701hx1;
                        }
                        c6206ny12.Q = abstractC4701hx1;
                        c6206ny12.R = serializable;
                        c6206ny12.S = serializable;
                        c6206ny12.W = 4;
                        obj = c0204By12.j(str7, c6206ny12);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        abstractC4701hx12 = abstractC4701hx1;
                        return abstractC4701hx12;
                    }
                    String str9 = (String) c6206ny12.R;
                    C0204By1 c0204By13 = (C0204By1) c6206ny12.Q;
                    LX2.c(obj);
                    i3 = obj;
                    str6 = str9;
                    c0204By1 = c0204By13;
                    serializable = null;
                    i2 = 3;
                    AbstractC4701hx1 abstractC4701hx13 = (AbstractC4701hx1) i3;
                    ?? obj2 = new Object();
                    c6614pb1 = new C6614pb1(abstractC4701hx13, c0204By1, str6, (Object) obj2, 4);
                    c6206ny12.Q = c0204By1;
                    c6206ny12.R = abstractC4701hx13;
                    c6206ny12.S = obj2;
                    c6206ny12.W = i2;
                    if (c0204By1.y(c6614pb1, c6206ny12) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    abstractC4701hx1 = abstractC4701hx13;
                    c0204By12 = c0204By1;
                    ug1 = obj2;
                    str7 = (String) ug1.N;
                    if (str7 != null) {
                    }
                }
                str5 = (String) h;
                if (str5 != null) {
                    return new C3697dx1("already");
                }
                C8036vI0 c8036vI0 = new C8036vI0(c5756mA12, str4, str3, 22);
                c6206ny12.Q = c0204By1;
                c6206ny12.R = str5;
                c6206ny12.S = null;
                c6206ny12.T = null;
                c6206ny12.W = 2;
                serializable = null;
                i2 = 3;
                i3 = i(c0204By1, 0L, c8036vI0, c6206ny12, 3);
                if (i3 == enumC7579tT) {
                    return enumC7579tT;
                }
                str6 = str5;
                AbstractC4701hx1 abstractC4701hx132 = (AbstractC4701hx1) i3;
                ?? obj22 = new Object();
                c6614pb1 = new C6614pb1(abstractC4701hx132, c0204By1, str6, (Object) obj22, 4);
                c6206ny12.Q = c0204By1;
                c6206ny12.R = abstractC4701hx132;
                c6206ny12.S = obj22;
                c6206ny12.W = i2;
                if (c0204By1.y(c6614pb1, c6206ny12) != enumC7579tT) {
                }
            }
        }
        c6206ny1 = new C6206ny1(this, cs);
        C6206ny1 c6206ny122 = c6206ny1;
        Object obj3 = c6206ny122.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6206ny122.W;
        if (i != 0) {
        }
        str5 = (String) h;
        if (str5 != null) {
        }
    }

    public final Object J(String str, int i, String str2, String str3, boolean z, C0740Hc1 c0740Hc1, String str4, DS ds) {
        return i(this, 0L, new C6706py1(i, c0740Hc1, str, str2, str3, str4, z), ds, 3);
    }

    public final Object K(String str, String str2, CS cs) {
        return !AbstractC7835uU1.h("room.resign", "room.offer_draw", "room.rematch", "room.claim").contains(str) ? new C4450gx1("type") : i(this, 0L, new C5621ld0(str, 5, str2), cs, 3);
    }

    public final void M(C0308Cy1 c0308Cy1, boolean z) {
        M92 m92 = this.d;
        if (c0308Cy1 == m92.getValue()) {
            return;
        }
        boolean z2 = !((C0308Cy1) m92.getValue()).b.isEmpty();
        m92.getClass();
        m92.j(null, c0308Cy1);
        F82 f82 = this.K;
        if (f82 != null) {
            f82.g(null);
        }
        this.K = KX2.d(this.v, null, 0, new C7205ry1(z, this, null), 3);
        if (z2 || !(!c0308Cy1.b.isEmpty())) {
            return;
        }
        o("first friend");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N(String str, CS cs) {
        C7455sy1 c7455sy1;
        int i;
        RS2 d;
        C0204By1 c0204By1;
        String str2;
        AbstractC4701hx1 abstractC4701hx1;
        AbstractC4701hx1 abstractC4701hx12;
        if (cs instanceof C7455sy1) {
            c7455sy1 = (C7455sy1) cs;
            int i2 = c7455sy1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7455sy1.U = i2 - Integer.MIN_VALUE;
                Object obj = c7455sy1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7455sy1.U;
                if (i != 0) {
                    LX2.c(obj);
                    d = TS2.d(str, GD1.a("ownerMode"));
                    boolean z = d instanceof C3956ez1;
                    if (!z) {
                        if (d.equals(C3705dz1.Q)) {
                            str2 = "too_short";
                        } else if (d.equals(C3705dz1.P)) {
                            str2 = "too_long";
                        } else if (d.equals(C3705dz1.N)) {
                            str2 = "bad_characters";
                        } else if (d.equals(C3705dz1.O)) {
                            str2 = "reserved";
                        } else {
                            if (!z) {
                                throw new RuntimeException();
                            }
                            str2 = "ok";
                        }
                        return new C4450gx1(str2);
                    }
                    C6428or1 c6428or1 = new C6428or1(d, 5);
                    c7455sy1.Q = this;
                    c7455sy1.R = d;
                    c7455sy1.U = 1;
                    obj = i(this, 0L, c6428or1, c7455sy1, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC4701hx12 = (AbstractC4701hx1) c7455sy1.Q;
                        LX2.c(obj);
                        return abstractC4701hx12;
                    }
                    d = c7455sy1.R;
                    c0204By1 = (C0204By1) c7455sy1.Q;
                    LX2.c(obj);
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                    return abstractC4701hx1;
                }
                C5982n41 c5982n41 = new C5982n41(21, c0204By1, d);
                c7455sy1.Q = abstractC4701hx1;
                c7455sy1.R = null;
                c7455sy1.U = 2;
                if (c0204By1.y(c5982n41, c7455sy1) == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC4701hx12 = abstractC4701hx1;
                return abstractC4701hx12;
            }
        }
        c7455sy1 = new C7455sy1(this, cs);
        Object obj2 = c7455sy1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7455sy1.U;
        if (i != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
    }

    public final void O(int i) {
        boolean z = this.F;
        this.E = null;
        this.F = false;
        p();
        if (((AbstractC2825aT0) this.n.getValue()).a()) {
            S("queue dropped with the socket");
            w(C7076rS0.c);
        }
        if (this.C) {
            if (i == 4401) {
                S("token refused (4401)");
                this.Q = null;
                if (!z && this.H != 0) {
                    G();
                    return;
                } else {
                    this.H++;
                    o("4401");
                    return;
                }
            }
            if (i != 4409) {
                if (i != 0) {
                    S("closed code=" + i);
                }
                G();
                return;
            }
            S("replaced by another socket (4409)");
            M92 m92 = this.b;
            C2379Ww1 c2379Ww1 = new C2379Ww1(8, 6, 0L, null);
            m92.getClass();
            m92.j(null, c2379Ww1);
        }
    }

    public final void P() {
        KX2.d(this.v, null, 0, new C7705ty1(this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Q(String str, CS cs) {
        C7955uy1 c7955uy1;
        int i;
        C0204By1 c0204By1;
        AbstractC4701hx1 abstractC4701hx1;
        String simpleName;
        if (cs instanceof C7955uy1) {
            c7955uy1 = (C7955uy1) cs;
            int i2 = c7955uy1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7955uy1.T = i2 - Integer.MIN_VALUE;
                C7955uy1 c7955uy12 = c7955uy1;
                Object obj = c7955uy12.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7955uy12.T;
                if (i != 0) {
                    LX2.c(obj);
                    C3334cV0 c3334cV0 = new C3334cV0(str, 16);
                    c7955uy12.Q = this;
                    c7955uy12.T = 1;
                    obj = i(this, 0L, c3334cV0, c7955uy12, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0204By1 = c7955uy12.Q;
                    LX2.c(obj);
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                    C3697dx1 c3697dx1 = abstractC4701hx1 instanceof C3697dx1 ? (C3697dx1) abstractC4701hx1 : null;
                    if (c3697dx1 == null || (simpleName = c3697dx1.a) == null) {
                        simpleName = abstractC4701hx1.getClass().getSimpleName();
                    }
                } else {
                    simpleName = "ok";
                }
                String concat = "room start ".concat(simpleName);
                c0204By1.getClass();
                S(concat);
                return abstractC4701hx1;
            }
        }
        c7955uy1 = new C7955uy1(this, cs);
        C7955uy1 c7955uy122 = c7955uy1;
        Object obj2 = c7955uy122.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7955uy122.T;
        if (i != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
        String concat2 = "room start ".concat(simpleName);
        c0204By1.getClass();
        S(concat2);
        return abstractC4701hx1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R(CS cs) {
        C8205vy1 c8205vy1;
        int i;
        C4199fx1 c4199fx1;
        if (cs instanceof C8205vy1) {
            c8205vy1 = (C8205vy1) cs;
            int i2 = c8205vy1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8205vy1.S = i2 - Integer.MIN_VALUE;
                C8205vy1 c8205vy12 = c8205vy1;
                Object obj = c8205vy12.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8205vy12.S;
                if (i != 0) {
                    LX2.c(obj);
                    C5690lu1 c5690lu1 = C5690lu1.Z;
                    c8205vy12.S = 1;
                    obj = i(this, 0L, c5690lu1, c8205vy12, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) obj;
                c4199fx1 = !(abstractC4701hx1 instanceof C4199fx1) ? (C4199fx1) abstractC4701hx1 : null;
                if (c4199fx1 != null) {
                    return null;
                }
                List list = C2954az1.a;
                JSONObject jSONObject = c4199fx1.a;
                return new C0624Fz1(C2954az1.i("online", jSONObject), C2954az1.i("playing", jSONObject), C2954az1.s("queued", jSONObject), C2954az1.s("queued4", jSONObject));
            }
        }
        c8205vy1 = new C8205vy1(this, cs);
        C8205vy1 c8205vy122 = c8205vy1;
        Object obj2 = c8205vy122.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8205vy122.S;
        if (i != 0) {
        }
        AbstractC4701hx1 abstractC4701hx12 = (AbstractC4701hx1) obj2;
        if (!(abstractC4701hx12 instanceof C4199fx1)) {
        }
        if (c4199fx1 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T() {
        PL1 pl1;
        C3299cM1 c3299cM1 = (C3299cM1) this.h.getValue();
        if (c3299cM1 == null) {
            return;
        }
        C5756mA1 c5756mA1 = ((C0308Cy1) this.d.getValue()).a;
        String str = c5756mA1 != null ? c5756mA1.a : null;
        if (str == null) {
            str = "";
        }
        C3874ef c3874ef = this.r;
        String str2 = c3299cM1.a;
        boolean z = c3299cM1.h == EnumC3550dM1.P;
        RL1 g = c3299cM1.g(str);
        String str3 = g != null ? g.b : null;
        String str4 = str3 != null ? str3 : "";
        boolean z2 = c3299cM1.h == EnumC3550dM1.S;
        if (str2 == null) {
            c3874ef.getClass();
        } else {
            LinkedHashMap linkedHashMap = (LinkedHashMap) c3874ef.P;
            pl1 = (PL1) linkedHashMap.get(str2);
            if (pl1 != null && !z2) {
                if (z) {
                    linkedHashMap.remove(str2);
                    LinkedHashSet linkedHashSet = (LinkedHashSet) c3874ef.Q;
                    linkedHashSet.add(str2);
                    while (linkedHashSet.size() > c3874ef.O) {
                        linkedHashSet.remove(SK.J(linkedHashSet));
                    }
                    if (pl1.d.length() == 0 && str4.length() > 0) {
                        pl1 = PL1.a(pl1, null, str4, 7);
                    }
                    if (pl1 != null) {
                        return;
                    }
                    String str5 = pl1.b;
                    if (str5.length() == 0) {
                        str5 = c3299cM1.b;
                    }
                    PL1 a = PL1.a(pl1, str5, null, 13);
                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                    boolean z3 = MainActivity.l0;
                    String str6 = MainActivity.o0;
                    int i = ((z3 && TX2.b(str6, "play_room")) || (z3 && a.c == 2 && TX2.b(str6, "play_match/{game}"))) ? 3 : (z3 && (((Number) this.p.g().getValue()).intValue() > 0)) ? 1 : 2;
                    String p0 = AbstractC1564Pa2.p0(8, a.a);
                    int i2 = a.c;
                    StringBuilder g2 = AbstractC8232w42.g("room ", p0, " ");
                    g2.append(YK1.l(i2));
                    g2.append(" -> ");
                    g2.append(i != 1 ? i != 2 ? i != 3 ? "null" : "NOTHING" : "NOTIFY" : "NAVIGATE");
                    S(g2.toString());
                    int C = AbstractC8195vw.C(i);
                    C8356wZ2 c8356wZ2 = C8356wZ2.Z;
                    if (C != 0) {
                        if (C != 1) {
                            return;
                        }
                        c8356wZ2.M(this.a, a);
                        return;
                    } else {
                        if (this.p.o(a)) {
                            return;
                        }
                        c8356wZ2.M(this.a, a);
                        return;
                    }
                }
                linkedHashMap.remove(str2);
            }
        }
        pl1 = null;
        if (pl1 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object U(String str, CS cs) {
        C8705xy1 c8705xy1;
        int i;
        C0204By1 c0204By1;
        AbstractC4701hx1 abstractC4701hx1;
        AbstractC4701hx1 abstractC4701hx12;
        if (cs instanceof C8705xy1) {
            c8705xy1 = (C8705xy1) cs;
            int i2 = c8705xy1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8705xy1.U = i2 - Integer.MIN_VALUE;
                Object obj = c8705xy1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8705xy1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C3334cV0 c3334cV0 = new C3334cV0(str, 17);
                    c8705xy1.Q = this;
                    c8705xy1.R = str;
                    c8705xy1.U = 1;
                    obj = i(this, 0L, c3334cV0, c8705xy1, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC4701hx12 = (AbstractC4701hx1) c8705xy1.Q;
                        LX2.c(obj);
                        return abstractC4701hx12;
                    }
                    str = c8705xy1.R;
                    c0204By1 = (C0204By1) c8705xy1.Q;
                    LX2.c(obj);
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                    return abstractC4701hx1;
                }
                C6702px1 c6702px1 = new C6702px1(c0204By1, str, 9);
                c8705xy1.Q = abstractC4701hx1;
                c8705xy1.R = null;
                c8705xy1.U = 2;
                if (c0204By1.y(c6702px1, c8705xy1) == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC4701hx12 = abstractC4701hx1;
                return abstractC4701hx12;
            }
        }
        c8705xy1 = new C8705xy1(this, cs);
        Object obj2 = c8705xy1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8705xy1.U;
        if (i != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
    }

    public final void V(C0623Fz0 c0623Fz0) {
        String str = c0623Fz0.g;
        if (str != null && c0623Fz0.c) {
            if (c0623Fz0.f != EnumC0831Hz0.T) {
                return;
            }
            if (this.r.p(new PL1(1, str, c0623Fz0.e, c0623Fz0.d.b))) {
                T();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, CS cs) {
        C6452ox1 c6452ox1;
        int i;
        String d;
        C0204By1 c0204By1;
        AbstractC4701hx1 abstractC4701hx1;
        AbstractC4701hx1 abstractC4701hx12;
        if (cs instanceof C6452ox1) {
            c6452ox1 = (C6452ox1) cs;
            int i2 = c6452ox1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6452ox1.U = i2 - Integer.MIN_VALUE;
                Object obj = c6452ox1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6452ox1.U;
                if (i != 0) {
                    LX2.c(obj);
                    d = AbstractC3583dU2.d(str);
                    if (d == null) {
                        return new C4450gx1("bad_id");
                    }
                    M92 m92 = this.d;
                    C5756mA1 c5756mA1 = ((C0308Cy1) m92.getValue()).a;
                    if (d.equals(c5756mA1 != null ? c5756mA1.a : null)) {
                        return new C4450gx1("self");
                    }
                    if (((C0308Cy1) m92.getValue()).d(d)) {
                        return new C3697dx1("already");
                    }
                    C3334cV0 c3334cV0 = new C3334cV0(d, 10);
                    c6452ox1.Q = this;
                    c6452ox1.R = d;
                    c6452ox1.U = 1;
                    obj = i(this, 0L, c3334cV0, c6452ox1, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC4701hx12 = (AbstractC4701hx1) c6452ox1.Q;
                        LX2.c(obj);
                        return abstractC4701hx12;
                    }
                    d = c6452ox1.R;
                    c0204By1 = (C0204By1) c6452ox1.Q;
                    LX2.c(obj);
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                    return abstractC4701hx1;
                }
                C6702px1 c6702px1 = new C6702px1(c0204By1, d, 0);
                c6452ox1.Q = abstractC4701hx1;
                c6452ox1.R = null;
                c6452ox1.U = 2;
                if (c0204By1.y(c6702px1, c6452ox1) == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC4701hx12 = abstractC4701hx1;
                return abstractC4701hx12;
            }
        }
        c6452ox1 = new C6452ox1(this, cs);
        Object obj2 = c6452ox1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6452ox1.U;
        if (i != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(CS cs, String str, boolean z) {
        C6952qx1 c6952qx1;
        EnumC7579tT enumC7579tT;
        int i;
        C0204By1 c0204By1;
        AbstractC4701hx1 abstractC4701hx1;
        C6702px1 c6702px1;
        AbstractC4701hx1 abstractC4701hx12;
        if (cs instanceof C6952qx1) {
            c6952qx1 = (C6952qx1) cs;
            int i2 = c6952qx1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6952qx1.U = i2 - Integer.MIN_VALUE;
                Object obj = c6952qx1.S;
                enumC7579tT = EnumC7579tT.N;
                i = c6952qx1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C8729y4 c8729y4 = new C8729y4(str, 2, z);
                    c6952qx1.Q = this;
                    c6952qx1.R = str;
                    c6952qx1.U = 1;
                    obj = i(this, 0L, c8729y4, c6952qx1, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC4701hx12 = (AbstractC4701hx1) c6952qx1.Q;
                        LX2.c(obj);
                        return abstractC4701hx12;
                    }
                    str = c6952qx1.R;
                    c0204By1 = (C0204By1) c6952qx1.Q;
                    LX2.c(obj);
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if ((abstractC4701hx1 instanceof C4199fx1) && (!(abstractC4701hx1 instanceof C3697dx1) || !TX2.b(((C3697dx1) abstractC4701hx1).a, "not_found"))) {
                    return abstractC4701hx1;
                }
                c6702px1 = new C6702px1(c0204By1, str, 1);
                c6952qx1.Q = abstractC4701hx1;
                c6952qx1.R = null;
                c6952qx1.U = 2;
                if (c0204By1.y(c6702px1, c6952qx1) != enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC4701hx12 = abstractC4701hx1;
                return abstractC4701hx12;
            }
        }
        c6952qx1 = new C6952qx1(this, cs);
        Object obj2 = c6952qx1.S;
        enumC7579tT = EnumC7579tT.N;
        i = c6952qx1.U;
        if (i != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
        c6702px1 = new C6702px1(c0204By1, str, 1);
        c6952qx1.Q = abstractC4701hx1;
        c6952qx1.R = null;
        c6952qx1.U = 2;
        if (c0204By1.y(c6702px1, c6952qx1) != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, boolean z, long j, CS cs) {
        C7201rx1 c7201rx1;
        int i;
        C0204By1 c0204By1;
        AbstractC4701hx1 abstractC4701hx1;
        if (cs instanceof C7201rx1) {
            c7201rx1 = (C7201rx1) cs;
            int i2 = c7201rx1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7201rx1.V = i2 - Integer.MIN_VALUE;
                Object obj = c7201rx1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7201rx1.V;
                if (i != 0) {
                    LX2.c(obj);
                    C8729y4 c8729y4 = new C8729y4(str, 3, z);
                    c7201rx1.Q = this;
                    c7201rx1.R = str;
                    c7201rx1.S = z;
                    c7201rx1.V = 1;
                    obj = i(this, j, c8729y4, c7201rx1, 1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4701hx1 abstractC4701hx12 = (AbstractC4701hx1) c7201rx1.Q;
                        LX2.c(obj);
                        return abstractC4701hx12;
                    }
                    z = c7201rx1.S;
                    str = c7201rx1.R;
                    c0204By1 = (C0204By1) c7201rx1.Q;
                    LX2.c(obj);
                }
                String str2 = str;
                boolean z2 = z;
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (!(abstractC4701hx1 instanceof C4199fx1)) {
                    D21 d21 = new D21((C4199fx1) abstractC4701hx1, c0204By1, str2, z2, 1);
                    c7201rx1.Q = abstractC4701hx1;
                    c7201rx1.R = null;
                    c7201rx1.V = 2;
                    return c0204By1.y(d21, c7201rx1) == enumC7579tT ? enumC7579tT : abstractC4701hx1;
                }
                if (!(abstractC4701hx1 instanceof C3697dx1) || !TX2.b(((C3697dx1) abstractC4701hx1).a, "not_found")) {
                    return abstractC4701hx1;
                }
                C6702px1 c6702px1 = new C6702px1(c0204By1, str2, 2);
                c7201rx1.Q = abstractC4701hx1;
                c7201rx1.R = null;
                c7201rx1.V = 3;
                return c0204By1.y(c6702px1, c7201rx1) == enumC7579tT ? enumC7579tT : abstractC4701hx1;
            }
        }
        c7201rx1 = new C7201rx1(this, cs);
        Object obj2 = c7201rx1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7201rx1.V;
        if (i != 0) {
        }
        String str22 = str;
        boolean z22 = z;
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (!(abstractC4701hx1 instanceof C4199fx1)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, CS cs) {
        C7451sx1 c7451sx1;
        int i;
        if (cs instanceof C7451sx1) {
            c7451sx1 = (C7451sx1) cs;
            int i2 = c7451sx1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7451sx1.S = i2 - Integer.MIN_VALUE;
                Object obj = c7451sx1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7451sx1.S;
                if (i != 0) {
                    LX2.c(obj);
                    P();
                    t("notification");
                    C7701tx1 c7701tx1 = new C7701tx1(this, str, null);
                    c7451sx1.S = 1;
                    obj = AbstractC6067nP2.e(9000L, c7701tx1, c7451sx1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) obj;
                return abstractC4701hx1 != null ? C3948ex1.b : abstractC4701hx1;
            }
        }
        c7451sx1 = new C7451sx1(this, cs);
        Object obj2 = c7451sx1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7451sx1.S;
        if (i != 0) {
        }
        AbstractC4701hx1 abstractC4701hx12 = (AbstractC4701hx1) obj2;
        if (abstractC4701hx12 != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:204:0x0297, code lost:
    
        if (r5 == null) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00f3, code lost:
    
        if (r4.h == defpackage.EnumC3550dM1.P) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012d  */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [CS, lT] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(MS2 ms2) {
        String str;
        boolean z;
        int i;
        C3299cM1 c3299cM1;
        C3299cM1 c3299cM12;
        YL1 yl1;
        C1555Oy1 c1555Oy1;
        String str2;
        C3299cM1 c3299cM13;
        YL1 yl12;
        String str3;
        String str4;
        String str5;
        String str6;
        C1427Ns1 c1427Ns1;
        C1451Ny1 c1451Ny1;
        String str7;
        Map i2;
        Object rk1;
        Object obj;
        ?? r5;
        String j;
        Integer num;
        C3299cM1 c3299cM14;
        C3299cM1 c3299cM15 = (C3299cM1) this.h.getValue();
        boolean z2 = ms2 instanceof C2179Uy1;
        C2179Uy1 c2179Uy1 = z2 ? (C2179Uy1) ms2 : null;
        if (c2179Uy1 == null || (c3299cM14 = c2179Uy1.b) == null || (str = c3299cM14.b) == null) {
            str = c3299cM15 != null ? c3299cM15.b : null;
            if (str == null) {
                str = "";
            }
        }
        C3204bz1 c3204bz1 = C3204bz1.a;
        InterfaceC0532Fc1 interfaceC0532Fc1 = (InterfaceC0532Fc1) C3204bz1.c.get(str);
        if (z2) {
            C3299cM1 c3299cM16 = ((C2179Uy1) ms2).b;
            if (c3299cM15 != null) {
                if (TX2.b(c3299cM15.a, c3299cM16.a)) {
                    boolean z3 = c3299cM16.t;
                    Set set = c3299cM16.l;
                    if (!z3) {
                        Set set2 = set;
                        if (set2.isEmpty()) {
                            set2 = c3299cM15.l;
                        }
                        set = set2;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : c3299cM15.u.entrySet()) {
                        if (set.contains((String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Set set3 = c3299cM15.x;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : set3) {
                        String str8 = (String) obj2;
                        List list = c3299cM16.c;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (TX2.b(((RL1) it.next()).c, str8)) {
                                        arrayList.add(obj2);
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    LinkedHashSet f = AbstractC7835uU1.f(c3299cM16.x, arrayList);
                    C1427Ns1 c1427Ns12 = c3299cM16.y;
                    if (c1427Ns12 == null) {
                        c1427Ns12 = c3299cM15.y;
                        if (c1427Ns12 != null) {
                            if (c1427Ns12.a == c3299cM16.f + 1) {
                            }
                        }
                        c1427Ns12 = null;
                    }
                    Integer num2 = c3299cM16.m;
                    if (num2 == null) {
                        if (c1427Ns12 != null) {
                            num2 = Integer.valueOf(c1427Ns12.c);
                        } else {
                            num = null;
                            c3299cM16 = !c3299cM16.k ? C3299cM1.a(c3299cM16, null, 0, null, null, null, false, set, num, 0, null, linkedHashMap, f, c1427Ns12, 7333887) : C3299cM1.a(c3299cM16, null, 0, null, null, null, false, set, num, c3299cM15.n, null, linkedHashMap, f, c1427Ns12, 7325695);
                        }
                    }
                    num = num2;
                    c3299cM16 = !c3299cM16.k ? C3299cM1.a(c3299cM16, null, 0, null, null, null, false, set, num, 0, null, linkedHashMap, f, c1427Ns12, 7333887) : C3299cM1.a(c3299cM16, null, 0, null, null, null, false, set, num, c3299cM15.n, null, linkedHashMap, f, c1427Ns12, 7325695);
                }
            }
            yl1 = new YL1(c3299cM16, XL1.a);
            z = z2;
            c3299cM12 = c3299cM15;
            i = 1;
        } else {
            if (ms2 instanceof C1971Sy1) {
                C1971Sy1 c1971Sy1 = (C1971Sy1) ms2;
                OL1 ol1 = c1971Sy1.c;
                String str9 = c1971Sy1.d;
                if (str9 != null && ol1.g == null) {
                    ol1 = OL1.a(ol1, null, str9, 63);
                }
                OL1 ol12 = ol1;
                String str10 = c1971Sy1.b;
                if (c3299cM15 == null) {
                    yl1 = new YL1(null, new UL1(str10, ol12.a, 2));
                } else {
                    String str11 = c3299cM15.a;
                    if (TX2.b(str10, str11)) {
                        int i3 = ol12.a;
                        List list2 = c3299cM15.g;
                        int i4 = c3299cM15.f;
                        if (i3 <= i4) {
                            Iterator it2 = list2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    obj = it2.next();
                                    if (((OL1) obj).a == i3) {
                                        break;
                                    }
                                } else {
                                    obj = null;
                                    break;
                                }
                            }
                            OL1 ol13 = (OL1) obj;
                            yl1 = (ol13 != null && TX2.b(ol13.c, ol12.c) && TX2.b(ol13.d, ol12.d)) ? new YL1(c3299cM15, VL1.a) : new YL1(c3299cM15, new UL1(str11, i3, 4));
                        } else if (c3299cM15.h != EnumC3550dM1.P) {
                            yl1 = new YL1(c3299cM15, new UL1(str11, i3, 3));
                        } else if (i3 != i4 + 1) {
                            yl1 = new YL1(c3299cM15, new UL1(str11, i3, 4));
                        } else {
                            String str12 = c3299cM15.e;
                            int length = str12.length();
                            String str13 = ol12.b;
                            if (length <= 0 || str13.length() <= 0 || str13.equals(str12)) {
                                if (interfaceC0532Fc1 != null) {
                                    try {
                                        rk1 = Boolean.valueOf(interfaceC0532Fc1.a(c3299cM15, ol12));
                                    } catch (Throwable th) {
                                        rk1 = new RK1(th);
                                    }
                                    Object obj3 = Boolean.FALSE;
                                    if (rk1 instanceof RK1) {
                                        rk1 = obj3;
                                    }
                                    if (!((Boolean) rk1).booleanValue()) {
                                        yl1 = new YL1(c3299cM15, new UL1(str11, i3, 6));
                                    }
                                }
                                if (str13.length() != 0) {
                                    str12 = str13;
                                }
                                OL1 a = OL1.a(ol12, str12, null, 125);
                                if (str9 != null) {
                                    List list3 = c3299cM15.c;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it3 = list3.iterator();
                                        while (it3.hasNext()) {
                                            if (TX2.b(((RL1) it3.next()).c, str9)) {
                                                break;
                                            }
                                        }
                                    }
                                    str9 = null;
                                }
                                str9 = QX2.a(c3299cM15, str12);
                                i = 1;
                                z = z2;
                                c3299cM13 = c3299cM15;
                                C3299cM1 a2 = C3299cM1.a(c3299cM15, str9, ol12.a, SK.e0(a, list2), null, null, false, null, null, 0, null, null, null, null, 16777103);
                                C0740Hc1 c0740Hc1 = ol12.f;
                                if (c0740Hc1 != null) {
                                    EnumC3550dM1 enumC3550dM1 = EnumC3550dM1.Q;
                                    Integer valueOf = Integer.valueOf(i3);
                                    String str14 = c0740Hc1.a;
                                    String str15 = c0740Hc1.b;
                                    a2 = C3299cM1.a(a2, null, 0, null, enumC3550dM1, str15, false, null, null, 0, new ZL1(valueOf, str14, str15, null), null, null, null, 33504639);
                                }
                                yl1 = new YL1(a2, new SL1(a));
                            } else {
                                yl1 = new YL1(c3299cM15, new UL1(str11, i3, 5));
                            }
                        }
                    } else {
                        yl1 = new YL1(c3299cM15, new UL1(str10, ol12.a, 1));
                    }
                }
                z = z2;
                c3299cM13 = c3299cM15;
                i = 1;
            } else {
                z = z2;
                i = 1;
                boolean z4 = ms2 instanceof C1451Ny1;
                WL1 wl1 = WL1.a;
                TL1 tl1 = TL1.a;
                if (z4) {
                    if (c3299cM15 == null || !((str7 = (c1451Ny1 = (C1451Ny1) ms2).b) == null || str7.equals(c3299cM15.a))) {
                        yl1 = new YL1(c3299cM15, wl1);
                        c3299cM12 = c3299cM15;
                    } else {
                        Set set4 = c3299cM15.l;
                        boolean z5 = c1451Ny1.d;
                        String str16 = c1451Ny1.c;
                        LinkedHashSet g = z5 ? AbstractC7835uU1.g(set4, str16) : AbstractC7835uU1.d(set4, str16);
                        Map map = c3299cM15.u;
                        if (z5) {
                            long j2 = c1451Ny1.e;
                            if (j2 > 0) {
                                Long valueOf2 = Long.valueOf(j2);
                                if (map.isEmpty()) {
                                    i2 = Collections.singletonMap(str16, valueOf2);
                                } else {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                                    linkedHashMap2.put(str16, valueOf2);
                                    i2 = linkedHashMap2;
                                }
                                yl1 = new YL1(C3299cM1.a(c3299cM15, null, 0, null, null, null, false, g, null, 0, null, i2, null, null, 32503807), tl1);
                                c3299cM12 = c3299cM15;
                            }
                        }
                        i2 = CP0.i(str16, map);
                        yl1 = new YL1(C3299cM1.a(c3299cM15, null, 0, null, null, null, false, g, null, 0, null, i2, null, null, 32503807), tl1);
                        c3299cM12 = c3299cM15;
                    }
                } else if (ms2 instanceof C2075Ty1) {
                    if (c3299cM15 != null) {
                        C2075Ty1 c2075Ty1 = (C2075Ty1) ms2;
                        if (TX2.b(c2075Ty1.b, c3299cM15.a)) {
                            int i5 = c2075Ty1.e;
                            Integer valueOf3 = Integer.valueOf(i5);
                            String str17 = c2075Ty1.d;
                            if (str17.length() == 0) {
                                str17 = c3299cM15.e;
                            }
                            yl1 = new YL1(C3299cM1.a(c3299cM15, null, 0, null, null, null, false, null, valueOf3, 0, null, null, null, new C1427Ns1(c2075Ty1.c, str17, i5), 16773119), tl1);
                            c3299cM12 = c3299cM15;
                        }
                    }
                    c3299cM1 = c3299cM15;
                    yl1 = new YL1(c3299cM1, wl1);
                    c3299cM12 = c3299cM1;
                } else {
                    c3299cM1 = c3299cM15;
                    if (ms2 instanceof C1867Ry1) {
                        C1867Ry1 c1867Ry1 = (C1867Ry1) ms2;
                        if (c3299cM1 == null || !((str4 = c1867Ry1.b) == null || str4.equals(c3299cM1.a))) {
                            yl1 = new YL1(c3299cM1, wl1);
                        } else {
                            Set set5 = c3299cM1.x;
                            String str18 = c1867Ry1.c;
                            if (set5.contains(str18)) {
                                yl1 = new YL1(c3299cM1, wl1);
                            } else {
                                LinkedHashSet g2 = AbstractC7835uU1.g(set5, str18);
                                C3299cM1 a3 = C3299cM1.a(c3299cM1, null, 0, null, null, null, false, null, null, 0, null, null, g2, null, 25165823);
                                String str19 = c1867Ry1.d;
                                if (str19 != null) {
                                    c3299cM1 = c3299cM1;
                                    if (!g2.contains(str19)) {
                                        List list4 = c3299cM1.c;
                                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                            Iterator it4 = list4.iterator();
                                            while (it4.hasNext()) {
                                                if (TX2.b(((RL1) it4.next()).c, str19)) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    c3299cM1 = c3299cM1;
                                }
                                str19 = null;
                                if (str19 == null) {
                                    String str20 = c3299cM1.e;
                                    str5 = str18;
                                    if (TX2.b(str20, str5)) {
                                        str20 = QX2.a(a3, str5);
                                    }
                                    str6 = str20;
                                } else {
                                    str5 = str18;
                                    str6 = str19;
                                }
                                C1427Ns1 c1427Ns13 = c3299cM1.y;
                                if (c1427Ns13 != null && (!TX2.b(c1427Ns13.b, str5))) {
                                    c1427Ns1 = c1427Ns13;
                                    yl1 = new YL1(C3299cM1.a(a3, str6, 0, null, null, null, false, null, null, 0, null, null, null, c1427Ns1, 16777199), tl1);
                                }
                                c1427Ns1 = null;
                                yl1 = new YL1(C3299cM1.a(a3, str6, 0, null, null, null, false, null, null, 0, null, null, null, c1427Ns1, 16777199), tl1);
                            }
                        }
                    } else if (ms2 instanceof C1763Qy1) {
                        if (c3299cM1 == null || (!((str3 = ((C1763Qy1) ms2).b) == null || str3.equals(c3299cM1.a)) || c3299cM1.k)) {
                            c3299cM1 = c3299cM1;
                            yl1 = new YL1(c3299cM1, wl1);
                        } else {
                            yl1 = new YL1(C3299cM1.a(c3299cM1, null, 0, null, null, null, false, null, null, 3, null, null, null, null, 33546239), tl1);
                            c3299cM12 = c3299cM1;
                        }
                    } else if (!(ms2 instanceof C1555Oy1)) {
                        c3299cM12 = c3299cM1;
                        yl1 = new YL1(c3299cM12, wl1);
                    } else if (c3299cM1 == null || !((str2 = (c1555Oy1 = (C1555Oy1) ms2).b) == null || str2.equals(c3299cM1.a))) {
                        c3299cM12 = c3299cM1;
                        yl1 = new YL1(c3299cM12, wl1);
                    } else {
                        if (c1555Oy1.c) {
                            c3299cM13 = c3299cM1;
                            yl12 = new YL1(C3299cM1.a(c3299cM1, null, 0, null, null, null, true, null, null, 1, null, null, null, null, 33545215), tl1);
                        } else {
                            c3299cM13 = c3299cM1;
                            yl12 = new YL1(C3299cM1.a(c3299cM13, null, 0, null, null, null, false, null, null, 4, null, null, null, null, 33546239), tl1);
                        }
                        yl1 = yl12;
                    }
                    c3299cM12 = c3299cM1;
                }
            }
            c3299cM12 = c3299cM13;
        }
        if (!z || (c3299cM12 != null && TX2.b(c3299cM12.a, ((C2179Uy1) ms2).b.a))) {
            r5 = 0;
        } else {
            M92 m92 = this.j;
            H30 h30 = H30.N;
            m92.getClass();
            r5 = 0;
            m92.j(null, h30);
        }
        C5756mA1 c5756mA1 = ((C0308Cy1) this.d.getValue()).a;
        String str21 = c5756mA1 != null ? c5756mA1.a : r5;
        M92 m922 = this.h;
        C3299cM1 c3299cM17 = yl1.a;
        if (c3299cM17 == null) {
            c3299cM17 = r5;
        } else if (z && str21 != null) {
            int i6 = c3299cM17.n;
            if (c3299cM17.k) {
                int i7 = i;
                if (i6 != i7) {
                    c3299cM17 = C3299cM1.a(c3299cM17, null, 0, null, null, null, false, null, null, i7, null, null, null, null, 33546239);
                }
            } else {
                String str22 = c3299cM17.s;
                if (str22 != null && (j = c3299cM17.j(str21)) != null) {
                    int i8 = str22.equals(j) ? 2 : 3;
                    if (i6 != i8) {
                        c3299cM17 = C3299cM1.a(c3299cM17, null, 0, null, null, null, false, null, null, i8, null, null, null, null, 33546239);
                    }
                }
            }
        }
        m922.i(c3299cM17);
        PX2 px2 = yl1.b;
        if (px2 instanceof UL1) {
            UL1 ul1 = (UL1) px2;
            int i9 = ul1.c;
            S("room dispute " + YK1.m(i9) + " seq=" + ul1.b);
            int i10 = ul1.c;
            if (i10 != 1 && i10 != 2) {
                KX2.d(this.w, r5, 0, new C1551Ox1(this, new C6428or1(px2, 3), r5), 3);
            }
        }
        if (!(px2 instanceof WL1)) {
            this.l.o(new C4950ix1((C3299cM1) this.h.getValue(), px2));
        }
        if ((ms2 instanceof C1867Ry1) && (px2 instanceof TL1)) {
            C1867Ry1 c1867Ry12 = (C1867Ry1) ms2;
            String str23 = c1867Ry12.c;
            String str24 = c1867Ry12.e;
            if (str24 == null) {
                str24 = "-";
            }
            C3299cM1 c3299cM18 = (C3299cM1) this.h.getValue();
            String str25 = c3299cM18 != null ? c3299cM18.e : r5;
            StringBuilder o = AbstractC8195vw.o("room left seat=", str23, " reason=", str24, " turn=");
            o.append(str25);
            S(o.toString());
        }
        if (z) {
            C3299cM1 c3299cM19 = (C3299cM1) this.h.getValue();
            if (c3299cM19 != null) {
                if (str21 == null) {
                    str21 = "";
                }
                if (c3299cM19.f(str21) && ((AbstractC2825aT0) this.n.getValue()).a()) {
                    w(new C7826uS0(c3299cM19.a));
                }
            }
            if (c3299cM19 != null && c3299cM19.h == EnumC3550dM1.S) {
                this.r.p(new PL1(c3299cM19.a, 3, c3299cM19.b));
            }
            T();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(C5756mA1 c5756mA1, CS cs) {
        C7951ux1 c7951ux1;
        int i;
        C0204By1 c0204By1;
        AbstractC4701hx1 abstractC4701hx1;
        AbstractC4701hx1 abstractC4701hx12;
        if (cs instanceof C7951ux1) {
            c7951ux1 = (C7951ux1) cs;
            int i2 = c7951ux1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7951ux1.U = i2 - Integer.MIN_VALUE;
                Object obj = c7951ux1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7951ux1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C0727Gz0 c0727Gz0 = new C0727Gz0(c5756mA1, 1);
                    c7951ux1.Q = this;
                    c7951ux1.R = c5756mA1;
                    c7951ux1.U = 1;
                    obj = i(this, 0L, c0727Gz0, c7951ux1, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC4701hx12 = (AbstractC4701hx1) c7951ux1.Q;
                        LX2.c(obj);
                        return abstractC4701hx12;
                    }
                    c5756mA1 = c7951ux1.R;
                    c0204By1 = (C0204By1) c7951ux1.Q;
                    LX2.c(obj);
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                    return abstractC4701hx1;
                }
                C5982n41 c5982n41 = new C5982n41(19, c0204By1, c5756mA1);
                c7951ux1.Q = abstractC4701hx1;
                c7951ux1.R = null;
                c7951ux1.U = 2;
                if (c0204By1.y(c5982n41, c7951ux1) == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC4701hx12 = abstractC4701hx1;
                return abstractC4701hx12;
            }
        }
        c7951ux1 = new C7951ux1(this, cs);
        Object obj2 = c7951ux1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7951ux1.U;
        if (i != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(long j, long j2, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        C8201vx1 c8201vx1;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        long j3;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        C0204By1 c0204By1;
        ML ml;
        C0204By1 c0204By12;
        long j4;
        int intValue;
        C0204By1 c0204By13;
        int i2;
        AbstractC4701hx1 abstractC4701hx1;
        if (cs instanceof C8201vx1) {
            c8201vx1 = (C8201vx1) cs;
            int i3 = c8201vx1.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8201vx1.W = i3 - Integer.MIN_VALUE;
                obj = c8201vx1.U;
                enumC7579tT = EnumC7579tT.N;
                i = c8201vx1.W;
                C3948ex1 c3948ex1 = C3948ex1.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (j2 > 0) {
                        C8701xx1 c8701xx1 = new C8701xx1(this, null);
                        c8201vx1.Q = this;
                        interfaceC0543Ff02 = interfaceC0543Ff0;
                        c8201vx1.R = interfaceC0543Ff02;
                        j3 = j;
                        c8201vx1.S = j3;
                        c8201vx1.W = 1;
                        obj = AbstractC6067nP2.e(j2, c8701xx1, c8201vx1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c0204By1 = this;
                    } else {
                        j3 = j;
                        interfaceC0543Ff02 = interfaceC0543Ff0;
                        c0204By1 = this;
                        NL a = AbstractC6717q03.a();
                        AbstractC5830mT abstractC5830mT = c0204By1.u;
                        C8951yx1 c8951yx1 = new C8951yx1(c0204By1, a, interfaceC0543Ff02, null);
                        c8201vx1.Q = c0204By1;
                        c8201vx1.R = a;
                        c8201vx1.S = j3;
                        c8201vx1.W = 2;
                        obj = KX2.h(abstractC5830mT, c8951yx1, c8201vx1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ml = a;
                        c0204By12 = c0204By1;
                        j4 = j3;
                        intValue = ((Number) obj).intValue();
                        if (intValue >= 0) {
                        }
                    }
                } else if (i == 1) {
                    long j5 = c8201vx1.S;
                    interfaceC0543Ff02 = (InterfaceC0543Ff0) c8201vx1.R;
                    c0204By1 = c8201vx1.Q;
                    LX2.c(obj);
                    j3 = j5;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i2 = c8201vx1.T;
                        c0204By13 = c8201vx1.Q;
                        LX2.c(obj);
                        abstractC4701hx1 = (AbstractC4701hx1) obj;
                        if (abstractC4701hx1 == null) {
                            return abstractC4701hx1;
                        }
                        c0204By13.T.remove(new Integer(i2));
                        return C3948ex1.b;
                    }
                    j4 = c8201vx1.S;
                    ml = (ML) c8201vx1.R;
                    c0204By12 = c8201vx1.Q;
                    LX2.c(obj);
                    intValue = ((Number) obj).intValue();
                    if (intValue >= 0) {
                        return c3948ex1;
                    }
                    C9201zx1 c9201zx1 = new C9201zx1(ml, null);
                    c8201vx1.Q = c0204By12;
                    c8201vx1.R = null;
                    c8201vx1.T = intValue;
                    c8201vx1.W = 3;
                    Object e = AbstractC6067nP2.e(j4, c9201zx1, c8201vx1);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By13 = c0204By12;
                    obj = e;
                    i2 = intValue;
                    abstractC4701hx1 = (AbstractC4701hx1) obj;
                    if (abstractC4701hx1 == null) {
                    }
                }
                if (((C2379Ww1) obj) == null) {
                    return c3948ex1;
                }
                NL a2 = AbstractC6717q03.a();
                AbstractC5830mT abstractC5830mT2 = c0204By1.u;
                C8951yx1 c8951yx12 = new C8951yx1(c0204By1, a2, interfaceC0543Ff02, null);
                c8201vx1.Q = c0204By1;
                c8201vx1.R = a2;
                c8201vx1.S = j3;
                c8201vx1.W = 2;
                obj = KX2.h(abstractC5830mT2, c8951yx12, c8201vx1);
                if (obj == enumC7579tT) {
                }
            }
        }
        c8201vx1 = new C8201vx1(this, cs);
        obj = c8201vx1.U;
        enumC7579tT = EnumC7579tT.N;
        i = c8201vx1.W;
        C3948ex1 c3948ex12 = C3948ex1.a;
        if (i != 0) {
        }
        if (((C2379Ww1) obj) == null) {
        }
        NL a22 = AbstractC6717q03.a();
        AbstractC5830mT abstractC5830mT22 = c0204By1.u;
        C8951yx1 c8951yx122 = new C8951yx1(c0204By1, a22, interfaceC0543Ff02, null);
        c8201vx1.Q = c0204By1;
        c8201vx1.R = a22;
        c8201vx1.S = j3;
        c8201vx1.W = 2;
        obj = KX2.h(abstractC5830mT22, c8951yx122, c8201vx1);
        if (obj == enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, CS cs) {
        C0096Ax1 c0096Ax1;
        int i;
        C0204By1 c0204By1;
        C0623Fz0 c0623Fz0;
        C0204By1 c0204By12;
        String str2;
        AbstractC4701hx1 abstractC4701hx1;
        C6702px1 c6702px1;
        AbstractC4701hx1 abstractC4701hx12;
        if (cs instanceof C0096Ax1) {
            c0096Ax1 = (C0096Ax1) cs;
            int i2 = c0096Ax1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0096Ax1.U = i2 - Integer.MIN_VALUE;
                Object obj = c0096Ax1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0096Ax1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C0200Bx1 c0200Bx1 = new C0200Bx1(this, str, null);
                    c0096Ax1.Q = this;
                    c0096Ax1.R = str;
                    c0096Ax1.U = 1;
                    obj = KX2.h(this.u, c0200Bx1, c0096Ax1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                            return new C4199fx1(new JSONObject());
                        }
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            abstractC4701hx12 = (AbstractC4701hx1) c0096Ax1.Q;
                            LX2.c(obj);
                            return abstractC4701hx12;
                        }
                        str2 = c0096Ax1.R;
                        c0204By12 = (C0204By1) c0096Ax1.Q;
                        LX2.c(obj);
                        abstractC4701hx1 = (AbstractC4701hx1) obj;
                        if ((abstractC4701hx1 instanceof C4199fx1) && (!(abstractC4701hx1 instanceof C3697dx1) || !TX2.b(((C3697dx1) abstractC4701hx1).a, "not_found"))) {
                            return abstractC4701hx1;
                        }
                        c6702px1 = new C6702px1(c0204By12, str2, 4);
                        c0096Ax1.Q = abstractC4701hx1;
                        c0096Ax1.R = null;
                        c0096Ax1.U = 4;
                        if (c0204By12.y(c6702px1, c0096Ax1) != enumC7579tT) {
                            return enumC7579tT;
                        }
                        abstractC4701hx12 = abstractC4701hx1;
                        return abstractC4701hx12;
                    }
                    str = c0096Ax1.R;
                    C0204By1 c0204By13 = (C0204By1) c0096Ax1.Q;
                    LX2.c(obj);
                    c0204By1 = c0204By13;
                }
                c0623Fz0 = (C0623Fz0) obj;
                if (c0623Fz0 != null) {
                    return new C4450gx1("unknown");
                }
                String str3 = c0623Fz0.b;
                if (str3 == null) {
                    C6702px1 c6702px12 = new C6702px1(c0204By1, str, 3);
                    c0096Ax1.Q = null;
                    c0096Ax1.R = null;
                    c0096Ax1.U = 2;
                    if (c0204By1.y(c6702px12, c0096Ax1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return new C4199fx1(new JSONObject());
                }
                C3334cV0 c3334cV0 = new C3334cV0(str3, 11);
                c0096Ax1.Q = c0204By1;
                c0096Ax1.R = str3;
                c0096Ax1.U = 3;
                Object i3 = i(c0204By1, 0L, c3334cV0, c0096Ax1, 3);
                if (i3 == enumC7579tT) {
                    return enumC7579tT;
                }
                c0204By12 = c0204By1;
                obj = i3;
                str2 = str3;
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                }
                c6702px1 = new C6702px1(c0204By12, str2, 4);
                c0096Ax1.Q = abstractC4701hx1;
                c0096Ax1.R = null;
                c0096Ax1.U = 4;
                if (c0204By12.y(c6702px1, c0096Ax1) != enumC7579tT) {
                }
            }
        }
        c0096Ax1 = new C0096Ax1(this, cs);
        Object obj2 = c0096Ax1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0096Ax1.U;
        if (i != 0) {
        }
        c0623Fz0 = (C0623Fz0) obj2;
        if (c0623Fz0 != null) {
        }
    }

    public final void k() {
        KX2.d(this.v, null, 0, new C0304Cx1(this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs, String str, boolean z) {
        C0408Dx1 c0408Dx1;
        int i;
        C0204By1 c0204By1;
        AbstractC4701hx1 abstractC4701hx1;
        AbstractC4701hx1 abstractC4701hx12;
        if (cs instanceof C0408Dx1) {
            c0408Dx1 = (C0408Dx1) cs;
            int i2 = c0408Dx1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0408Dx1.V = i2 - Integer.MIN_VALUE;
                Object obj = c0408Dx1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0408Dx1.V;
                if (i != 0) {
                    LX2.c(obj);
                    C8729y4 c8729y4 = new C8729y4(str, 4, z);
                    c0408Dx1.Q = this;
                    c0408Dx1.R = str;
                    c0408Dx1.S = z;
                    c0408Dx1.V = 1;
                    obj = i(this, 0L, c8729y4, c0408Dx1, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC4701hx12 = (AbstractC4701hx1) c0408Dx1.Q;
                        LX2.c(obj);
                        return abstractC4701hx12;
                    }
                    z = c0408Dx1.S;
                    str = c0408Dx1.R;
                    c0204By1 = (C0204By1) c0408Dx1.Q;
                    LX2.c(obj);
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                    return abstractC4701hx1;
                }
                C2824aT c2824aT = new C2824aT(c0204By1, str, z, 10);
                c0408Dx1.Q = abstractC4701hx1;
                c0408Dx1.R = null;
                c0408Dx1.V = 2;
                if (c0204By1.y(c2824aT, c0408Dx1) == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC4701hx12 = abstractC4701hx1;
                return abstractC4701hx12;
            }
        }
        c0408Dx1 = new C0408Dx1(this, cs);
        Object obj2 = c0408Dx1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0408Dx1.V;
        if (i != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, CS cs) {
        C0512Ex1 c0512Ex1;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        C0204By1 c0204By1;
        C3299cM1 c3299cM1;
        C0204By1 c0204By12;
        AbstractC4701hx1 abstractC4701hx1;
        AbstractC4701hx1 abstractC4701hx12;
        if (cs instanceof C0512Ex1) {
            c0512Ex1 = (C0512Ex1) cs;
            int i2 = c0512Ex1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0512Ex1.U = i2 - Integer.MIN_VALUE;
                obj = c0512Ex1.S;
                enumC7579tT = EnumC7579tT.N;
                i = c0512Ex1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C0616Fx1 c0616Fx1 = new C0616Fx1(this, str, null);
                    c0512Ex1.Q = this;
                    c0512Ex1.R = str;
                    c0512Ex1.U = 1;
                    obj = KX2.h(this.u, c0616Fx1, c0512Ex1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            abstractC4701hx12 = (AbstractC4701hx1) c0512Ex1.Q;
                            LX2.c(obj);
                            return abstractC4701hx12;
                        }
                        str = c0512Ex1.R;
                        c0204By12 = (C0204By1) c0512Ex1.Q;
                        LX2.c(obj);
                        abstractC4701hx1 = (AbstractC4701hx1) obj;
                        if (abstractC4701hx1 instanceof C4199fx1) {
                            return abstractC4701hx1;
                        }
                        C6702px1 c6702px1 = new C6702px1(c0204By12, str, 5);
                        c0512Ex1.Q = abstractC4701hx1;
                        c0512Ex1.R = null;
                        c0512Ex1.U = 3;
                        if (c0204By12.y(c6702px1, c0512Ex1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        abstractC4701hx12 = abstractC4701hx1;
                        return abstractC4701hx12;
                    }
                    str = c0512Ex1.R;
                    C0204By1 c0204By13 = (C0204By1) c0512Ex1.Q;
                    LX2.c(obj);
                    c0204By1 = c0204By13;
                }
                c3299cM1 = (C3299cM1) obj;
                if (c3299cM1 != null) {
                    List list = LC.a;
                    if (c3299cM1.b() && c3299cM1.c()) {
                        return new C4450gx1("multi_random");
                    }
                }
                C3334cV0 c3334cV0 = new C3334cV0(str, 12);
                c0512Ex1.Q = c0204By1;
                c0512Ex1.R = str;
                c0512Ex1.U = 2;
                obj = i(c0204By1, 0L, c3334cV0, c0512Ex1, 3);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                c0204By12 = c0204By1;
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (abstractC4701hx1 instanceof C4199fx1) {
                }
            }
        }
        c0512Ex1 = new C0512Ex1(this, cs);
        obj = c0512Ex1.S;
        enumC7579tT = EnumC7579tT.N;
        i = c0512Ex1.U;
        if (i != 0) {
        }
        c3299cM1 = (C3299cM1) obj;
        if (c3299cM1 != null) {
        }
        C3334cV0 c3334cV02 = new C3334cV0(str, 12);
        c0512Ex1.Q = c0204By1;
        c0512Ex1.R = str;
        c0512Ex1.U = 2;
        obj = i(c0204By1, 0L, c3334cV02, c0512Ex1, 3);
        if (obj != enumC7579tT) {
        }
    }

    public final void n(String str) {
        C3271cF1 c3271cF1 = this.E;
        if (c3271cF1 == null) {
            return;
        }
        this.G++;
        this.E = null;
        this.F = false;
        try {
            c3271cF1.c(1000, AbstractC1564Pa2.p0(60, str));
        } catch (Throwable unused) {
        }
        p();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(String str) {
        Object rk1;
        Object rk12;
        int i;
        int i2;
        if (!this.C) {
            M92 m92 = this.b;
            C2379Ww1 c2379Ww1 = new C2379Ww1(1, 6, 0L, null);
            m92.getClass();
            m92.j(null, c2379Ww1);
            return;
        }
        if (r().s()) {
            try {
                rk1 = Boolean.valueOf(this.a.getApplicationContext().getSharedPreferences("maya_play", 0).getBoolean("invites_on", true));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj = Boolean.TRUE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            if (((Boolean) rk1).booleanValue() || this.O != 0) {
                try {
                    rk12 = Boolean.valueOf(this.a.getApplicationContext().getSharedPreferences("maya_play", 0).getBoolean("games_opened", false));
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Object obj2 = Boolean.FALSE;
                if (rk12 instanceof RK1) {
                    rk12 = obj2;
                }
                if (!((Boolean) rk12).booleanValue() && ((C0308Cy1) this.d.getValue()).b.isEmpty() && this.O == 0) {
                    i2 = 4;
                } else {
                    i = 0;
                }
            } else {
                i = 3;
            }
            if (i == 0) {
                if (this.E != null) {
                    n("not wanted: ".concat(AbstractC1815Rl1.q(i)));
                }
                InterfaceC1974Sz0 interfaceC1974Sz0 = this.I;
                if (interfaceC1974Sz0 != null) {
                    interfaceC1974Sz0.g(null);
                }
                this.I = null;
                M92 m922 = this.b;
                C2379Ww1 c2379Ww12 = new C2379Ww1(i, 6, 0L, null);
                m922.getClass();
                m922.j(null, c2379Ww12);
                return;
            }
            int i3 = ((C2379Ww1) this.b.getValue()).a;
            if (this.E != null || i3 == 8 || i3 == 9) {
                return;
            }
            InterfaceC1974Sz0 interfaceC1974Sz02 = this.I;
            if (interfaceC1974Sz02 == null || !interfaceC1974Sz02.c()) {
                if (i3 == 5 && this.U) {
                    return;
                }
                M92 m923 = this.b;
                C2379Ww1 c2379Ww13 = new C2379Ww1(5, 6, 0L, null);
                m923.getClass();
                m923.j(null, c2379Ww13);
                String str2 = this.Q;
                if (str2 != null && SystemClock.elapsedRealtime() < this.R) {
                    B(str2);
                    return;
                }
                this.U = true;
                S("session (" + str + ")");
                KX2.d(this.w, null, 0, new C0824Hx1(this, null), 3);
                return;
            }
            return;
        }
        i2 = 2;
        i = i2;
        if (i == 0) {
        }
    }

    public final void p() {
        ConcurrentHashMap concurrentHashMap = this.T;
        List q0 = SK.q0(concurrentHashMap.values());
        concurrentHashMap.clear();
        Iterator it = q0.iterator();
        while (it.hasNext()) {
            ((NL) ((ML) it.next())).h0(C3948ex1.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ac, code lost:
    
        if (((r15.equals("ludo") || r15.equals("snakes")) ? defpackage.TK.m(2, 4) : java.util.Collections.singletonList(2)).contains(new java.lang.Integer(r13)) != false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0155 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(int i, CS cs, String str) {
        C1136Kx1 c1136Kx1;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i2;
        C0204By1 c0204By1;
        int i3;
        String str2;
        C0204By1 c0204By12;
        AbstractC4701hx1 abstractC4701hx1;
        AbstractC2825aT0 abstractC2825aT0;
        AbstractC2825aT0 abstractC2825aT02;
        if (cs instanceof C1136Kx1) {
            c1136Kx1 = (C1136Kx1) cs;
            int i4 = c1136Kx1.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c1136Kx1.V = i4 - Integer.MIN_VALUE;
                obj = c1136Kx1.T;
                enumC7579tT = EnumC7579tT.N;
                i2 = c1136Kx1.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (i > 2) {
                    }
                    i = 2;
                    boolean contains = C3204bz1.b.contains(str);
                    AbstractC5830mT abstractC5830mT = this.u;
                    if (!contains) {
                        C1239Lx1 c1239Lx1 = new C1239Lx1(this, str, i);
                        c1136Kx1.V = 1;
                        obj = KX2.h(abstractC5830mT, new C2279Vx1(c1239Lx1, null), c1136Kx1);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    C1239Lx1 c1239Lx12 = new C1239Lx1(this, i, str);
                    c1136Kx1.Q = this;
                    c1136Kx1.R = str;
                    c1136Kx1.S = i;
                    c1136Kx1.V = 2;
                    obj = KX2.h(abstractC5830mT, new C2279Vx1(c1239Lx12, null), c1136Kx1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else {
                    if (i2 == 1) {
                        LX2.c(obj);
                    }
                    if (i2 == 2) {
                        i = c1136Kx1.S;
                        str = (String) c1136Kx1.R;
                        C0204By1 c0204By13 = (C0204By1) c1136Kx1.Q;
                        LX2.c(obj);
                        c0204By1 = c0204By13;
                        if (((Boolean) obj).booleanValue()) {
                            return c0204By1.n.getValue();
                        }
                        c0204By1.getClass();
                        S("queue join " + str + " size=" + i);
                        C1447Nx1 c1447Nx1 = new C1447Nx1(str, i, 0);
                        c1136Kx1.Q = c0204By1;
                        c1136Kx1.R = str;
                        c1136Kx1.S = i;
                        c1136Kx1.V = 3;
                        obj = i(c0204By1, 8000L, c1447Nx1, c1136Kx1, 1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i3 = i;
                        str2 = str;
                        c0204By12 = c0204By1;
                    } else {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                abstractC2825aT02 = (AbstractC2825aT0) c1136Kx1.Q;
                                LX2.c(obj);
                                return abstractC2825aT02;
                            }
                            abstractC4701hx1 = (AbstractC4701hx1) c1136Kx1.R;
                            c0204By12 = (C0204By1) c1136Kx1.Q;
                            LX2.c(obj);
                            abstractC2825aT0 = (AbstractC2825aT0) obj;
                            if ((abstractC4701hx1 instanceof C4199fx1) && (abstractC2825aT0 instanceof VS0)) {
                                c0204By12.getClass();
                                S("queue leave after a late ok");
                                C7878uf0 c7878uf0 = new C7878uf0(c0204By12, 5);
                                c1136Kx1.Q = abstractC2825aT0;
                                c1136Kx1.R = null;
                                c1136Kx1.V = 5;
                                if (c0204By12.y(c7878uf0, c1136Kx1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                abstractC2825aT02 = abstractC2825aT0;
                                return abstractC2825aT02;
                            }
                        }
                        int i5 = c1136Kx1.S;
                        String str3 = (String) c1136Kx1.R;
                        C0204By1 c0204By14 = (C0204By1) c1136Kx1.Q;
                        LX2.c(obj);
                        i3 = i5;
                        str2 = str3;
                        c0204By12 = c0204By14;
                    }
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                c0204By12.getClass();
                C1343Mx1 c1343Mx1 = new C1343Mx1(c0204By12, str2, s(abstractC4701hx1), i3, 0);
                c1136Kx1.Q = c0204By12;
                c1136Kx1.R = abstractC4701hx1;
                c1136Kx1.V = 4;
                obj = KX2.h(c0204By12.u, new C2279Vx1(c1343Mx1, null), c1136Kx1);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC2825aT0 = (AbstractC2825aT0) obj;
                return abstractC4701hx1 instanceof C4199fx1 ? abstractC2825aT0 : abstractC2825aT0;
            }
        }
        c1136Kx1 = new C1136Kx1(this, cs);
        obj = c1136Kx1.T;
        enumC7579tT = EnumC7579tT.N;
        i2 = c1136Kx1.V;
        if (i2 != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj;
        c0204By12.getClass();
        C1343Mx1 c1343Mx12 = new C1343Mx1(c0204By12, str2, s(abstractC4701hx1), i3, 0);
        c1136Kx1.Q = c0204By12;
        c1136Kx1.R = abstractC4701hx1;
        c1136Kx1.V = 4;
        obj = KX2.h(c0204By12.u, new C2279Vx1(c1343Mx12, null), c1136Kx1);
        if (obj == enumC7579tT) {
        }
        abstractC2825aT0 = (AbstractC2825aT0) obj;
        if (abstractC4701hx1 instanceof C4199fx1) {
        }
    }

    public final C4536hI0 r() {
        return (C4536hI0) this.z.getValue();
    }

    public final void t(String str) {
        KX2.d(this.v, null, 0, new C1759Qx1(this, str, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        if (defpackage.TX2.b(r2.a, "room_closed") == false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(String str, CS cs) {
        C1863Rx1 c1863Rx1;
        EnumC7579tT enumC7579tT;
        int i;
        C0204By1 c0204By1;
        AbstractC4701hx1 abstractC4701hx1;
        C6702px1 c6702px1;
        AbstractC4701hx1 abstractC4701hx12;
        C0204By1 c0204By12;
        String simpleName;
        if (cs instanceof C1863Rx1) {
            c1863Rx1 = (C1863Rx1) cs;
            int i2 = c1863Rx1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1863Rx1.U = i2 - Integer.MIN_VALUE;
                Object obj = c1863Rx1.S;
                enumC7579tT = EnumC7579tT.N;
                i = c1863Rx1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C3334cV0 c3334cV0 = new C3334cV0(str, 13);
                    c1863Rx1.Q = this;
                    c1863Rx1.R = str;
                    c1863Rx1.U = 1;
                    obj = i(this, 0L, c3334cV0, c1863Rx1, 3);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0204By1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC4701hx12 = (AbstractC4701hx1) c1863Rx1.R;
                        c0204By12 = c1863Rx1.Q;
                        LX2.c(obj);
                        abstractC4701hx1 = abstractC4701hx12;
                        c0204By1 = c0204By12;
                        if (abstractC4701hx1 instanceof C4199fx1) {
                            simpleName = "ok";
                        } else {
                            C3697dx1 c3697dx1 = abstractC4701hx1 instanceof C3697dx1 ? (C3697dx1) abstractC4701hx1 : null;
                            if (c3697dx1 == null || (simpleName = c3697dx1.a) == null) {
                                simpleName = abstractC4701hx1.getClass().getSimpleName();
                            }
                        }
                        String concat = "room leave ".concat(simpleName);
                        c0204By1.getClass();
                        S(concat);
                        return abstractC4701hx1;
                    }
                    str = (String) c1863Rx1.R;
                    c0204By1 = c1863Rx1.Q;
                    LX2.c(obj);
                }
                abstractC4701hx1 = (AbstractC4701hx1) obj;
                if (!(abstractC4701hx1 instanceof C4199fx1)) {
                    if (abstractC4701hx1 instanceof C3697dx1) {
                        C3697dx1 c3697dx12 = (C3697dx1) abstractC4701hx1;
                        if (!TX2.b(c3697dx12.a, "not_found")) {
                        }
                    }
                    if (abstractC4701hx1 instanceof C4199fx1) {
                    }
                    String concat2 = "room leave ".concat(simpleName);
                    c0204By1.getClass();
                    S(concat2);
                    return abstractC4701hx1;
                }
                c6702px1 = new C6702px1(c0204By1, str, 6);
                c1863Rx1.Q = c0204By1;
                c1863Rx1.R = abstractC4701hx1;
                c1863Rx1.U = 2;
                if (c0204By1.y(c6702px1, c1863Rx1) != enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC4701hx12 = abstractC4701hx1;
                c0204By12 = c0204By1;
                abstractC4701hx1 = abstractC4701hx12;
                c0204By1 = c0204By12;
                if (abstractC4701hx1 instanceof C4199fx1) {
                }
                String concat22 = "room leave ".concat(simpleName);
                c0204By1.getClass();
                S(concat22);
                return abstractC4701hx1;
            }
        }
        c1863Rx1 = new C1863Rx1(this, cs);
        Object obj2 = c1863Rx1.S;
        enumC7579tT = EnumC7579tT.N;
        i = c1863Rx1.U;
        if (i != 0) {
        }
        abstractC4701hx1 = (AbstractC4701hx1) obj2;
        if (!(abstractC4701hx1 instanceof C4199fx1)) {
        }
        c6702px1 = new C6702px1(c0204By1, str, 6);
        c1863Rx1.Q = c0204By1;
        c1863Rx1.R = abstractC4701hx1;
        c1863Rx1.U = 2;
        if (c0204By1.y(c6702px1, c1863Rx1) != enumC7579tT) {
        }
    }

    public final void v() {
        Object rk1;
        Context context = this.a;
        try {
            rk1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_play", 0).getBoolean("games_opened", false));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        if (!((Boolean) rk1).booleanValue()) {
            try {
                context.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putBoolean("games_opened", true).apply();
            } catch (Throwable unused) {
            }
        }
        t("games opened");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0229, code lost:
    
        if (r4.intValue() != defpackage.E03.b(r3)) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02d2, code lost:
    
        if (r1.intValue() == defpackage.E03.b(r3)) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02ed, code lost:
    
        if (r3.a() != false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        if (r4.f == r6.d) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x031e, code lost:
    
        if (r3.a() != false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x032d, code lost:
    
        if (r3.a() != false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r4.c == r6.d) goto L209;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:57:0x0103. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC2825aT0 w(AbstractC8966z03 abstractC8966z03) {
        AbstractC2825aT0 abstractC2825aT0;
        AbstractC2825aT0 us0;
        long j;
        AbstractC4100fY2 abstractC4100fY2;
        M92 m92 = this.n;
        AbstractC2825aT0 abstractC2825aT02 = (AbstractC2825aT0) m92.getValue();
        if (abstractC8966z03 instanceof C7326sS0) {
            if (abstractC2825aT02 instanceof WS0) {
                WS0 ws0 = (WS0) abstractC2825aT02;
                C7326sS0 c7326sS0 = (C7326sS0) abstractC8966z03;
                if (TX2.b(ws0.a, c7326sS0.b)) {
                }
            }
            if (abstractC2825aT02 instanceof YS0) {
                YS0 ys0 = (YS0) abstractC2825aT02;
                C7326sS0 c7326sS02 = (C7326sS0) abstractC8966z03;
                if (TX2.b(ys0.a, c7326sS02.b)) {
                }
            }
            C7326sS0 c7326sS03 = (C7326sS0) abstractC8966z03;
            abstractC2825aT02 = new WS0(c7326sS03.c, c7326sS03.d, c7326sS03.b);
        } else if (abstractC8966z03 instanceof C6827qS0) {
            C6827qS0 c6827qS0 = (C6827qS0) abstractC8966z03;
            boolean z = abstractC2825aT02 instanceof WS0;
            String str = c6827qS0.b;
            Integer num = c6827qS0.d;
            if (z) {
                WS0 ws02 = (WS0) abstractC2825aT02;
                if (TX2.b(ws02.a, str) && (num == null || num.intValue() == ws02.c)) {
                    j = ws02.b;
                    long j2 = j;
                    boolean z2 = abstractC2825aT02 instanceof YS0;
                    YS0 ys02 = !z2 ? (YS0) abstractC2825aT02 : null;
                    Integer num2 = ys02 == null ? ys02.c : null;
                    YS0 ys03 = !z2 ? (YS0) abstractC2825aT02 : null;
                    Integer num3 = ys03 == null ? ys03.d : null;
                    int b = E03.b(abstractC2825aT02);
                    abstractC4100fY2 = c6827qS0.c;
                    if (abstractC4100fY2 instanceof C6005nA0) {
                        if (abstractC4100fY2 instanceof C5505lA0) {
                            C5505lA0 c5505lA0 = (C5505lA0) abstractC4100fY2;
                            if (!TX2.b(c5505lA0.c, "lobby")) {
                                String str2 = c5505lA0.b;
                                if (!TX2.b(str2, "lobby")) {
                                    String str3 = c5505lA0.a;
                                    int hashCode = str3.hashCode();
                                    String str4 = c5505lA0.c;
                                    switch (hashCode) {
                                        case -1625724613:
                                            if (str3.equals("rate_limited")) {
                                                us0 = new US0(str, 7);
                                                break;
                                            }
                                            us0 = new US0(str, 9, str3);
                                            break;
                                        case -1464539699:
                                            if (str3.equals("licence_required")) {
                                                us0 = new US0(str, 8);
                                                break;
                                            }
                                            us0 = new US0(str, 9, str3);
                                            break;
                                        case -906121128:
                                            if (str3.equals("already")) {
                                                if (!TX2.b(str4, "queued") && !TX2.b(str2, "queued")) {
                                                    if (str4.length() != 0) {
                                                        str2 = str4;
                                                    }
                                                    us0 = new US0(str, 3, str2);
                                                    break;
                                                } else {
                                                    Integer num4 = c5505lA0.d;
                                                    Integer num5 = num4 == null ? num2 : num4;
                                                    Integer num6 = c5505lA0.e;
                                                    abstractC2825aT0 = new YS0(c6827qS0.b, j2, num5, num6 == null ? num3 : num6, false, b);
                                                    abstractC2825aT02 = abstractC2825aT0;
                                                    break;
                                                }
                                            }
                                            us0 = new US0(str, 9, str3);
                                            break;
                                        case 1207582805:
                                            if (str3.equals("bad_request")) {
                                                int hashCode2 = str2.hashCode();
                                                if (hashCode2 == -1319257585) {
                                                    if (str2.equals("unknown_type")) {
                                                        us0 = new US0(str, 1, str2);
                                                        break;
                                                    }
                                                    us0 = new US0(str, 9, AbstractC3830eU.j(str3, "/", str2));
                                                } else if (hashCode2 != 0) {
                                                    if (hashCode2 == 3165170 && str2.equals("game")) {
                                                        us0 = new US0(str, 2, str2);
                                                        break;
                                                    }
                                                    us0 = new US0(str, 9, AbstractC3830eU.j(str3, "/", str2));
                                                    break;
                                                } else {
                                                    if (str2.equals("")) {
                                                        if (str4.length() != 0) {
                                                            us0 = new US0(str, 9, AbstractC3830eU.j(str3, "/", str4));
                                                            break;
                                                        } else {
                                                            us0 = new US0(str, 1, str2);
                                                            break;
                                                        }
                                                    }
                                                    us0 = new US0(str, 9, AbstractC3830eU.j(str3, "/", str2));
                                                }
                                            }
                                            us0 = new US0(str, 9, str3);
                                            break;
                                        default:
                                            us0 = new US0(str, 9, str3);
                                            break;
                                    }
                                }
                            }
                            us0 = new US0(str, 3, "lobby");
                        } else if (TX2.b(abstractC4100fY2, C5755mA0.b)) {
                            us0 = new US0(str, 4);
                        } else if (TX2.b(abstractC4100fY2, C5755mA0.a)) {
                            us0 = new US0(str, 5);
                        } else {
                            if (!(abstractC4100fY2 instanceof C6255oA0)) {
                                throw new RuntimeException();
                            }
                            us0 = new US0(str, 9, ((C6255oA0) abstractC4100fY2).a);
                        }
                        abstractC2825aT02 = us0;
                    } else {
                        C6005nA0 c6005nA0 = (C6005nA0) abstractC4100fY2;
                        Integer num7 = c6005nA0.a;
                        Integer num8 = num7 == null ? num2 : num7;
                        Integer num9 = c6005nA0.b;
                        abstractC2825aT02 = new YS0(c6827qS0.b, j2, num8, num9 == null ? num3 : num9, false, b);
                    }
                }
            } else if (abstractC2825aT02 instanceof YS0) {
                YS0 ys04 = (YS0) abstractC2825aT02;
                if (TX2.b(ys04.a, str) && (num == null || num.intValue() == ys04.f)) {
                    j = ys04.b;
                    long j22 = j;
                    boolean z22 = abstractC2825aT02 instanceof YS0;
                    if (!z22) {
                    }
                    if (ys02 == null) {
                    }
                    if (!z22) {
                    }
                    if (ys03 == null) {
                    }
                    int b2 = E03.b(abstractC2825aT02);
                    abstractC4100fY2 = c6827qS0.c;
                    if (abstractC4100fY2 instanceof C6005nA0) {
                    }
                }
            }
        } else if (abstractC8966z03 instanceof C8076vS0) {
            C8076vS0 c8076vS0 = (C8076vS0) abstractC8966z03;
            Integer num10 = c8076vS0.e;
            if (num10 != null) {
            }
            boolean z3 = abstractC2825aT02 instanceof YS0;
            String str5 = c8076vS0.b;
            if (z3) {
                YS0 ys05 = (YS0) abstractC2825aT02;
                if (TX2.b(ys05.a, str5)) {
                    Integer num11 = c8076vS0.c;
                    if (num11 == null) {
                        num11 = ys05.c;
                    }
                    Integer num12 = c8076vS0.d;
                    if (num12 == null) {
                        num12 = ys05.d;
                    }
                    abstractC2825aT02 = YS0.b(ys05, num11, num12, false, 51);
                }
            }
            if (abstractC2825aT02 instanceof WS0) {
                WS0 ws03 = (WS0) abstractC2825aT02;
                if (TX2.b(ws03.a, str5)) {
                    abstractC2825aT02 = new YS0(c8076vS0.b, ws03.b, c8076vS0.c, c8076vS0.d, false, ws03.c);
                }
            }
        } else if (abstractC8966z03 instanceof C7576tS0) {
            if (abstractC2825aT02 instanceof XS0) {
                XS0 xs0 = (XS0) abstractC2825aT02;
                if (TX2.b(xs0.b, ((C7576tS0) abstractC8966z03).c)) {
                    abstractC2825aT02 = xs0;
                }
            }
            C7576tS0 c7576tS0 = (C7576tS0) abstractC8966z03;
            String str6 = c7576tS0.b;
            if (str6.length() == 0) {
                str6 = E03.a(abstractC2825aT02);
            }
            abstractC2825aT02 = new XS0(str6, c7576tS0.c);
        } else if (!(abstractC8966z03 instanceof C8326wS0)) {
            boolean equals = abstractC8966z03.equals(C7076rS0.d);
            abstractC2825aT0 = VS0.a;
            if (!equals) {
                if (abstractC8966z03.equals(C7076rS0.c)) {
                    if (abstractC2825aT02 instanceof YS0) {
                        abstractC2825aT02 = YS0.b((YS0) abstractC2825aT02, null, null, true, 47);
                    } else if (abstractC2825aT02 instanceof WS0) {
                        us0 = new US0(((WS0) abstractC2825aT02).a, 6);
                        abstractC2825aT02 = us0;
                    }
                } else if (!(abstractC8966z03 instanceof C7826uS0)) {
                    if (!abstractC8966z03.equals(C7076rS0.b)) {
                        throw new RuntimeException();
                    }
                }
            }
        } else if (abstractC2825aT02.a()) {
            C8326wS0 c8326wS0 = (C8326wS0) abstractC8966z03;
            String str7 = c8326wS0.b;
            if (str7.length() == 0 || TX2.b(E03.a(abstractC2825aT02), str7)) {
                Integer num13 = c8326wS0.c;
                if (num13 != null) {
                }
                us0 = new ZS0(E03.a(abstractC2825aT02));
                abstractC2825aT02 = us0;
            }
        }
        m92.getClass();
        m92.j(null, abstractC2825aT02);
        return abstractC2825aT02;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(MS2 ms2) {
        C0308Cy1 g;
        String str;
        C0308Cy1 c0308Cy1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = ms2 instanceof C0724Gy1;
        C8356wZ2 c8356wZ2 = C8356wZ2.Z;
        if (!z) {
            if (ms2 instanceof C0516Ey1) {
                C0308Cy1 c0308Cy12 = (C0308Cy1) this.d.getValue();
                C4628hf0 c4628hf0 = ((C0516Ey1) ms2).b;
                ArrayList arrayList = new ArrayList();
                Iterator it = c0308Cy12.b.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    str = c4628hf0.a;
                    if (!hasNext) {
                        break;
                    }
                    Object next = it.next();
                    if (!TX2.b(((C4628hf0) next).a, str)) {
                        arrayList.add(next);
                    }
                }
                List l0 = SK.l0(SK.e0(c4628hf0, arrayList), 250);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : c0308Cy12.c) {
                    if (!TX2.b(((C5879mf0) obj).a, str)) {
                        arrayList2.add(obj);
                    }
                }
                M(C0308Cy1.a(c0308Cy12, null, l0, arrayList2, null, null, 25), false);
                return;
            }
            if (ms2 instanceof C0620Fy1) {
                C0308Cy1 c0308Cy13 = (C0308Cy1) this.d.getValue();
                String str2 = ((C0620Fy1) ms2).b;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : c0308Cy13.b) {
                    if (!TX2.b(((C4628hf0) obj2).a, str2)) {
                        arrayList3.add(obj2);
                    }
                }
                M(C0308Cy1.a(c0308Cy13, null, arrayList3, null, null, null, 29), false);
                return;
            }
            if (ms2 instanceof C1036Jy1) {
                C0308Cy1 c0308Cy14 = (C0308Cy1) this.d.getValue();
                C1036Jy1 c1036Jy1 = (C1036Jy1) ms2;
                String str3 = c1036Jy1.b;
                NB1 nb1 = c1036Jy1.c;
                long j = c1036Jy1.d;
                List<C4628hf0> list = c0308Cy14.b;
                ArrayList arrayList4 = new ArrayList(UK.t(list, 10));
                for (C4628hf0 c4628hf02 : list) {
                    if (TX2.b(c4628hf02.a, str3)) {
                        c4628hf02 = new C4628hf0(c4628hf02.a, c4628hf02.b, nb1, Math.max(c4628hf02.d, j));
                    }
                    arrayList4.add(c4628hf02);
                }
                M(C0308Cy1.a(c0308Cy14, null, arrayList4, null, null, null, 29), true);
                return;
            }
            if (ms2 instanceof C0412Dy1) {
                LY ly = ((C0412Dy1) ms2).b;
                C0308Cy1 c0308Cy15 = (C0308Cy1) this.d.getValue();
                if (c0308Cy15.c(ly.a) || (g = JS2.g(c0308Cy15, ly)) == c0308Cy15) {
                    return;
                }
                if (TX2.b(this.t, ly.a)) {
                    M(JS2.c(g, ly.a), false);
                    if (ly.e > 0) {
                        KX2.d(this.w, null, 0, new C1551Ox1(this, new C6428or1(ly, 4), null), 3);
                        return;
                    }
                    return;
                }
                M(g, false);
                C4628hf0 b = g.b(ly.a);
                C5756mA1 c5756mA1 = b != null ? new C5756mA1(b.a, b.b) : new C5756mA1(ly.a, "");
                Context context = this.a;
                String str4 = ly.c;
                MY my = (MY) g.e.get(ly.a);
                c8356wZ2.L(context, c5756mA1, str4, my != null ? my.c : 1);
                return;
            }
            if (ms2 instanceof C0828Hy1) {
                C0828Hy1 c0828Hy1 = (C0828Hy1) ms2;
                if (((C0308Cy1) this.d.getValue()).c(c0828Hy1.b.b.a)) {
                    return;
                }
                C0623Fz0 c = this.y.c(c0828Hy1.b.a);
                this.y.d(c0828Hy1.b, elapsedRealtime);
                C();
                if (c == null) {
                    c8356wZ2.K(this.a, c0828Hy1.b);
                    return;
                }
                return;
            }
            if (ms2 instanceof C0932Iy1) {
                C0932Iy1 c0932Iy1 = (C0932Iy1) ms2;
                C0623Fz0 c2 = this.y.c(c0932Iy1.b);
                C0623Fz0 e = this.y.e(c0932Iy1.b, elapsedRealtime, c0932Iy1.c, c0932Iy1.d);
                if (e != null && !e.c && e.f.O) {
                    Context context2 = this.a;
                    String str5 = c0932Iy1.b;
                    try {
                        Object systemService = context2.getSystemService("notification");
                        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                        if (notificationManager != null) {
                            notificationManager.cancel((str5.hashCode() & 1048575) + 61100000);
                        }
                    } catch (Throwable unused) {
                    }
                }
                C();
                if (e == null || !e.c) {
                    return;
                }
                if (c2 == null || !c2.f.O) {
                    V(e);
                    return;
                }
                return;
            }
            if (ms2 instanceof C1243Ly1) {
                C1243Ly1 c1243Ly1 = (C1243Ly1) ms2;
                w(new C8076vS0(c1243Ly1.b, c1243Ly1.c, c1243Ly1.d, c1243Ly1.e));
                return;
            }
            if (ms2 instanceof C1140Ky1) {
                C1140Ky1 c1140Ky1 = (C1140Ky1) ms2;
                S("queue matched " + c1140Ky1.b);
                w(new C7576tS0(c1140Ky1.b, c1140Ky1.c));
                if (this.r.p(new PL1(c1140Ky1.c, 2, c1140Ky1.b))) {
                    T();
                    return;
                }
                return;
            }
            if (ms2 instanceof C1347My1) {
                C1347My1 c1347My1 = (C1347My1) ms2;
                S("queue timeout " + c1347My1.b);
                w(new C8326wS0(c1347My1.b, c1347My1.c));
                return;
            }
            if (!(ms2 instanceof C1659Py1)) {
                f(ms2);
                return;
            }
            C3299cM1 c3299cM1 = (C3299cM1) this.h.getValue();
            if (c3299cM1 != null) {
                C1659Py1 c1659Py1 = (C1659Py1) ms2;
                if (TX2.b(c3299cM1.a, c1659Py1.b.a)) {
                    M92 m92 = this.j;
                    List m0 = SK.m0(100, SK.e0(c1659Py1.b, (Collection) m92.getValue()));
                    m92.getClass();
                    m92.j(null, m0);
                }
            }
            this.l.o(new C4950ix1(c3299cM1, TL1.a));
            return;
        }
        C0724Gy1 c0724Gy1 = (C0724Gy1) ms2;
        if (((C0308Cy1) this.d.getValue()).c(c0724Gy1.b.a)) {
            return;
        }
        C0308Cy1 c0308Cy16 = (C0308Cy1) this.d.getValue();
        C5756mA1 c5756mA12 = c0724Gy1.b;
        String str6 = c5756mA12.a;
        if (!c0308Cy16.d(str6)) {
            List<C5879mf0> list2 = c0308Cy16.c;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (C5879mf0 c5879mf0 : list2) {
                    if (!TX2.b(c5879mf0.a, str6) || c5879mf0.c) {
                    }
                }
            }
            c0308Cy1 = C0308Cy1.a(c0308Cy16, null, null, SK.e0(new C5879mf0(str6, c5756mA12.b, false), list2), null, null, 27);
            M(c0308Cy1, false);
            if (this.d.getValue() == c0308Cy16) {
                Context context3 = this.a;
                C5756mA1 c5756mA13 = c0724Gy1.b;
                C8356wZ2.q(context3);
                String str7 = c5756mA13.a;
                int hashCode = (str7.hashCode() & 1048575) + 61200000;
                String str8 = c5756mA13.b;
                if (AbstractC2396Xa2.p(str8)) {
                    str8 = str7;
                }
                String h = AbstractC8320wQ2.h(context3, R.string.system_play_request_text, str8, str7);
                C6888qh1 c6888qh1 = new C6888qh1(context3, "maya_play");
                c6888qh1.v.icon = R.drawable.ic_stat_maya;
                c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(context3, R.string.system_play_request_title, new Object[0]));
                c6888qh1.f = C6888qh1.c(h);
                C6510pB1 c6510pB1 = new C6510pB1(12);
                c6510pB1.P = C6888qh1.c(h);
                c6888qh1.e(c6510pB1);
                c6888qh1.d(16);
                c6888qh1.g = C8356wZ2.F(c8356wZ2, context3, hashCode, "play_friends");
                HT2.d(context3, c6888qh1, "maya_play");
                Notification b2 = c6888qh1.b();
                try {
                    NotificationManager C = C8356wZ2.C(context3);
                    if (C != null) {
                        C.notify(hashCode, b2);
                        return;
                    }
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
            return;
        }
        c0308Cy1 = c0308Cy16;
        M(c0308Cy1, false);
        if (this.d.getValue() == c0308Cy16) {
        }
    }

    public final Object y(InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        Object h = KX2.h(this.u, new C2175Ux1(interfaceC0439Ef0, null), cs);
        return h == EnumC7579tT.N ? h : C0589Fq2.a;
    }

    public final void z(String str) {
        this.t = str;
        try {
            Object systemService = this.a.getSystemService("notification");
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            if (notificationManager != null) {
                notificationManager.cancel((str.hashCode() & 1048575) + 61300000);
            }
        } catch (Throwable unused) {
        }
        KX2.d(this.v, null, 0, new C2487Xx1(this, str, null), 3);
    }
}
