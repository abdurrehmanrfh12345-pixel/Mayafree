package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.List;

/* renamed from: za, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9107za {
    public static final /* synthetic */ int a = 0;
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final void a(C6468p1 c6468p1, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(42957805);
        if ((i & 14) == 0) {
            i2 = (to.i(c6468p1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C1589Ph c1589Ph = C1589Ph.a;
            O31 c = C1589Ph.c();
            c1589Ph.a();
            long j = C1589Ph.c().m;
            c1589Ph.a();
            long h = AbstractC5216k03.h(c.t ? 0.22f : 0.16f, C1589Ph.c().h, j);
            c1589Ph.a();
            DS2.a(interfaceC0439Ef0, new C4097fY(3), AbstractC1416Np2.o(-1080549962, to, new JS(0.82f * ((Configuration) to.l(AndroidCompositionLocals_androidKt.a)).screenHeightDp, AbstractC6304oM1.b(C1589Ph.b().O * 24), h, j, c, interfaceC0439Ef0, c6468p1)), to, ((i3 >> 3) & 14) | 432, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7475t3(c6468p1, interfaceC0439Ef0, i, 5);
        }
    }

    public static final int b(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    public static void c(StringBuilder sb, Object obj, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (interfaceC0543Ff0 != null) {
            sb.append((CharSequence) interfaceC0543Ff0.l(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static final float d(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    public static final ArrayList e(InterfaceC5459kz0 interfaceC5459kz0) {
        UD0 H0 = ((AbstractC8052vM0) interfaceC5459kz0).H0();
        boolean f = f(H0);
        List p = H0.p();
        ArrayList arrayList = new ArrayList(p.size());
        int size = p.size();
        for (int i = 0; i < size; i++) {
            UD0 ud0 = (UD0) p.get(i);
            arrayList.add(f ? ud0.l() : ud0.m());
        }
        return arrayList;
    }

    public static final boolean f(UD0 ud0) {
        int C = AbstractC8195vw.C(ud0.k0.c);
        if (C != 0) {
            if (C == 1) {
                return true;
            }
            if (C != 2) {
                if (C == 3) {
                    return true;
                }
                if (C != 4) {
                    throw new RuntimeException();
                }
                UD0 s = ud0.s();
                if (s != null) {
                    return f(s);
                }
                throw new IllegalArgumentException("no parent for idle node".toString());
            }
        }
        return false;
    }

    public static final void g(float[] fArr, float[] fArr2) {
        float d = d(fArr2, 0, fArr, 0);
        float d2 = d(fArr2, 0, fArr, 1);
        float d3 = d(fArr2, 0, fArr, 2);
        float d4 = d(fArr2, 0, fArr, 3);
        float d5 = d(fArr2, 1, fArr, 0);
        float d6 = d(fArr2, 1, fArr, 1);
        float d7 = d(fArr2, 1, fArr, 2);
        float d8 = d(fArr2, 1, fArr, 3);
        float d9 = d(fArr2, 2, fArr, 0);
        float d10 = d(fArr2, 2, fArr, 1);
        float d11 = d(fArr2, 2, fArr, 2);
        float d12 = d(fArr2, 2, fArr, 3);
        float d13 = d(fArr2, 3, fArr, 0);
        float d14 = d(fArr2, 3, fArr, 1);
        float d15 = d(fArr2, 3, fArr, 2);
        float d16 = d(fArr2, 3, fArr, 3);
        fArr[0] = d;
        fArr[1] = d2;
        fArr[2] = d3;
        fArr[3] = d4;
        fArr[4] = d5;
        fArr[5] = d6;
        fArr[6] = d7;
        fArr[7] = d8;
        fArr[8] = d9;
        fArr[9] = d10;
        fArr[10] = d11;
        fArr[11] = d12;
        fArr[12] = d13;
        fArr[13] = d14;
        fArr[14] = d15;
        fArr[15] = d16;
    }
}
