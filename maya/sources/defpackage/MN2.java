package defpackage;

import android.view.KeyEvent;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import javax.net.ssl.SSLException;

/* loaded from: classes.dex */
public abstract class MN2 {
    public static final StackTraceElement[] a = new StackTraceElement[0];
    public static C1854Rv0 b;

    public static final boolean a(int i, KeyEvent keyEvent) {
        return ((int) (AbstractC4508hB0.k(keyEvent) >> 32)) == i;
    }

    public static final C1854Rv0 b() {
        C1854Rv0 c1854Rv0 = b;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz c0622Fz = new C0622Fz(3, false);
        c0622Fz.l(3.0f, 17.46f);
        c0622Fz.r(3.04f);
        c0622Fz.g(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        c0622Fz.i(3.04f);
        c0622Fz.g(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
        c0622Fz.j(17.81f, 9.94f);
        c0622Fz.k(-3.75f, -3.75f);
        c0622Fz.j(3.15f, 17.1f);
        c0622Fz.g(-0.1f, 0.1f, -0.15f, 0.22f, -0.15f, 0.36f);
        c0622Fz.e();
        c0622Fz.l(20.71f, 7.04f);
        c0622Fz.g(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        c0622Fz.k(-2.34f, -2.34f);
        c0622Fz.g(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        c0622Fz.k(-1.83f, 1.83f);
        c0622Fz.k(3.75f, 3.75f);
        c0622Fz.k(1.83f, -1.83f);
        c0622Fz.e();
        C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b2 = c1750Qv0.b();
        b = b2;
        return b2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x019a, code lost:
    
        if (defpackage.AbstractC1564Pa2.x(r4, "connection reset", false) == false) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(Throwable th) {
        boolean z;
        Iterator it;
        String str;
        ArrayList arrayList = new ArrayList(6);
        loop0: while (th != null && arrayList.size() < 6) {
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((Throwable) it2.next()) == th) {
                        break loop0;
                    }
                }
            }
            arrayList.add(th);
            th = th.getCause();
        }
        String lowerCase = SK.R(arrayList, " | ", null, null, C0644Ge1.b0, 30).toLowerCase(Locale.ROOT);
        if (AbstractC1564Pa2.x(lowerCase, "pinning failure", false) || AbstractC1564Pa2.x(lowerCase, "pin verification failed", false)) {
            return "pin";
        }
        if (AbstractC1564Pa2.x(lowerCase, "eperm", false) || AbstractC1564Pa2.x(lowerCase, "operation not permitted", false)) {
            return "blocked";
        }
        if (!AbstractC1564Pa2.x(lowerCase, "not verified", false)) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Throwable th2 = (Throwable) it3.next();
                    if (!(th2 instanceof CertificateException) && !(th2 instanceof CertPathValidatorException)) {
                    }
                }
            }
            z = false;
            it = arrayList.iterator();
            while (it.hasNext()) {
                Throwable th3 = (Throwable) it.next();
                String message = th3.getMessage();
                if (message == null) {
                    message = "";
                }
                String lowerCase2 = message.toLowerCase(Locale.ROOT);
                if (th3 instanceof UnknownHostException) {
                    str = "dns";
                } else {
                    String str2 = "tls";
                    if (th3 instanceof SSLException) {
                        if (z) {
                            str = "tls_cert";
                        }
                        str = str2;
                    } else {
                        String str3 = "connect_timeout";
                        if (th3 instanceof SocketTimeoutException) {
                            if (!AbstractC1564Pa2.x(lowerCase, "handshake", false)) {
                                if (!AbstractC1564Pa2.x(lowerCase, "failed to connect", false) && !AbstractC1564Pa2.x(lowerCase, "connect timed out", false)) {
                                    str = "read_timeout";
                                }
                                str = str3;
                            }
                            str = str2;
                        } else if (th3 instanceof InterruptedIOException) {
                            str = AbstractC1564Pa2.x(lowerCase2, "interrupt", false) ? "interrupted" : "timeout";
                        } else {
                            str2 = "no_route";
                            if (!(th3 instanceof NoRouteToHostException)) {
                                if (th3 instanceof ConnectException) {
                                    str = "refused";
                                    if (!AbstractC1564Pa2.x(lowerCase, "refused", false)) {
                                        if (!AbstractC1564Pa2.x(lowerCase, "unreachable", false) && !AbstractC1564Pa2.x(lowerCase, "enetunreach", false) && !AbstractC1564Pa2.x(lowerCase, "ehostunreach", false)) {
                                            if (!AbstractC1564Pa2.x(lowerCase, "timed out", false) && !AbstractC1564Pa2.x(lowerCase, "etimedout", false)) {
                                                str = "connect";
                                            }
                                            str = str3;
                                        }
                                    }
                                } else {
                                    str3 = "reset";
                                    if (th3 instanceof SocketException) {
                                        if (!AbstractC1564Pa2.x(lowerCase2, "reset", false) && !AbstractC1564Pa2.x(lowerCase2, "abort", false) && !AbstractC1564Pa2.x(lowerCase2, "broken pipe", false) && !AbstractC1564Pa2.x(lowerCase2, "epipe", false)) {
                                            if (!AbstractC1564Pa2.x(lowerCase2, "unreachable", false)) {
                                                str = "socket";
                                            }
                                        }
                                        str = str3;
                                    } else {
                                        str2 = "eof";
                                        if (!(th3 instanceof EOFException)) {
                                            if (th3 instanceof IOException) {
                                                if (!AbstractC1564Pa2.x(lowerCase2, "unexpected end of stream", false)) {
                                                    if (!AbstractC1564Pa2.x(lowerCase2, "stream was reset", false)) {
                                                    }
                                                    str = str3;
                                                }
                                            }
                                            str = null;
                                        }
                                    }
                                }
                            }
                            str = str2;
                        }
                    }
                }
                if (str != null) {
                    return str;
                }
            }
            return "other";
        }
        z = true;
        it = arrayList.iterator();
        while (it.hasNext()) {
        }
        return "other";
    }
}
