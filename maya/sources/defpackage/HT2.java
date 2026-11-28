package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.getmaya.android.R;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public abstract class HT2 {
    public static C1854Rv0 a;

    public static void a(Activity activity, String str) {
        Context applicationContext = activity.getApplicationContext();
        boolean c = C0030Ah.N.c();
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i >= 33) {
            try {
                Set set = AbstractC2209Vg.a;
                activity.setRecentsScreenshotEnabled(!(c && i >= 33));
            } catch (Throwable unused) {
            }
        }
        Set set2 = AbstractC2209Vg.a;
        boolean z2 = C2313Wg.b.s(applicationContext).a.getBoolean("shots_blocked", true);
        if (c && (i < 33 || (z2 && SK.D(AbstractC2209Vg.a, str)))) {
            z = true;
        }
        try {
            if (z) {
                activity.getWindow().addFlags(8192);
            } else {
                activity.getWindow().clearFlags(8192);
            }
        } catch (Throwable unused2) {
        }
    }

    public static final InterfaceC1367Nd1 b(C7121rd1 c7121rd1, TO to) {
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = new VB1(c7121rd1, interfaceC1367Nd1, null);
            to.l0(Q2);
        }
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, c7121rd1);
        return interfaceC1367Nd1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8656xm0 c(SSLSession sSLSession) {
        List list;
        Certificate[] localCertificates;
        Certificate[] peerCertificates;
        List list2 = H30.N;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null".toString());
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        UF v = UF.b.v(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null".toString());
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        EnumC5158jm2 b = AbstractC6817qP2.b(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
        }
        if (peerCertificates != null) {
            list = AbstractC1013Js2.l(Arrays.copyOf(peerCertificates, peerCertificates.length));
            localCertificates = sSLSession.getLocalCertificates();
            if (localCertificates != null) {
                list2 = AbstractC1013Js2.l(Arrays.copyOf(localCertificates, localCertificates.length));
            }
            return new C8656xm0(b, v, list2, new C8406wm0(0, list));
        }
        list = list2;
        localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
        }
        return new C8656xm0(b, v, list2, new C8406wm0(0, list));
    }

    public static void d(Context context, C6888qh1 c6888qh1, String str) {
        Object rk1;
        try {
            rk1 = e(context, str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = EnumC2105Ug.N;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        Object obj2 = (EnumC2105Ug) rk1;
        if (obj2 == obj) {
            return;
        }
        c6888qh1.q = 0;
        C6888qh1 c6888qh12 = new C6888qh1(context, str);
        c6888qh12.v.icon = R.drawable.ic_stat_maya;
        c6888qh12.e = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.settings_safety_applock_note_title, new Object[0]));
        c6888qh12.f = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.settings_safety_applock_note_body, new Object[0]));
        c6888qh1.r = c6888qh12.b();
        if (obj2 == EnumC2105Ug.P) {
            c6888qh1.e(null);
            c6888qh1.h = null;
            c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.settings_safety_applock_note_title, new Object[0]));
            c6888qh1.f = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.settings_safety_applock_note_body, new Object[0]));
            c6888qh1.m = null;
            c6888qh1.v.tickerText = C6888qh1.c(null);
        }
    }

    public static EnumC2105Ug e(Context context, String str) {
        char c = SK.D(AbstractC2209Vg.b, str) ? (char) 1 : SK.D(AbstractC2209Vg.c, str) ? (char) 2 : (char) 3;
        EnumC2105Ug enumC2105Ug = EnumC2105Ug.N;
        if (c != 3) {
            return enumC2105Ug;
        }
        C0030Ah c0030Ah = C0030Ah.N;
        boolean c2 = c0030Ah.c();
        return (c2 && c == 3) ? ((c2 && c0030Ah.e()) && C2313Wg.b.s(context).a.getBoolean("hide_content", true)) ? EnumC2105Ug.P : EnumC2105Ug.O : enumC2105Ug;
    }
}
