package defpackage;

import android.R;
import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* renamed from: pV, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC6588pV {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData};

    public static final void a(int i, TO to) {
        String h;
        long j;
        to.d0(-214784509);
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
            to.b0(1773887503);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(1773889284, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.valueOf(C71.o.i.get()), c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1773891668, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(1773893519, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(1773895247, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(1773896907, to, false);
            if (k5 == c0767Hj0) {
                k5 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
            to.r(false);
            AbstractC6793qJ2.e(to, new C8243w71(null, interfaceC1367Nd1, context), Integer.valueOf(((Number) interfaceC1367Nd16.getValue()).intValue()));
            Boolean bool = (Boolean) interfaceC1367Nd12.getValue();
            bool.getClass();
            AbstractC6793qJ2.e(to, new C8743y71(null, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd15, interfaceC1367Nd14, interfaceC1367Nd16, context), bool);
            if (!((Boolean) interfaceC1367Nd1.getValue()).booleanValue() && !((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C8993z71(i, 0);
                    return;
                }
                return;
            }
            if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                to.b0(-842683931);
                Integer num = (Integer) interfaceC1367Nd13.getValue();
                to.b0(1773932164);
                h = num == null ? null : p13.h(com.getmaya.android.R.string.settings_voice_guardian_downloading_pct, new Object[]{String.valueOf(num.intValue())}, to);
                to.r(false);
                if (h == null) {
                    h = p13.g(com.getmaya.android.R.string.settings_voice_guardian_downloading, to);
                }
                to.r(false);
            } else if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                h = AT0.f(to, 1773938214, com.getmaya.android.R.string.shell_avatar_download_failed_net, to, false);
            } else {
                to.b0(1773940769);
                h = p13.h(com.getmaya.android.R.string.settings_core_adv_wp_not_downloaded_size, new Object[]{"Smart Memory Search", "183"}, to);
                to.r(false);
            }
            String str = h;
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                C1589Ph.a.a();
                j = C1589Ph.c().k;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            C9113zb1 c9113zb1 = C9113zb1.b;
            AbstractC8216w03.a(to, d.f(c9113zb1, 6));
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
            int i2 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, JO.f, b2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h2);
            if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                to.b0(-1440168850);
                String g = p13.g(com.getmaya.android.R.string.settings_voice_common_cancel, to);
                to.b0(-323546698);
                Object Q3 = to.Q();
                if (Q3 == c0767Hj0) {
                    Q3 = new A71(interfaceC1367Nd15, 0);
                    to.l0(Q3);
                }
                to.r(false);
                AbstractC6028nG.a(g, (InterfaceC0439Ef0) Q3, null, false, null, false, false, to, 3120, 116);
                to.r(false);
            } else {
                to.b0(-1439827292);
                AbstractC6028nG.a(p13.g(((Boolean) interfaceC1367Nd14.getValue()).booleanValue() ? com.getmaya.android.R.string.settings_voice_common_retry : com.getmaya.android.R.string.settings_voice_guardian_download, to), new C6468p1((AS) interfaceC7329sT, interfaceC1367Nd14, interfaceC1367Nd13, context, interfaceC1367Nd12, interfaceC1367Nd16), null, true, M03.F(), false, false, to, 3072, 100);
                to.r(false);
            }
            AbstractC8216w03.a(to, d.p(c9113zb1, 8));
            to.r(true);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C8993z71(i, 1);
        }
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static InterfaceC5580lT c(InterfaceC5580lT interfaceC5580lT, InterfaceC5580lT interfaceC5580lT2) {
        return interfaceC5580lT2 == F30.N ? interfaceC5580lT : (InterfaceC5580lT) interfaceC5580lT2.D(interfaceC5580lT, C6060nO.i0);
    }

    public static final String d(CS cs) {
        Object rk1;
        if (cs instanceof C6350oY) {
            return cs.toString();
        }
        try {
            rk1 = cs + '@' + b(cs);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            rk1 = cs.getClass().getName() + '@' + b(cs);
        }
        return (String) rk1;
    }
}
