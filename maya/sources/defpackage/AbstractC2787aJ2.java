package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;

/* renamed from: aJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2787aJ2 {
    public static final int[] a = new int[0];
    public static final Object[] b = new Object[0];
    public static C1854Rv0 c;

    public static final void a(EnumC2859ab2 enumC2859ab2, YT0 yt0, TO to, int i) {
        int i2;
        C7294sK0 c7294sK0 = C7294sK0.d0;
        to.d0(1426466214);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC2859ab2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(yt0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c7294sK0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            if (enumC2859ab2 == EnumC2859ab2.N) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C8587xV(enumC2859ab2, yt0, i, 0);
                    return;
                }
                return;
            }
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            C1589Ph c1589Ph = C1589Ph.a;
            O31 c2 = C1589Ph.c();
            c1589Ph.a();
            long j = C1589Ph.c().m;
            c1589Ph.a();
            long h = AbstractC5216k03.h(c2.t ? 0.22f : 0.16f, C1589Ph.c().h, j);
            c1589Ph.a();
            DS2.a(c7294sK0, new C4097fY(3), AbstractC1416Np2.o(-40309137, to, new NF(0.82f * ((Configuration) to.l(AndroidCompositionLocals_androidKt.a)).screenHeightDp, AbstractC6304oM1.b(C1589Ph.b().O * 24), h, j, c2, context, yt0)), to, ((i3 >> 6) & 14) | 432, 0);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C8587xV(enumC2859ab2, yt0, i, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b0, code lost:
    
        if (defpackage.TX2.b(r33.Q(), java.lang.Integer.valueOf(r5)) == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(int i, String str, long j, TO to, int i2) {
        int i3;
        float f;
        to.d0(1115968906);
        if ((i2 & 14) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i3;
        if ((i4 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f2 = X51.c;
            InterfaceC0216Cb1 q = a.q(c9113zb1, 0.0f, 0.0f, 0.0f, f2, 7);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, q);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, b2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O) {
                f = f2;
            } else {
                f = f2;
            }
            AbstractC4244g8.n(i5, to, i5, c6060nO3);
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 b3 = androidx.compose.foundation.a.b(LZ2.f(d.l(c9113zb1, 22), AbstractC6304oM1.a), ZK.b(0.2f, j), PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b3);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC2020Tk2.b(String.valueOf(i), null, j, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, i4 & 896, 0, 65018);
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(str, null, ZK.b(0.92f, C1589Ph.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, (i4 >> 3) & 14, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7123re(i, i2, 1, j, str);
        }
    }

    public static final int c(int i, int i2, int[] iArr) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [MK, F91] */
    public static F91 d(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i = duplicate.getShort() & 65535;
        if (i > 100) {
            throw new IOException("Cannot read metadata.");
        }
        duplicate.position(duplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            duplicate.position(duplicate.position() + ((int) (j - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j2 = duplicate.getInt() & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = duplicate.getInt();
                long j3 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    duplicate.position((int) (j3 + j));
                    ?? mk = new MK(2);
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    mk.Q = duplicate;
                    mk.N = position;
                    int i6 = position - duplicate.getInt(position);
                    mk.O = i6;
                    mk.P = ((ByteBuffer) mk.Q).getShort(i6);
                    return mk;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }
}
