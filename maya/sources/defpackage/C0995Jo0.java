package defpackage;

import android.content.Context;
import android.icu.text.Transliterator;
import android.os.Build;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

/* renamed from: Jo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0995Jo0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public static final C0995Jo0 P = new C0995Jo0(0, 0);
    public static final C0995Jo0 Q = new C0995Jo0(0, 1);
    public static final C0995Jo0 R = new C0995Jo0(0, 2);
    public static final C0995Jo0 S = new C0995Jo0(0, 3);
    public static final C0995Jo0 T = new C0995Jo0(0, 4);
    public static final C0995Jo0 U = new C0995Jo0(0, 5);
    public static final C0995Jo0 V = new C0995Jo0(0, 6);
    public static final C0995Jo0 W = new C0995Jo0(0, 7);
    public static final C0995Jo0 X = new C0995Jo0(0, 8);
    public static final C0995Jo0 Y = new C0995Jo0(0, 9);
    public static final C0995Jo0 Z = new C0995Jo0(0, 10);
    public static final C0995Jo0 a0 = new C0995Jo0(0, 11);
    public static final C0995Jo0 b0 = new C0995Jo0(0, 12);
    public static final C0995Jo0 c0 = new C0995Jo0(0, 13);
    public static final C0995Jo0 d0 = new C0995Jo0(0, 14);
    public static final C0995Jo0 e0 = new C0995Jo0(0, 15);
    public static final C0995Jo0 f0 = new C0995Jo0(0, 16);
    public static final C0995Jo0 g0 = new C0995Jo0(0, 17);
    public static final C0995Jo0 h0 = new C0995Jo0(0, 18);
    public static final C0995Jo0 i0 = new C0995Jo0(0, 19);
    public static final C0995Jo0 j0 = new C0995Jo0(0, 20);
    public static final C0995Jo0 k0 = new C0995Jo0(0, 21);
    public static final C0995Jo0 l0 = new C0995Jo0(0, 22);
    public static final C0995Jo0 m0 = new C0995Jo0(0, 23);
    public static final C0995Jo0 n0 = new C0995Jo0(0, 24);
    public static final C0995Jo0 o0 = new C0995Jo0(0, 25);
    public static final C0995Jo0 p0 = new C0995Jo0(0, 26);
    public static final C0995Jo0 q0 = new C0995Jo0(0, 27);
    public static final C0995Jo0 r0 = new C0995Jo0(0, 28);
    public static final C0995Jo0 s0 = new C0995Jo0(0, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0995Jo0(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Transliterator transliterator;
        int i;
        XA0 xa0;
        int i2 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        boolean z = true;
        int i3 = 0;
        switch (this.O) {
            case 0:
                return C1099Ko0.a("LkvLchnW7i6mWn+8yygehzBHyXY=");
            case 1:
                return C0589Fq2.a;
            case 2:
                try {
                    System.loadLibrary("onnxruntime");
                    System.loadLibrary("hunterstt_jni");
                } catch (Throwable unused) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                return Long.valueOf(AbstractC0169Bp2.b().d);
            case 4:
                return Long.valueOf(AbstractC0169Bp2.b().c);
            case 5:
                return Boolean.valueOf(AbstractC0169Bp2.b().f);
            case 6:
                return Long.valueOf(AbstractC0169Bp2.b().e);
            case 7:
                C0332De1 c0332De1 = C1402Nm0.a;
                return C1402Nm0.a;
            case 8:
                C0764Hi1 c0764Hi1 = new C0764Hi1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c0764Hi1.b(6L, timeUnit);
                c0764Hi1.d(30L, timeUnit);
                c0764Hi1.a(90L, timeUnit);
                return new C0868Ii1(c0764Hi1);
            case 9:
                C0048Al1 c0048Al1 = C0048Al1.a;
                synchronized (c0048Al1) {
                    try {
                        if (c0048Al1.f(null)) {
                            Context context = C0048Al1.l;
                            C0048Al1.l = null;
                            C0048Al1.s("TTS-LOCAL pack " + C0048Al1.b.a + ": stopped waiting for an unmetered network");
                            M92 m92 = C0048Al1.e;
                            if (m92.getValue() instanceof C7153rl1) {
                                InterfaceC7403sl1 interfaceC7403sl1 = C0048Al1.m;
                                boolean z2 = interfaceC7403sl1 instanceof C5904ml1 ? true : interfaceC7403sl1 instanceof C6404ol1 ? true : interfaceC7403sl1 instanceof C6904ql1;
                                C6654pl1 c6654pl1 = C6654pl1.a;
                                if (!(z2 ? true : interfaceC7403sl1.equals(c6654pl1))) {
                                    if (!(interfaceC7403sl1 instanceof C6154nl1)) {
                                        z = interfaceC7403sl1 instanceof C7153rl1;
                                    }
                                    if (!z) {
                                        throw new RuntimeException();
                                    }
                                    interfaceC7403sl1 = c6654pl1;
                                }
                                m92.getClass();
                                m92.j(null, interfaceC7403sl1);
                            }
                            if (context != null) {
                                KX2.d(C0048Al1.g, null, 0, new C7653tl1(context, null), 3);
                            }
                        }
                        F82 f82 = C0048Al1.h;
                        if (f82 != null) {
                            f82.g(null);
                        }
                    } finally {
                    }
                }
                return C0589Fq2.a;
            case 10:
                try {
                    if (Build.VERSION.SDK_INT < 29) {
                        return null;
                    }
                    transliterator = Transliterator.getInstance("Any-Latin; Latin-ASCII");
                    return transliterator;
                } catch (Throwable unused2) {
                    return null;
                }
            case 11:
                return AV.a;
            case 12:
                C0764Hi1 c0764Hi12 = new C0764Hi1();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                c0764Hi12.b(30L, timeUnit2);
                c0764Hi12.d(120L, timeUnit2);
                c0764Hi12.e(120L, timeUnit2);
                c0764Hi12.h = false;
                c0764Hi12.i = false;
                C2756aC b = AbstractC5078jS2.b();
                if (!b.equals(c0764Hi12.u)) {
                    c0764Hi12.C = null;
                }
                c0764Hi12.u = b;
                return new C0868Ii1(c0764Hi12);
            case TYPE_UINT32_VALUE:
                C5744m71 c5744m71 = C2586Yw0.a;
                C0764Hi1 a = C2586Yw0.c().a();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                a.d(180L, timeUnit3);
                a.a(210L, timeUnit3);
                return new C0868Ii1(a);
            case TYPE_ENUM_VALUE:
                return Boolean.FALSE;
            case 15:
                return null;
            case 16:
                int[] iArr = {121, 168, 103, 66, 243, 59, 105, 129, 37, 230, 92, 173, 117, 209, 193, 89, 10, 211, 102, 66, 130, 56, 24, 128, 34, 146, 45, 216, 114, 212, 199, 44, 125, 210, 20, 63, 133, 61, 26, 129, 40, 229, 85, 216, 4, 215, 195, 36, 124, 161, 23, 73, 130, 76, 110, 240, 84, 239, 41, 175, 119, 210, 177, 42};
                StringBuilder sb = new StringBuilder(64);
                for (int i4 = 0; i4 < 64; i4++) {
                    sb.append((char) (iArr[i4] ^ C0723Gy0.a[i4 % 16]));
                }
                return sb.toString();
            case TYPE_SINT32_VALUE:
                C0764Hi1 c0764Hi13 = new C0764Hi1();
                TimeUnit timeUnit4 = TimeUnit.SECONDS;
                c0764Hi13.b(8L, timeUnit4);
                c0764Hi13.d(8L, timeUnit4);
                c0764Hi13.h = false;
                C2756aC b2 = AbstractC5078jS2.b();
                if (!b2.equals(c0764Hi13.u)) {
                    c0764Hi13.C = null;
                }
                c0764Hi13.u = b2;
                return new C0868Ii1(c0764Hi13);
            case TYPE_SINT64_VALUE:
                return Boolean.TRUE;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new LZ(48);
            case 20:
                double a2 = YA0.a(20.0d);
                double a3 = (YA0.a(8000.0d) - a2) / 81;
                int i5 = 80;
                XA0[] xa0Arr = new XA0[80];
                int i6 = 0;
                while (i6 < i5) {
                    double d = (i6 * a3) + a2;
                    double d2 = d + a3;
                    double d3 = d2 + a3;
                    double[] dArr = new double[i2];
                    int i7 = i3;
                    while (i7 < i2) {
                        double a4 = YA0.a(31.25d * i7);
                        double[] dArr2 = dArr;
                        dArr2[i7] = Math.max(0.0d, Math.min((a4 - d) / (d2 - d), (d3 - a4) / (d3 - d2)));
                        i7++;
                        a3 = a3;
                        dArr = dArr2;
                        i2 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    }
                    double d4 = a3;
                    double[] dArr3 = dArr;
                    int i8 = i2;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= i8) {
                            i9 = -1;
                        } else if (dArr3[i9] <= 0.0d) {
                            i9++;
                            i8 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                        }
                    }
                    int i10 = 255;
                    while (true) {
                        int i11 = i10 - 1;
                        if (dArr3[i10] <= 0.0d) {
                            if (i11 < 0) {
                                i10 = -1;
                            } else {
                                i10 = i11;
                            }
                        }
                    }
                    if (i9 < 0) {
                        xa0 = new XA0(new double[0], 0);
                        i = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    } else {
                        int i12 = i10 + 1;
                        i = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                        PT2.a(i12, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                        xa0 = new XA0(Arrays.copyOfRange(dArr3, i9, i12), i9);
                    }
                    xa0Arr[i6] = xa0;
                    i6++;
                    i2 = i;
                    a3 = d4;
                    i5 = 80;
                    i3 = 0;
                }
                return xa0Arr;
            case 21:
                int numberOfTrailingZeros = Integer.numberOfTrailingZeros(512);
                int[] iArr2 = new int[512];
                while (i3 < 512) {
                    iArr2[i3] = Integer.reverse(i3) >>> (32 - numberOfTrailingZeros);
                    i3++;
                }
                return iArr2;
            case 22:
                double[] dArr4 = new double[400];
                while (i3 < 400) {
                    dArr4[i3] = Math.pow(0.5d - (Math.cos((i3 * 6.283185307179586d) / 399) * 0.5d), 0.85d);
                    i3++;
                }
                return dArr4;
            case 23:
                double[] dArr5 = new double[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                while (i3 < 256) {
                    dArr5[i3] = Math.sin((i3 * (-6.283185307179586d)) / 512);
                    i3++;
                }
                return dArr5;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                double[] dArr6 = new double[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                while (i3 < 256) {
                    dArr6[i3] = Math.cos((i3 * (-6.283185307179586d)) / 512);
                    i3++;
                }
                return dArr6;
            case 25:
                return AbstractC6217o03.g("", C7562tO2.d0);
            case 26:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case 27:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case 28:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            default:
                return new UD0(3, 0, false);
        }
    }
}
