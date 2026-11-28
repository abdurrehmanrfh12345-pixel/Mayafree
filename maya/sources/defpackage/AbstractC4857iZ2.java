package defpackage;

import androidx.security.crypto.MasterKey;
import java.security.cert.X509Certificate;

/* renamed from: iZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4857iZ2 {
    public static final void a(Object obj, int i, C5775mF0 c5775mF0, C5802mM c5802mM, TO to, int i2) {
        int i3;
        to.d0(-2079116560);
        if ((i2 & 6) == 0) {
            i3 = (to.i(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= to.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= to.i(c5775mF0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= to.i(c5802mM) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            boolean g = to.g(obj) | to.g(c5775mF0);
            Object Q = to.Q();
            Object obj2 = OO.a;
            if (g || Q == obj2) {
                Q = new C5525lF0(obj, c5775mF0);
                to.l0(Q);
            }
            C5525lF0 c5525lF0 = (C5525lF0) Q;
            C2663Zp1 c2663Zp1 = c5525lF0.c;
            C3419cq1 c3419cq1 = c5525lF0.e;
            C3419cq1 c3419cq12 = c5525lF0.f;
            c2663Zp1.i(i);
            PD1 pd1 = AbstractC8193vv1.a;
            C5525lF0 c5525lF02 = (C5525lF0) to.l(pd1);
            V42 c = AbstractC4965j03.c();
            InterfaceC0543Ff0 f = c != null ? c.f() : null;
            V42 d = AbstractC4965j03.d(c);
            try {
                if (c5525lF02 != ((C5525lF0) c3419cq12.getValue())) {
                    c3419cq12.setValue(c5525lF02);
                    if (c5525lF0.d.h() > 0) {
                        C5525lF0 c5525lF03 = (C5525lF0) c3419cq1.getValue();
                        if (c5525lF03 != null) {
                            c5525lF03.c();
                        }
                        if (c5525lF02 != null) {
                            c5525lF02.b();
                        } else {
                            c5525lF02 = null;
                        }
                        c3419cq1.setValue(c5525lF02);
                    }
                }
                AbstractC4965j03.f(c, d, f);
                boolean g2 = to.g(c5525lF0);
                Object Q2 = to.Q();
                if (g2 || Q2 == obj2) {
                    Q2 = new C2893ak0(c5525lF0, 12);
                    to.l0(Q2);
                }
                AbstractC6793qJ2.b(c5525lF0, (InterfaceC0543Ff0) Q2, to);
                AbstractC8466x03.a(pd1.a(c5525lF0), c5802mM, to, ((i3 >> 6) & 112) | 8);
            } catch (Throwable th) {
                AbstractC4965j03.f(c, d, f);
                throw th;
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1249Ma(obj, i, c5775mF0, c5802mM, i2, 6);
        }
    }

    public static String b(X509Certificate x509Certificate) {
        if (!(x509Certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }
        return "sha256/" + C1779Rc1.F(x509Certificate.getPublicKey().getEncoded()).c("SHA-256").a();
    }
}
