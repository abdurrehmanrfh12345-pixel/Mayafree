package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;

/* renamed from: ff2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4128ff2 {
    public static final C4128ff2 a = new Object();

    public final void a(float f, int i, long j, TO to, InterfaceC0216Cb1 interfaceC0216Cb1) {
        int i2;
        to.d0(-1498258020);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 = i2 | 176;
        }
        if ((i3 & 147) == 146 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                f = AbstractC7263sC1.a;
                j = AbstractC4798iL.d(26, to);
            } else {
                to.V();
            }
            to.s();
            AbstractC5426kr.a(a.b(d.f(d.d(interfaceC0216Cb1, 1.0f), f), j, PO2.a), to, 0);
        }
        float f2 = f;
        long j2 = j;
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3877ef2(this, interfaceC0216Cb1, f2, j2, i);
        }
    }
}
