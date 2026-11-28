package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class LR2 {
    public static C1854Rv0 a;

    public static final void a(Object obj, EnumC3097bY1 enumC3097bY1, long j, TO to, int i) {
        Object obj2;
        to.d0(654474001);
        to.b0(-1089890568);
        Object Q = to.Q();
        if (Q == OO.a) {
            to.l0(obj);
            obj2 = obj;
        } else {
            obj2 = Q;
        }
        to.r(false);
        AbstractC6793qJ2.e(to, new C8132vg0(obj, obj2, enumC3097bY1, j, null), obj);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0730Ha(obj, enumC3097bY1, j, i, 1);
        }
    }

    public static final void b(int i, TO to, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i2;
        to.d0(1866001716);
        int i3 = i | 6;
        if ((i & 112) == 0) {
            i3 |= to.h(z) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i2 = i;
        } else {
            interfaceC0216Cb12 = C9113zb1.b;
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            AbstractC6793qJ2.e(to, new C8382wg0(context, null), C0589Fq2.a);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(C7882ug0.j, to);
            String g = p13.g(c(d) ? R.string.toolsui_gamesfx_mute : R.string.toolsui_gamesfx_unmute, to);
            to.b0(-1240158823);
            if (z) {
                AbstractC8582xT2.e(new C8632xg0(0, d, context), AbstractC2018Tk0.g, d.l(interfaceC0216Cb12, AbstractC0443Eg0.i), false, false, null, g, null, AbstractC1416Np2.o(-1309354401, to, new C8882yg0(d, 0)), to, 100663344, 184);
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C9132zg0(interfaceC0216Cb12, z, i, 0);
                    return;
                }
                return;
            }
            i2 = i;
            to.r(false);
            LU2.a(new C8632xg0(1, d, context), interfaceC0216Cb12, false, null, null, AbstractC1416Np2.o(218854903, to, new K8(12, g, d)), to, ((i3 << 3) & 112) | 196608, 28);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C9132zg0(interfaceC0216Cb12, z, i2, 1);
        }
    }

    public static final boolean c(J92 j92) {
        return ((Boolean) j92.getValue()).booleanValue();
    }

    public static final void d(String str, List list, String str2, String str3, boolean z, boolean z2, long j, TO to, int i) {
        to.d0(-1101208308);
        to.b0(-1807461488);
        int i2 = (i & 14) ^ 6;
        boolean z3 = true;
        boolean z4 = (i2 > 4 && to.g(str)) || (i & 6) == 4;
        Object Q = to.Q();
        Object obj = OO.a;
        if (z4 || Q == obj) {
            Q = AbstractC5717m03.i(list.size());
            to.l0(Q);
        }
        to.r(false);
        AbstractC6793qJ2.f(str, Integer.valueOf(list.size()), new C0027Ag0(null, (C2663Zp1) Q, str2, str3, list), to);
        boolean z5 = z && z2;
        to.b0(-1807449081);
        boolean z6 = (i2 > 4 && to.g(str)) || (i & 6) == 4;
        Object Q2 = to.Q();
        if (z6 || Q2 == obj) {
            Q2 = AbstractC6217o03.g(Boolean.valueOf(z5), C7562tO2.d0);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        to.r(false);
        Boolean valueOf = Boolean.valueOf(z5);
        to.b0(-1807446529);
        boolean g = to.g(interfaceC1367Nd1) | to.h(z5);
        if ((((i & 3670016) ^ 1572864) <= 1048576 || !to.f(j)) && (i & 1572864) != 1048576) {
            z3 = false;
        }
        boolean z7 = z3 | g;
        Object Q3 = to.Q();
        if (z7 || Q3 == obj) {
            Q3 = new C0131Bg0(z5, j, interfaceC1367Nd1, null);
            to.l0(Q3);
        }
        to.r(false);
        AbstractC6793qJ2.f(str, valueOf, (InterfaceC0959Jf0) Q3, to);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0235Cg0(str, list, str2, str3, z, z2, j, i);
        }
    }

    public static C0868Ii1 e() {
        return (C0868Ii1) O7.v.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x001c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(String str) {
        String obj;
        String upperCase = (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) ? null : obj.toUpperCase(Locale.ROOT);
        if (upperCase == null) {
            upperCase = "";
        }
        switch (upperCase.hashCode()) {
            case -1895367309:
                return !upperCase.equals("QUEUED") ? 5 : 4;
            case -1031784143:
                if (upperCase.equals("CANCELLED")) {
                    return 3;
                }
                break;
            case -648019276:
                if (!upperCase.equals("BUILDING")) {
                }
                break;
            case -269267423:
                if (!upperCase.equals("UPLOADING")) {
                }
                break;
            case 66247144:
                if (upperCase.equals("ERROR")) {
                    return 2;
                }
                break;
            case 77848963:
                if (upperCase.equals("READY")) {
                    return 1;
                }
                break;
            case 659453081:
                if (!upperCase.equals("CANCELED")) {
                }
                break;
            case 1917201485:
                if (!upperCase.equals("INITIALIZING")) {
                }
                break;
        }
    }

    public static void g(long j, InterfaceC0543Ff0 interfaceC0543Ff0, String str) {
        C1414Np0 c1414Np0;
        String concat = AbstractC1564Pa2.Z(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), '/'), "/chat/completions").concat("/models");
        try {
            C1207Lp0 c1207Lp0 = new C1207Lp0();
            c1207Lp0.c(null, concat);
            c1414Np0 = c1207Lp0.a();
        } catch (IllegalArgumentException unused) {
            c1414Np0 = null;
        }
        if (c1414Np0 == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = O7.t;
        String str2 = c1414Np0.d;
        Long l = (Long) concurrentHashMap.get(str2);
        if (l == null) {
            l = 0L;
        }
        if (currentTimeMillis - l.longValue() < Math.max(j, 2000L)) {
            return;
        }
        concurrentHashMap.put(str2, Long.valueOf(currentTimeMillis));
        try {
            C0868Ii1 c0868Ii1 = (C0868Ii1) O7.w.getValue();
            OJ1 oj1 = new OJ1();
            oj1.a = c1414Np0;
            oj1.d("HEAD", null);
            c0868Ii1.b(oj1.a()).e(new E7(interfaceC0543Ff0, currentTimeMillis, str2));
        } catch (Exception unused2) {
        }
    }
}
