package defpackage;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* renamed from: Gi1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0660Gi1 implements HostnameVerifier {
    public static final C0660Gi1 a = new Object();

    public static List a(X509Certificate x509Certificate, int i) {
        Object obj;
        H30 h30 = H30.N;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return h30;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && TX2.b(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return h30;
        }
    }

    public static boolean b(String str) {
        int i;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("endIndex < beginIndex: ", length2, " < 0").toString());
        }
        if (length2 > str.length()) {
            StringBuilder h = AbstractC1815Rl1.h("endIndex > string.length: ", length2, " > ");
            h.append(str.length());
            throw new IllegalArgumentException(h.toString().toString());
        }
        long j = 0;
        int i2 = 0;
        while (i2 < length2) {
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                j++;
            } else {
                if (charAt < 2048) {
                    i = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    i = 3;
                } else {
                    int i3 = i2 + 1;
                    char charAt2 = i3 < length2 ? str.charAt(i3) : (char) 0;
                    if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                        j++;
                        i2 = i3;
                    } else {
                        j += 4;
                        i2 += 2;
                    }
                }
                j += i;
            }
            i2++;
        }
        return length == ((int) j);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[LOOP:1: B:23:0x0054->B:54:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(String str, X509Certificate x509Certificate) {
        boolean z;
        int length;
        if (AbstractC1013Js2.f.e(str)) {
            String e = AbstractC3583dU2.e(str);
            List a2 = a(x509Certificate, 7);
            if (!a2.isEmpty()) {
                Iterator it = a2.iterator();
                while (it.hasNext()) {
                    if (TX2.b(e, AbstractC3583dU2.e((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            if (b(str)) {
                str = str.toLowerCase(Locale.US);
            }
            List<String> a3 = a(x509Certificate, 2);
            if (!a3.isEmpty()) {
                for (String str2 : a3) {
                    if (str.length() != 0 && !AbstractC2396Xa2.u(str, ".", false) && !AbstractC2396Xa2.m(str, "..", false) && str2 != null && str2.length() != 0 && !AbstractC2396Xa2.u(str2, ".", false) && !AbstractC2396Xa2.m(str2, "..", false)) {
                        String concat = !AbstractC2396Xa2.m(str, ".", false) ? str.concat(".") : str;
                        if (!AbstractC2396Xa2.m(str2, ".", false)) {
                            str2 = str2.concat(".");
                        }
                        if (b(str2)) {
                            str2 = str2.toLowerCase(Locale.US);
                        }
                        if (!AbstractC1564Pa2.x(str2, "*", false)) {
                            z = TX2.b(concat, str2);
                        } else if (AbstractC2396Xa2.u(str2, "*.", false) && AbstractC1564Pa2.K(str2, '*', 1, false, 4) == -1 && concat.length() >= str2.length() && !"*.".equals(str2)) {
                            String substring = str2.substring(1);
                            if (AbstractC2396Xa2.m(concat, substring, false) && ((length = concat.length() - substring.length()) <= 0 || AbstractC1564Pa2.P(concat, '.', length - 1, 4) == -1)) {
                                z = true;
                            }
                        }
                        if (!z) {
                            return true;
                        }
                    }
                    z = false;
                    if (!z) {
                    }
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        if (b(str)) {
            try {
            } catch (SSLException unused) {
                return false;
            }
        }
        return c(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
    }
}
