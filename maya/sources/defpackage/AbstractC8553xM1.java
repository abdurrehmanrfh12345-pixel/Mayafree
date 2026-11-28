package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: xM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8553xM1 {
    public static final C8803yM1 a = new C8803yM1(AbstractC3385ci.a, C7363sb1.X);

    public static final long a(int i, int i2, int i3, boolean z) {
        if (!z) {
            return I03.a(i, i2, 0, i3);
        }
        int min = Math.min(i, 262142);
        int i4 = Reader.READ_DONE;
        int min2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int d = I03.d(min2 == Integer.MAX_VALUE ? min : min2);
        if (i3 != Integer.MAX_VALUE) {
            i4 = Math.min(d, i3);
        }
        return I03.a(min, min2, Math.min(d, 0), i4);
    }

    public static final C8803yM1 b(InterfaceC2421Xh interfaceC2421Xh, C2553Yo c2553Yo, TO to, int i) {
        if (TX2.b(interfaceC2421Xh, AbstractC3385ci.a) && TX2.b(c2553Yo, C7363sb1.X)) {
            to.b0(-849081669);
            to.r(false);
            return a;
        }
        to.b0(-849030798);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && to.g(interfaceC2421Xh)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !to.g(c2553Yo)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object Q = to.Q();
        if (z3 || Q == OO.a) {
            Q = new C8803yM1(interfaceC2421Xh, c2553Yo);
            to.l0(Q);
        }
        C8803yM1 c8803yM1 = (C8803yM1) Q;
        to.r(false);
        return c8803yM1;
    }
}
