package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import androidx.compose.foundation.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: lS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5579lS2 {
    public static final void a(IW1 iw1, C3233c6 c3233c6, int i, C8758yB0 c8758yB0, TO to, int i2) {
        to.d0(1033517988);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        int c = c(context, c3233c6);
        to.b0(654355263);
        boolean z = (((i2 & 896) ^ 384) > 256 && to.e(i)) || (i2 & 384) == 256;
        Object Q = to.Q();
        if (z || Q == OO.a) {
            C2566Yr0 c2566Yr0 = EnumC8867yc1.Q;
            String g = AbstractC8195vw.g(context, "maya_agentic", 0, "live_voice_model", null);
            c2566Yr0.getClass();
            EnumC8867yc1 x = C2566Yr0.x(g);
            EnumC8867yc1 enumC8867yc1 = AbstractC9117zc1.a;
            AbstractC9117zc1.a = x;
            Q = AbstractC6217o03.g(x, C7562tO2.d0);
            to.l0(Q);
        }
        to.r(false);
        AbstractC5106jZ2.k(NU2.d(), p13.g(R.string.settings_voice_mouth_title, to), null, null, 0L, null, false, "voice_engine.mouth", AbstractC1416Np2.o(1405684387, to, new C6496p8(iw1, c3233c6, i, c8758yB0, c, context, (InterfaceC1367Nd1) Q)), to, 113246208, 124);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4236g6(iw1, c3233c6, i, c8758yB0, i2, 1);
        }
    }

    public static final void b(String str, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, C6246o8 c6246o8, TO to, int i) {
        int i2;
        long j;
        long j2;
        long j3;
        to.d0(-675603878);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(c6246o8) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            C6054nM1 b = AbstractC6304oM1.b(C1589Ph.b().O * 14);
            InterfaceC0216Cb1 f = LZ2.f(interfaceC0216Cb1, b);
            if (z) {
                c1589Ph.a();
                j = ZK.b(0.18f, C1589Ph.c().k);
            } else {
                j = ZK.g;
            }
            InterfaceC0216Cb1 b2 = a.b(f, j, PO2.a);
            float f2 = 1;
            if (z) {
                c1589Ph.a();
                j2 = C1589Ph.c().k;
            } else {
                c1589Ph.a();
                j2 = C1589Ph.c().j;
            }
            InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(a.e(BX2.c(f2, j2, b2, b), false, null, null, c6246o8, 7), 0.0f, 10, 1);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            if (z) {
                c1589Ph.a();
                j3 = C1589Ph.c().p;
            } else {
                c1589Ph.a();
                j3 = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, i2 & 14, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(str, z, interfaceC0216Cb1, c6246o8, i, 0);
        }
    }

    public static final int c(Context context, C3233c6 c3233c6) {
        int i;
        int[] D = AbstractC8195vw.D(6);
        int length = D.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = 0;
                break;
            }
            i = D[i2];
            if (AbstractC4244g8.a(i).equals(c3233c6.h)) {
                break;
            }
            i2++;
        }
        if (i == 0) {
            i = 1;
        }
        if (i == 4 || i == 5) {
            return 1;
        }
        if (i != 6 || (TX2.b(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(c3233c6.b).toString(), '/'), "maya-plan://agentic") && context.getApplicationContext().getSharedPreferences("maya_agentic", 0).getBoolean("ultra_granted", false))) {
            return i;
        }
        return 1;
    }

    public static HashMap d(Rect rect, boolean z, Rational rational, int i, int i2, int i3, HashMap hashMap) {
        RectF rectF;
        boolean z2 = false;
        AbstractC9082zT2.d("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF2 = new RectF(rect);
        HashMap hashMap2 = new HashMap();
        RectF rectF3 = new RectF(rect);
        for (Map.Entry entry : hashMap.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF4 = new RectF(0.0f, 0.0f, ((C1086Kl) entry.getValue()).a.getWidth(), ((C1086Kl) entry.getValue()).a.getHeight());
            matrix.setRectToRect(rectF4, rectF2, Matrix.ScaleToFit.CENTER);
            hashMap2.put((AbstractC5933ms2) entry.getKey(), matrix);
            RectF rectF5 = new RectF();
            matrix.mapRect(rectF5, rectF4);
            rectF3.intersect(rectF5);
        }
        Rational rational2 = (i == 90 || i == 270) ? rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator()) : new Rational(rational.getNumerator(), rational.getDenominator());
        if (i2 != 3) {
            Matrix matrix2 = new Matrix();
            RectF rectF6 = new RectF(0.0f, 0.0f, rational2.getNumerator(), rational2.getDenominator());
            if (i2 == 0) {
                matrix2.setRectToRect(rectF6, rectF3, Matrix.ScaleToFit.START);
            } else if (i2 == 1) {
                matrix2.setRectToRect(rectF6, rectF3, Matrix.ScaleToFit.CENTER);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException(AbstractC4244g8.j("Unexpected scale type: ", i2));
                }
                matrix2.setRectToRect(rectF6, rectF3, Matrix.ScaleToFit.END);
            }
            RectF rectF7 = new RectF();
            matrix2.mapRect(rectF7, rectF6);
            boolean z3 = (i3 == 1) ^ z;
            boolean z4 = i == 0 && !z3;
            boolean z5 = i == 90 && z3;
            if (!z4 && !z5) {
                boolean z6 = i == 0 && z3;
                boolean z7 = i == 270 && !z3;
                if (z6 || z7) {
                    float centerX = rectF3.centerX();
                    float f = centerX + centerX;
                    rectF = new RectF(f - rectF7.right, rectF7.top, f - rectF7.left, rectF7.bottom);
                } else {
                    boolean z8 = i == 90 && !z3;
                    boolean z9 = i == 180 && z3;
                    if (z8 || z9) {
                        float centerY = rectF3.centerY();
                        float f2 = centerY + centerY;
                        rectF = new RectF(rectF7.left, f2 - rectF7.bottom, rectF7.right, f2 - rectF7.top);
                    } else {
                        boolean z10 = i == 180 && !z3;
                        if (i == 270 && z3) {
                            z2 = true;
                        }
                        if (!z10 && !z2) {
                            throw new IllegalArgumentException("Invalid argument: mirrored " + z3 + " rotation " + i);
                        }
                        float centerY2 = rectF3.centerY();
                        float f3 = centerY2 + centerY2;
                        RectF rectF8 = new RectF(rectF7.left, f3 - rectF7.bottom, rectF7.right, f3 - rectF7.top);
                        float centerX2 = rectF3.centerX();
                        float f4 = centerX2 + centerX2;
                        rectF7 = new RectF(f4 - rectF8.right, rectF8.top, f4 - rectF8.left, rectF8.bottom);
                    }
                }
                rectF3 = rectF;
            }
            rectF3 = rectF7;
        }
        HashMap hashMap3 = new HashMap();
        RectF rectF9 = new RectF();
        Matrix matrix3 = new Matrix();
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            ((Matrix) entry2.getValue()).invert(matrix3);
            matrix3.mapRect(rectF9, rectF3);
            Rect rect2 = new Rect();
            rectF9.round(rect2);
            hashMap3.put((AbstractC5933ms2) entry2.getKey(), rect2);
        }
        return hashMap3;
    }

    public static long e(String str) {
        String obj;
        Double j;
        if (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) {
            return 0L;
        }
        String Z = AbstractC1564Pa2.Z(obj, "s");
        if (Z.length() <= 0) {
            Z = null;
        }
        if (Z == null || (j = AbstractC2188Va2.j(Z)) == null) {
            return 0L;
        }
        return BU2.f((long) (j.doubleValue() * 1000), 0L);
    }

    public static boolean f(String str) {
        char charAt;
        int length = str.length();
        if (1 > length || length >= 41) {
            return false;
        }
        char charAt2 = str.charAt(0);
        if (('a' > charAt2 || charAt2 >= '{') && ('0' > (charAt = str.charAt(0)) || charAt >= ':')) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt3 = str.charAt(i);
            if (('a' > charAt3 || charAt3 >= '{') && !(('0' <= charAt3 && charAt3 < ':') || charAt3 == '.' || charAt3 == '-' || charAt3 == '_')) {
                return false;
            }
        }
        return !AbstractC1564Pa2.x(str, "..", false);
    }

    public static boolean g(String str) {
        if (str.length() == 0 || str.length() > 120) {
            return false;
        }
        List<String> d0 = AbstractC1564Pa2.d0(str, new char[]{'/'}, 0, 6);
        if (d0.size() > 2) {
            return false;
        }
        if (d0.isEmpty()) {
            return true;
        }
        for (String str2 : d0) {
            if (str2.length() > 0 && !str2.equals(".") && !str2.equals("..") && !AbstractC2396Xa2.u(str2, ".", false)) {
                for (int i = 0; i < str2.length(); i++) {
                    char charAt = str2.charAt(i);
                    if (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || (('0' <= charAt && charAt < ':') || charAt == '.' || charAt == '-' || charAt == '_'))) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
