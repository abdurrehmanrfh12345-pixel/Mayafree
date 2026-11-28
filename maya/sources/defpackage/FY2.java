package defpackage;

import androidx.compose.foundation.f;
import androidx.compose.ui.draw.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public abstract class FY2 {
    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        to.d0(-932836462);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC8216w03.a(to, a.a(interfaceC0216Cb1, interfaceC0543Ff0));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(interfaceC0216Cb1, interfaceC0543Ff0, i, 8);
        }
    }

    public static InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, C3816eQ1 c3816eQ1) {
        return CP0.a(interfaceC0216Cb1, new f(c3816eQ1, false, null, true, false));
    }

    public static AD0 c(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = AD0.h;
        if (length < bArr2.length + 24) {
            throw new IllegalArgumentException(AbstractC5894mj.i("too short (", bArr.length, " bytes)").toString());
        }
        int length2 = bArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length2; i2++) {
            if (bArr[i2] != AD0.h[i2]) {
                throw new IllegalArgumentException("not a laugh head".toString());
            }
        }
        byte[] bArr3 = AD0.h;
        ByteBuffer order = ByteBuffer.wrap(bArr, bArr3.length, bArr.length - bArr3.length).order(ByteOrder.LITTLE_ENDIAN);
        int i3 = order.getInt();
        if (i3 != 2) {
            throw new IllegalArgumentException(AbstractC4244g8.j("version ", i3).toString());
        }
        int i4 = order.getInt();
        int i5 = order.getInt();
        int i6 = order.getInt();
        if (1 > i4 || i4 >= 4097) {
            throw new IllegalArgumentException(AbstractC4244g8.j("dim ", i4).toString());
        }
        if (i5 != 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("hidden ", i5, ": only a logistic head is read").toString());
        }
        if (1 > i6 || i6 >= 21) {
            throw new IllegalArgumentException(AbstractC4244g8.j("run ", i6).toString());
        }
        float f = order.getFloat();
        float f2 = order.getFloat();
        if (f <= 0.0f || f >= 1.0f || f2 < f) {
            throw new IllegalArgumentException(("bars " + f + " / " + f2).toString());
        }
        int i7 = (i4 + 1) * 4;
        if (order.remaining() != i7) {
            throw new IllegalArgumentException((order.remaining() + " bytes of weights, want " + i7).toString());
        }
        float[] fArr = new float[i4];
        for (int i8 = 0; i8 < i4; i8++) {
            fArr[i8] = order.getFloat();
        }
        float f3 = order.getFloat();
        while (true) {
            if (i < i4) {
                float f4 = fArr[i];
                if (Float.isInfinite(f4) || Float.isNaN(f4)) {
                    break;
                }
                i++;
            } else if (!Float.isInfinite(f3) && !Float.isNaN(f3)) {
                return new AD0(i4, i6, f, f2, fArr, f3);
            }
        }
        throw new IllegalArgumentException("weights not finite".toString());
    }

    public static final C3816eQ1 d(int i, TO to, int i2, int i3) {
        boolean z = true;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        C4275gF2 c4275gF2 = C3816eQ1.i;
        if ((((i2 & 14) ^ 6) <= 4 || !to.e(i)) && (i2 & 6) != 4) {
            z = false;
        }
        Object Q = to.Q();
        if (z || Q == OO.a) {
            Q = new WP1(i);
            to.l0(Q);
        }
        return (C3816eQ1) AbstractC9098zX2.b(objArr, c4275gF2, (InterfaceC0439Ef0) Q, to, 0, 4);
    }

    public static InterfaceC0216Cb1 e(InterfaceC0216Cb1 interfaceC0216Cb1, C3816eQ1 c3816eQ1) {
        return CP0.a(interfaceC0216Cb1, new f(c3816eQ1, false, null, true, true));
    }
}
