package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class LG2 {
    public static final LG2 a = new Object();
    public static final C0868Ii1 b;
    public static volatile List c;
    public static volatile int d;
    public static volatile long e;
    public static final AS f;

    /* JADX WARN: Type inference failed for: r0v0, types: [LG2, java.lang.Object] */
    static {
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(4L, timeUnit);
        c0764Hi1.d(6L, timeUnit);
        c0764Hi1.a(8L, timeUnit);
        b = new C0868Ii1(c0764Hi1);
        c = H30.N;
        f = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    }

    public static final List a(String str) {
        String country = Locale.getDefault().getCountry();
        if (country.length() != 2) {
            country = null;
        }
        if (country == null) {
            country = "IN";
        }
        OJ1 g = AbstractC4244g8.g(AbstractC3830eU.k("https://www.youtube.com/results?search_query=", Uri.encode(str), "&hl=en&gl=", country));
        g.c.p("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0 Safari/537.36");
        g.c.p("Accept-Language", "en-IN,en;q=0.9");
        g.c.p("Cookie", "CONSENT=YES+1; SOCS=CAI");
        JK1 f2 = b.b(g.a()).f();
        try {
            boolean c2 = f2.c();
            List list = H30.N;
            if (c2) {
                YE1 ye1 = f2.T;
                if (ye1 != null) {
                    list = OG2.a(ye1.y());
                    PZ2.s(f2, null);
                } else {
                    PZ2.s(f2, null);
                }
            } else {
                PZ2.s(f2, null);
            }
            return list;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(f2, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, long j, CS cs) {
        BG2 bg2;
        int i;
        LG2 lg2;
        AudioManager audioManager;
        long currentTimeMillis;
        Object rk1;
        if (cs instanceof BG2) {
            bg2 = (BG2) cs;
            int i2 = bg2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bg2.V = i2 - Integer.MIN_VALUE;
                Object obj = bg2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = bg2.V;
                if (i != 0) {
                    LX2.c(obj);
                    Object systemService = context.getSystemService("audio");
                    AudioManager audioManager2 = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                    if (audioManager2 == null) {
                        return Boolean.FALSE;
                    }
                    lg2 = this;
                    audioManager = audioManager2;
                    currentTimeMillis = System.currentTimeMillis() + j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = bg2.S;
                    audioManager = bg2.R;
                    lg2 = bg2.Q;
                    LX2.c(obj);
                }
                while (System.currentTimeMillis() < currentTimeMillis) {
                    try {
                        rk1 = Boolean.valueOf(audioManager.isMusicActive());
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    if (((Boolean) rk1).booleanValue()) {
                        return Boolean.TRUE;
                    }
                    bg2.Q = lg2;
                    bg2.R = audioManager;
                    bg2.S = currentTimeMillis;
                    bg2.V = 1;
                    if (AbstractC4040fJ2.d(250L, bg2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return Boolean.FALSE;
            }
        }
        bg2 = new BG2(this, cs);
        Object obj3 = bg2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = bg2.V;
        if (i != 0) {
        }
        while (System.currentTimeMillis() < currentTimeMillis) {
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, CS cs) {
        CG2 cg2;
        int i;
        List list;
        if (cs instanceof CG2) {
            cg2 = (CG2) cs;
            int i2 = cg2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cg2.S = i2 - Integer.MIN_VALUE;
                Object obj = cg2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = cg2.S;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    DG2 dg2 = new DG2(str, null);
                    cg2.getClass();
                    cg2.S = 1;
                    obj = KX2.h(lv, dg2, cg2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    return null;
                }
                c = list;
                d = -1;
                e = System.currentTimeMillis();
                return list;
            }
        }
        cg2 = new CG2(this, cs);
        Object obj2 = cg2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = cg2.S;
        if (i != 0) {
        }
        list = (List) obj2;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs, Context context, String str) {
        EG2 eg2;
        int i;
        Object rk1;
        Boolean bool;
        Boolean bool2;
        EnumC0366Dn enumC0366Dn;
        Context context2;
        if (cs instanceof EG2) {
            eg2 = (EG2) cs;
            int i2 = eg2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eg2.V = i2 - Integer.MIN_VALUE;
                Object obj = eg2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = eg2.V;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    if (mayaAccessibilityService2 != null) {
                        try {
                            rk1 = Boolean.valueOf(TX2.b(mayaAccessibilityService2.k(), "com.google.android.youtube"));
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        bool = (Boolean) rk1;
                    } else {
                        bool = null;
                    }
                    if (!TX2.b(bool, Boolean.FALSE)) {
                        bool2 = bool;
                        enumC0366Dn = EnumC0366Dn.N;
                        context2 = context;
                        File file = W5.a;
                        Object obj2 = bool2 == null ? "n/a" : bool2;
                        W5.c("YT direct not-confirmed front=" + obj2 + " bg_start=" + enumC0366Dn.name().toLowerCase(Locale.ROOT));
                        if (TX2.b(bool2, Boolean.TRUE)) {
                            KX2.d(f, null, 0, new FG2(context2, null), 3);
                        }
                        return new C8780yG2(str, bool2, enumC0366Dn);
                    }
                    LV lv = AbstractC7349sY.b;
                    GG2 gg2 = new GG2(context, null);
                    eg2.Q = context;
                    eg2.R = str;
                    eg2.S = bool;
                    eg2.V = 1;
                    Object h = KX2.h(lv, gg2, eg2);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bool2 = bool;
                    obj = h;
                    context2 = context;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bool2 = eg2.S;
                    str = eg2.R;
                    context2 = eg2.Q;
                    LX2.c(obj);
                }
                enumC0366Dn = (EnumC0366Dn) obj;
                File file2 = W5.a;
                if (bool2 == null) {
                }
                W5.c("YT direct not-confirmed front=" + obj2 + " bg_start=" + enumC0366Dn.name().toLowerCase(Locale.ROOT));
                if (TX2.b(bool2, Boolean.TRUE)) {
                }
                return new C8780yG2(str, bool2, enumC0366Dn);
            }
        }
        eg2 = new EG2(this, cs);
        Object obj3 = eg2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = eg2.V;
        if (i != 0) {
        }
        enumC0366Dn = (EnumC0366Dn) obj3;
        File file22 = W5.a;
        if (bool2 == null) {
        }
        W5.c("YT direct not-confirmed front=" + obj2 + " bg_start=" + enumC0366Dn.name().toLowerCase(Locale.ROOT));
        if (TX2.b(bool2, Boolean.TRUE)) {
        }
        return new C8780yG2(str, bool2, enumC0366Dn);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Context context, NG2 ng2, long j, CS cs) {
        HG2 hg2;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        Object rk1;
        MayaAccessibilityService mayaAccessibilityService;
        long j2;
        LG2 lg2;
        Context context2;
        NG2 ng22;
        LG2 lg22;
        long j3;
        boolean booleanValue;
        Context context3 = context;
        NG2 ng23 = ng2;
        Object obj2 = C0589Fq2.a;
        if (cs instanceof HG2) {
            hg2 = (HG2) cs;
            int i2 = hg2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hg2.X = i2 - Integer.MIN_VALUE;
                obj = hg2.V;
                enumC7579tT = EnumC7579tT.N;
                i = hg2.X;
                if (i != 0) {
                    LX2.c(obj);
                    Uri parse = Uri.parse("https://www.youtube.com/watch?v=" + ng23.a);
                    try {
                        context3.startActivity(new Intent("android.intent.action.VIEW", parse).setPackage("com.google.android.youtube").addFlags(268435456));
                        rk1 = obj2;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (!(!(rk1 instanceof RK1))) {
                        try {
                            context3.startActivity(new Intent("android.intent.action.VIEW", parse).addFlags(268435456));
                        } catch (Throwable th2) {
                            obj2 = new RK1(th2);
                        }
                        if (!(!(obj2 instanceof RK1))) {
                            return null;
                        }
                    }
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    mayaAccessibilityService = MayaAccessibilityService.U;
                    if (mayaAccessibilityService != null) {
                        C7562tO2 c7562tO2 = C7562tO2.T;
                        hg2.Q = this;
                        hg2.R = context3;
                        hg2.S = ng23;
                        hg2.T = mayaAccessibilityService;
                        j2 = j;
                        hg2.U = j2;
                        hg2.X = 1;
                        obj = c7562tO2.c(mayaAccessibilityService, hg2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        lg2 = this;
                    } else {
                        j2 = j;
                        lg2 = this;
                        hg2.Q = lg2;
                        hg2.R = context3;
                        hg2.S = ng23;
                        hg2.T = mayaAccessibilityService;
                        hg2.U = j2;
                        hg2.X = 2;
                        obj = lg2.b(context3, 6000L, hg2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        context2 = context3;
                        ng22 = ng23;
                        lg22 = lg2;
                        j3 = j2;
                        booleanValue = ((Boolean) obj).booleanValue();
                        File file = W5.a;
                        String str = ng22.a;
                        if (mayaAccessibilityService != null) {
                        }
                        W5.c("YT direct id=" + str + " playing=" + booleanValue + " ad=" + r4 + " ms=" + (System.currentTimeMillis() - j3));
                        if (!booleanValue) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j3 = hg2.U;
                        mayaAccessibilityService = hg2.T;
                        NG2 ng24 = hg2.S;
                        Context context4 = hg2.R;
                        lg22 = hg2.Q;
                        LX2.c(obj);
                        context2 = context4;
                        ng22 = ng24;
                        booleanValue = ((Boolean) obj).booleanValue();
                        File file2 = W5.a;
                        String str2 = ng22.a;
                        String str3 = mayaAccessibilityService != null ? "n/a" : "NONE";
                        W5.c("YT direct id=" + str2 + " playing=" + booleanValue + " ad=" + str3 + " ms=" + (System.currentTimeMillis() - j3));
                        if (!booleanValue) {
                            return new C9030zG2(ng22.b);
                        }
                        String str4 = ng22.b;
                        hg2.Q = null;
                        hg2.R = null;
                        hg2.S = null;
                        hg2.T = null;
                        hg2.X = 3;
                        obj = lg22.d(hg2, context2, str4);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    long j4 = hg2.U;
                    mayaAccessibilityService = hg2.T;
                    NG2 ng25 = hg2.S;
                    Context context5 = hg2.R;
                    lg2 = hg2.Q;
                    LX2.c(obj);
                    j2 = j4;
                    ng23 = ng25;
                    context3 = context5;
                }
                if (((Boolean) obj).booleanValue()) {
                    File file3 = W5.a;
                    W5.c("YT direct id=" + ng23.a + " playing=ad ad=PENDING ms=" + (System.currentTimeMillis() - j2));
                    KX2.d(f, null, 0, new IG2(mayaAccessibilityService, j2, null), 3);
                    return new C8530xG2(ng23.b);
                }
                hg2.Q = lg2;
                hg2.R = context3;
                hg2.S = ng23;
                hg2.T = mayaAccessibilityService;
                hg2.U = j2;
                hg2.X = 2;
                obj = lg2.b(context3, 6000L, hg2);
                if (obj == enumC7579tT) {
                }
            }
        }
        hg2 = new HG2(this, cs);
        obj = hg2.V;
        enumC7579tT = EnumC7579tT.N;
        i = hg2.X;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        hg2.Q = lg2;
        hg2.R = context3;
        hg2.S = ng23;
        hg2.T = mayaAccessibilityService;
        hg2.U = j2;
        hg2.X = 2;
        obj = lg2.b(context3, 6000L, hg2);
        if (obj == enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs, Context context, String str) {
        JG2 jg2;
        int i;
        long currentTimeMillis;
        LG2 lg2;
        List list;
        if (cs instanceof JG2) {
            jg2 = (JG2) cs;
            int i2 = jg2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jg2.V = i2 - Integer.MIN_VALUE;
                JG2 jg22 = jg2;
                Object obj = jg22.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = jg22.V;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis();
                    LV lv = AbstractC7349sY.b;
                    KG2 kg2 = new KG2(str, null);
                    jg22.Q = this;
                    jg22.R = context;
                    jg22.S = currentTimeMillis;
                    jg22.V = 1;
                    obj = KX2.h(lv, kg2, jg22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    lg2 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j = jg22.S;
                    Context context2 = jg22.R;
                    LG2 lg22 = jg22.Q;
                    LX2.c(obj);
                    currentTimeMillis = j;
                    context = context2;
                    lg2 = lg22;
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    File file = W5.a;
                    W5.c("YT direct no id ms=" + (System.currentTimeMillis() - currentTimeMillis) + " — falling back to the results screen");
                    return null;
                }
                c = list;
                d = 0;
                e = System.currentTimeMillis();
                NG2 ng2 = (NG2) list.get(0);
                jg22.Q = null;
                jg22.R = null;
                jg22.V = 2;
                obj = lg2.e(context, ng2, currentTimeMillis, jg22);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        jg2 = new JG2(this, cs);
        JG2 jg222 = jg2;
        Object obj2 = jg222.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = jg222.V;
        if (i != 0) {
        }
        list = (List) obj2;
        if (!list.isEmpty()) {
        }
    }

    public final Object g(Context context, int i, DS ds) {
        int i2;
        List list = c;
        if (list.isEmpty() || System.currentTimeMillis() - e > 10800000 || (i2 = d + i) < 0 || i2 >= list.size()) {
            return null;
        }
        d = i2;
        e = System.currentTimeMillis();
        File file = W5.a;
        String str = i > 0 ? "next" : "previous";
        int size = list.size();
        StringBuilder q = AbstractC5894mj.q("YT step ", i2 + 1, str, " -> result ", "/");
        q.append(size);
        W5.c(q.toString());
        return e(context, (NG2) list.get(i2), System.currentTimeMillis(), ds);
    }
}
