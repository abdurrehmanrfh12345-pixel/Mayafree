package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.layout.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.UUID;

/* renamed from: Wb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2293Wb {
    public static final C4061fP a = AbstractC8466x03.c(C7711u.h0);

    /* JADX WARN: Code restructure failed: missing block: B:51:0x013b, code lost:
    
        if (r7 == r1) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC2754aB1 interfaceC2754aB1, InterfaceC0439Ef0 interfaceC0439Ef0, C3005bB1 c3005bB1, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        int i4;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        String str;
        Object Q;
        Object obj;
        boolean z;
        Object obj2;
        int i5;
        int i6;
        boolean i7;
        Object obj3;
        boolean i8;
        Object Q2;
        boolean z2;
        Object Q3;
        boolean i9;
        Object Q4;
        Throwable th;
        boolean i10;
        Object Q5;
        boolean i11;
        Object Q6;
        to.d0(-830247068);
        if ((i & 6) == 0) {
            i3 = (to.g(interfaceC2754aB1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            interfaceC0439Ef02 = interfaceC0439Ef0;
            i3 |= to.i(interfaceC0439Ef02) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= to.g(c3005bB1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= to.i(c5802mM) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) == 1170 || !to.F()) {
                interfaceC0439Ef03 = i12 == 0 ? null : interfaceC0439Ef02;
                View view = (View) to.l(AndroidCompositionLocals_androidKt.f);
                PW pw = (PW) to.l(AbstractC3560dP.f);
                str = (String) to.l(a);
                HD0 hd0 = (HD0) to.l(AbstractC3560dP.l);
                RO d = AbstractC7216s03.d(to);
                InterfaceC1367Nd1 m = AbstractC6217o03.m(c5802mM, to);
                boolean z3 = false;
                UUID uuid = (UUID) AbstractC9098zX2.b(new Object[0], null, C7711u.i0, to, 3072, 6);
                Q = to.Q();
                obj = OO.a;
                if (Q != obj) {
                    z = true;
                    obj2 = obj;
                    i5 = i4;
                    YA1 ya1 = new YA1(interfaceC0439Ef03, c3005bB1, str, view, pw, interfaceC2754aB1, uuid);
                    ya1.j(d, new C5802mM(new K8(1, ya1, m), true, 1302892335));
                    to.l0(ya1);
                    Q = ya1;
                } else {
                    z = true;
                    obj2 = obj;
                    i5 = i4;
                }
                YA1 ya12 = (YA1) Q;
                i6 = i5;
                int i13 = i6 & 112;
                int i14 = i6 & 896;
                i7 = to.i(ya12) | (i13 != 32 ? z : false) | (i14 != 256 ? z : false) | to.g(str) | to.g(hd0);
                Object Q7 = to.Q();
                if (i7) {
                    obj3 = obj2;
                } else {
                    obj3 = obj2;
                }
                Q7 = new P2(ya12, interfaceC0439Ef03, c3005bB1, str, hd0);
                to.l0(Q7);
                AbstractC6793qJ2.b(ya12, (InterfaceC0543Ff0) Q7, to);
                i8 = (i13 != 32 ? z : false) | to.i(ya12) | (i14 != 256 ? z : false) | to.g(str) | to.g(hd0);
                Q2 = to.Q();
                if (!i8 || Q2 == obj3) {
                    Q2 = new C1461Ob(ya12, interfaceC0439Ef03, c3005bB1, str, hd0, 0);
                    to.l0(Q2);
                }
                AbstractC6793qJ2.i((InterfaceC0439Ef0) Q2, to);
                boolean i15 = to.i(ya12);
                if ((i6 & 14) == 4) {
                    z3 = z;
                }
                z2 = i15 | z3;
                Q3 = to.Q();
                if (!z2 || Q3 == obj3) {
                    Q3 = new C1(8, ya12, interfaceC2754aB1);
                    to.l0(Q3);
                }
                AbstractC6793qJ2.b(interfaceC2754aB1, (InterfaceC0543Ff0) Q3, to);
                i9 = to.i(ya12);
                Q4 = to.Q();
                if (!i9 || Q4 == obj3) {
                    th = null;
                    Q4 = new C1669Qb(ya12, null);
                    to.l0(Q4);
                } else {
                    th = null;
                }
                AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q4, ya12);
                C9113zb1 c9113zb1 = C9113zb1.b;
                i10 = to.i(ya12);
                Q5 = to.Q();
                if (!i10 || Q5 == obj3) {
                    Q5 = new C1773Rb(ya12, 0);
                    to.l0(Q5);
                }
                InterfaceC0216Cb1 d2 = a.d(c9113zb1, (InterfaceC0543Ff0) Q5);
                i11 = to.i(ya12) | to.g(hd0);
                Q6 = to.Q();
                if (!i11 || Q6 == obj3) {
                    Q6 = new C1877Sb(0, ya12, hd0);
                    to.l0(Q6);
                }
                I61 i61 = (I61) Q6;
                int i16 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, d2);
                KO.f.getClass();
                InterfaceC0439Ef0 interfaceC0439Ef04 = JO.b;
                if (to.a instanceof InterfaceC1693Qh) {
                    AbstractC7216s03.c();
                    throw th;
                }
                to.f0();
                if (to.O) {
                    to.m(interfaceC0439Ef04);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, i61);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i16))) {
                    AbstractC4244g8.n(i16, to, i16, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                to.r(z);
                interfaceC0439Ef02 = interfaceC0439Ef03;
            } else {
                to.V();
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C1981Tb(interfaceC2754aB1, interfaceC0439Ef02, c3005bB1, c5802mM, i, i2);
                return;
            }
            return;
        }
        interfaceC0439Ef02 = interfaceC0439Ef0;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        i4 = i3;
        if ((i4 & 1171) == 1170) {
        }
        if (i12 == 0) {
        }
        View view2 = (View) to.l(AndroidCompositionLocals_androidKt.f);
        PW pw2 = (PW) to.l(AbstractC3560dP.f);
        str = (String) to.l(a);
        HD0 hd02 = (HD0) to.l(AbstractC3560dP.l);
        RO d3 = AbstractC7216s03.d(to);
        InterfaceC1367Nd1 m2 = AbstractC6217o03.m(c5802mM, to);
        boolean z32 = false;
        UUID uuid2 = (UUID) AbstractC9098zX2.b(new Object[0], null, C7711u.i0, to, 3072, 6);
        Q = to.Q();
        obj = OO.a;
        if (Q != obj) {
        }
        YA1 ya122 = (YA1) Q;
        i6 = i5;
        int i132 = i6 & 112;
        int i142 = i6 & 896;
        i7 = to.i(ya122) | (i132 != 32 ? z : false) | (i142 != 256 ? z : false) | to.g(str) | to.g(hd02);
        Object Q72 = to.Q();
        if (i7) {
        }
        Q72 = new P2(ya122, interfaceC0439Ef03, c3005bB1, str, hd02);
        to.l0(Q72);
        AbstractC6793qJ2.b(ya122, (InterfaceC0543Ff0) Q72, to);
        i8 = (i132 != 32 ? z : false) | to.i(ya122) | (i142 != 256 ? z : false) | to.g(str) | to.g(hd02);
        Q2 = to.Q();
        if (!i8) {
        }
        Q2 = new C1461Ob(ya122, interfaceC0439Ef03, c3005bB1, str, hd02, 0);
        to.l0(Q2);
        AbstractC6793qJ2.i((InterfaceC0439Ef0) Q2, to);
        boolean i152 = to.i(ya122);
        if ((i6 & 14) == 4) {
        }
        z2 = i152 | z32;
        Q3 = to.Q();
        if (!z2) {
        }
        Q3 = new C1(8, ya122, interfaceC2754aB1);
        to.l0(Q3);
        AbstractC6793qJ2.b(interfaceC2754aB1, (InterfaceC0543Ff0) Q3, to);
        i9 = to.i(ya122);
        Q4 = to.Q();
        if (i9) {
        }
        th = null;
        Q4 = new C1669Qb(ya122, null);
        to.l0(Q4);
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q4, ya122);
        C9113zb1 c9113zb12 = C9113zb1.b;
        i10 = to.i(ya122);
        Q5 = to.Q();
        if (!i10) {
        }
        Q5 = new C1773Rb(ya122, 0);
        to.l0(Q5);
        InterfaceC0216Cb1 d22 = a.d(c9113zb12, (InterfaceC0543Ff0) Q5);
        i11 = to.i(ya122) | to.g(hd02);
        Q6 = to.Q();
        if (!i11) {
        }
        Q6 = new C1877Sb(0, ya122, hd02);
        to.l0(Q6);
        I61 i612 = (I61) Q6;
        int i162 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, d22);
        KO.f.getClass();
        InterfaceC0439Ef0 interfaceC0439Ef042 = JO.b;
        if (to.a instanceof InterfaceC1693Qh) {
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
