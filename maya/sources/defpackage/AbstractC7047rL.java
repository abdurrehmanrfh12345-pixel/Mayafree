package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: rL, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7047rL {
    public static final C7547tL a = new C7547tL(AbstractC3385ci.c, C7363sb1.a0);

    public static final C7547tL a(InterfaceC2629Zh interfaceC2629Zh, O8 o8, TO to, int i) {
        if (TX2.b(interfaceC2629Zh, AbstractC3385ci.c) && TX2.b(o8, C7363sb1.a0)) {
            to.b0(345962472);
            to.r(false);
            return a;
        }
        to.b0(346016319);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && to.g(interfaceC2629Zh)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !to.g(o8)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object Q = to.Q();
        if (z3 || Q == OO.a) {
            Q = new C7547tL(interfaceC2629Zh, o8);
            to.l0(Q);
        }
        C7547tL c7547tL = (C7547tL) Q;
        to.r(false);
        return c7547tL;
    }

    public static final long b(int i, int i2, int i3, boolean z) {
        if (!z) {
            return I03.a(0, i3, i, i2);
        }
        int min = Math.min(i, 262142);
        int i4 = Reader.READ_DONE;
        int min2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int d = I03.d(min2 == Integer.MAX_VALUE ? min : min2);
        if (i3 != Integer.MAX_VALUE) {
            i4 = Math.min(d, i3);
        }
        return I03.a(Math.min(d, 0), i4, min, min2);
    }
}
