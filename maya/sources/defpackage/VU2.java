package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.Image;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class VU2 {
    public static final void a(int i, TO to) {
        to.d0(566962081);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(-322479963);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj0) {
                Q2 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(-322478171, to, false);
            if (k == c0767Hj0) {
                k = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-322476507, to, false);
            if (k2 == c0767Hj0) {
                k2 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-322474927, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-322472951, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-322464882, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
            to.r(false);
            AS as = (AS) interfaceC7329sT;
            AbstractC6793qJ2.e(to, new C1094Kn(as, context, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13, null), C0589Fq2.a);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(614083819, to, new V4(interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd16, AbstractC2819aR2.r(new H2(0), new P2(as, interfaceC1367Nd16, context, interfaceC1367Nd15, interfaceC1367Nd14, 4), to, 8), as, context, interfaceC1367Nd15, interfaceC1367Nd14, AbstractC2819aR2.r(new H2(2), new C0858Ig(as, interfaceC1367Nd16, interfaceC1367Nd15, interfaceC1367Nd14, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13, context), to, 8))), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 11);
        }
    }

    public static final void b(InterfaceC1367Nd1 interfaceC1367Nd1, boolean z) {
        interfaceC1367Nd1.setValue(Boolean.valueOf(z));
    }

    public static final void c(String str, int i, String str2, TO to, int i2) {
        int i3;
        to.d0(551371407);
        if ((i2 & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i3;
        if ((i4 & 731) == 146 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g, C7363sb1.X, to, 6);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, i4 & 14, 0, 65530);
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, (i4 >> 6) & 14, 0, 65530);
            to.r(true);
            String valueOf = String.valueOf(i);
            c1589Ph.a();
            AbstractC2020Tk2.b(valueOf, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to, 0, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2237Vn(str, i, str2, i2, 0);
        }
    }

    public static ByteBuffer d(C6701px0 c6701px0) {
        int i = c6701px0.f;
        int i2 = 0;
        if (i != -1) {
            if (i == 17) {
                AbstractC8082vT2.k(null);
                throw null;
            }
            if (i != 35) {
                if (i != 842094169) {
                    throw new C0836Ia1("Unsupported image format", 13);
                }
                AbstractC8082vT2.k(null);
                throw null;
            }
            Image.Plane[] a = c6701px0.a();
            AbstractC8082vT2.k(a);
            int i3 = c6701px0.c;
            int i4 = c6701px0.d;
            int i5 = i3 * i4;
            int i6 = i5 / 4;
            byte[] bArr = new byte[i6 + i6 + i5];
            ByteBuffer buffer = a[1].getBuffer();
            ByteBuffer buffer2 = a[2].getBuffer();
            int position = buffer2.position();
            int limit = buffer.limit();
            buffer2.position(position + 1);
            buffer.limit(limit - 1);
            int i7 = (i5 + i5) / 4;
            boolean z = buffer2.remaining() == i7 + (-2) && buffer2.compareTo(buffer) == 0;
            buffer2.position(position);
            buffer.limit(limit);
            if (z) {
                a[0].getBuffer().get(bArr, 0, i5);
                ByteBuffer buffer3 = a[1].getBuffer();
                a[2].getBuffer().get(bArr, i5, 1);
                buffer3.get(bArr, i5 + 1, i7 - 1);
            } else {
                l(a[0], i3, i4, bArr, 0, 1);
                l(a[1], i3, i4, bArr, i5 + 1, 2);
                l(a[2], i3, i4, bArr, i5, 2);
            }
            return ByteBuffer.wrap(bArr);
        }
        Bitmap bitmap = c6701px0.a;
        AbstractC8082vT2.k(bitmap);
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, bitmap.isMutable());
        }
        Bitmap bitmap2 = bitmap;
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        int i8 = width * height;
        int[] iArr = new int[i8];
        bitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
        int ceil = (int) Math.ceil(height / 2.0d);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((ceil + ceil) * ((int) Math.ceil(width / 2.0d))) + i8);
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < height) {
            int i12 = i2;
            while (i12 < width) {
                int i13 = iArr[i11];
                int i14 = i13 >> 16;
                int i15 = i13 >> 8;
                int i16 = i13 & 255;
                int i17 = i10 + 1;
                int i18 = i14 & 255;
                int i19 = i15 & 255;
                allocateDirect.put(i10, (byte) Math.min(255, ((((i16 * 25) + ((i19 * 129) + (i18 * 66))) + 128) >> 8) + 16));
                if (i9 % 2 == 0 && i11 % 2 == 0) {
                    int i20 = ((((i18 * 112) - (i19 * 94)) - (i16 * 18)) + 128) >> 8;
                    int i21 = (((((i18 * (-38)) - (i19 * 74)) + (i16 * 112)) + 128) >> 8) + 128;
                    int i22 = i8 + 1;
                    allocateDirect.put(i8, (byte) Math.min(255, i20 + 128));
                    i8 += 2;
                    allocateDirect.put(i22, (byte) Math.min(255, i21));
                }
                i11++;
                i12++;
                i10 = i17;
            }
            i9++;
            i2 = 0;
        }
        return allocateDirect;
    }

    public static final Rect e(C0099Ay0 c0099Ay0) {
        return new Rect(c0099Ay0.a, c0099Ay0.b, c0099Ay0.c, c0099Ay0.d);
    }

    public static final Rect f(WF1 wf1) {
        return new Rect((int) wf1.a, (int) wf1.b, (int) wf1.c, (int) wf1.d);
    }

    public static final RectF g(WF1 wf1) {
        return new RectF(wf1.a, wf1.b, wf1.c, wf1.d);
    }

    public static final WF1 h(Rect rect) {
        return new WF1(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final WF1 i(RectF rectF) {
        return new WF1(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        if (r5 != (-1)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        n(r11, r1, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r12[r5] = (r12[r5] & r4) | (r7 & r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int j(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int k = XU2.k(obj);
        int i2 = k & i;
        int k2 = k(i2, obj3);
        if (k2 != 0) {
            int i3 = ~i;
            int i4 = k & i3;
            int i5 = -1;
            while (true) {
                int i6 = k2 - 1;
                int i7 = iArr[i6];
                int i8 = i7 & i;
                if ((i7 & i3) != i4 || !PU2.d(obj, objArr[i6]) || (objArr2 != null && !PU2.d(obj2, objArr2[i6]))) {
                    if (i8 == 0) {
                        break;
                    }
                    i5 = i6;
                    k2 = i8;
                }
            }
        }
        return -1;
    }

    public static int k(int i, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i] & 255 : obj instanceof short[] ? (char) ((short[]) obj)[i] : ((int[]) obj)[i];
    }

    public static final void l(Image.Plane plane, int i, int i2, byte[] bArr, int i3, int i4) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int rowStride = ((plane.getRowStride() + buffer.limit()) - 1) / plane.getRowStride();
        if (rowStride == 0) {
            return;
        }
        int i5 = i / (i2 / rowStride);
        int i6 = 0;
        for (int i7 = 0; i7 < rowStride; i7++) {
            int i8 = i6;
            for (int i9 = 0; i9 < i5; i9++) {
                bArr[i3] = buffer.get(i8);
                i3 += i4;
                i8 += plane.getPixelStride();
            }
            i6 += plane.getRowStride();
        }
    }

    public static Object m(int i) {
        if (i < 2 || i > 1073741824 || Integer.highestOneBit(i) != i) {
            throw new IllegalArgumentException(AbstractC4244g8.j("must be power of 2 between 2^1 and 2^30: ", i));
        }
        return i <= 256 ? new byte[i] : i <= 65536 ? new short[i] : new int[i];
    }

    public static void n(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }
}
