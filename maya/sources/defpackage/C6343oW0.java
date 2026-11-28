package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.SystemClock;
import android.telecom.TelecomManager;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: oW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6343oW0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaForegroundService P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6343oW0(MayaForegroundService mayaForegroundService, int i) {
        super(1);
        this.O = i;
        this.P = mayaForegroundService;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x00e0. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0116 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:17:0x00c5, B:20:0x00d6, B:21:0x00e0, B:22:0x00e3, B:23:0x00e8, B:28:0x00ee, B:31:0x010e, B:33:0x0116, B:36:0x0124, B:38:0x0133, B:40:0x0137, B:49:0x00fc, B:50:0x00ff, B:51:0x0102, B:52:0x0105, B:53:0x0108, B:54:0x010b), top: B:16:0x00c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0137 A[Catch: all -> 0x0131, TRY_LEAVE, TryCatch #0 {all -> 0x0131, blocks: (B:17:0x00c5, B:20:0x00d6, B:21:0x00e0, B:22:0x00e3, B:23:0x00e8, B:28:0x00ee, B:31:0x010e, B:33:0x0116, B:36:0x0124, B:38:0x0133, B:40:0x0137, B:49:0x00fc, B:50:0x00ff, B:51:0x0102, B:52:0x0105, B:53:0x0108, B:54:0x010b), top: B:16:0x00c5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c(Object obj) {
        String concat;
        EnumC0371Do0 enumC0371Do0;
        C5610la1 c5610la1 = (C5610la1) obj;
        MayaForegroundService mayaForegroundService = this.P;
        U41 u41 = mayaForegroundService.O;
        Integer num = 0;
        boolean z = u41 != null && u41.I();
        C0267Co0 c0267Co0 = mayaForegroundService.M4;
        Map map = AbstractC2650Zm0.a;
        String str = c5610la1.d;
        String str2 = c5610la1.f;
        if (str2 == null || AbstractC2396Xa2.p(str2)) {
            StringBuilder sb = new StringBuilder(str.length());
            String lowerCase = str.toLowerCase(Locale.ROOT);
            int length = lowerCase.length();
            boolean z2 = true;
            for (int i = 0; i < length; i++) {
                char charAt = lowerCase.charAt(i);
                if (Character.isLetterOrDigit(charAt)) {
                    sb.append(charAt);
                    z2 = false;
                } else if (!z2) {
                    sb.append(' ');
                    z2 = true;
                }
            }
            List d0 = AbstractC1564Pa2.d0(AbstractC4244g8.l(sb), new char[]{' '}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : d0) {
                if (((String) obj2).length() > 2) {
                    arrayList.add(obj2);
                }
            }
            concat = "task:".concat(SK.R(SK.l0(arrayList, 8), " ", null, null, null, 62));
        } else {
            concat = "skill:".concat(AbstractC1564Pa2.s0(str2).toString().toLowerCase(Locale.ROOT));
        }
        Map map2 = AbstractC2650Zm0.a;
        boolean z3 = c5610la1.e != 1;
        int i2 = c5610la1.c;
        EnumC2390Wz0 enumC2390Wz0 = c5610la1.a;
        synchronized (c0267Co0) {
            try {
                Set set = AbstractC0475Eo0.a;
                boolean z4 = c0267Co0.a;
                Integer num2 = (Integer) ((HashMap) c0267Co0.b).get(concat);
                if (num2 == null) {
                    num2 = num;
                }
                int intValue = num2.intValue();
                int ordinal = enumC2390Wz0.ordinal();
                EnumC0371Do0 enumC0371Do02 = EnumC0371Do0.N;
                switch (ordinal) {
                    case 0:
                    case 7:
                    case 8:
                    case 11:
                        enumC0371Do0 = enumC0371Do02;
                        if (AbstractC0475Eo0.a.contains(enumC2390Wz0)) {
                            HashMap hashMap = (HashMap) c0267Co0.b;
                            Integer num3 = (Integer) hashMap.get(concat);
                            if (num3 != null) {
                                num = num3;
                            }
                            hashMap.put(concat, Integer.valueOf(num.intValue() + 1));
                        }
                        if (enumC0371Do0 == EnumC0371Do0.P) {
                            c0267Co0.a = true;
                        }
                        break;
                    case 1:
                        enumC0371Do02 = EnumC0371Do0.O;
                        enumC0371Do0 = enumC0371Do02;
                        if (AbstractC0475Eo0.a.contains(enumC2390Wz0)) {
                        }
                        if (enumC0371Do0 == EnumC0371Do0.P) {
                        }
                        break;
                    case 2:
                        enumC0371Do02 = EnumC0371Do0.U;
                        enumC0371Do0 = enumC0371Do02;
                        if (AbstractC0475Eo0.a.contains(enumC2390Wz0)) {
                        }
                        if (enumC0371Do0 == EnumC0371Do0.P) {
                        }
                        break;
                    case 3:
                        enumC0371Do02 = EnumC0371Do0.Q;
                        enumC0371Do0 = enumC0371Do02;
                        if (AbstractC0475Eo0.a.contains(enumC2390Wz0)) {
                        }
                        if (enumC0371Do0 == EnumC0371Do0.P) {
                        }
                        break;
                    case 4:
                        enumC0371Do02 = EnumC0371Do0.R;
                        enumC0371Do0 = enumC0371Do02;
                        if (AbstractC0475Eo0.a.contains(enumC2390Wz0)) {
                        }
                        if (enumC0371Do0 == EnumC0371Do0.P) {
                        }
                        break;
                    case 5:
                        enumC0371Do02 = EnumC0371Do0.S;
                        enumC0371Do0 = enumC0371Do02;
                        if (AbstractC0475Eo0.a.contains(enumC2390Wz0)) {
                        }
                        if (enumC0371Do0 == EnumC0371Do0.P) {
                        }
                        break;
                    case 6:
                        enumC0371Do02 = EnumC0371Do0.T;
                        enumC0371Do0 = enumC0371Do02;
                        if (AbstractC0475Eo0.a.contains(enumC2390Wz0)) {
                        }
                        if (enumC0371Do0 == EnumC0371Do0.P) {
                        }
                        break;
                    case 9:
                    case 10:
                        if (!z && !z4) {
                            enumC0371Do0 = EnumC0371Do0.P;
                            if (!z3) {
                                if (intValue < 1) {
                                    if (i2 >= 6) {
                                    }
                                }
                            }
                            if (AbstractC0475Eo0.a.contains(enumC2390Wz0)) {
                            }
                            if (enumC0371Do0 == EnumC0371Do0.P) {
                            }
                            break;
                        }
                        enumC0371Do0 = enumC0371Do02;
                        if (AbstractC0475Eo0.a.contains(enumC2390Wz0)) {
                        }
                        if (enumC0371Do0 == EnumC0371Do0.P) {
                        }
                        break;
                    default:
                        throw new RuntimeException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        File file = W5.a;
        String name = c5610la1.a.name();
        String q = AbstractC3637di0.q(c5610la1.e);
        int i3 = c5610la1.c;
        String name2 = enumC0371Do0.name();
        StringBuilder o = AbstractC8195vw.o("LIMIT job end=", name, " kind=", q, " tools=");
        AbstractC8195vw.t(i3, " say=", name2, " agentic=", o);
        AbstractC8452wx2.k(o, z);
        KX2.d(mayaForegroundService.N, null, 0, new GZ0(mayaForegroundService, c5610la1, enumC0371Do0, null), 3);
        KX2.d(mayaForegroundService.N, null, 0, new HZ0((T5) MayaForegroundService.p6.getValue(), null), 3);
        return C0589Fq2.a;
    }

    private final Object e(Object obj) {
        String str;
        String str2;
        String str3 = (String) obj;
        MayaForegroundService mayaForegroundService = this.P;
        DP1 dp1 = C7562tO2.Y;
        if (dp1 == null || (str2 = dp1.a) == null || (str = "Script: ".concat(AbstractC1564Pa2.p0(48, str2))) == null) {
            str = "Script";
        }
        MayaForegroundService.j2(mayaForegroundService, str, str3, 0, null, 12);
        return C0589Fq2.a;
    }

    private final Object f(Object obj) {
        String str = (String) obj;
        U41 u41 = this.P.O;
        if (u41 != null) {
            U41.V(u41, "[SYSTEM — Boss ne nahi bheja] ".concat(str), false, false, 6);
        }
        return C0589Fq2.a;
    }

    private final Object h(Object obj) {
        MayaForegroundService.j2(this.P, "Analysis", (String) obj, 0, null, 12);
        return C0589Fq2.a;
    }

    private final Object k(Object obj) {
        MayaForegroundService.j2(this.P, "Marketing", (String) obj, 0, null, 12);
        return C0589Fq2.a;
    }

    private final Object m(Object obj) {
        String r2;
        C8072vR0 c8072vR0 = (C8072vR0) obj;
        MayaForegroundService mayaForegroundService = this.P;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        mayaForegroundService.getClass();
        String a = c8072vR0.a.a();
        M92 m92 = MayaForegroundService.p6;
        T5 t5 = (T5) m92.getValue();
        if (t5 != null) {
            T5 t52 = AbstractC2396Xa2.u(t5.a, "Marketing", false) ? t5 : null;
            if (t52 != null) {
                boolean z = c8072vR0.b;
                m92.j(null, T5.a(t52, null, z ? 4 : 5, c8072vR0.c ? "Adhoora bana — poora nahi hua" : z ? "Ho gaya — approve karna baaki hai" : "Nahi ho paaya", null, null, 51));
            }
        }
        if ((!AbstractC2396Xa2.p(c8072vR0.e)) && mayaForegroundService.N1) {
            try {
                mayaForegroundService.L3.t(c8072vR0.e, false);
            } catch (Exception e) {
                File file = W5.a;
                W5.c("MARKETING board render failed: " + e);
            }
        }
        if (!c8072vR0.g) {
            if (c8072vR0.b && (!AbstractC2396Xa2.p(c8072vR0.e))) {
                KX2.d(mayaForegroundService.N, AbstractC7349sY.b, 0, new EZ0(mayaForegroundService, a, c8072vR0, null), 2);
                boolean z2 = c8072vR0.c;
                try {
                    NotificationManager notificationManager = (NotificationManager) mayaForegroundService.getSystemService("notification");
                    notificationManager.createNotificationChannel(new NotificationChannel("maya_marketing", AbstractC8320wQ2.h(mayaForegroundService, R.string.system_channel_marketing, new Object[0]), 3));
                    PendingIntent activity = PendingIntent.getActivity(mayaForegroundService, 15, new Intent(mayaForegroundService, (Class<?>) MainActivity.class), 67108864);
                    C6888qh1 c6888qh1 = new C6888qh1(mayaForegroundService, "maya_marketing");
                    c6888qh1.v.icon = android.R.drawable.ic_menu_agenda;
                    c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(mayaForegroundService, z2 ? R.string.system_marketing_draft_partial : R.string.system_marketing_draft_ready, new Object[0]));
                    c6888qh1.f = C6888qh1.c(AbstractC1564Pa2.p0(80, a));
                    C6510pB1 c6510pB1 = new C6510pB1(12);
                    c6510pB1.P = C6888qh1.c(AbstractC8320wQ2.h(mayaForegroundService, R.string.system_marketing_draft_body, a));
                    c6888qh1.e(c6510pB1);
                    c6888qh1.g = activity;
                    c6888qh1.d(16);
                    HT2.d(mayaForegroundService, c6888qh1, "maya_marketing");
                    notificationManager.notify(15, c6888qh1.b());
                } catch (Exception e2) {
                    File file2 = W5.a;
                    YK1.d("MARKETING notify failed: ", e2.getMessage());
                }
            }
            C1727Qp1 c1727Qp1 = new C1727Qp1("how", c8072vR0.c ? "ADHOORA hua" : c8072vR0.b ? "ho gaya" : "NAHI ho paaya");
            C1727Qp1 c1727Qp12 = new C1727Qp1("title", a);
            C1727Qp1 c1727Qp13 = new C1727Qp1("message", c8072vR0.d);
            C1727Qp1 c1727Qp14 = new C1727Qp1("lang", mayaForegroundService.q3());
            String str = "";
            if (c8072vR0.c && (r2 = MayaForegroundService.r2("serviceMarketingPartial", new C1727Qp1[0])) != null) {
                str = r2;
            }
            String r22 = MayaForegroundService.r2("serviceMarketingReport", c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, new C1727Qp1("partial", str));
            if (r22 != null) {
                mayaForegroundService.L1(r22);
            }
        }
        KX2.d(mayaForegroundService.N, null, 0, new FZ0(mayaForegroundService, null), 3);
        return C0589Fq2.a;
    }

    private final Object n(Object obj) {
        int length;
        float[] fArr;
        long j;
        final boolean z;
        final float[] fArr2;
        byte[] bArr = (byte[]) obj;
        final R72 r72 = this.P.S1;
        if (r72 != null && r72.d.get() && (length = bArr.length / 2) != 0) {
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (r72.e) {
                try {
                    long j2 = r72.j;
                    if (j2 <= 0 || currentTimeMillis - j2 <= 350) {
                        fArr = null;
                        j = currentTimeMillis;
                        z = false;
                    } else {
                        fArr = r72.f(4800);
                        if (fArr != null) {
                            z = r72.q;
                            r72.q = false;
                            j = r72.j;
                        } else {
                            j = currentTimeMillis;
                            z = false;
                        }
                        r72.i = 0;
                        r72.h = 0;
                        r72.g = 0;
                        r72.q = true;
                    }
                    r72.j = currentTimeMillis;
                    for (int i = 0; i < length; i++) {
                        int i2 = i * 2;
                        float[] fArr3 = r72.f;
                        int i3 = r72.g;
                        fArr3[i3] = ((bArr[i2 + 1] << 8) | (bArr[i2] & 255)) / 32768.0f;
                        r72.g = (i3 + 1) % 160000;
                        int i4 = r72.h;
                        if (i4 < 160000) {
                            r72.h = i4 + 1;
                        }
                    }
                    r72.i += length;
                    if (fArr == null) {
                        float[] f = r72.f(19200);
                        if (f != null) {
                            boolean z2 = r72.q;
                            r72.q = false;
                            fArr2 = f;
                            z = z2;
                        } else {
                            fArr2 = f;
                        }
                    } else {
                        fArr2 = fArr;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (fArr2 != null) {
                try {
                    final long j3 = j;
                    r72.c.execute(new Runnable() { // from class: P72
                        @Override // java.lang.Runnable
                        public final void run() {
                            float[] fArr4 = fArr2;
                            long j4 = j3;
                            boolean z3 = z;
                            R72 r722 = R72.this;
                            AtomicBoolean atomicBoolean = r722.k;
                            try {
                                r722.a(fArr4, j4, false, z3);
                            } catch (Exception unused) {
                            } catch (Throwable th2) {
                                atomicBoolean.set(false);
                                throw th2;
                            }
                            atomicBoolean.set(false);
                        }
                    });
                } catch (RejectedExecutionException unused) {
                    r72.k.set(false);
                }
            }
        }
        return C0589Fq2.a;
    }

    private final Object o(Object obj) {
        MayaForegroundService.e0(this.P, (MC2) obj);
        return C0589Fq2.a;
    }

    private final Object p(Object obj) {
        QC qc = new QC(!((Boolean) obj).booleanValue() ? "[app] Voice Guardian armed hai, par awaaz-pehchan ka model is phone pe chal nahi raha — isliye har kaam 'Pehchan band hai' pe ruk raha hai. Settings → Voice Guardian me doosra model chuno, ya guard band karo." : "[app] Voice Guardian armed hai par abhi tak tumhari awaaz judge nahi hui — phone ke paas aa ke ek poora vaakya bolo. Phir bhi 'Pehchan band hai' aaye to Settings → Voice Guardian dekho.", true, false);
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        this.P.F2(qc);
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:426:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0190  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        int i;
        int i2;
        Long valueOf;
        F82 f82;
        C4592hW0 c4592hW0;
        int i3;
        C9174zq2 c9174zq2;
        AbstractC8582xT2 c1473Oe;
        AbstractC8582xT2 c1577Pe;
        int i4;
        boolean z;
        LinkedHashMap linkedHashMap;
        C6252o91 a;
        boolean z2;
        Object obj2;
        String str;
        boolean z3;
        ML ml;
        C1860Rw2 c1860Rw2;
        Object rk1;
        float[] fArr;
        List list;
        switch (this.O) {
            case 0:
                C6363ob0 c6363ob0 = (C6363ob0) obj;
                String str2 = c6363ob0.a.b;
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                this.P.getClass();
                String X = AbstractC1564Pa2.X("^", str2);
                String s = AbstractC2396Xa2.s(AbstractC1564Pa2.l0(X, '.', X), "-", " ", false);
                double d = c6363ob0.b;
                return AbstractC2628Zg2.l(s, " ", (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)), " pe pahunch gaya");
            case 1:
                C6252o91 c6252o91 = (C6252o91) obj;
                List list2 = c6252o91.c;
                String i5 = list2.size() > 1 ? AbstractC5894mj.i(" (", list2.size(), " notification)") : "";
                boolean z4 = c6252o91.g;
                String str3 = c6252o91.f;
                if (z4) {
                    C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("app", q13.H(40, str3)), new C1727Qp1("count", i5)};
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    this.P.getClass();
                    String r2 = MayaForegroundService.r2("serviceAppAlertOtp", c1727Qp1Arr);
                    return r2 == null ? "" : r2;
                }
                String H = q13.H(40, str3);
                String H2 = q13.H(80, c6252o91.a);
                String str4 = (String) SK.T(list2);
                String H3 = q13.H(600, str4 != null ? str4 : "");
                StringBuilder h = AbstractC8232w42.h(H, i5, " — ", H2, ": ");
                h.append(H3);
                return h.toString();
            case 2:
                String str5 = (String) obj;
                MayaForegroundService mayaForegroundService = this.P;
                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                mayaForegroundService.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                mayaForegroundService.T3++;
                int i6 = mayaForegroundService.T3;
                if (mayaForegroundService.U3 == 0 || elapsedRealtime - mayaForegroundService.U3 >= 600000) {
                    mayaForegroundService.U3 = elapsedRealtime;
                    mayaForegroundService.T3 = 0;
                    File file = W5.a;
                    boolean z5 = mayaForegroundService.d0;
                    StringBuilder q = AbstractC5894mj.q("WAKE listener died: ", i6, str5, " (deaths since last line: ", ", sleeping=");
                    q.append(z5);
                    q.append(")");
                    W5.c(q.toString());
                }
                if (mayaForegroundService.d0 && !mayaForegroundService.r0 && !mayaForegroundService.t0) {
                    if (str5.equals("not_initialized")) {
                        i = 0;
                    } else {
                        i = 0;
                        if (!AbstractC2396Xa2.u(str5, "construct ", false) && !AbstractC2396Xa2.u(str5, "start ", false) && !AbstractC2396Xa2.u(str5, "min_buffer", false)) {
                            mayaForegroundService.V3 = 0;
                            i2 = mayaForegroundService.V3;
                            if (i2 >= 3) {
                                valueOf = null;
                            } else {
                                int i7 = i2 - 3;
                                valueOf = Long.valueOf(BU2.i(5000 << (i7 <= 4 ? i7 : 4), 60000L));
                            }
                            f82 = mayaForegroundService.h0;
                            if (f82 != null) {
                                f82.g(null);
                            }
                            mayaForegroundService.h0 = KX2.d(mayaForegroundService.N, null, 0, new C2708a01(mayaForegroundService, valueOf, null), 3);
                        }
                    }
                    if (mayaForegroundService.g2()) {
                        mayaForegroundService.V3++;
                        int i8 = mayaForegroundService.V3;
                        if (i8 == 8 || (i8 > 8 && (i8 - 8) % 60 == 0)) {
                            C3706dz2.a.h(mayaForegroundService.getApplicationContext(), false, C2955az2.T);
                            File file2 = W5.a;
                            int i9 = mayaForegroundService.V3;
                            int i10 = mayaForegroundService.J2().a;
                            StringBuilder l = AbstractC8195vw.l("WAKE mic busy: recorder would not open ", i9, " times with the permission granted (why=", str5, " others_recording=");
                            l.append(i10);
                            l.append(") — backing off");
                            W5.c(l.toString());
                        }
                        i2 = mayaForegroundService.V3;
                        if (i2 >= 3) {
                        }
                        f82 = mayaForegroundService.h0;
                        if (f82 != null) {
                        }
                        mayaForegroundService.h0 = KX2.d(mayaForegroundService.N, null, 0, new C2708a01(mayaForegroundService, valueOf, null), 3);
                    } else {
                        KX2.d(mayaForegroundService.N, null, i, new ZZ0(mayaForegroundService, null), 3);
                    }
                }
                return C0589Fq2.a;
            case 3:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                MayaForegroundService mayaForegroundService2 = this.P;
                if (booleanValue) {
                    C3160bo0 c3160bo04 = MayaForegroundService.p5;
                    c4592hW0 = mayaForegroundService2.J2();
                    i3 = 0;
                    c9174zq2 = null;
                } else {
                    i3 = 0;
                    c9174zq2 = null;
                    c4592hW0 = new C4592hW0(0, null);
                }
                KX2.d(mayaForegroundService2.N, c9174zq2, i3, new MW0(mayaForegroundService2, booleanValue, c4592hW0, c9174zq2), 3);
                return C0589Fq2.a;
            case 4:
                String str6 = (String) obj;
                String str7 = this.P.Q2;
                if (str7 == null) {
                    str7 = "Aoede";
                }
                Map map = P10.a;
                List list3 = AbstractC0600Ft1.a;
                String a2 = P10.a(str7, str6, AbstractC0600Ft1.b(this.P.J2));
                return a2 == null ? str7 : a2;
            case 5:
                MayaForegroundService mayaForegroundService3 = this.P;
                KX2.d(mayaForegroundService3.N, null, 0, new C8854yZ0((InterfaceC8370wd0) obj, mayaForegroundService3, null), 3);
                return C0589Fq2.a;
            case 6:
                EnumC6938qu enumC6938qu = (EnumC6938qu) obj;
                enumC6938qu.toString();
                MayaForegroundService mayaForegroundService4 = this.P;
                C3160bo0 c3160bo05 = MayaForegroundService.p5;
                mayaForegroundService4.P2();
                MayaForegroundService mayaForegroundService5 = this.P;
                mayaForegroundService5.getClass();
                int ordinal = enumC6938qu.ordinal();
                if (ordinal == 0) {
                    C6438ou c6438ou = C6438ou.a;
                    Context applicationContext = mayaForegroundService5.getApplicationContext();
                    EnumC0710Gv enumC0710Gv = mayaForegroundService5.Z1().u;
                    if (RQ2.b(applicationContext, "android.permission.ANSWER_PHONE_CALLS") == 0) {
                        Object systemService = applicationContext.getSystemService("telecom");
                        TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
                        if (telecomManager != null) {
                            try {
                                telecomManager.acceptRingingCall();
                                C0398Dv c0398Dv = C0398Dv.a;
                                C0398Dv.a(applicationContext, enumC0710Gv);
                            } catch (Exception e) {
                                e.getMessage();
                            }
                        }
                    }
                } else if (ordinal == 1) {
                    C6438ou c6438ou2 = C6438ou.a;
                    C6438ou.d(mayaForegroundService5.getApplicationContext(), true);
                } else if (ordinal == 2) {
                    if (mayaForegroundService5.p0) {
                        boolean z6 = mayaForegroundService5.Z1().j;
                        File file3 = W5.a;
                        AT0.l("CALL no decision by voice — micOpened=", z6);
                    }
                    return C0589Fq2.a;
                }
                mayaForegroundService5.p0 = false;
                mayaForegroundService5.F1();
                return C0589Fq2.a;
            case 7:
                MayaForegroundService mayaForegroundService6 = this.P;
                KX2.d(mayaForegroundService6.N, AbstractC7349sY.b, 0, new C9104zZ0(null, mayaForegroundService6, (String) obj), 2);
                return C0589Fq2.a;
            case 8:
                C1369Ne c1369Ne = (C1369Ne) obj;
                MayaForegroundService mayaForegroundService7 = this.P;
                C3160bo0 c3160bo06 = MayaForegroundService.p5;
                Context applicationContext2 = mayaForegroundService7.getApplicationContext();
                Set set = AbstractC1681Qe.a;
                boolean z7 = applicationContext2.getApplicationContext().getSharedPreferences("maya_message_alerts", 0).getBoolean("announce_whatsapp", true);
                Set a3 = AbstractC3523dF2.a(applicationContext2);
                String packageName = mayaForegroundService7.getPackageName();
                String str8 = c1369Ne.a;
                if (TX2.b(str8, packageName)) {
                    c1577Pe = new C1577Pe(1);
                } else if (AbstractC1681Qe.a.contains(str8)) {
                    c1577Pe = new C1577Pe(2);
                } else if (a3.contains(str8)) {
                    if (!z7) {
                        c1473Oe = new C1577Pe(4);
                    } else if (c1369Ne.f) {
                        c1577Pe = new C1577Pe(5);
                    } else if (c1369Ne.g) {
                        c1577Pe = new C1577Pe(6);
                    } else if (c1369Ne.h) {
                        c1577Pe = new C1577Pe(7);
                    } else if (SK.D(AbstractC1681Qe.c, c1369Ne.i)) {
                        c1577Pe = new C1577Pe(8);
                    } else {
                        String str9 = c1369Ne.c;
                        boolean p = AbstractC2396Xa2.p(str9);
                        String str10 = c1369Ne.d;
                        if (p && AbstractC2396Xa2.p(str10)) {
                            c1577Pe = new C1577Pe(9);
                        } else {
                            Set set2 = AbstractC3393ck.a;
                            c1473Oe = new C1473Oe(AbstractC3393ck.e(str9 + " " + str10, true));
                        }
                    }
                    c1577Pe = c1473Oe;
                } else {
                    c1577Pe = new C1577Pe(3);
                }
                if (c1577Pe instanceof C1577Pe) {
                    int i11 = ((C1577Pe) c1577Pe).a;
                    if (i11 != 3 && i11 != 2 && i11 != 1) {
                        File file4 = W5.a;
                        switch (i11) {
                            case 1:
                                str = "own_app";
                                break;
                            case 2:
                                str = "message_path";
                                break;
                            case 3:
                                str = "app_not_chosen";
                                break;
                            case 4:
                                str = "alerts_off";
                                break;
                            case 5:
                                str = "ongoing";
                                break;
                            case 6:
                                str = "group_summary";
                                break;
                            case 7:
                                str = "silent";
                                break;
                            case 8:
                                str = "category";
                                break;
                            case 9:
                                str = "empty";
                                break;
                            case 10:
                                str = "app_burst";
                                break;
                            default:
                                throw null;
                        }
                        IB0.l("MSG skipped reason=", str, " app=", c1369Ne.a);
                    }
                } else if (c1577Pe instanceof C1473Oe) {
                    long currentTimeMillis = System.currentTimeMillis();
                    C1265Me c1265Me = mayaForegroundService7.n1;
                    String str11 = c1369Ne.a;
                    synchronized (c1265Me) {
                        try {
                            HashMap hashMap = (HashMap) c1265Me.P;
                            Object obj3 = hashMap.get(str11);
                            if (obj3 == null) {
                                obj3 = new C3886ei();
                                hashMap.put(str11, obj3);
                            }
                            C3886ei c3886ei = (C3886ei) obj3;
                            while ((!c3886ei.isEmpty()) && currentTimeMillis - ((Number) c3886ei.first()).longValue() >= 3600000) {
                                c3886ei.o();
                            }
                            if (c3886ei.P < c1265Me.O) {
                                if (c3886ei.isEmpty()) {
                                    i4 = 0;
                                } else {
                                    Iterator it = c3886ei.iterator();
                                    i4 = 0;
                                    while (it.hasNext()) {
                                        if (currentTimeMillis - ((Number) it.next()).longValue() < 60000 && (i4 = i4 + 1) < 0) {
                                            TK.r();
                                            throw null;
                                        }
                                    }
                                }
                                if (i4 < c1265Me.N) {
                                    c3886ei.h(Long.valueOf(currentTimeMillis));
                                    if (((HashMap) c1265Me.P).size() > 60) {
                                        Iterator it2 = ((HashMap) c1265Me.P).keySet().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                obj2 = it2.next();
                                                if (!TX2.b((String) obj2, str11)) {
                                                }
                                            } else {
                                                obj2 = null;
                                            }
                                        }
                                        String str12 = (String) obj2;
                                        if (str12 != null) {
                                        }
                                    }
                                    C6502p91 c6502p91 = mayaForegroundService7.m1;
                                    String str13 = c1369Ne.b;
                                    String str14 = c1369Ne.c;
                                    String str15 = c1369Ne.d;
                                    C1473Oe c1473Oe2 = (C1473Oe) c1577Pe;
                                    boolean z8 = c1473Oe2.a;
                                    synchronized (c6502p91) {
                                        try {
                                            String concat = "a:".concat(AbstractC1564Pa2.s0(str13).toString().toLowerCase(Locale.ROOT));
                                            C6252o91 c6252o912 = (C6252o91) c6502p91.a.get(concat);
                                            if (z8) {
                                                str15 = "";
                                            }
                                            LinkedHashMap linkedHashMap2 = c6502p91.a;
                                            if (c6252o912 == null) {
                                                a = new C6252o91(AbstractC1564Pa2.s0(str14).toString(), false, Collections.singletonList(str15), currentTimeMillis, currentTimeMillis, AbstractC1564Pa2.s0(str13).toString(), z8);
                                                linkedHashMap = linkedHashMap2;
                                            } else {
                                                String obj4 = AbstractC1564Pa2.s0(str14).toString();
                                                List m0 = SK.m0(3, SK.e0(str15, c6252o912.c));
                                                if (!c6252o912.g && !z8) {
                                                    z = false;
                                                    linkedHashMap = linkedHashMap2;
                                                    a = C6252o91.a(c6252o912, obj4, m0, currentTimeMillis, z, 42);
                                                }
                                                z = true;
                                                linkedHashMap = linkedHashMap2;
                                                a = C6252o91.a(c6252o912, obj4, m0, currentTimeMillis, z, 42);
                                            }
                                            linkedHashMap.put(concat, a);
                                            while (c6502p91.a.size() > c6502p91.b) {
                                                LinkedHashMap linkedHashMap3 = c6502p91.a;
                                                linkedHashMap3.remove(SK.J(linkedHashMap3.keySet()));
                                            }
                                        } finally {
                                        }
                                    }
                                    File file5 = W5.a;
                                    z2 = (mayaForegroundService7.O == null || mayaForegroundService7.d0) ? false : true;
                                    String str16 = c1369Ne.a;
                                    boolean z9 = c1473Oe2.a;
                                    StringBuilder sb = new StringBuilder("MSG queued live=");
                                    sb.append(z2);
                                    sb.append(" app=");
                                    sb.append(str16);
                                    sb.append(" withheld=");
                                    AbstractC8452wx2.k(sb, z9);
                                    KX2.d(mayaForegroundService7.N, null, 0, new C4855iZ0(mayaForegroundService7, null), 3);
                                }
                            }
                            File file6 = W5.a;
                            YK1.d("MSG skipped reason=app_burst app=", c1369Ne.a);
                        } finally {
                        }
                    }
                }
                return C0589Fq2.a;
            case 9:
                Z12 z12 = (Z12) obj;
                C3160bo0 c3160bo07 = MayaForegroundService.p5;
                MayaForegroundService mayaForegroundService8 = this.P;
                mayaForegroundService8.getClass();
                File file7 = W5.a;
                List list4 = z12.c;
                int size = list4.size();
                StringBuilder sb2 = new StringBuilder("HOME pattern report switched=");
                int i12 = z12.b;
                AbstractC8195vw.x(sb2, i12, " failed=", size, " stopped=");
                boolean z10 = z12.d;
                AbstractC8452wx2.k(sb2, z10);
                String str17 = z12.a;
                KX2.d(mayaForegroundService8.N, null, 0, new TZ0(null, mayaForegroundService8, z10 ? AbstractC8195vw.j("'", str17, "' beech me rok diya gaya (", i12, " switch ho chuke the).") : list4.isEmpty() ? AbstractC8195vw.j("'", str17, "' poora ho gaya — ", i12, " switch hue.") : AbstractC5894mj.m(AbstractC8195vw.o("'", str17, "' khatam, par ", SK.R(z12.c, ", ", null, null, null, 62), " reachable nahi tha — baaki "), i12, " switch hue.")), 3);
                return C0589Fq2.a;
            case 10:
                String str18 = (String) obj;
                MayaForegroundService mayaForegroundService9 = this.P;
                U41 u41 = mayaForegroundService9.O;
                EnumC5732m41 enumC5732m41 = (EnumC5732m41) MayaForegroundService.D5.getValue();
                if (u41 == null || enumC5732m41 != EnumC5732m41.P) {
                    z3 = false;
                } else {
                    KX2.d(mayaForegroundService9.N, null, 0, new C8104vZ0(u41, str18, null), 3);
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 11:
                MayaForegroundService.e0(this.P, (MC2) obj);
                return C0589Fq2.a;
            case 12:
                C3160bo0 c3160bo08 = MayaForegroundService.p5;
                this.P.s2((List) obj);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                byte[] bArr = (byte[]) obj;
                this.P.R = bArr;
                U41 u412 = this.P.O;
                if (u412 != null) {
                    InterfaceC3945ew2 interfaceC3945ew2 = u412.W;
                    (interfaceC3945ew2 == null ? null : interfaceC3945ew2).e(bArr, true);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                MayaForegroundService mayaForegroundService10 = this.P;
                KX2.d(mayaForegroundService10.N, null, 0, new M11(mayaForegroundService10, (List) obj, null), 3);
                return C0589Fq2.a;
            case 15:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                S5 s5 = this.P.C1;
                if (s5 != null && (ml = s5.j) != null) {
                    ((NL) ml).h0(bool);
                }
                return C0589Fq2.a;
            case 16:
                String str19 = (String) obj;
                U41 u413 = this.P.O;
                if (u413 != null) {
                    U41.V(u413, "[SYSTEM — Boss ne nahi bheja] ".concat(str19), false, false, 6);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                return c(obj);
            case TYPE_SINT64_VALUE:
                MayaForegroundService.j2(this.P, "Research", (String) obj, 0, null, 12);
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return e(obj);
            case 20:
                return f(obj);
            case 21:
                return h(obj);
            case 22:
                return k(obj);
            case 23:
                return m(obj);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return n(obj);
            case 25:
                return o(obj);
            case 26:
                return p(obj);
            default:
                C1860Rw2 c1860Rw22 = (C1860Rw2) obj;
                MayaForegroundService mayaForegroundService11 = this.P;
                C3160bo0 c3160bo09 = MayaForegroundService.p5;
                mayaForegroundService11.getClass();
                if (c1860Rw22.d && !c1860Rw22.g && TX2.b(c1860Rw22.b, "boss") && (fArr = c1860Rw22.e) != null && c1860Rw22.c > 0.75f) {
                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                    String str20 = c1860Rw22.a;
                    float f = c1860Rw22.i;
                    C2172Uw2.p();
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (currentTimeMillis2 - C2172Uw2.F >= 600000) {
                        synchronized (C2172Uw2.j) {
                            int x = C2172Uw2.x(str20);
                            if (x >= 0) {
                                List list5 = (List) C2172Uw2.l.get(x);
                                if (f < 2.5f || list5.size() >= 10 || C7562tO2.k(fArr, list5) >= 0.85f || !C7562tO2.j(fArr, list5)) {
                                    int size2 = list5.size();
                                    int i13 = -1;
                                    float f2 = -1.0f;
                                    for (int i14 = 0; i14 < size2; i14++) {
                                        if (((float[]) list5.get(i14)).length == fArr.length) {
                                            H72 h72 = I72.g;
                                            float d2 = H72.d(fArr, (float[]) list5.get(i14));
                                            if (d2 > f2) {
                                                i13 = i14;
                                                f2 = d2;
                                            }
                                        }
                                    }
                                    if (i13 >= 0) {
                                        float[] fArr2 = (float[]) list5.get(i13);
                                        float k = BU2.k(0.08f, 0.0f, 0.5f);
                                        int length = fArr2.length;
                                        float[] fArr3 = new float[length];
                                        for (int i15 = 0; i15 < length; i15++) {
                                            fArr3[i15] = (fArr[i15] * k) + ((1 - k) * fArr2[i15]);
                                        }
                                        double d3 = 0.0d;
                                        int i16 = 0;
                                        while (i16 < length) {
                                            float f3 = fArr3[i16];
                                            d3 += f3 * f3;
                                            i16++;
                                            c1860Rw22 = c1860Rw22;
                                        }
                                        c1860Rw2 = c1860Rw22;
                                        double sqrt = Math.sqrt(d3);
                                        if (sqrt > 1.0E-9d) {
                                            float f4 = (float) (1.0d / sqrt);
                                            for (int i17 = 0; i17 < length; i17++) {
                                                fArr3[i17] = fArr3[i17] * f4;
                                            }
                                        }
                                        list5.set(i13, fArr3);
                                        C2172Uw2.F = currentTimeMillis2;
                                        C2172Uw2 c2172Uw22 = C2172Uw2.a;
                                        C2172Uw2.a0((JSONObject) C2172Uw2.k.get(x), list5);
                                        C2566Yr0 c2566Yr0 = QO1.d;
                                        Context context = C2172Uw2.h;
                                        QO1 q2 = C2566Yr0.q(context == null ? null : context, C2172Uw2.H((JSONObject) C2172Uw2.k.get(x)));
                                        if (q2 != null && (list = (List) SK.N(x, C2172Uw2.m)) != null && i13 < list.size()) {
                                            list.set(i13, q2.a(fArr3));
                                        }
                                        C2172Uw2.S();
                                    }
                                } else {
                                    list5.add(Arrays.copyOf(fArr, fArr.length));
                                    C2172Uw2.F = currentTimeMillis2;
                                    C2172Uw2.a0((JSONObject) C2172Uw2.k.get(x), list5);
                                    C2172Uw2.N();
                                    C2172Uw2.S();
                                    C2172Uw2.X("GUARDIAN grew profile -> " + list5.size() + " prints");
                                }
                            }
                        }
                        C2172Uw2 c2172Uw23 = C2172Uw2.a;
                        if (C2172Uw2.o) {
                            C1964Sw2 j = C2172Uw2.j();
                            if (j.d && j.e != 5 && !TX2.b(j.b, "boss") && (TX2.b(j.b, "blocked") || (C2172Uw2.o && (TX2.b(j.b, "unknown") || TX2.b(j.b, "guest"))))) {
                                try {
                                    rk1 = Boolean.valueOf(((AudioManager) mayaForegroundService11.getSystemService("audio")).isMusicActive());
                                } catch (Throwable th) {
                                    rk1 = new RK1(th);
                                }
                                Object obj5 = Boolean.FALSE;
                                if (rk1 instanceof RK1) {
                                    rk1 = obj5;
                                }
                                boolean booleanValue2 = ((Boolean) rk1).booleanValue();
                                U41 u414 = mayaForegroundService11.O;
                                z2 = u414 != null && u414.e0.R();
                                if (!booleanValue2 || z2) {
                                    C2172Uw2 c2172Uw24 = C2172Uw2.a;
                                    if (C2172Uw2.A <= 0) {
                                        C2172Uw2.A = System.currentTimeMillis();
                                    }
                                    long currentTimeMillis3 = System.currentTimeMillis();
                                    C1860Rw2 c1860Rw23 = c1860Rw2;
                                    boolean a4 = AbstractC2628Zg2.a(c1860Rw23.h);
                                    if (!a4) {
                                        if (currentTimeMillis3 - mayaForegroundService11.T1 > (a4 ? 45000L : 12000L)) {
                                            mayaForegroundService11.T1 = currentTimeMillis3;
                                            int a5 = a4 ? 0 : C2172Uw2.a(c2172Uw24);
                                            if (!a4 && a5 >= 2) {
                                                long currentTimeMillis4 = System.currentTimeMillis();
                                                if (currentTimeMillis4 - C2172Uw2.C >= 8000) {
                                                    C2172Uw2.C = currentTimeMillis4;
                                                    boolean n2 = mayaForegroundService11.n2();
                                                    File file8 = W5.a;
                                                    W5.c("GUARD lock presence strikes=" + a5 + " locked=" + n2);
                                                    if (n2) {
                                                        mayaForegroundService11.c2();
                                                    }
                                                    U41 u415 = mayaForegroundService11.O;
                                                    if (u415 != null) {
                                                        U41.V(u415, n2 ? AbstractC1815Rl1.g("[Voice Guardian] Warning ignore hui — maine abhi phone LOCK kar diya hai. Chhoti si mic-drop line bolo: ", C2172Uw2.d(), " ki security meri zimmedari hai. Confident, thodi savage Hinglish.") : C2172Uw2.f(c1860Rw23.h, c1860Rw23.a), false, false, 6);
                                                    }
                                                }
                                            }
                                            U41 u416 = mayaForegroundService11.O;
                                            if (u416 != null) {
                                                U41.V(u416, C2172Uw2.f(c1860Rw23.h, c1860Rw23.a), false, false, 6);
                                            }
                                        }
                                    }
                                } else {
                                    long currentTimeMillis5 = System.currentTimeMillis();
                                    if (currentTimeMillis5 - mayaForegroundService11.U1 > 60000) {
                                        mayaForegroundService11.U1 = currentTimeMillis5;
                                        W5.c("GUARD unknown voice while media plays - taken for the media, no warning");
                                    }
                                }
                            } else if (TX2.b(c1860Rw2.b, "boss")) {
                                C2172Uw2.A = 0L;
                                C2172Uw2.B = 0;
                                C2172Uw2.K = 0L;
                            }
                        }
                        return C0589Fq2.a;
                    }
                }
                c1860Rw2 = c1860Rw22;
                C2172Uw2 c2172Uw232 = C2172Uw2.a;
                if (C2172Uw2.o) {
                }
                return C0589Fq2.a;
        }
    }
}
