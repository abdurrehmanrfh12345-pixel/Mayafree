package defpackage;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.draw.a;
import androidx.security.crypto.MasterKey;

/* renamed from: Gs0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0699Gs0 {
    public static final InterfaceC0216Cb1 a;

    static {
        C9113zb1 c9113zb1 = C9113zb1.b;
        float f = AbstractC0075As0.a;
        a = d.l(c9113zb1, AbstractC0075As0.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C1854Rv0 c1854Rv0, String str, InterfaceC0216Cb1 interfaceC0216Cb1, long j, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        long j2;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        long j3;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        long j4;
        int i4;
        to.d0(-126890956);
        if ((i & 6) == 0) {
            i3 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    j2 = j;
                    if (to.f(j2)) {
                        i4 = 2048;
                        i3 |= i4;
                    }
                } else {
                    j2 = j;
                }
                i4 = 1024;
                i3 |= i4;
            } else {
                j2 = j;
            }
            if ((i3 & 1171) == 1170 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    InterfaceC0216Cb1 interfaceC0216Cb15 = i5 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                    if ((i2 & 8) == 0) {
                        i3 &= -7169;
                        interfaceC0216Cb13 = interfaceC0216Cb15;
                        j3 = ((ZK) to.l(AbstractC6072nR.a)).a;
                        to.s();
                        b(AbstractC7574tR2.j(c1854Rv0, to), str, interfaceC0216Cb13, j3, to, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168));
                        interfaceC0216Cb14 = interfaceC0216Cb13;
                        j4 = j3;
                    } else {
                        interfaceC0216Cb13 = interfaceC0216Cb15;
                    }
                } else {
                    to.V();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                }
                j3 = j2;
                to.s();
                b(AbstractC7574tR2.j(c1854Rv0, to), str, interfaceC0216Cb13, j3, to, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168));
                interfaceC0216Cb14 = interfaceC0216Cb13;
                j4 = j3;
            } else {
                to.V();
                interfaceC0216Cb14 = interfaceC0216Cb12;
                j4 = j2;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C0595Fs0(c1854Rv0, str, interfaceC0216Cb14, j4, i, i2);
                return;
            }
            return;
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        if ((i & 3072) != 0) {
        }
        if ((i3 & 1171) == 1170) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i5 == 0) {
        }
        if ((i2 & 8) == 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0121, code lost:
    
        if (java.lang.Float.isInfinite(defpackage.C5716m02.b(r9)) != false) goto L82;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(C0289Ct2 c0289Ct2, String str, InterfaceC0216Cb1 interfaceC0216Cb1, long j, TO to, int i) {
        int i2;
        C1725Qp c1725Qp;
        boolean z;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-2142239481);
        if ((i & 6) == 0) {
            i2 = (to.i(c0289Ct2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.f(j) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            boolean z2 = (((i2 & 7168) ^ 3072) > 2048 && to.f(j)) || (i2 & 3072) == 2048;
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (z2 || Q == c0767Hj0) {
                if (ZK.c(j, ZK.h)) {
                    c1725Qp = null;
                } else {
                    c1725Qp = new C1725Qp(j, 5, Build.VERSION.SDK_INT >= 29 ? C1829Rp.a.a(j, 5) : new PorterDuffColorFilter(AbstractC5216k03.j(j), AbstractC8078vS2.d(5)));
                }
                Q = c1725Qp;
                to.l0(Q);
            }
            AbstractC3043bL abstractC3043bL = (AbstractC3043bL) Q;
            to.b0(-2144891392);
            InterfaceC0216Cb1 interfaceC0216Cb13 = C9113zb1.b;
            if (str != null) {
                boolean z3 = (i2 & 112) == 32;
                Object Q2 = to.Q();
                if (z3 || Q2 == c0767Hj0) {
                    Q2 = new J8(str, 20);
                    to.l0(Q2);
                }
                z = false;
                interfaceC0216Cb12 = AbstractC6832qT1.b(interfaceC0216Cb13, false, (InterfaceC0543Ff0) Q2);
            } else {
                z = false;
                interfaceC0216Cb12 = interfaceC0216Cb13;
            }
            to.r(z);
            if (!C5716m02.a(c0289Ct2.d(), 9205357640488583168L)) {
                long d = c0289Ct2.d();
                if (Float.isInfinite(C5716m02.d(d))) {
                }
                AbstractC5426kr.a(a.d(interfaceC0216Cb1.k(interfaceC0216Cb13), c0289Ct2, null, JR.b, 0.0f, abstractC3043bL, 22).k(interfaceC0216Cb12), to, 0);
            }
            interfaceC0216Cb13 = a;
            AbstractC5426kr.a(a.d(interfaceC0216Cb1.k(interfaceC0216Cb13), c0289Ct2, null, JR.b, 0.0f, abstractC3043bL, 22).k(interfaceC0216Cb12), to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new HC(c0289Ct2, str, interfaceC0216Cb1, j, i);
        }
    }
}
