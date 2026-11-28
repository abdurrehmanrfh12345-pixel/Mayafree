package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: dl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3651dl2 {
    public final InterfaceC0119Bd0 a;
    public final PW b;
    public final HD0 c;
    public final C9126ze2 d;

    public C3651dl2(InterfaceC0119Bd0 interfaceC0119Bd0, PW pw, HD0 hd0, int i) {
        this.a = interfaceC0119Bd0;
        this.b = pw;
        this.c = hd0;
        this.d = i > 0 ? new C9126ze2(i) : null;
    }

    public static C2332Wk2 a(C3651dl2 c3651dl2, C9119zd c9119zd, C6655pl2 c6655pl2, int i, boolean z, int i2, long j, HD0 hd0, PW pw, InterfaceC0119Bd0 interfaceC0119Bd0, boolean z2, int i3) {
        H30 h30 = H30.N;
        InterfaceC0119Bd0 interfaceC0119Bd02 = (i3 & 512) != 0 ? c3651dl2.a : interfaceC0119Bd0;
        boolean z3 = (i3 & 1024) != 0 ? false : z2;
        c3651dl2.getClass();
        C2228Vk2 c2228Vk2 = new C2228Vk2(c9119zd, c6655pl2, h30, i2, z, i, pw, hd0, interfaceC0119Bd02, j);
        C2332Wk2 c2332Wk2 = null;
        C9126ze2 c9126ze2 = c3651dl2.d;
        if (!z3 && c9126ze2 != null) {
            C2332Wk2 c2332Wk22 = (C2332Wk2) ((C3164bp0) c9126ze2.O).b(new C4436gu(c2228Vk2));
            if (c2332Wk22 != null && !c2332Wk22.b.a.b()) {
                c2332Wk2 = c2332Wk22;
            }
        }
        if (c2332Wk2 != null) {
            return new C2332Wk2(c2228Vk2, c2332Wk2.b, I03.f(j, OX2.a((int) Math.ceil(r0.d), (int) Math.ceil(r0.e))));
        }
        C6484p5 c6484p5 = new C6484p5(c9119zd, SO2.i(c6655pl2, hd0), h30, pw, interfaceC0119Bd02);
        int k = JQ.k(j);
        int i4 = Reader.READ_DONE;
        int i5 = ((z || EO2.a(i, 2)) && JQ.e(j)) ? JQ.i(j) : Integer.MAX_VALUE;
        int i6 = (z || !EO2.a(i, 2)) ? i2 : 1;
        if (k != i5) {
            i5 = BU2.l((int) Math.ceil(c6484p5.c()), k, i5);
        }
        int h = JQ.h(j);
        int min = Math.min(0, 262142);
        int min2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int d = I03.d(min2 == Integer.MAX_VALUE ? min : min2);
        if (h != Integer.MAX_VALUE) {
            i4 = Math.min(d, h);
        }
        C2332Wk2 c2332Wk23 = new C2332Wk2(c2228Vk2, new C2091Uc1(c6484p5, I03.a(min, min2, Math.min(d, 0), i4), i6, EO2.a(i, 2)), I03.f(j, OX2.a((int) Math.ceil(r0.d), (int) Math.ceil(r0.e))));
        if (c9126ze2 == null) {
            return c2332Wk23;
        }
        return c2332Wk23;
    }
}
