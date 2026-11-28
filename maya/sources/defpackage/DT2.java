package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public abstract class DT2 {
    public static final void a(boolean z, YT0 yt0, TO to, int i) {
        int i2;
        int i3;
        to.d0(-480868236);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(yt0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
            i3 = i;
        } else {
            Context applicationContext = ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            to.b0(-2026609236);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = C2313Wg.b.s(applicationContext);
                to.l0(Q);
            }
            C2313Wg c2313Wg = (C2313Wg) Q;
            Object k = AbstractC2628Zg2.k(-2026607543, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k;
            to.r(false);
            AbstractC6793qJ2.e(to, new C7881ug(z, applicationContext, c2313Wg, interfaceC1367Nd1, null), Boolean.valueOf(z));
            if (!((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new E4(z, yt0, i, 1);
                    return;
                }
                return;
            }
            i3 = i;
            HR2.b(d.d(C9113zb1.b, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(422925348, to, new C8131vg(yt0, interfaceC1367Nd1, c2313Wg, 0)), to, 12582918, 126);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new E4(z, yt0, i3, 2);
        }
    }

    public static Handler b(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC3337cW.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final Object c(C2258Vs0 c2258Vs0, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        return c2258Vs0.a(new C7759uB1(interfaceC0959Jf0, null), cs);
    }

    public static String d(int i, int i2, String str, String str2) {
        String str3;
        String concat = AbstractC2396Xa2.p(str2) ? "" : " Jawab: ".concat(AbstractC1564Pa2.p0(200, str2));
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            StringBuilder q = AbstractC5894mj.q("Webhook pe bhej diya - ", i2, str, " ne HTTP ", " diya.");
            q.append(concat);
            return q.toString();
        }
        if (C == 1) {
            return IB0.g(i2, str, " ne HTTP ", " (redirect) diya - Google Apps Script me aisa hi hota hai: script chal chuka hota hai aur data aksar save ho jata hai. Main redirect follow nahi karti (payload wahan nahi bhejungi jahan tumne approve nahi kiya). Sheet khol ke dekh lo; dobara bhejne se duplicate row ban sakti hai, to main phir se stage nahi kar rahi.");
        }
        if (C == 2) {
            str3 = " diya - request mana kar di, data save nahi hua. URL aur access check karo.";
        } else if (C == 3) {
            str3 = " diya (too many requests) - data save nahi hua. Thodi der baad dobara bolo.";
        } else {
            if (C != 4) {
                throw new RuntimeException();
            }
            str3 = " diya - pata nahi data pahuncha ya nahi. Wahan check kar lo; main khud se dobara nahi bhejungi.";
        }
        return AbstractC3637di0.l(str, i2, " ne HTTP ", str3, concat);
    }
}
