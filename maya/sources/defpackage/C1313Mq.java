package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;

/* renamed from: Mq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1313Mq {
    public static final C1313Mq a = new Object();
    public static final float b;

    /* JADX WARN: Type inference failed for: r0v0, types: [Mq, java.lang.Object] */
    static {
        float f = EY1.a;
        float f2 = EY1.c;
        b = 640;
    }

    public final void a(InterfaceC0216Cb1 interfaceC0216Cb1, float f, float f2, InterfaceC5352kY1 interfaceC5352kY1, long j, TO to, int i, int i2) {
        long j2;
        long j3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        float f3;
        float f4;
        InterfaceC5352kY1 interfaceC5352kY12;
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        InterfaceC5352kY1 interfaceC5352kY13;
        long j4;
        float f5;
        float f6;
        int i4;
        to.d0(-1364277227);
        int i5 = i | 438;
        if ((i & 3072) == 0) {
            i5 = i | 1462;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                j2 = j;
                if (to.f(j2)) {
                    i4 = 16384;
                    i5 |= i4;
                }
            } else {
                j2 = j;
            }
            i4 = 8192;
            i5 |= i4;
        } else {
            j2 = j;
        }
        if ((i5 & 9363) == 9362 && to.F()) {
            to.V();
            f5 = f;
            f6 = f2;
            interfaceC5352kY13 = interfaceC5352kY1;
            j4 = j2;
            interfaceC0216Cb13 = interfaceC0216Cb1;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                float f7 = EY1.b;
                float f8 = EY1.a;
                C6054nM1 c6054nM1 = ((C6102nY1) to.l(AbstractC6352oY1.a)).e;
                int i6 = i5 & (-7169);
                if ((i2 & 16) != 0) {
                    j3 = AbstractC4798iL.d(19, to);
                    interfaceC0216Cb12 = c9113zb1;
                    f3 = f7;
                    f4 = f8;
                    interfaceC5352kY12 = c6054nM1;
                    i3 = i5 & (-64513);
                } else {
                    j3 = j2;
                    interfaceC0216Cb12 = c9113zb1;
                    f3 = f7;
                    f4 = f8;
                    interfaceC5352kY12 = c6054nM1;
                    i3 = i6;
                }
            } else {
                to.V();
                i3 = i5 & (-7169);
                if ((i2 & 16) != 0) {
                    i3 = i5 & (-64513);
                }
                interfaceC0216Cb12 = interfaceC0216Cb1;
                f3 = f;
                f4 = f2;
                interfaceC5352kY12 = interfaceC5352kY1;
                j3 = j2;
            }
            to.s();
            String d = AbstractC6890qi.d(R.string.m3c_bottom_sheet_drag_handle_description, to);
            InterfaceC0216Cb1 o = a.o(interfaceC0216Cb12, 0.0f, HY1.a, 1);
            boolean g = to.g(d);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new J8(d, 1);
                to.l0(Q);
            }
            AbstractC3118bd2.a(AbstractC6832qT1.b(o, false, (InterfaceC0543Ff0) Q), interfaceC5352kY12, j3, 0L, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1039573072, to, new C1106Kq(f3, f4)), to, 12582912 | ((i3 >> 6) & 896), 120);
            interfaceC0216Cb13 = interfaceC0216Cb12;
            interfaceC5352kY13 = interfaceC5352kY12;
            j4 = j3;
            f5 = f3;
            f6 = f4;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1210Lq(this, interfaceC0216Cb13, f5, f6, interfaceC5352kY13, j4, i, i2);
        }
    }
}
