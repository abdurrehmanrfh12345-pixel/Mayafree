package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.View;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.telemetry.OpsUploader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: bo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3160bo0 implements InterfaceC5330kT, InterfaceC4551hM, InterfaceC0685Go2 {
    public final /* synthetic */ int N;

    public /* synthetic */ C3160bo0(int i) {
        this.N = i;
    }

    public static void A(Context context) {
        if (YO2.g("V+VWCrcycZx+px+0KJfraVrjQxOoaTzAP7gC9imM4A==").length() == 0) {
            return;
        }
        C0880Il1 c0880Il1 = new C0880Il1(OpsUploader.class, 4L, TimeUnit.HOURS);
        ((C5777mF2) c0880Il1.b).j = new IQ(2, false, false, true, false, -1L, -1L, SK.t0(new LinkedHashSet()));
        try {
            C3022bF2.l(context).k("maya_ops_upload", (C1739Qs1) c0880Il1.b());
        } catch (Throwable unused) {
        }
    }

    public static void C(Context context, String str) {
        E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SEND_COMMAND").putExtra("extra_text", str));
    }

    public static void E(Context context, Intent intent) {
        try {
            AbstractC4826iS.b(context, intent);
        } catch (Exception e) {
            File file = W5.a;
            String action = intent.getAction();
            if (action == null) {
                action = "default";
            }
            IB0.l("SERVICE start refused by OS (", action, "): ", e.getMessage());
        }
    }

    public static boolean F(long j, Context context, String str) {
        Object rk1;
        try {
            AbstractC4826iS.b(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SCHEDULED_TASK").putExtra("scheduled_task_id", j).putExtra("scheduled_task_how", str));
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        if (a != null) {
            File file = W5.a;
            IB0.l("SERVICE start refused by OS (scheduled ", str, "): ", a.getMessage());
        }
        return !(rk1 instanceof RK1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Context context, CS cs) {
        TV0 tv0;
        Object obj;
        Object obj2;
        int i;
        C3160bo0 c3160bo0;
        String str;
        q13 q13Var;
        Context context2;
        q13 q13Var2;
        Context context3;
        C4536hI0 c4536hI0;
        Context context4;
        C4536hI0 c4536hI02;
        C3160bo0 c3160bo02;
        C4536hI0 c4536hI03;
        AbstractC5032jH0 abstractC5032jH0;
        C3160bo0 c3160bo03 = MayaForegroundService.p5;
        if (cs instanceof TV0) {
            TV0 tv02 = (TV0) cs;
            int i2 = tv02.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tv02.W = i2 - Integer.MIN_VALUE;
                tv0 = tv02;
                obj = tv0.V;
                obj2 = EnumC7579tT.N;
                i = tv0.W;
                boolean z = true;
                if (i != 0) {
                    LX2.c(obj);
                    C4536hI0 r = C4536hI0.w.r(context);
                    q13 q13Var3 = q13.Q;
                    if (!r.s()) {
                        c3160bo0 = c3160bo03;
                        str = "";
                        q13Var = q13Var3;
                        context2 = context;
                        c4536hI0 = r;
                        tv0.Q = c3160bo0;
                        tv0.R = context;
                        tv0.S = c4536hI0;
                        tv0.T = null;
                        tv0.U = null;
                        tv0.W = 2;
                        obj = q13Var.f(tv0, context2, str);
                        if (obj == obj2) {
                            return obj2;
                        }
                        context4 = context;
                        c4536hI02 = c4536hI0;
                        c3160bo02 = c3160bo0;
                        abstractC5032jH0 = (AbstractC5032jH0) obj;
                        if (!(abstractC5032jH0 instanceof ZG0)) {
                            z = false;
                        }
                        if (!z) {
                        }
                        return C0589Fq2.a;
                    }
                    tv0.Q = c3160bo03;
                    tv0.R = context;
                    tv0.S = r;
                    tv0.T = q13Var3;
                    tv0.U = context;
                    tv0.W = 1;
                    Object q = r.q(tv0);
                    if (q == obj2) {
                        return obj2;
                    }
                    c3160bo0 = c3160bo03;
                    q13Var2 = q13Var3;
                    obj = q;
                    context3 = context;
                    c4536hI03 = r;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4536hI02 = tv0.S;
                        context4 = tv0.R;
                        c3160bo02 = tv0.Q;
                        LX2.c(obj);
                        abstractC5032jH0 = (AbstractC5032jH0) obj;
                        if (!(abstractC5032jH0 instanceof ZG0) && !(abstractC5032jH0 instanceof C4281gH0)) {
                            z = false;
                        }
                        if (!z) {
                            EnumC2202Ve0 enumC2202Ve0 = ((C8962z0) MayaForegroundService.M6.getValue()).a;
                            SharedPreferences sharedPreferences = context4.getSharedPreferences("maya_access_block", 0);
                            String string = sharedPreferences.getString("reason", "");
                            if (string != null && string.length() != 0) {
                                sharedPreferences.edit().remove("reason").remove("at").apply();
                            }
                            MayaForegroundService.S6 = 0L;
                            c3160bo02.getClass();
                            e();
                            if (enumC2202Ve0 != EnumC2202Ve0.N && enumC2202Ve0 != EnumC2202Ve0.O && enumC2202Ve0 != EnumC2202Ve0.P && enumC2202Ve0 != EnumC2202Ve0.Q) {
                                if (MayaForegroundService.D5.h(EnumC5732m41.R, EnumC5732m41.N)) {
                                    File file = W5.a;
                                    W5.c("ACCESS block cleared kind=" + enumC2202Ve0 + " -> readout reset");
                                }
                                C1310Mp0 c1310Mp0 = MainActivity.k0;
                                if (MainActivity.l0 && c4536hI02.g.getValue() == EnumC4787iI0.P && RQ2.b(context4, "android.permission.RECORD_AUDIO") == 0) {
                                    k(context4, false);
                                }
                            }
                        } else if (abstractC5032jH0 instanceof C2777aH0) {
                            String str2 = ((C2777aH0) abstractC5032jH0).a;
                            SharedPreferences.Editor edit = context4.getSharedPreferences("maya_access_block", 0).edit();
                            if (AbstractC2396Xa2.p(str2)) {
                                str2 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
                            }
                            edit.putString("reason", str2).putLong("at", System.currentTimeMillis()).apply();
                            c3160bo02.getClass();
                            r(context4, abstractC5032jH0);
                        } else {
                            if (abstractC5032jH0 instanceof C3278cH0) {
                                long j = ((C3278cH0) abstractC5032jH0).a;
                                c3160bo02.getClass();
                                if (j > 0) {
                                    MayaForegroundService.S6 = j;
                                }
                            }
                            c3160bo02.getClass();
                            r(context4, abstractC5032jH0);
                        }
                        return C0589Fq2.a;
                    }
                    context = tv0.U;
                    q13 q13Var4 = tv0.T;
                    C4536hI0 c4536hI04 = tv0.S;
                    context3 = tv0.R;
                    c3160bo0 = tv0.Q;
                    LX2.c(obj);
                    q13Var2 = q13Var4;
                    c4536hI03 = c4536hI04;
                }
                String str3 = (String) obj;
                context2 = context;
                context = context3;
                str = str3;
                q13Var = q13Var2;
                c4536hI0 = c4536hI03;
                tv0.Q = c3160bo0;
                tv0.R = context;
                tv0.S = c4536hI0;
                tv0.T = null;
                tv0.U = null;
                tv0.W = 2;
                obj = q13Var.f(tv0, context2, str);
                if (obj == obj2) {
                }
            }
        }
        C3160bo0 c3160bo04 = MayaForegroundService.p5;
        tv0 = new DS(cs);
        obj = tv0.V;
        obj2 = EnumC7579tT.N;
        i = tv0.W;
        boolean z2 = true;
        if (i != 0) {
        }
        String str32 = (String) obj;
        context2 = context;
        context = context3;
        str = str32;
        q13Var = q13Var2;
        c4536hI0 = c4536hI03;
        tv0.Q = c3160bo0;
        tv0.R = context;
        tv0.S = c4536hI0;
        tv0.T = null;
        tv0.U = null;
        tv0.W = 2;
        obj = q13Var.f(tv0, context2, str);
        if (obj == obj2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000c, code lost:
    
        if (r3 > 3.0f) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float b(float f) {
        float f2 = f >= -3.0f ? 3.0f : -3.0f;
        f = f2;
        float f3 = f * f;
        return ((f3 + 27.0f) * f) / ((f3 * 9.0f) + 27.0f);
    }

    public static void c(Context context) {
        try {
            context.startService(new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.APPLY_LIVE_PROFILE"));
        } catch (Throwable unused) {
        }
    }

    public static void d(String str) {
        Object obj;
        if (AbstractC2396Xa2.p(str)) {
            return;
        }
        if (!AbstractC2396Xa2.p(str)) {
            MayaForegroundService.G6 = str;
            MayaForegroundService.H6 = System.currentTimeMillis();
        }
        List e0 = AbstractC1564Pa2.e0((CharSequence) MayaForegroundService.E6.getValue(), new String[]{"  ·  "});
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : e0) {
            if (true ^ AbstractC2396Xa2.p((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        String str2 = (String) SK.M(arrayList);
        if (str2 == null) {
            str2 = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());
        }
        Iterator it = SK.F(arrayList, 1).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String str3 = (String) obj;
            if (!AbstractC1564Pa2.y(str3, (char) 176) && !AbstractC2396Xa2.u(str3, "rh:", false) && !AbstractC1564Pa2.x(str3, "Abhi", false)) {
                break;
            }
        }
        M92 m92 = MayaForegroundService.E6;
        String g = g(str2, (String) obj, str);
        m92.getClass();
        m92.j(null, g);
    }

    public static void e() {
        M92 m92 = MayaForegroundService.M6;
        C8962z0 c8962z0 = C8962z0.d;
        m92.getClass();
        m92.j(null, c8962z0);
    }

    public static void f() {
        M92 m92 = MayaForegroundService.T6;
        EnumC7373se enumC7373se = EnumC7373se.N;
        m92.getClass();
        m92.j(null, enumC7373se);
    }

    public static String g(String str, String str2, String str3) {
        String str4;
        String str5 = null;
        String obj = str3 != null ? AbstractC1564Pa2.s0(AbstractC1564Pa2.m0(AbstractC1564Pa2.X("Abhi ", str3), " (")).toString() : null;
        Pattern compile = Pattern.compile("humidity\\s+(\\d+)%");
        if (str3 == null) {
            str3 = "";
        }
        C3577dT0 a = YV2.a(compile.matcher(str3), 0, str3);
        if (a != null && (str4 = (String) ((C3076bT0) a.a()).get(1)) != null) {
            str5 = "rh:".concat(str4);
        }
        return SK.R(AbstractC6140ni.v(new String[]{str, str2, obj, str5}), "  ·  ", null, null, null, 62);
    }

    public static C1995Te1 h(Context context, AbstractC3876ef1 abstractC3876ef1, Bundle bundle, EnumC6037nI0 enumC6037nI0, C2515Ye1 c2515Ye1) {
        return new C1995Te1(context, abstractC3876ef1, bundle, enumC6037nI0, c2515Ye1, UUID.randomUUID().toString(), null);
    }

    public static boolean j(Context context) {
        if (YO2.g("V+VWCrcycZx+px+0KJfraVrjQxOoaTzAP7gC9imM4A==").length() == 0) {
            return false;
        }
        return CP.T.k(context).q();
    }

    public static void k(Context context, boolean z) {
        if (AbstractC4088fV2.f(context).c()) {
            E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ENSURE_STANDBY").putExtra("maya.from_app_open", z));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x00c1. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void r(Context context, AbstractC5032jH0 abstractC5032jH0) {
        Object rk1;
        String str;
        EnumC2202Ve0 a = C0493Es2.a(abstractC5032jH0);
        try {
            rk1 = Boolean.valueOf(C4536hI0.w.r(context.getApplicationContext()).s());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        boolean booleanValue = ((Boolean) rk1).booleanValue();
        M92 m92 = MayaForegroundService.M6;
        String str2 = "";
        if (a == EnumC2202Ve0.U) {
            EnumC1274Mg0 d = DU2.d(context.getApplicationContext());
            int i = ("".equals("upstream") || "".equals("internal")) ? 2 : "".equals("busy") ? 6 : d == EnumC1274Mg0.R ? 5 : d == EnumC1274Mg0.P ? 3 : d == EnumC1274Mg0.Q ? 4 : 1;
            String a2 = MayaForegroundService.O6.a(AbstractC3830eU.o(i), "LEASE could not ask reach=".concat(AbstractC3830eU.o(i).toLowerCase(Locale.ROOT)));
            if (a2 != null) {
                W5.c(a2);
            }
            switch (AbstractC8195vw.C(i)) {
                case 0:
                case 5:
                case 6:
                    break;
                case 1:
                    str = "Hamara server abhi jawab nahi de raha, isliye abhi shuru nahi kar sakti. Tumhare phone ya internet me kuch theek karne ki zaroorat nahi. Thodi der me 'Try again' dabao.";
                    break;
                case 2:
                    str = "Tumhara phone online hai, par is connection se hamare server tak baat nahi pahunch rahi, isliye abhi shuru nahi kar sakti. Wi-Fi aur mobile data badal kar 'Try again' dabao. Dono pe na chale to dikkat hamari taraf se hai.";
                    break;
                case 3:
                    str = "Tumhara internet chal raha hai, par hamara server jawab nahi de raha. Agar koi VPN ya DNS changer app on hai to use band karke 'Try again' dabao, warna dikkat hamari taraf se hai aur thodi der me dobara try karna.";
                    break;
                case 4:
                    str = "Tumhara phone online hai, par phone ne is app ka internet rok rakha hai, isliye baat hamare server tak nahi pahunch rahi aur abhi shuru nahi kar sakti. Phone ki Settings me is app ka Data usage kholo aur Wi-Fi, mobile data aur background data on karo. Data Saver ya Battery Saver on ho to band karke 'Try again' dabao.";
                    break;
                default:
                    throw new RuntimeException();
            }
            if (str == null) {
                String str3 = abstractC5032jH0 instanceof C4030fH0 ? ((C4030fH0) abstractC5032jH0).a : abstractC5032jH0 instanceof C2777aH0 ? ((C2777aH0) abstractC5032jH0).a : "";
                switch (a.ordinal()) {
                    case 0:
                        str = str2;
                        break;
                    case 1:
                        str2 = "Aaj ke free minute khatam ho gaye. Kal phir baat karte hain, ya license activate karo to abhi unlimited baat ho sakti hai.";
                        str = str2;
                        break;
                    case 2:
                        if (AbstractC2396Xa2.p(str3)) {
                            str3 = "Free trial abhi band hai. License lene par unlimited baat ho sakti hai.";
                        }
                        str2 = str3;
                        str = str2;
                        break;
                    case 3:
                        if (AbstractC2396Xa2.p(str3)) {
                            str3 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
                        }
                        str2 = str3;
                        str = str2;
                        break;
                    case 4:
                        str2 = "Thodi der ke liye maine bahut requests bhej di. Ek minute ruko, phir dobara try karo — tumhare internet me koi dikkat nahi hai.";
                        str = str2;
                        break;
                    case 5:
                        str2 = "Hamare server me abhi dikkat hai — tumhari taraf se kuch galat nahi hai. Thodi der me apne aap theek ho jayega, ya 'Try again' dabao.";
                        str = str2;
                        break;
                    case 6:
                        str2 = "Server ka jawab verify nahi ho paya. App ko getmaya.online se dobara install karo, phir chalu ho jayegi.";
                        str = str2;
                        break;
                    case 7:
                        str2 = "Internet nahi mil raha, isliye abhi shuru nahi kar sakti. Network aane par dobara try karo.";
                        str = str2;
                        break;
                    default:
                        throw new RuntimeException();
                }
            }
            C8962z0 c8962z0 = new C8962z0(a, str, booleanValue);
            m92.getClass();
            m92.j(null, c8962z0);
        }
        str = null;
        if (str == null) {
        }
        C8962z0 c8962z02 = new C8962z0(a, str, booleanValue);
        m92.getClass();
        m92.j(null, c8962z02);
    }

    public static void s(int i, Context context, String str, boolean z) {
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            str = "after the assistant pick";
        }
        if (AbstractC4088fV2.f(context).c()) {
            E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ENSURE_STANDBY").putExtra("maya.rearm_wake", true).putExtra("maya.rearm_why", str).putExtra("maya.from_app_open", z));
        }
    }

    public static void t(Context context) {
        MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
        if (mayaForegroundService != null) {
            mayaForegroundService.h3();
            return;
        }
        EP2.a(context);
        if (C0993Jn2.c.j(context).b()) {
            E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REARM_TOUCH_GUARD"));
        }
    }

    public static void u(Context context) {
        IW1 d = IW1.g.d(context.getApplicationContext());
        M92 m92 = MayaForegroundService.T6;
        EnumC7373se enumC7373se = d.u() ? EnumC7373se.P : EnumC7373se.O;
        m92.getClass();
        m92.j(null, enumC7373se);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0034. Please report as an issue. */
    public static ZF0 v(String str) {
        Object obj;
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        C2980b50 c2980b50 = ZF0.X;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            if (TX2.b(((ZF0) obj).N, lowerCase)) {
                break;
            }
        }
        ZF0 zf0 = (ZF0) obj;
        if (zf0 != null) {
            return zf0;
        }
        switch (lowerCase.hashCode()) {
            case -2059426846:
                if (!lowerCase.equals("closed won")) {
                    return null;
                }
                return ZF0.U;
            case -1959779032:
                if (!lowerCase.equals("estimate")) {
                    return null;
                }
                return ZF0.T;
            case -1598910135:
                if (!lowerCase.equals("interested")) {
                    return null;
                }
                return ZF0.S;
            case -1485728372:
                if (!lowerCase.equals("quotation")) {
                    return null;
                }
                return ZF0.T;
            case -1367775363:
                if (!lowerCase.equals("called")) {
                    return null;
                }
                return ZF0.R;
            case -1367724422:
                if (!lowerCase.equals("cancel")) {
                    return null;
                }
                return ZF0.V;
            case -948399768:
                if (!lowerCase.equals("quoted")) {
                    return null;
                }
                return ZF0.T;
            case -349730414:
                if (!lowerCase.equals("converted")) {
                    return null;
                }
                return ZF0.U;
            case -284337146:
                if (!lowerCase.equals("proposal sent")) {
                    return null;
                }
                return ZF0.T;
            case 103501:
                if (!lowerCase.equals("hot")) {
                    return null;
                }
                return ZF0.S;
            case 117724:
                if (!lowerCase.equals("win")) {
                    return null;
                }
                return ZF0.U;
            case 3079268:
                if (!lowerCase.equals("dead")) {
                    return null;
                }
                return ZF0.V;
            case 3079276:
                if (!lowerCase.equals("deal")) {
                    return null;
                }
                return ZF0.U;
            case 3089282:
                if (!lowerCase.equals("done")) {
                    return null;
                }
                return ZF0.U;
            case 3327765:
                if (!lowerCase.equals("lose")) {
                    return null;
                }
                return ZF0.V;
            case 3374075:
                if (!lowerCase.equals("naya")) {
                    return null;
                }
                return ZF0.Q;
            case 97696046:
                if (!lowerCase.equals("fresh")) {
                    return null;
                }
                return ZF0.Q;
            case 107953788:
                if (!lowerCase.equals("quote")) {
                    return null;
                }
                return ZF0.T;
            case 581949784:
                if (!lowerCase.equals("closed lost")) {
                    return null;
                }
                return ZF0.V;
            case 606175198:
                if (!lowerCase.equals("customer")) {
                    return null;
                }
                return ZF0.U;
            case 651214669:
                if (!lowerCase.equals("qualify")) {
                    return null;
                }
                return ZF0.S;
            case 837045430:
                if (!lowerCase.equals("not interested")) {
                    return null;
                }
                return ZF0.V;
            case 951526432:
                if (!lowerCase.equals("contact")) {
                    return null;
                }
                return ZF0.R;
            case 1021656283:
                if (!lowerCase.equals("ho gaya")) {
                    return null;
                }
                return ZF0.U;
            case 1094504697:
                if (!lowerCase.equals("replied")) {
                    return null;
                }
                return ZF0.R;
            case 1418333045:
                if (!lowerCase.equals("baat ho gayi")) {
                    return null;
                }
                return ZF0.R;
            case 1699578056:
                if (!lowerCase.equals("nahi hua")) {
                    return null;
                }
                return ZF0.V;
            case 1983772324:
                if (!lowerCase.equals("serious")) {
                    return null;
                }
                return ZF0.S;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Enum B(Context context, List list, CS cs) {
        C5662ln1 c5662ln1;
        int i;
        int intValue;
        if (cs instanceof C5662ln1) {
            c5662ln1 = (C5662ln1) cs;
            int i2 = c5662ln1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5662ln1.S = i2 - Integer.MIN_VALUE;
                Object obj = c5662ln1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5662ln1.S;
                if (i != 0) {
                    LX2.c(obj);
                    c5662ln1.getClass();
                    c5662ln1.S = 1;
                    obj = q(context, list, c5662ln1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                intValue = ((Number) obj).intValue();
                if (200 > intValue && intValue < 300) {
                    return EnumC5161jn1.N;
                }
                if (intValue != 400 || intValue == 413 || intValue == 422) {
                    return EnumC5161jn1.P;
                }
                if (intValue != 0) {
                    OpsUploader.V = AbstractC4244g8.j("http_", intValue);
                }
                return EnumC5161jn1.O;
            }
        }
        c5662ln1 = new C5662ln1(this, cs);
        Object obj2 = c5662ln1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5662ln1.S;
        if (i != 0) {
        }
        intValue = ((Number) obj2).intValue();
        if (200 > intValue) {
        }
        if (intValue != 400) {
        }
        return EnumC5161jn1.P;
    }

    public void D(View view, int i, int i2) {
    }

    @Override // defpackage.InterfaceC0685Go2
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.InterfaceC4551hM
    public Object i(OK1 ok1) {
        switch (this.N) {
            case 20:
                IG ig = new IG();
                RunnableC6995r8 runnableC6995r8 = new RunnableC6995r8(2);
                ReferenceQueue referenceQueue = ig.a;
                Set set = ig.b;
                set.add(new C9050zL2(ig, referenceQueue, set, runnableC6995r8));
                Thread thread = new Thread(new RunnableC2622Zf0(20, referenceQueue, set), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return ig;
            default:
                synchronized (AbstractC7106rZ2.class) {
                    byte b = (byte) (((byte) 1) | 2);
                    if (b != 3) {
                        StringBuilder sb = new StringBuilder();
                        if ((b & 1) == 0) {
                            sb.append(" enableFirelog");
                        }
                        if ((b & 2) == 0) {
                            sb.append(" firelogEventType");
                        }
                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                    }
                    QY2 qy2 = new QY2();
                    synchronized (AbstractC7106rZ2.class) {
                        try {
                            if (AbstractC7106rZ2.a == null) {
                                AbstractC7106rZ2.a = new WV2(1);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return new C7562tO2(0);
                }
                return new C7562tO2(0);
        }
    }

    public TO0 l(Context context) {
        TO0 to0 = TO0.i;
        if (to0 == null) {
            synchronized (this) {
                to0 = TO0.i;
                if (to0 == null) {
                    to0 = new TO0(context.getApplicationContext());
                    TO0.i = to0;
                }
            }
        }
        return to0;
    }

    public C0628Ga1 m(Context context) {
        C0628Ga1 c0628Ga1 = C0628Ga1.j;
        if (c0628Ga1 == null) {
            synchronized (this) {
                c0628Ga1 = C0628Ga1.j;
                if (c0628Ga1 == null) {
                    c0628Ga1 = new C0628Ga1(context.getApplicationContext(), 0);
                    C0628Ga1.j = c0628Ga1;
                }
            }
        }
        return c0628Ga1;
    }

    public C2723a32 n(Context context) {
        C2723a32 c2723a32 = C2723a32.K;
        if (c2723a32 == null) {
            synchronized (this) {
                c2723a32 = C2723a32.K;
                if (c2723a32 == null) {
                    c2723a32 = new C2723a32(context.getApplicationContext());
                    C2723a32.K = c2723a32;
                }
            }
        }
        return c2723a32;
    }

    public C2344Wn2 o(Context context) {
        C2344Wn2 c2344Wn2 = C2344Wn2.j;
        if (c2344Wn2 == null) {
            synchronized (this) {
                c2344Wn2 = C2344Wn2.j;
                if (c2344Wn2 == null) {
                    c2344Wn2 = new C2344Wn2(context.getApplicationContext());
                    C2344Wn2.j = c2344Wn2;
                }
            }
        }
        return c2344Wn2;
    }

    public C0628Ga1 p(Context context) {
        C0628Ga1 c0628Ga1 = C0628Ga1.l;
        if (c0628Ga1 == null) {
            synchronized (this) {
                c0628Ga1 = C0628Ga1.l;
                if (c0628Ga1 == null) {
                    c0628Ga1 = new C0628Ga1(context.getApplicationContext(), 1);
                    C0628Ga1.l = c0628Ga1;
                }
            }
        }
        return c0628Ga1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(47:10|(4:11|12|13|14)|15|(1:17)|18|(4:19|20|(1:22)|23)|24|(1:26)(1:190)|27|(1:29)(1:189)|30|31|32|(1:34)(1:187)|(1:36)(1:186)|37|38|(4:39|40|(2:42|(1:182)(1:45))(1:183)|46)|(4:47|48|(2:50|(2:52|(2:54|(1:56)(2:175|176))(1:178))(1:179))(1:180)|57)|(4:58|59|(1:61)(1:172)|62)|(3:63|64|65)|66|(1:68)|69|(3:70|71|72)|73|(1:75)|76|(3:77|78|79)|80|(1:82)|83|(1:85)|86|(1:88)|89|(1:91)|92|(1:94)|95|(1:97)|98|(1:100)|101|(1:103)|104|(11:105|106|107|(5:109|110|111|(1:113)|114)|(4:118|119|120|121)|(8:(12:123|124|125|126|127|128|129|130|131|132|133|134)|128|129|130|131|132|133|134)|149|124|125|126|127)) */
    /* JADX WARN: Can't wrap try/catch for region: R(78:10|11|12|13|14|15|(1:17)|18|19|20|(1:22)|23|24|(1:26)(1:190)|27|(1:29)(1:189)|30|31|32|(1:34)(1:187)|(1:36)(1:186)|37|38|39|40|(2:42|(1:182)(1:45))(1:183)|46|47|48|(2:50|(2:52|(2:54|(1:56)(2:175|176))(1:178))(1:179))(1:180)|57|(4:58|59|(1:61)(1:172)|62)|63|64|65|66|(1:68)|69|(3:70|71|72)|73|(1:75)|76|(3:77|78|79)|80|(1:82)|83|(1:85)|86|(1:88)|89|(1:91)|92|(1:94)|95|(1:97)|98|(1:100)|101|(1:103)|104|105|106|107|(5:109|110|111|(1:113)|114)|(4:118|119|120|121)|(12:123|124|125|126|127|128|129|130|131|132|133|134)|149|124|125|126|127|128|129|130|131|132|133|134) */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0434, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0441, code lost:
    
        com.getmaya.android.telemetry.OpsUploader.V = defpackage.MN2.c(r0);
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x012f, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x037d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x017f A[Catch: Exception -> 0x0186, TRY_LEAVE, TryCatch #15 {Exception -> 0x0186, blocks: (B:59:0x0175, B:172:0x017f), top: B:58:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0147 A[Catch: Exception -> 0x014b, TRY_LEAVE, TryCatch #4 {Exception -> 0x014b, blocks: (B:40:0x0131, B:182:0x0144, B:183:0x0147), top: B:39:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0119 A[Catch: Exception -> 0x012f, TryCatch #1 {Exception -> 0x012f, blocks: (B:32:0x010f, B:34:0x0119, B:36:0x011f), top: B:31:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011f A[Catch: Exception -> 0x012f, TRY_LEAVE, TryCatch #1 {Exception -> 0x012f, blocks: (B:32:0x010f, B:34:0x0119, B:36:0x011f), top: B:31:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02c4  */
    /* JADX WARN: Type inference failed for: r1v24, types: [RK1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object q(Context context, List list, CS cs) {
        C5412kn1 c5412kn1;
        EnumC7579tT enumC7579tT;
        int i;
        String str;
        String v0;
        List list2;
        C3160bo0 c3160bo0;
        Context context2;
        String str2;
        C3160bo0 c3160bo02;
        IW1 iw1;
        Object k;
        List list3;
        Context context3;
        V41 v41;
        Object rk1;
        Context context4;
        String str3;
        Object obj;
        Object obj2;
        String str4;
        String str5;
        String str6;
        Object rk12;
        String str7;
        Object rk13;
        Object obj3;
        Context context5;
        Object rk14;
        Object obj4;
        Object obj5;
        Object obj6;
        String g;
        int i2;
        String str8;
        String string;
        String rk15;
        int ordinal;
        String str9;
        String string2;
        if (cs instanceof C5412kn1) {
            c5412kn1 = (C5412kn1) cs;
            int i3 = c5412kn1.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5412kn1.X = i3 - Integer.MIN_VALUE;
                Object obj7 = c5412kn1.V;
                enumC7579tT = EnumC7579tT.N;
                i = c5412kn1.X;
                str = "";
                if (i != 0) {
                    LX2.c(obj7);
                    v0 = AbstractC1564Pa2.v0(YO2.g("V+VWCrcycZx+px+0KJfraVrjQxOoaTzAP7gC9imM4A=="), '/');
                    if (v0.length() == 0) {
                        return new Integer(0);
                    }
                    IW1 d = IW1.g.d(context);
                    try {
                        c5412kn1.Q = this;
                        c5412kn1.R = context;
                        list2 = list;
                        try {
                            c5412kn1.S = list2;
                            c5412kn1.T = v0;
                            c5412kn1.U = d;
                            c5412kn1.X = 1;
                            Object i4 = AbstractC7070rQ2.i(d.f, c5412kn1);
                            if (i4 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c3160bo02 = this;
                            iw1 = d;
                            obj7 = i4;
                            context2 = context;
                        } catch (Throwable th) {
                            th = th;
                            c3160bo0 = this;
                            context2 = context;
                            str2 = v0;
                            rk1 = new RK1(th);
                            context4 = context2;
                            Object c4159fn1 = new C4159fn1("", "", "", "");
                            if (rk1 instanceof RK1) {
                            }
                            C4159fn1 c4159fn12 = (C4159fn1) rk1;
                            string2 = Settings.Secure.getString(context4.getContentResolver(), "android_id");
                            if (string2 == null) {
                            }
                            str3 = string2;
                            String str10 = Build.MODEL;
                            if (str10 == null) {
                            }
                            String str11 = Build.MANUFACTURER;
                            if (str11 == null) {
                            }
                            int i5 = Build.VERSION.SDK_INT;
                            Object systemService = context4.getSystemService("power");
                            if (systemService instanceof PowerManager) {
                            }
                            obj = r0 != null ? Boolean.valueOf(r0.isIgnoringBatteryOptimizations(context4.getPackageName())) : null;
                            C3707e c3707e = C3707e.a;
                            int ordinal2 = C3707e.l(context4).ordinal();
                            obj2 = ordinal2 != 0 ? (ordinal2 == 2 || ordinal2 == 3) ? Boolean.FALSE : null : Boolean.TRUE;
                            C3707e c3707e2 = C3707e.a;
                            ordinal = C3707e.l(context4).ordinal();
                            if (ordinal == 0) {
                            }
                            str4 = str9;
                            C3707e c3707e3 = C3707e.a;
                            str5 = !C3707e.d(context4) ? "" : NP2.c();
                            rk12 = HP2.i(context4);
                            str6 = "unknown";
                            Object c4410gn1 = new C4410gn1(null, null, null, "", "", "", "");
                            if (rk12 instanceof RK1) {
                            }
                            C4410gn1 c4410gn12 = (C4410gn1) rk12;
                            rk13 = AbstractC3211c03.g(context4);
                            str7 = "android_id";
                            if (rk13 instanceof RK1) {
                            }
                            obj3 = (Double) rk13;
                            rk14 = Boolean.valueOf(AbstractC3211c03.a(context4));
                            context5 = context4;
                            if (rk14 instanceof RK1) {
                            }
                            obj4 = (Boolean) rk14;
                            long currentTimeMillis = System.currentTimeMillis();
                            String str12 = str2;
                            StringBuilder sb = new StringBuilder(1024);
                            sb.append("{\"device_id\":");
                            sb.append(AbstractC8816yP2.c(str3));
                            sb.append(",\"sent_at\":");
                            sb.append(AbstractC8816yP2.d(currentTimeMillis));
                            sb.append(",\"app\":{\"version\":");
                            sb.append(AbstractC8816yP2.c("5.2.67"));
                            sb.append(",\"code\":256},\"identity\":{\"license_key\":");
                            sb.append(AbstractC8816yP2.c(c4159fn12.a));
                            sb.append(",\"email\":");
                            sb.append(AbstractC8816yP2.c(""));
                            sb.append(",\"user_name\":");
                            sb.append(AbstractC8816yP2.c(c4159fn12.b));
                            sb.append(",\"phone\":");
                            sb.append(AbstractC8816yP2.c(c4159fn12.c));
                            sb.append("},\"profile\":{\"model\":");
                            sb.append(AbstractC8816yP2.c(r13));
                            sb.append(",\"oem\":");
                            sb.append(AbstractC8816yP2.c(r15));
                            sb.append(",\"android\":");
                            sb.append(i5);
                            sb.append(",\"battery_exempt\":");
                            if (obj == null) {
                            }
                            sb.append(obj);
                            sb.append(",\"a11y_bound\":");
                            if (obj2 == null) {
                            }
                            sb.append(obj2);
                            sb.append(",\"a11y_state\":");
                            sb.append(AbstractC8816yP2.c(str4));
                            sb.append(",\"autostart_mgr\":");
                            sb.append(AbstractC8816yP2.c(str5));
                            sb.append(",\"ram_gb\":");
                            if (obj3 == null) {
                            }
                            sb.append(obj3);
                            sb.append(",\"lite_mode\":");
                            if (obj4 == null) {
                            }
                            sb.append(obj4);
                            sb.append(",\"lat\":");
                            obj5 = c4410gn12.a;
                            if (obj5 == null) {
                            }
                            sb.append(obj5);
                            sb.append(",\"lon\":");
                            obj6 = c4410gn12.b;
                            if (obj6 == null) {
                            }
                            sb.append(obj6);
                            sb.append(",\"fix_age_sec\":");
                            Long l = c4410gn12.c;
                            sb.append(l != null ? l : "null");
                            sb.append(",\"area\":");
                            sb.append(AbstractC8816yP2.c(c4410gn12.d));
                            sb.append(",\"country\":");
                            sb.append(AbstractC8816yP2.c(c4410gn12.e));
                            sb.append(",\"carrier\":");
                            sb.append(AbstractC8816yP2.c(c4410gn12.f));
                            sb.append(",\"net_type\":");
                            sb.append(AbstractC8816yP2.c(c4410gn12.g));
                            sb.append("},\"events\":[]}");
                            String l2 = AbstractC2628Zg2.l(AbstractC1564Pa2.Z(sb.toString(), "[]}"), "[", SK.R(list2, ",", null, null, null, 62), "]}");
                            Charset charset = GC.a;
                            byte[] bytes = l2.getBytes(charset);
                            c3160bo0.getClass();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bytes.length / 3);
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            gZIPOutputStream.write(bytes);
                            PZ2.s(gZIPOutputStream, null);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            String valueOf = String.valueOf(System.currentTimeMillis() / 1000.0d);
                            g = YO2.g("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
                            if (g.length() != 0) {
                            }
                            OJ1 oj1 = new OJ1();
                            oj1.f(str12 + "/api/v1/ingest");
                            string = Settings.Secure.getString(context5.getContentResolver(), str7);
                            if (string != null) {
                            }
                            str8 = str6;
                            oj1.c.p("X-Ops-Device", str8);
                            oj1.c.p("X-Ops-Ts", valueOf);
                            oj1.c.p("X-Ops-Sig", str);
                            oj1.c.p("Content-Encoding", "gzip");
                            C5744m71 c5744m71 = OpsUploader.W;
                            int length = byteArray.length;
                            i2 = 0;
                            AbstractC1013Js2.c(byteArray.length, 0, length);
                            oj1.d("POST", new RJ1(c5744m71, length, byteArray, 0));
                            JK1 f = C5637lh0.b.b(oj1.a()).f();
                            int i6 = f.Q;
                            PZ2.s(f, null);
                            int i7 = i6;
                            return new Integer(i7);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        list2 = list;
                    }
                } else if (i == 1) {
                    iw1 = (IW1) c5412kn1.U;
                    v0 = c5412kn1.T;
                    list2 = c5412kn1.S;
                    context2 = c5412kn1.R;
                    c3160bo02 = c5412kn1.Q;
                    try {
                        LX2.c(obj7);
                    } catch (Throwable th3) {
                        th = th3;
                        str2 = v0;
                        c3160bo0 = c3160bo02;
                        rk1 = new RK1(th);
                        context4 = context2;
                        Object c4159fn13 = new C4159fn1("", "", "", "");
                        if (rk1 instanceof RK1) {
                        }
                        C4159fn1 c4159fn122 = (C4159fn1) rk1;
                        string2 = Settings.Secure.getString(context4.getContentResolver(), "android_id");
                        if (string2 == null) {
                        }
                        str3 = string2;
                        String str102 = Build.MODEL;
                        if (str102 == null) {
                        }
                        String str112 = Build.MANUFACTURER;
                        if (str112 == null) {
                        }
                        int i52 = Build.VERSION.SDK_INT;
                        Object systemService2 = context4.getSystemService("power");
                        if (systemService2 instanceof PowerManager) {
                        }
                        obj = r0 != null ? Boolean.valueOf(r0.isIgnoringBatteryOptimizations(context4.getPackageName())) : null;
                        C3707e c3707e4 = C3707e.a;
                        int ordinal22 = C3707e.l(context4).ordinal();
                        obj2 = ordinal22 != 0 ? (ordinal22 == 2 || ordinal22 == 3) ? Boolean.FALSE : null : Boolean.TRUE;
                        C3707e c3707e22 = C3707e.a;
                        ordinal = C3707e.l(context4).ordinal();
                        if (ordinal == 0) {
                        }
                        str4 = str9;
                        C3707e c3707e32 = C3707e.a;
                        str5 = !C3707e.d(context4) ? "" : NP2.c();
                        rk12 = HP2.i(context4);
                        str6 = "unknown";
                        Object c4410gn13 = new C4410gn1(null, null, null, "", "", "", "");
                        if (rk12 instanceof RK1) {
                        }
                        C4410gn1 c4410gn122 = (C4410gn1) rk12;
                        rk13 = AbstractC3211c03.g(context4);
                        str7 = "android_id";
                        if (rk13 instanceof RK1) {
                        }
                        obj3 = (Double) rk13;
                        rk14 = Boolean.valueOf(AbstractC3211c03.a(context4));
                        context5 = context4;
                        if (rk14 instanceof RK1) {
                        }
                        obj4 = (Boolean) rk14;
                        long currentTimeMillis2 = System.currentTimeMillis();
                        String str122 = str2;
                        StringBuilder sb2 = new StringBuilder(1024);
                        sb2.append("{\"device_id\":");
                        sb2.append(AbstractC8816yP2.c(str3));
                        sb2.append(",\"sent_at\":");
                        sb2.append(AbstractC8816yP2.d(currentTimeMillis2));
                        sb2.append(",\"app\":{\"version\":");
                        sb2.append(AbstractC8816yP2.c("5.2.67"));
                        sb2.append(",\"code\":256},\"identity\":{\"license_key\":");
                        sb2.append(AbstractC8816yP2.c(c4159fn122.a));
                        sb2.append(",\"email\":");
                        sb2.append(AbstractC8816yP2.c(""));
                        sb2.append(",\"user_name\":");
                        sb2.append(AbstractC8816yP2.c(c4159fn122.b));
                        sb2.append(",\"phone\":");
                        sb2.append(AbstractC8816yP2.c(c4159fn122.c));
                        sb2.append("},\"profile\":{\"model\":");
                        sb2.append(AbstractC8816yP2.c(r13));
                        sb2.append(",\"oem\":");
                        sb2.append(AbstractC8816yP2.c(r15));
                        sb2.append(",\"android\":");
                        sb2.append(i52);
                        sb2.append(",\"battery_exempt\":");
                        if (obj == null) {
                        }
                        sb2.append(obj);
                        sb2.append(",\"a11y_bound\":");
                        if (obj2 == null) {
                        }
                        sb2.append(obj2);
                        sb2.append(",\"a11y_state\":");
                        sb2.append(AbstractC8816yP2.c(str4));
                        sb2.append(",\"autostart_mgr\":");
                        sb2.append(AbstractC8816yP2.c(str5));
                        sb2.append(",\"ram_gb\":");
                        if (obj3 == null) {
                        }
                        sb2.append(obj3);
                        sb2.append(",\"lite_mode\":");
                        if (obj4 == null) {
                        }
                        sb2.append(obj4);
                        sb2.append(",\"lat\":");
                        obj5 = c4410gn122.a;
                        if (obj5 == null) {
                        }
                        sb2.append(obj5);
                        sb2.append(",\"lon\":");
                        obj6 = c4410gn122.b;
                        if (obj6 == null) {
                        }
                        sb2.append(obj6);
                        sb2.append(",\"fix_age_sec\":");
                        Long l3 = c4410gn122.c;
                        sb2.append(l3 != null ? l3 : "null");
                        sb2.append(",\"area\":");
                        sb2.append(AbstractC8816yP2.c(c4410gn122.d));
                        sb2.append(",\"country\":");
                        sb2.append(AbstractC8816yP2.c(c4410gn122.e));
                        sb2.append(",\"carrier\":");
                        sb2.append(AbstractC8816yP2.c(c4410gn122.f));
                        sb2.append(",\"net_type\":");
                        sb2.append(AbstractC8816yP2.c(c4410gn122.g));
                        sb2.append("},\"events\":[]}");
                        String l22 = AbstractC2628Zg2.l(AbstractC1564Pa2.Z(sb2.toString(), "[]}"), "[", SK.R(list2, ",", null, null, null, 62), "]}");
                        Charset charset2 = GC.a;
                        byte[] bytes2 = l22.getBytes(charset2);
                        c3160bo0.getClass();
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(bytes2.length / 3);
                        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream2);
                        gZIPOutputStream2.write(bytes2);
                        PZ2.s(gZIPOutputStream2, null);
                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                        String valueOf2 = String.valueOf(System.currentTimeMillis() / 1000.0d);
                        g = YO2.g("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
                        if (g.length() != 0) {
                        }
                        OJ1 oj12 = new OJ1();
                        oj12.f(str122 + "/api/v1/ingest");
                        string = Settings.Secure.getString(context5.getContentResolver(), str7);
                        if (string != null) {
                        }
                        str8 = str6;
                        oj12.c.p("X-Ops-Device", str8);
                        oj12.c.p("X-Ops-Ts", valueOf2);
                        oj12.c.p("X-Ops-Sig", str);
                        oj12.c.p("Content-Encoding", "gzip");
                        C5744m71 c5744m712 = OpsUploader.W;
                        int length2 = byteArray2.length;
                        i2 = 0;
                        AbstractC1013Js2.c(byteArray2.length, 0, length2);
                        oj12.d("POST", new RJ1(c5744m712, length2, byteArray2, 0));
                        JK1 f2 = C5637lh0.b.b(oj12.a()).f();
                        int i62 = f2.Q;
                        PZ2.s(f2, null);
                        int i72 = i62;
                        return new Integer(i72);
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v41 = (V41) c5412kn1.U;
                    str2 = c5412kn1.T;
                    list3 = c5412kn1.S;
                    context3 = c5412kn1.R;
                    c3160bo0 = c5412kn1.Q;
                    try {
                        LX2.c(obj7);
                        rk1 = new C4159fn1((String) obj7, "", v41.h, v41.i);
                        context4 = context3;
                        list2 = list3;
                    } catch (Throwable th4) {
                        th = th4;
                        context2 = context3;
                        list2 = list3;
                        rk1 = new RK1(th);
                        context4 = context2;
                        Object c4159fn132 = new C4159fn1("", "", "", "");
                        if (rk1 instanceof RK1) {
                        }
                        C4159fn1 c4159fn1222 = (C4159fn1) rk1;
                        string2 = Settings.Secure.getString(context4.getContentResolver(), "android_id");
                        if (string2 == null) {
                        }
                        str3 = string2;
                        String str1022 = Build.MODEL;
                        if (str1022 == null) {
                        }
                        String str1122 = Build.MANUFACTURER;
                        if (str1122 == null) {
                        }
                        int i522 = Build.VERSION.SDK_INT;
                        Object systemService22 = context4.getSystemService("power");
                        if (systemService22 instanceof PowerManager) {
                        }
                        obj = r0 != null ? Boolean.valueOf(r0.isIgnoringBatteryOptimizations(context4.getPackageName())) : null;
                        C3707e c3707e42 = C3707e.a;
                        int ordinal222 = C3707e.l(context4).ordinal();
                        obj2 = ordinal222 != 0 ? (ordinal222 == 2 || ordinal222 == 3) ? Boolean.FALSE : null : Boolean.TRUE;
                        C3707e c3707e222 = C3707e.a;
                        ordinal = C3707e.l(context4).ordinal();
                        if (ordinal == 0) {
                        }
                        str4 = str9;
                        C3707e c3707e322 = C3707e.a;
                        str5 = !C3707e.d(context4) ? "" : NP2.c();
                        rk12 = HP2.i(context4);
                        str6 = "unknown";
                        Object c4410gn132 = new C4410gn1(null, null, null, "", "", "", "");
                        if (rk12 instanceof RK1) {
                        }
                        C4410gn1 c4410gn1222 = (C4410gn1) rk12;
                        rk13 = AbstractC3211c03.g(context4);
                        str7 = "android_id";
                        if (rk13 instanceof RK1) {
                        }
                        obj3 = (Double) rk13;
                        rk14 = Boolean.valueOf(AbstractC3211c03.a(context4));
                        context5 = context4;
                        if (rk14 instanceof RK1) {
                        }
                        obj4 = (Boolean) rk14;
                        long currentTimeMillis22 = System.currentTimeMillis();
                        String str1222 = str2;
                        StringBuilder sb22 = new StringBuilder(1024);
                        sb22.append("{\"device_id\":");
                        sb22.append(AbstractC8816yP2.c(str3));
                        sb22.append(",\"sent_at\":");
                        sb22.append(AbstractC8816yP2.d(currentTimeMillis22));
                        sb22.append(",\"app\":{\"version\":");
                        sb22.append(AbstractC8816yP2.c("5.2.67"));
                        sb22.append(",\"code\":256},\"identity\":{\"license_key\":");
                        sb22.append(AbstractC8816yP2.c(c4159fn1222.a));
                        sb22.append(",\"email\":");
                        sb22.append(AbstractC8816yP2.c(""));
                        sb22.append(",\"user_name\":");
                        sb22.append(AbstractC8816yP2.c(c4159fn1222.b));
                        sb22.append(",\"phone\":");
                        sb22.append(AbstractC8816yP2.c(c4159fn1222.c));
                        sb22.append("},\"profile\":{\"model\":");
                        sb22.append(AbstractC8816yP2.c(r13));
                        sb22.append(",\"oem\":");
                        sb22.append(AbstractC8816yP2.c(r15));
                        sb22.append(",\"android\":");
                        sb22.append(i522);
                        sb22.append(",\"battery_exempt\":");
                        if (obj == null) {
                        }
                        sb22.append(obj);
                        sb22.append(",\"a11y_bound\":");
                        if (obj2 == null) {
                        }
                        sb22.append(obj2);
                        sb22.append(",\"a11y_state\":");
                        sb22.append(AbstractC8816yP2.c(str4));
                        sb22.append(",\"autostart_mgr\":");
                        sb22.append(AbstractC8816yP2.c(str5));
                        sb22.append(",\"ram_gb\":");
                        if (obj3 == null) {
                        }
                        sb22.append(obj3);
                        sb22.append(",\"lite_mode\":");
                        if (obj4 == null) {
                        }
                        sb22.append(obj4);
                        sb22.append(",\"lat\":");
                        obj5 = c4410gn1222.a;
                        if (obj5 == null) {
                        }
                        sb22.append(obj5);
                        sb22.append(",\"lon\":");
                        obj6 = c4410gn1222.b;
                        if (obj6 == null) {
                        }
                        sb22.append(obj6);
                        sb22.append(",\"fix_age_sec\":");
                        Long l32 = c4410gn1222.c;
                        sb22.append(l32 != null ? l32 : "null");
                        sb22.append(",\"area\":");
                        sb22.append(AbstractC8816yP2.c(c4410gn1222.d));
                        sb22.append(",\"country\":");
                        sb22.append(AbstractC8816yP2.c(c4410gn1222.e));
                        sb22.append(",\"carrier\":");
                        sb22.append(AbstractC8816yP2.c(c4410gn1222.f));
                        sb22.append(",\"net_type\":");
                        sb22.append(AbstractC8816yP2.c(c4410gn1222.g));
                        sb22.append("},\"events\":[]}");
                        String l222 = AbstractC2628Zg2.l(AbstractC1564Pa2.Z(sb22.toString(), "[]}"), "[", SK.R(list2, ",", null, null, null, 62), "]}");
                        Charset charset22 = GC.a;
                        byte[] bytes22 = l222.getBytes(charset22);
                        c3160bo0.getClass();
                        ByteArrayOutputStream byteArrayOutputStream22 = new ByteArrayOutputStream(bytes22.length / 3);
                        GZIPOutputStream gZIPOutputStream22 = new GZIPOutputStream(byteArrayOutputStream22);
                        gZIPOutputStream22.write(bytes22);
                        PZ2.s(gZIPOutputStream22, null);
                        byte[] byteArray22 = byteArrayOutputStream22.toByteArray();
                        String valueOf22 = String.valueOf(System.currentTimeMillis() / 1000.0d);
                        g = YO2.g("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
                        if (g.length() != 0) {
                        }
                        OJ1 oj122 = new OJ1();
                        oj122.f(str1222 + "/api/v1/ingest");
                        try {
                            string = Settings.Secure.getString(context5.getContentResolver(), str7);
                            if (string != null) {
                            }
                        } catch (Exception unused) {
                        }
                        str8 = str6;
                        oj122.c.p("X-Ops-Device", str8);
                        oj122.c.p("X-Ops-Ts", valueOf22);
                        oj122.c.p("X-Ops-Sig", str);
                        oj122.c.p("Content-Encoding", "gzip");
                        C5744m71 c5744m7122 = OpsUploader.W;
                        int length22 = byteArray22.length;
                        i2 = 0;
                        AbstractC1013Js2.c(byteArray22.length, 0, length22);
                        oj122.d("POST", new RJ1(c5744m7122, length22, byteArray22, 0));
                        JK1 f22 = C5637lh0.b.b(oj122.a()).f();
                        int i622 = f22.Q;
                        PZ2.s(f22, null);
                        int i722 = i622;
                        return new Integer(i722);
                    }
                    Object c4159fn1322 = new C4159fn1("", "", "", "");
                    if (rk1 instanceof RK1) {
                        rk1 = c4159fn1322;
                    }
                    C4159fn1 c4159fn12222 = (C4159fn1) rk1;
                    try {
                        string2 = Settings.Secure.getString(context4.getContentResolver(), "android_id");
                        if (string2 == null) {
                            string2 = "unknown";
                        }
                        str3 = string2;
                    } catch (Exception unused2) {
                        str3 = "unknown";
                    }
                    String str10222 = Build.MODEL;
                    String str13 = str10222 == null ? "" : str10222;
                    String str11222 = Build.MANUFACTURER;
                    String str14 = str11222 == null ? "" : str11222;
                    int i5222 = Build.VERSION.SDK_INT;
                    Object systemService222 = context4.getSystemService("power");
                    PowerManager powerManager = systemService222 instanceof PowerManager ? (PowerManager) systemService222 : null;
                    obj = powerManager != null ? Boolean.valueOf(powerManager.isIgnoringBatteryOptimizations(context4.getPackageName())) : null;
                    try {
                        C3707e c3707e422 = C3707e.a;
                        int ordinal2222 = C3707e.l(context4).ordinal();
                        obj2 = ordinal2222 != 0 ? (ordinal2222 == 2 || ordinal2222 == 3) ? Boolean.FALSE : null : Boolean.TRUE;
                    } catch (Exception unused3) {
                        obj2 = null;
                    }
                    try {
                        C3707e c3707e2222 = C3707e.a;
                        ordinal = C3707e.l(context4).ordinal();
                        if (ordinal == 0) {
                            str9 = "ready";
                        } else if (ordinal == 1) {
                            str9 = "rebinding";
                        } else if (ordinal == 2) {
                            str9 = "stopped";
                        } else {
                            if (ordinal != 3) {
                                throw new RuntimeException();
                            }
                            str9 = "off";
                        }
                        str4 = str9;
                    } catch (Exception unused4) {
                        str4 = "";
                    }
                    try {
                        C3707e c3707e3222 = C3707e.a;
                        str5 = !C3707e.d(context4) ? "" : NP2.c();
                    } catch (Exception unused5) {
                        str5 = "";
                    }
                    try {
                        rk12 = HP2.i(context4);
                        str6 = "unknown";
                    } catch (Throwable th5) {
                        str6 = "unknown";
                        rk12 = new RK1(th5);
                    }
                    Object c4410gn1322 = new C4410gn1(null, null, null, "", "", "", "");
                    if (rk12 instanceof RK1) {
                        rk12 = c4410gn1322;
                    }
                    C4410gn1 c4410gn12222 = (C4410gn1) rk12;
                    try {
                        rk13 = AbstractC3211c03.g(context4);
                        str7 = "android_id";
                    } catch (Throwable th6) {
                        str7 = "android_id";
                        rk13 = new RK1(th6);
                    }
                    if (rk13 instanceof RK1) {
                        rk13 = null;
                    }
                    obj3 = (Double) rk13;
                    try {
                        rk14 = Boolean.valueOf(AbstractC3211c03.a(context4));
                        context5 = context4;
                    } catch (Throwable th7) {
                        context5 = context4;
                        rk14 = new RK1(th7);
                    }
                    if (rk14 instanceof RK1) {
                        rk14 = null;
                    }
                    obj4 = (Boolean) rk14;
                    long currentTimeMillis222 = System.currentTimeMillis();
                    String str12222 = str2;
                    StringBuilder sb222 = new StringBuilder(1024);
                    sb222.append("{\"device_id\":");
                    sb222.append(AbstractC8816yP2.c(str3));
                    sb222.append(",\"sent_at\":");
                    sb222.append(AbstractC8816yP2.d(currentTimeMillis222));
                    sb222.append(",\"app\":{\"version\":");
                    sb222.append(AbstractC8816yP2.c("5.2.67"));
                    sb222.append(",\"code\":256},\"identity\":{\"license_key\":");
                    sb222.append(AbstractC8816yP2.c(c4159fn12222.a));
                    sb222.append(",\"email\":");
                    sb222.append(AbstractC8816yP2.c(""));
                    sb222.append(",\"user_name\":");
                    sb222.append(AbstractC8816yP2.c(c4159fn12222.b));
                    sb222.append(",\"phone\":");
                    sb222.append(AbstractC8816yP2.c(c4159fn12222.c));
                    sb222.append("},\"profile\":{\"model\":");
                    sb222.append(AbstractC8816yP2.c(str13));
                    sb222.append(",\"oem\":");
                    sb222.append(AbstractC8816yP2.c(str14));
                    sb222.append(",\"android\":");
                    sb222.append(i5222);
                    sb222.append(",\"battery_exempt\":");
                    if (obj == null) {
                        obj = "null";
                    }
                    sb222.append(obj);
                    sb222.append(",\"a11y_bound\":");
                    if (obj2 == null) {
                        obj2 = "null";
                    }
                    sb222.append(obj2);
                    sb222.append(",\"a11y_state\":");
                    sb222.append(AbstractC8816yP2.c(str4));
                    sb222.append(",\"autostart_mgr\":");
                    sb222.append(AbstractC8816yP2.c(str5));
                    sb222.append(",\"ram_gb\":");
                    if (obj3 == null) {
                        obj3 = "null";
                    }
                    sb222.append(obj3);
                    sb222.append(",\"lite_mode\":");
                    if (obj4 == null) {
                        obj4 = "null";
                    }
                    sb222.append(obj4);
                    sb222.append(",\"lat\":");
                    obj5 = c4410gn12222.a;
                    if (obj5 == null) {
                        obj5 = "null";
                    }
                    sb222.append(obj5);
                    sb222.append(",\"lon\":");
                    obj6 = c4410gn12222.b;
                    if (obj6 == null) {
                        obj6 = "null";
                    }
                    sb222.append(obj6);
                    sb222.append(",\"fix_age_sec\":");
                    Long l322 = c4410gn12222.c;
                    sb222.append(l322 != null ? l322 : "null");
                    sb222.append(",\"area\":");
                    sb222.append(AbstractC8816yP2.c(c4410gn12222.d));
                    sb222.append(",\"country\":");
                    sb222.append(AbstractC8816yP2.c(c4410gn12222.e));
                    sb222.append(",\"carrier\":");
                    sb222.append(AbstractC8816yP2.c(c4410gn12222.f));
                    sb222.append(",\"net_type\":");
                    sb222.append(AbstractC8816yP2.c(c4410gn12222.g));
                    sb222.append("},\"events\":[]}");
                    String l2222 = AbstractC2628Zg2.l(AbstractC1564Pa2.Z(sb222.toString(), "[]}"), "[", SK.R(list2, ",", null, null, null, 62), "]}");
                    Charset charset222 = GC.a;
                    byte[] bytes222 = l2222.getBytes(charset222);
                    c3160bo0.getClass();
                    ByteArrayOutputStream byteArrayOutputStream222 = new ByteArrayOutputStream(bytes222.length / 3);
                    GZIPOutputStream gZIPOutputStream222 = new GZIPOutputStream(byteArrayOutputStream222);
                    try {
                        gZIPOutputStream222.write(bytes222);
                        PZ2.s(gZIPOutputStream222, null);
                        byte[] byteArray222 = byteArrayOutputStream222.toByteArray();
                        String valueOf222 = String.valueOf(System.currentTimeMillis() / 1000.0d);
                        g = YO2.g("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
                        if (g.length() != 0) {
                            try {
                                Mac mac = Mac.getInstance("HmacSHA256");
                                mac.init(new SecretKeySpec(g.getBytes(charset222), "HmacSHA256"));
                                mac.update(valueOf222.getBytes(charset222));
                                mac.update((byte) 46);
                                mac.update(byteArray222);
                                rk15 = AbstractC6140ni.y(mac.doFinal(), "", null, null, C0644Ge1.r0, 30);
                            } catch (Throwable th8) {
                                rk15 = new RK1(th8);
                            }
                            str = rk15 instanceof RK1 ? "" : rk15;
                        }
                        try {
                            OJ1 oj1222 = new OJ1();
                            oj1222.f(str12222 + "/api/v1/ingest");
                            string = Settings.Secure.getString(context5.getContentResolver(), str7);
                        } catch (Throwable th9) {
                            th = th9;
                            i2 = 0;
                        }
                        try {
                            if (string != null) {
                                str8 = string;
                                oj1222.c.p("X-Ops-Device", str8);
                                oj1222.c.p("X-Ops-Ts", valueOf222);
                                oj1222.c.p("X-Ops-Sig", str);
                                oj1222.c.p("Content-Encoding", "gzip");
                                C5744m71 c5744m71222 = OpsUploader.W;
                                int length222 = byteArray222.length;
                                i2 = 0;
                                AbstractC1013Js2.c(byteArray222.length, 0, length222);
                                oj1222.d("POST", new RJ1(c5744m71222, length222, byteArray222, 0));
                                JK1 f222 = C5637lh0.b.b(oj1222.a()).f();
                                int i6222 = f222.Q;
                                PZ2.s(f222, null);
                                int i7222 = i6222;
                                return new Integer(i7222);
                            }
                            int i62222 = f222.Q;
                            PZ2.s(f222, null);
                            int i72222 = i62222;
                            return new Integer(i72222);
                        } finally {
                        }
                        str8 = str6;
                        oj1222.c.p("X-Ops-Device", str8);
                        oj1222.c.p("X-Ops-Ts", valueOf222);
                        oj1222.c.p("X-Ops-Sig", str);
                        oj1222.c.p("Content-Encoding", "gzip");
                        C5744m71 c5744m712222 = OpsUploader.W;
                        int length2222 = byteArray222.length;
                        i2 = 0;
                        AbstractC1013Js2.c(byteArray222.length, 0, length2222);
                        oj1222.d("POST", new RJ1(c5744m712222, length2222, byteArray222, 0));
                        JK1 f2222 = C5637lh0.b.b(oj1222.a()).f();
                    } finally {
                    }
                }
                V41 v412 = (V41) obj7;
                c5412kn1.Q = c3160bo02;
                c5412kn1.R = context2;
                c5412kn1.S = list2;
                c5412kn1.T = v0;
                c5412kn1.U = v412;
                c5412kn1.X = 2;
                k = iw1.k(c5412kn1);
                if (k != enumC7579tT) {
                    return enumC7579tT;
                }
                str2 = v0;
                list3 = list2;
                context3 = context2;
                c3160bo0 = c3160bo02;
                v41 = v412;
                obj7 = k;
                rk1 = new C4159fn1((String) obj7, "", v41.h, v41.i);
                context4 = context3;
                list2 = list3;
                Object c4159fn13222 = new C4159fn1("", "", "", "");
                if (rk1 instanceof RK1) {
                }
                C4159fn1 c4159fn122222 = (C4159fn1) rk1;
                string2 = Settings.Secure.getString(context4.getContentResolver(), "android_id");
                if (string2 == null) {
                }
                str3 = string2;
                String str102222 = Build.MODEL;
                if (str102222 == null) {
                }
                String str112222 = Build.MANUFACTURER;
                if (str112222 == null) {
                }
                int i52222 = Build.VERSION.SDK_INT;
                Object systemService2222 = context4.getSystemService("power");
                if (systemService2222 instanceof PowerManager) {
                }
                obj = powerManager != null ? Boolean.valueOf(powerManager.isIgnoringBatteryOptimizations(context4.getPackageName())) : null;
                C3707e c3707e4222 = C3707e.a;
                int ordinal22222 = C3707e.l(context4).ordinal();
                obj2 = ordinal22222 != 0 ? (ordinal22222 == 2 || ordinal22222 == 3) ? Boolean.FALSE : null : Boolean.TRUE;
                C3707e c3707e22222 = C3707e.a;
                ordinal = C3707e.l(context4).ordinal();
                if (ordinal == 0) {
                }
                str4 = str9;
                C3707e c3707e32222 = C3707e.a;
                str5 = !C3707e.d(context4) ? "" : NP2.c();
                rk12 = HP2.i(context4);
                str6 = "unknown";
                Object c4410gn13222 = new C4410gn1(null, null, null, "", "", "", "");
                if (rk12 instanceof RK1) {
                }
                C4410gn1 c4410gn122222 = (C4410gn1) rk12;
                rk13 = AbstractC3211c03.g(context4);
                str7 = "android_id";
                if (rk13 instanceof RK1) {
                }
                obj3 = (Double) rk13;
                rk14 = Boolean.valueOf(AbstractC3211c03.a(context4));
                context5 = context4;
                if (rk14 instanceof RK1) {
                }
                obj4 = (Boolean) rk14;
                long currentTimeMillis2222 = System.currentTimeMillis();
                String str122222 = str2;
                StringBuilder sb2222 = new StringBuilder(1024);
                sb2222.append("{\"device_id\":");
                sb2222.append(AbstractC8816yP2.c(str3));
                sb2222.append(",\"sent_at\":");
                sb2222.append(AbstractC8816yP2.d(currentTimeMillis2222));
                sb2222.append(",\"app\":{\"version\":");
                sb2222.append(AbstractC8816yP2.c("5.2.67"));
                sb2222.append(",\"code\":256},\"identity\":{\"license_key\":");
                sb2222.append(AbstractC8816yP2.c(c4159fn122222.a));
                sb2222.append(",\"email\":");
                sb2222.append(AbstractC8816yP2.c(""));
                sb2222.append(",\"user_name\":");
                sb2222.append(AbstractC8816yP2.c(c4159fn122222.b));
                sb2222.append(",\"phone\":");
                sb2222.append(AbstractC8816yP2.c(c4159fn122222.c));
                sb2222.append("},\"profile\":{\"model\":");
                sb2222.append(AbstractC8816yP2.c(str13));
                sb2222.append(",\"oem\":");
                sb2222.append(AbstractC8816yP2.c(str14));
                sb2222.append(",\"android\":");
                sb2222.append(i52222);
                sb2222.append(",\"battery_exempt\":");
                if (obj == null) {
                }
                sb2222.append(obj);
                sb2222.append(",\"a11y_bound\":");
                if (obj2 == null) {
                }
                sb2222.append(obj2);
                sb2222.append(",\"a11y_state\":");
                sb2222.append(AbstractC8816yP2.c(str4));
                sb2222.append(",\"autostart_mgr\":");
                sb2222.append(AbstractC8816yP2.c(str5));
                sb2222.append(",\"ram_gb\":");
                if (obj3 == null) {
                }
                sb2222.append(obj3);
                sb2222.append(",\"lite_mode\":");
                if (obj4 == null) {
                }
                sb2222.append(obj4);
                sb2222.append(",\"lat\":");
                obj5 = c4410gn122222.a;
                if (obj5 == null) {
                }
                sb2222.append(obj5);
                sb2222.append(",\"lon\":");
                obj6 = c4410gn122222.b;
                if (obj6 == null) {
                }
                sb2222.append(obj6);
                sb2222.append(",\"fix_age_sec\":");
                Long l3222 = c4410gn122222.c;
                sb2222.append(l3222 != null ? l3222 : "null");
                sb2222.append(",\"area\":");
                sb2222.append(AbstractC8816yP2.c(c4410gn122222.d));
                sb2222.append(",\"country\":");
                sb2222.append(AbstractC8816yP2.c(c4410gn122222.e));
                sb2222.append(",\"carrier\":");
                sb2222.append(AbstractC8816yP2.c(c4410gn122222.f));
                sb2222.append(",\"net_type\":");
                sb2222.append(AbstractC8816yP2.c(c4410gn122222.g));
                sb2222.append("},\"events\":[]}");
                String l22222 = AbstractC2628Zg2.l(AbstractC1564Pa2.Z(sb2222.toString(), "[]}"), "[", SK.R(list2, ",", null, null, null, 62), "]}");
                Charset charset2222 = GC.a;
                byte[] bytes2222 = l22222.getBytes(charset2222);
                c3160bo0.getClass();
                ByteArrayOutputStream byteArrayOutputStream2222 = new ByteArrayOutputStream(bytes2222.length / 3);
                GZIPOutputStream gZIPOutputStream2222 = new GZIPOutputStream(byteArrayOutputStream2222);
                gZIPOutputStream2222.write(bytes2222);
                PZ2.s(gZIPOutputStream2222, null);
                byte[] byteArray2222 = byteArrayOutputStream2222.toByteArray();
                String valueOf2222 = String.valueOf(System.currentTimeMillis() / 1000.0d);
                g = YO2.g("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
                if (g.length() != 0) {
                }
                OJ1 oj12222 = new OJ1();
                oj12222.f(str122222 + "/api/v1/ingest");
                string = Settings.Secure.getString(context5.getContentResolver(), str7);
                if (string != null) {
                }
                str8 = str6;
                oj12222.c.p("X-Ops-Device", str8);
                oj12222.c.p("X-Ops-Ts", valueOf2222);
                oj12222.c.p("X-Ops-Sig", str);
                oj12222.c.p("Content-Encoding", "gzip");
                C5744m71 c5744m7122222 = OpsUploader.W;
                int length22222 = byteArray2222.length;
                i2 = 0;
                AbstractC1013Js2.c(byteArray2222.length, 0, length22222);
                oj12222.d("POST", new RJ1(c5744m7122222, length22222, byteArray2222, 0));
                JK1 f22222 = C5637lh0.b.b(oj12222.a()).f();
                int i622222 = f22222.Q;
                PZ2.s(f22222, null);
                int i722222 = i622222;
                return new Integer(i722222);
            }
        }
        c5412kn1 = new C5412kn1(this, cs);
        Object obj72 = c5412kn1.V;
        enumC7579tT = EnumC7579tT.N;
        i = c5412kn1.X;
        str = "";
        if (i != 0) {
        }
        V41 v4122 = (V41) obj72;
        c5412kn1.Q = c3160bo02;
        c5412kn1.R = context2;
        c5412kn1.S = list2;
        c5412kn1.T = v0;
        c5412kn1.U = v4122;
        c5412kn1.X = 2;
        k = iw1.k(c5412kn1);
        if (k != enumC7579tT) {
        }
    }

    public String toString() {
        switch (this.N) {
            case 15:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0077 -> B:11:0x007a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object w(CS cs, Context context, String str) {
        C3088bW0 c3088bW0;
        int i;
        int i2;
        int i3;
        String str2;
        if (cs instanceof C3088bW0) {
            c3088bW0 = (C3088bW0) cs;
            int i4 = c3088bW0.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3088bW0.V = i4 - Integer.MIN_VALUE;
                Object obj = c3088bW0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3088bW0.V;
                if (i != 0) {
                    LX2.c(obj);
                    E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SCANNER_ON"));
                    i2 = 0;
                    i3 = 40;
                    str2 = str;
                    if (i2 >= i3) {
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c3088bW0.S;
                    i3 = c3088bW0.R;
                    String str3 = c3088bW0.Q;
                    LX2.c(obj);
                    str2 = str3;
                    i2++;
                    if (i2 >= i3) {
                        return Boolean.FALSE;
                    }
                    MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                    if (mayaForegroundService != null) {
                        c3088bW0.Q = null;
                        c3088bW0.V = 1;
                        obj = MayaForegroundService.x0(c3088bW0, mayaForegroundService, str2);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    c3088bW0.Q = str2;
                    c3088bW0.R = i3;
                    c3088bW0.S = i2;
                    c3088bW0.V = 2;
                    if (AbstractC4040fJ2.d(75L, c3088bW0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i2++;
                    if (i2 >= i3) {
                    }
                }
            }
        }
        c3088bW0 = new C3088bW0(this, cs);
        Object obj2 = c3088bW0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3088bW0.V;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object x(String str, CS cs) {
        C3338cW0 c3338cW0;
        Object obj;
        int i;
        if (cs instanceof C3338cW0) {
            c3338cW0 = (C3338cW0) cs;
            int i2 = c3338cW0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3338cW0.S = i2 - Integer.MIN_VALUE;
                obj = c3338cW0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3338cW0.S;
                boolean z = false;
                if (i != 0) {
                    LX2.c(obj);
                    MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                    if (mayaForegroundService != null) {
                        c3338cW0.S = 1;
                        obj = MayaForegroundService.y0(c3338cW0, mayaForegroundService, str);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                if (((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }
        c3338cW0 = new C3338cW0(this, cs);
        obj = c3338cW0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3338cW0.S;
        boolean z2 = false;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object y(String str, CS cs) {
        C3589dW0 c3589dW0;
        Object obj;
        int i;
        if (cs instanceof C3589dW0) {
            c3589dW0 = (C3589dW0) cs;
            int i2 = c3589dW0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3589dW0.S = i2 - Integer.MIN_VALUE;
                obj = c3589dW0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3589dW0.S;
                boolean z = false;
                if (i != 0) {
                    LX2.c(obj);
                    MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                    if (mayaForegroundService != null) {
                        c3589dW0.S = 1;
                        obj = MayaForegroundService.z0(mayaForegroundService, str, 0, c3589dW0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                if (((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }
        c3589dW0 = new C3589dW0(this, cs);
        obj = c3589dW0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3589dW0.S;
        boolean z2 = false;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object z(CS cs) {
        C3839eW0 c3839eW0;
        Object obj;
        int i;
        if (cs instanceof C3839eW0) {
            c3839eW0 = (C3839eW0) cs;
            int i2 = c3839eW0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3839eW0.S = i2 - Integer.MIN_VALUE;
                obj = c3839eW0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3839eW0.S;
                boolean z = false;
                if (i != 0) {
                    LX2.c(obj);
                    MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                    if (mayaForegroundService != null) {
                        c3839eW0.S = 1;
                        obj = MayaForegroundService.A0(mayaForegroundService, c3839eW0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                if (((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }
        c3839eW0 = new C3839eW0(this, cs);
        obj = c3839eW0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3839eW0.S;
        boolean z2 = false;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        return Boolean.valueOf(z2);
    }
}
