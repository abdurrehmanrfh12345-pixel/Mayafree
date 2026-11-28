package com.getmaya.android.ui.facelock;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import defpackage.AA2;
import defpackage.AS;
import defpackage.AT0;
import defpackage.AbstractActivityC3798eM;
import defpackage.AbstractC1429Nt;
import defpackage.AbstractC2020Tk2;
import defpackage.AbstractC2396Xa2;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC3385ci;
import defpackage.AbstractC3830eU;
import defpackage.AbstractC4049fM;
import defpackage.AbstractC4244g8;
import defpackage.AbstractC5216k03;
import defpackage.AbstractC5426kr;
import defpackage.AbstractC5565lP0;
import defpackage.AbstractC5815mP0;
import defpackage.AbstractC6028nG;
import defpackage.AbstractC6304oM1;
import defpackage.AbstractC6454oy;
import defpackage.AbstractC6588pV;
import defpackage.AbstractC6793qJ2;
import defpackage.AbstractC6810qO;
import defpackage.AbstractC7047rL;
import defpackage.AbstractC7216s03;
import defpackage.AbstractC7349sY;
import defpackage.AbstractC8066vP2;
import defpackage.AbstractC8216w03;
import defpackage.AbstractC8320wQ2;
import defpackage.AbstractC8553xM1;
import defpackage.BA2;
import defpackage.C0029Ag2;
import defpackage.C0474Eo;
import defpackage.C0589Fq2;
import defpackage.C0767Hj0;
import defpackage.C0995Jo0;
import defpackage.C1496Oj2;
import defpackage.C1589Ph;
import defpackage.C1779Rc1;
import defpackage.C2366Wt0;
import defpackage.C3160bo0;
import defpackage.C3209c01;
import defpackage.C3370ce0;
import defpackage.C3460d01;
import defpackage.C3835eV0;
import defpackage.C4581hT1;
import defpackage.C4743i70;
import defpackage.C5276kF1;
import defpackage.C5802mM;
import defpackage.C5926mr;
import defpackage.C6060nO;
import defpackage.C6264oC1;
import defpackage.C6425oq2;
import defpackage.C6888qh1;
import defpackage.C7121rd1;
import defpackage.C7363sb1;
import defpackage.C7547tL;
import defpackage.C7958uz0;
import defpackage.C7996v80;
import defpackage.C8006vA2;
import defpackage.C8506xA2;
import defpackage.C8803yM1;
import defpackage.C9006zA2;
import defpackage.C9113zb1;
import defpackage.C9169zp1;
import defpackage.CA2;
import defpackage.CP0;
import defpackage.CS;
import defpackage.D4;
import defpackage.DA2;
import defpackage.EnumC5764mC1;
import defpackage.EnumC7579tT;
import defpackage.H30;
import defpackage.I61;
import defpackage.IB0;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC1693Qh;
import defpackage.InterfaceC3431ct1;
import defpackage.InterfaceC9036zI0;
import defpackage.JO;
import defpackage.KO;
import defpackage.KX2;
import defpackage.LX2;
import defpackage.LZ2;
import defpackage.M92;
import defpackage.OO;
import defpackage.PO2;
import defpackage.RK1;
import defpackage.SK;
import defpackage.TO;
import defpackage.TX2;
import defpackage.VJ2;
import defpackage.W5;
import defpackage.YQ2;
import defpackage.ZK;
import defpackage.p13;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/getmaya/android/ui/facelock/WatchmanActivity;", "LeM;", "<init>", "()V", "gT2", "vA2", "s", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class WatchmanActivity extends AbstractActivityC3798eM {
    public static volatile WatchmanActivity p0;
    public final M92 h0 = AbstractC8066vP2.b(new C8006vA2(R.string.settings_safety_watchman_starting, 0, "", 0, null));
    public final AS i0 = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public final C4581hT1 j0 = new C4581hT1();
    public volatile List k0 = H30.N;
    public volatile long l0;
    public volatile long m0;
    public volatile boolean n0;
    public volatile boolean o0;

    public static final void m(WatchmanActivity watchmanActivity, int i, int i2, String str, int i3, Integer num, String str2, boolean z, AA2 aa2, AA2 aa22, TO to, int i4) {
        C6060nO c6060nO;
        C6060nO c6060nO2;
        C6060nO c6060nO3;
        float f;
        String f2;
        String f3;
        int i5;
        watchmanActivity.getClass();
        to.d0(235029219);
        InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        AbstractC6793qJ2.e(to, new C8506xA2(watchmanActivity, null), C0589Fq2.a);
        C9113zb1 c9113zb1 = C9113zb1.b;
        FillElement fillElement = d.c;
        long j = ZK.b;
        C2366Wt0 c2366Wt0 = PO2.a;
        InterfaceC0216Cb1 b = a.b(fillElement, j, c2366Wt0);
        to.b0(-149189282);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC6454oy.b(to);
        }
        C7121rd1 c7121rd1 = (C7121rd1) Q;
        to.r(false);
        to.b0(-149187390);
        boolean z2 = (((i4 & 234881024) ^ 100663296) > 67108864 && to.g(aa22)) || (i4 & 100663296) == 67108864;
        Object Q2 = to.Q();
        if (z2 || Q2 == c0767Hj0) {
            Q2 = new D4(aa22, 24);
            to.l0(Q2);
        }
        to.r(false);
        InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(a.d(b, c7121rd1, null, false, null, null, (InterfaceC0439Ef0) Q2, 28), 18);
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
        int i6 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, m);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z3 = to.a instanceof InterfaceC1693Qh;
        if (!z3) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        C6060nO c6060nO4 = JO.f;
        YQ2.c(to, c6060nO4, a);
        C6060nO c6060nO5 = JO.e;
        YQ2.c(to, c6060nO5, n);
        C6060nO c6060nO6 = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
            AbstractC4244g8.n(i6, to, i6, c6060nO6);
        }
        C6060nO c6060nO7 = JO.d;
        YQ2.c(to, c6060nO7, h);
        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i7 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
        if (!z3) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO4, b2);
        YQ2.c(to, c6060nO5, n2);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
            AbstractC4244g8.n(i7, to, i7, c6060nO6);
        }
        YQ2.c(to, c6060nO7, h2);
        AbstractC5426kr.a(a.b(LZ2.f(d.l(c9113zb1, 10), AbstractC6304oM1.a), num == null ? AbstractC5216k03.d(4293870660L) : ZK.c, c2366Wt0), to, 0);
        float f4 = 8;
        AbstractC8216w03.a(to, d.p(c9113zb1, f4));
        String h3 = p13.h(R.string.settings_safety_watchman_header, new Object[]{p13.g(i, to)}, to);
        long j2 = ZK.d;
        AbstractC2020Tk2.b(h3, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.B(), to, 384, 0, 65530);
        to.r(true);
        float f5 = 12;
        float f6 = 24;
        InterfaceC0216Cb1 b3 = a.b(LZ2.f(androidx.compose.foundation.layout.a.e(AbstractC4244g8.d(c9113zb1, f5, to, c9113zb1, 1.0f), 0.75f), AbstractC6304oM1.b(f6)), AbstractC5216k03.d(4279046945L), c2366Wt0);
        I61 e = AbstractC5426kr.e(C7363sb1.S, false);
        int i8 = to.P;
        InterfaceC3431ct1 n3 = to.n();
        InterfaceC0216Cb1 h4 = CP0.h(to, b3);
        if (!z3) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO4, e);
        YQ2.c(to, c6060nO5, n3);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
            c6060nO = c6060nO6;
            AbstractC4244g8.n(i8, to, i8, c6060nO);
        } else {
            c6060nO = c6060nO6;
        }
        YQ2.c(to, c6060nO7, h4);
        if (num == null) {
            to.b0(978907428);
            watchmanActivity.l(str2, interfaceC9036zI0, to, ((i4 >> 15) & 14) | 576);
            to.r(false);
            c6060nO2 = c6060nO7;
            c6060nO3 = c6060nO;
            f = f5;
        } else {
            to.b0(978989640);
            String g = p13.g(num.intValue(), to);
            C1589Ph.a.a();
            c6060nO2 = c6060nO7;
            c6060nO3 = c6060nO;
            f = f5;
            AbstractC2020Tk2.b(g, androidx.compose.foundation.layout.a.m(c9113zb1, f6), C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 48, 0, 65016);
            to.r(false);
        }
        to.r(true);
        AbstractC8216w03.a(to, d.f(c9113zb1, f));
        if (i3 > 0) {
            to.b0(14483853);
            f2 = p13.f(R.plurals.settings_safety_watchman_faces, i3, new Object[]{String.valueOf(i3)}, to);
            to.r(false);
        } else {
            f2 = AT0.f(to, 14487310, R.string.settings_safety_watchman_nobody, to, false);
        }
        AbstractC2020Tk2.b(f2, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, 384, 0, 65530);
        if (!AbstractC2396Xa2.p(str)) {
            to.b0(14493371);
            f3 = p13.f(R.plurals.settings_safety_watchman_alerts_last, i2, new Object[]{String.valueOf(i2), str}, to);
            to.r(false);
        } else {
            to.b0(14497296);
            f3 = p13.f(R.plurals.settings_safety_watchman_alerts, i2, new Object[]{String.valueOf(i2)}, to);
            to.r(false);
        }
        String str3 = f3;
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        AbstractC2020Tk2.b(str3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
        to.b0(14503621);
        if (z) {
            i5 = 6;
        } else {
            String h5 = IB0.h(c9113zb1, 6, to, R.string.settings_safety_watchman_plug_in, to);
            c1589Ph.a();
            i5 = 6;
            AbstractC2020Tk2.b(h5, null, C1589Ph.c().m, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
        }
        to.r(false);
        InterfaceC0216Cb1 d = AbstractC4244g8.d(c9113zb1, 16, to, c9113zb1, 1.0f);
        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(f4), C7363sb1.a0, to, i5);
        int i9 = to.P;
        InterfaceC3431ct1 n4 = to.n();
        InterfaceC0216Cb1 h6 = CP0.h(to, d);
        if (!z3) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO4, a2);
        YQ2.c(to, c6060nO5, n4);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
            AbstractC4244g8.n(i9, to, i9, c6060nO3);
        }
        YQ2.c(to, c6060nO2, h6);
        C9169zp1 c9169zp1 = AbstractC1429Nt.a;
        c1589Ph.a();
        AbstractC6028nG.c(aa2, d.d(c9113zb1, 1.0f), false, AbstractC6304oM1.b(14), AbstractC1429Nt.a(C1589Ph.c().o, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC6810qO.a, to, (14 & (i4 >> 21)) | 805306416, 484);
        C5276kF1 f7 = AbstractC4244g8.f(to, true, true);
        if (f7 != null) {
            f7.d = new C0474Eo(watchmanActivity, i, i2, str, i3, num, str2, z, aa2, aa22, i4);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:1|(2:3|(4:5|6|7|(1:(1:(9:11|12|13|(1:15)|16|(1:24)|20|21|22)(2:25|26))(10:27|28|13|(0)|16|(1:18)|24|20|21|22))(18:29|(1:(1:103)(1:104))(1:33)|34|(1:36)(1:101)|37|(2:97|(1:99)(1:100))(1:41)|42|(1:43)|47|48|49|(1:51)(1:94)|52|(2:87|(2:89|(1:93)))(2:56|(1:58))|59|(8:61|(2:62|(2:64|(1:66)(1:84))(2:85|86))|67|(1:69)(1:83)|(1:71)|72|73|(9:75|(2:77|78)|28|13|(0)|16|(0)|24|20)(9:79|(2:81|82)|12|13|(0)|16|(0)|24|20))|21|22)))|107|6|7|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0036, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x024e, code lost:
    
        r2 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object n(WatchmanActivity watchmanActivity, DA2 da2, byte[] bArr, CS cs) {
        CA2 ca2;
        int i;
        Object rk1;
        Object value;
        C8006vA2 c8006vA2;
        Object obj;
        watchmanActivity.getClass();
        if (cs instanceof CA2) {
            ca2 = (CA2) cs;
            int i2 = ca2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ca2.S = i2 - Integer.MIN_VALUE;
                Object obj2 = ca2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ca2.S;
                if (i == 0) {
                    if (i == 1) {
                        LX2.c(obj2);
                        rk1 = (JSONObject) obj2;
                        JSONObject jSONObject = (JSONObject) (rk1 instanceof RK1 ? null : rk1);
                        File file = W5.a;
                        AT0.l("WATCHMAN telegram ok=", jSONObject == null && jSONObject.optBoolean("success"));
                        return C0589Fq2.a;
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj2);
                    rk1 = (JSONObject) obj2;
                    JSONObject jSONObject2 = (JSONObject) (rk1 instanceof RK1 ? null : rk1);
                    File file2 = W5.a;
                    AT0.l("WATCHMAN telegram ok=", jSONObject2 == null && jSONObject2.optBoolean("success"));
                    return C0589Fq2.a;
                }
                LX2.c(obj2);
                boolean z = da2.a;
                List list = da2.b;
                String concat = (z && (list.isEmpty() ^ true)) ? "Unknown face + ".concat(SK.R(list, null, null, null, null, 63)) : z ? "" : SK.R(list, null, null, null, null, 63);
                String str = AbstractC2396Xa2.p(concat) ? "Unknown face" : concat;
                String h = (da2.a && (da2.b.isEmpty() ^ true)) ? AbstractC8320wQ2.h(watchmanActivity, R.string.settings_safety_watchman_unknown_plus, SK.R(da2.b, null, null, null, null, 63)) : da2.a ? AbstractC8320wQ2.h(watchmanActivity, R.string.settings_safety_attempts_unknown_face, new Object[0]) : concat;
                long a = VJ2.a(watchmanActivity.getApplicationContext(), "watchman", concat, "watchman", bArr);
                M92 m92 = watchmanActivity.h0;
                do {
                    value = m92.getValue();
                    c8006vA2 = (C8006vA2) value;
                } while (!m92.h(value, C8006vA2.a(c8006vA2, 0, c8006vA2.b + 1, h, 0, null, 25)));
                File file3 = W5.a;
                W5.c("WATCHMAN alert stranger=" + da2.a + " known=" + da2.b.size());
                try {
                    NotificationManager notificationManager = (NotificationManager) watchmanActivity.getSystemService(NotificationManager.class);
                    if (notificationManager != null) {
                        notificationManager.createNotificationChannel(new NotificationChannel("maya_watchman", AbstractC8320wQ2.h(watchmanActivity, R.string.settings_safety_watchman_channel, new Object[0]), 4));
                        C6888qh1 c6888qh1 = new C6888qh1(watchmanActivity, "maya_watchman");
                        c6888qh1.v.icon = android.R.drawable.ic_menu_camera;
                        c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(watchmanActivity, R.string.settings_safety_watchman_notif_title, h));
                        c6888qh1.f = C6888qh1.c(AbstractC8320wQ2.h(watchmanActivity, R.string.settings_safety_watchman_notif_text, new Object[0]));
                        c6888qh1.d(16);
                        notificationManager.notify(7343, c6888qh1.b());
                    }
                } catch (Throwable unused) {
                }
                boolean z2 = da2.a;
                C0767Hj0 c0767Hj0 = C7996v80.b;
                if (z2 && c0767Hj0.F(watchmanActivity.getApplicationContext()).a.getBoolean("watch_say_stranger", true)) {
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    List list2 = da2.b;
                    MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                    if (mayaForegroundService != null) {
                        KX2.d(mayaForegroundService.N, null, 0, new C3460d01(mayaForegroundService, list2, null), 3);
                    }
                } else if (!da2.b.isEmpty()) {
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    List list3 = da2.b;
                    MayaForegroundService mayaForegroundService2 = MayaForegroundService.V5;
                    if (mayaForegroundService2 != null && !list3.isEmpty()) {
                        KX2.d(mayaForegroundService2.N, null, 0, new C3209c01(mayaForegroundService2, list3, null), 3);
                    }
                }
                if (c0767Hj0.F(watchmanActivity.getApplicationContext()).a.getBoolean("watch_telegram", true)) {
                    Iterator it = VJ2.c(watchmanActivity.getApplicationContext()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (((C7958uz0) obj).a == a) {
                            break;
                        }
                    }
                    C7958uz0 c7958uz0 = (C7958uz0) obj;
                    String str2 = c7958uz0 != null ? c7958uz0.f : null;
                    String str3 = str2 != null ? str2 : "";
                    String k = AbstractC3830eU.k("Maya watchman: ", str, " seen at ", new SimpleDateFormat("h:mm a", Locale.US).format(new Date()));
                    C0029Ag2 c0029Ag2 = new C0029Ag2(watchmanActivity.getApplicationContext());
                    if (!AbstractC2396Xa2.p(str3)) {
                        JSONObject put = new JSONObject().put("path", str3).put("caption", k);
                        ca2.S = 1;
                        obj2 = c0029Ag2.c("telegram_send_file", put, ca2);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        rk1 = (JSONObject) obj2;
                        JSONObject jSONObject22 = (JSONObject) (rk1 instanceof RK1 ? null : rk1);
                        File file22 = W5.a;
                        AT0.l("WATCHMAN telegram ok=", jSONObject22 == null && jSONObject22.optBoolean("success"));
                    } else {
                        JSONObject put2 = new JSONObject().put("text", k);
                        ca2.S = 2;
                        obj2 = c0029Ag2.c("telegram_send_message", put2, ca2);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        rk1 = (JSONObject) obj2;
                        JSONObject jSONObject222 = (JSONObject) (rk1 instanceof RK1 ? null : rk1);
                        File file222 = W5.a;
                        AT0.l("WATCHMAN telegram ok=", jSONObject222 == null && jSONObject222.optBoolean("success"));
                    }
                }
                return C0589Fq2.a;
            }
        }
        ca2 = new CA2(watchmanActivity, cs);
        Object obj22 = ca2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ca2.S;
        if (i == 0) {
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(C6425oq2.i(context));
    }

    public final void l(String str, InterfaceC9036zI0 interfaceC9036zI0, TO to, int i) {
        to.d0(-1439956514);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(1587253453);
        Object Q = to.Q();
        Object obj = OO.a;
        Object obj2 = Q;
        if (Q == obj) {
            C6264oC1 c6264oC1 = new C6264oC1(context);
            c6264oC1.setScaleType(EnumC5764mC1.FILL_CENTER);
            to.l0(c6264oC1);
            obj2 = c6264oC1;
        }
        C6264oC1 c6264oC12 = (C6264oC1) obj2;
        Object k = AbstractC2628Zg2.k(1587257028, to, false);
        if (k == obj) {
            k = Executors.newSingleThreadExecutor();
            to.l0(k);
        }
        to.r(false);
        AbstractC6793qJ2.b(C0589Fq2.a, new C5926mr(context, c6264oC12, (ExecutorService) k, str, interfaceC9036zI0, this, 8), to);
        androidx.compose.ui.viewinterop.a.a(new C4743i70(c6264oC12, 4), d.c, null, to, 48);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(this, str, interfaceC9036zI0, i, 27);
        }
    }

    @Override // defpackage.AbstractActivityC3798eM, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i = 1;
        super.onCreate(bundle);
        p0 = this;
        getWindow().addFlags(128);
        C7996v80 F = C7996v80.b.F(this);
        String string = F.a.getString("watch_lens", "back");
        String str = string != null ? string : "back";
        Intent intent = getIntent();
        this.o0 = intent != null && intent.getBooleanExtra("names", false);
        F.a.edit().putLong("watch_started_at", System.currentTimeMillis()).apply();
        File file = W5.a;
        W5.c("WATCHMAN start lens=" + str + " names=" + this.o0);
        KX2.d(this.i0, null, 0, new C9006zA2(this, null), 3);
        AbstractC4049fM.a(this, new C5802mM(new BA2(this, str, i), true, 1187777146));
        Window window = getWindow();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.screenBrightness = -1.0f;
        window.setAttributes(attributes);
        this.m0 = SystemClock.elapsedRealtime() + 8000;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.n0 = false;
        if (p0 == this) {
            p0 = null;
        }
        AbstractC5815mP0.b(this.i0, null);
        W5.c("WATCHMAN stop");
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        this.n0 = false;
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.n0 = true;
    }
}
