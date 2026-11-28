package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class BP2 {
    public static final C3160bo0 a = new C3160bo0(15);

    public static final void a(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, TO to, int i) {
        int i2;
        int i3;
        to.d0(-1487534006);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0543Ff0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0543Ff02) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && to.F()) {
            to.V();
            i3 = i;
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            to.b0(-453919390);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = C7996v80.b.F(applicationContext);
                to.l0(Q);
            }
            C7996v80 c7996v80 = (C7996v80) Q;
            Object k = AbstractC2628Zg2.k(-453917635, to, false);
            if (k == c0767Hj0) {
                k = AbstractC5717m03.i(0);
                to.l0(k);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k;
            to.r(false);
            int h = c2663Zp1.h();
            AbstractC5106jZ2.k(M03.z0(), p13.g(R.string.settings_safety_ffeat_tg_title, to), null, p13.g(R.string.settings_safety_ffeat_tg_subtitle, to), 0L, null, false, "face_lock.touch_guard_face", AbstractC1416Np2.o(899674219, to, new M70(h, c7996v80, interfaceC0543Ff02, c2663Zp1, 0)), to, 113246208, 116);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 16;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            i3 = i;
            AbstractC5106jZ2.k(RY2.a(), p13.g(R.string.settings_safety_ffeat_vg_title, to), null, p13.g(R.string.settings_safety_ffeat_vg_subtitle, to), 0L, null, false, "face_lock.guard_mode", AbstractC1416Np2.o(-1101117612, to, new M70(h, c7996v80, interfaceC0543Ff02, c2663Zp1, 1)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            to.b0(-453843412);
            boolean e = to.e(h);
            Object Q2 = to.Q();
            if (e || Q2 == c0767Hj0) {
                Q2 = Boolean.valueOf(Settings.canDrawOverlays(applicationContext));
                to.l0(Q2);
            }
            boolean booleanValue = ((Boolean) Q2).booleanValue();
            to.r(false);
            AbstractC5106jZ2.k(M03.w0(), p13.g(R.string.settings_safety_ffeat_hello_title, to), null, p13.g(R.string.settings_safety_ffeat_hello_subtitle, to), 0L, null, false, "face_lock.morning_hello", AbstractC1416Np2.o(880044467, to, new O70(h, c7996v80, booleanValue, c2663Zp1, context)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(M03.o(), p13.g(R.string.settings_safety_ffeat_watch_title, to), null, p13.g(R.string.settings_safety_ffeat_watch_subtitle, to), 0L, null, false, "face_lock.watchman", AbstractC1416Np2.o(-1433760750, to, new PA(h, c7996v80, context, c2663Zp1, applicationContext)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            b(interfaceC0543Ff0, to, i4 & 14);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(interfaceC0543Ff0, interfaceC0543Ff02, i3, 19);
        }
    }

    public static final void b(InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        int i3;
        to.d0(990618600);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0543Ff0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
            i3 = i;
        } else {
            Context applicationContext = ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(C6383og0.c, to);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(Y80.f, to);
            to.b0(1810674881);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj0) {
                int i4 = Build.VERSION.SDK_INT;
                boolean z = true;
                if (i4 < 34 ? i4 < 33 ? RQ2.b(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : RQ2.b(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 && RQ2.b(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                    z = false;
                }
                Q = AbstractC6454oy.c(z, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(1810677358, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(H30.N, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1810680232, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC5717m03.i(0);
                to.l0(k2);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k2;
            to.r(false);
            C6315oP0 r = AbstractC2819aR2.r(new H2(5), new I3(11, interfaceC1367Nd1, applicationContext), to, 8);
            String obj = ((InterfaceC5633lg0) d.getValue()) instanceof C5383kg0 ? "running" : ((InterfaceC5633lg0) d.getValue()).toString();
            Boolean bool = (Boolean) interfaceC1367Nd1.getValue();
            bool.getClass();
            AbstractC6793qJ2.g(obj, bool, (U80) d2.getValue(), new Q70(null, interfaceC1367Nd12, interfaceC1367Nd1, c2663Zp1, applicationContext), to);
            i3 = i;
            AbstractC5106jZ2.k(M03.N(), p13.g(R.string.settings_safety_ffeat_gallery_title, to), null, "\"Mantosh ki photos dikhao\"", 0L, null, false, "face_lock.gallery", AbstractC1416Np2.o(-1186730487, to, new C7217s1(interfaceC1367Nd1, r, d, c2663Zp1, interfaceC1367Nd12, applicationContext, interfaceC0543Ff0)), to, 113249280, 116);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6274oF(i3, 1, interfaceC0543Ff0);
        }
    }

    public static final void c(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i, int i2) {
        int i3;
        to.d0(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && to.F()) {
            to.V();
        } else {
            if (i4 != 0) {
                interfaceC0216Cb1 = C9113zb1.b;
            }
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = new C1049Kb2(C7562tO2.U);
                to.l0(Q);
            }
            d((C1049Kb2) Q, interfaceC0216Cb1, interfaceC0959Jf0, to, (i3 << 3) & 1008);
        }
        InterfaceC0216Cb1 interfaceC0216Cb12 = interfaceC0216Cb1;
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2237Vn(interfaceC0216Cb12, interfaceC0959Jf0, i, i2, 7);
        }
    }

    public static final void d(C1049Kb2 c1049Kb2, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        int i2;
        to.d0(-511989831);
        if ((i & 6) == 0) {
            i2 = (to.i(c1049Kb2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            int i3 = to.P;
            RO d = AbstractC7216s03.d(to);
            InterfaceC0216Cb1 h = CP0.h(to, interfaceC0216Cb1);
            InterfaceC3431ct1 n = to.n();
            C0995Jo0 c0995Jo0 = C0995Jo0.s0;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c1049Kb2.c, c1049Kb2);
            YQ2.c(to, c1049Kb2.d, d);
            YQ2.c(to, c1049Kb2.e, interfaceC0959Jf0);
            KO.f.getClass();
            YQ2.c(to, JO.e, n);
            YQ2.c(to, JO.d, h);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            to.r(true);
            if (to.F()) {
                to.b0(-26502501);
                to.r(false);
            } else {
                to.b0(-26580342);
                boolean i4 = to.i(c1049Kb2);
                Object Q = to.Q();
                if (i4 || Q == OO.a) {
                    Q = new C5776mF1(c1049Kb2, 19);
                    to.l0(Q);
                }
                AbstractC6793qJ2.i((InterfaceC0439Ef0) Q, to);
                to.r(false);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(c1049Kb2, interfaceC0216Cb1, interfaceC0959Jf0, i, 19);
        }
    }

    public static final void e(int i, C2663Zp1 c2663Zp1) {
        c2663Zp1.i(i);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:15|16|(1:18)|19|(1:21)|80|81|83|23|(1:25)|26|(2:28|(4:30|(1:32)|33|34))|36|37|(12:39|40|41|42|(9:44|45|46|(1:48)|49|50|51|52|53)|72|73|49|50|51|52|53)|77|55|(0)|33|34) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b1, code lost:
    
        if (r4 == 2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013c, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r0) == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(Context context) {
        List historicalProcessExitReasons;
        long timestamp;
        int reason;
        int reason2;
        int reason3;
        int importance;
        long pss;
        int status;
        int reason4;
        int status2;
        String str;
        String description;
        int reason5;
        Iterator it;
        String str2;
        String str3;
        InputStream traceInputStream;
        Throwable th;
        byte[] bArr;
        int i;
        int reason6;
        int reason7;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return;
        }
        historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 20);
        if (historicalProcessExitReasons.isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("maya_ops_exits", 0);
        long j = sharedPreferences.getLong("last_ts", 0L);
        C4911in1 f = C4911in1.g.f(context);
        Iterator it2 = historicalProcessExitReasons.iterator();
        long j2 = j;
        while (it2.hasNext()) {
            ApplicationExitInfo d = AbstractC4209g.d(it2.next());
            timestamp = d.getTimestamp();
            if (timestamp > j) {
                if (timestamp > j2) {
                    j2 = timestamp;
                }
                reason = d.getReason();
                String g = g(reason);
                C7314sP0 c7314sP0 = new C7314sP0();
                reason2 = d.getReason();
                c7314sP0.put("reason", g(reason2));
                reason3 = d.getReason();
                c7314sP0.put("reason_code", String.valueOf(reason3));
                importance = d.getImportance();
                c7314sP0.put("importance", String.valueOf(importance));
                pss = d.getPss();
                c7314sP0.put("pss_kb", String.valueOf(pss));
                status = d.getStatus();
                c7314sP0.put("status", String.valueOf(status));
                reason4 = d.getReason();
                if (reason4 != 5) {
                    reason7 = d.getReason();
                }
                List list = C6239o60.a;
                status2 = d.getStatus();
                switch (status2) {
                    case 1:
                        str = "SIGHUP";
                        break;
                    case 2:
                        str = "SIGINT";
                        break;
                    case 3:
                        str = "SIGQUIT";
                        break;
                    case 4:
                        str = "SIGILL";
                        break;
                    case 5:
                        str = "SIGTRAP";
                        break;
                    case 6:
                        str = "SIGABRT";
                        break;
                    case 7:
                        str = "SIGBUS";
                        break;
                    case 8:
                        str = "SIGFPE";
                        break;
                    case 9:
                        str = "SIGKILL";
                        break;
                    case 10:
                    case 12:
                    case TYPE_ENUM_VALUE:
                    default:
                        str = AbstractC4244g8.j("signal_", status2);
                        break;
                    case 11:
                        str = "SIGSEGV";
                        break;
                    case TYPE_UINT32_VALUE:
                        str = "SIGPIPE";
                        break;
                    case 15:
                        str = "SIGTERM";
                        break;
                }
                c7314sP0.put("signal", str);
                description = d.getDescription();
                if (description != null) {
                }
                reason5 = d.getReason();
                if (reason5 != 6) {
                    reason6 = d.getReason();
                    if (reason6 != 5) {
                        it = it2;
                        str3 = null;
                        if (str3 != null) {
                        }
                        c7314sP0.put("app_version", "5.2.67");
                        f.a(new C3658dn1(timestamp, "exit", g, (Boolean) null, c7314sP0.b(), 24));
                        it2 = it;
                    }
                }
                traceInputStream = d.getTraceInputStream();
                if (traceInputStream != null) {
                    try {
                        bArr = new byte[524288];
                        i = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        it = it2;
                    }
                    try {
                        try {
                            while (i < 524288) {
                                it = it2;
                                try {
                                    int read = traceInputStream.read(bArr, i, 524288 - i);
                                    if (read > 0) {
                                        i += read;
                                        it2 = it;
                                    }
                                    byte[] copyOf = Arrays.copyOf(bArr, i);
                                    str2 = null;
                                    PZ2.s(traceInputStream, null);
                                    str3 = C6239o60.c(copyOf);
                                } catch (Throwable th3) {
                                    th = th3;
                                    str2 = null;
                                    try {
                                        throw th;
                                    } catch (Throwable th4) {
                                        PZ2.s(traceInputStream, th);
                                        throw th4;
                                    }
                                }
                            }
                            PZ2.s(traceInputStream, null);
                            str3 = C6239o60.c(copyOf);
                        } catch (Throwable unused) {
                        }
                        byte[] copyOf2 = Arrays.copyOf(bArr, i);
                        str2 = null;
                    } catch (Throwable th5) {
                        th = th5;
                        str2 = null;
                        th = th;
                        throw th;
                    }
                    it = it2;
                }
                it = it2;
                str2 = null;
                str3 = str2;
                if (str3 != null) {
                }
                c7314sP0.put("app_version", "5.2.67");
                f.a(new C3658dn1(timestamp, "exit", g, (Boolean) null, c7314sP0.b(), 24));
                it2 = it;
            }
        }
        if (j2 > j) {
            sharedPreferences.edit().putLong("last_ts", j2).apply();
        }
    }

    public static String g(int i) {
        switch (i) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "EXIT_SELF";
            case 2:
                return "SIGNALED";
            case 3:
                return "LOW_MEMORY";
            case 4:
                return "CRASH";
            case 5:
                return "CRASH_NATIVE";
            case 6:
                return "ANR";
            case 7:
                return "INIT_FAILURE";
            case 8:
                return "PERMISSION_CHANGE";
            case 9:
                return "EXCESSIVE_RESOURCE";
            case 10:
                return "USER_REQUESTED";
            case 11:
                return "USER_STOPPED";
            case 12:
                return "DEPENDENCY_DIED";
            case TYPE_UINT32_VALUE:
                return "OTHER";
            case TYPE_ENUM_VALUE:
                return "FREEZER";
            case 15:
                return "PACKAGE_STATE_CHANGE";
            case 16:
                return "PACKAGE_UPDATED";
            default:
                return AbstractC4244g8.j("UNKNOWN_", i);
        }
    }

    public static String h(W7 w7, String str, long j, boolean z) {
        Object rk1;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt) || charAt == '_') {
                sb.append(charAt);
            }
        }
        String a2 = w7.a("toolStillRunning", new C1727Qp1("tool", AbstractC1564Pa2.p0(60, sb.toString())), new C1727Qp1("seconds", String.valueOf(BU2.f(j / 1000, 1L))));
        String str2 = z ? "User ne ise rokne ko kaha hai: app Send dabane se pehle ise rokne ki koshish kar raha hai, par abhi pakka NAHI hai ki ruka ya chala gaya. User ko sirf itna bolo ki rokne ki koshish kar rahi ho aur nateeja aate hi bataogi. 'Rok diya' tab tak bilkul mat bolna jab tak nateeja 'cancelled' na kahe; agar nateeja kahe ki chala gaya, to sach batana." : "Ye tool ROKA NAHI gaya hai: abhi bhi chal raha hai aur kaam ho bhi sakta hai. 'Rok diya' ya 'cancel ho gaya' tab tak bilkul mat bolna jab tak koi nateeja 'cancelled' na kahe.";
        try {
            rk1 = new JSONObject(a2);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null) {
            return AbstractC3830eU.j(a2, " ", str2);
        }
        jSONObject.put("stopped", false);
        if (z) {
            jSONObject.put("stop_requested", true);
        }
        jSONObject.put("message", AbstractC1564Pa2.s0(jSONObject.optString("message") + " " + str2).toString());
        return jSONObject.toString();
    }
}
