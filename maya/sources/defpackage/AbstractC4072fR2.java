package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;

/* renamed from: fR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4072fR2 {
    /* JADX WARN: Code restructure failed: missing block: B:124:0x00cf, code lost:
    
        if (r9 == null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, EnumC2336Wl2 enumC2336Wl2, EnumC2336Wl2 enumC2336Wl22, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        String str2;
        String str3;
        int i3;
        int i4;
        String a;
        String a2;
        to.d0(928301264);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(enumC2336Wl2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(enumC2336Wl22) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-895842455);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6217o03.g(null, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            AbstractC6793qJ2.e(to, new C4682hs2(null, interfaceC1367Nd1, context), C0589Fq2.a);
            VU1 vu1 = (VU1) interfaceC1367Nd1.getValue();
            if (AbstractC4932is2.a[enumC2336Wl2.ordinal()] == 1) {
                int i5 = vu1 != null ? vu1.b : 0;
                int i6 = vu1 != null ? vu1.e : 0;
                String str4 = "promax";
                if (i5 <= 0 && i6 > 0) {
                    str4 = "promax_life";
                }
                str2 = "https://getmaya.online/checkout?product=android&plan=".concat(str4);
            } else {
                if (vu1 != null && (str3 = vu1.d) != null) {
                    str2 = AbstractC2396Xa2.p(str3) ^ true ? str3 : null;
                }
                str2 = "https://getmaya.online/android";
            }
            C6675pq2 g = AbstractC4817iP2.g(to);
            int i7 = vu1 != null ? vu1.a : 0;
            int i8 = vu1 != null ? vu1.b : 0;
            int i9 = vu1 != null ? vu1.c : 0;
            int i10 = vu1 != null ? vu1.e : 0;
            ArrayList arrayList = new ArrayList(3);
            if (i8 > 0) {
                arrayList.add(g.a(new Object[]{String.valueOf(i8)}, R.string.settings_voice_upsell_price_month));
            }
            if (i9 > 0) {
                arrayList.add(g.a(new Object[]{String.valueOf(i9)}, R.string.settings_voice_upsell_price_quarter));
            }
            if (i10 > 0) {
                arrayList.add(g.a(new Object[]{String.valueOf(i10)}, R.string.settings_voice_upsell_price_once));
            }
            int size = arrayList.size();
            if (size == 0) {
                i3 = i2;
                i4 = 0;
                a = g.a(new Object[0], R.string.settings_voice_upsell_promax_0);
            } else if (size == 1) {
                i3 = i2;
                i4 = 0;
                a = g.a(new Object[]{arrayList.get(0)}, R.string.settings_voice_upsell_promax_1);
            } else if (size != 2) {
                i3 = i2;
                a = g.a(new Object[]{arrayList.get(0), arrayList.get(1), arrayList.get(2)}, R.string.settings_voice_upsell_promax_3);
                i4 = 0;
            } else {
                i3 = i2;
                i4 = 0;
                a = g.a(new Object[]{arrayList.get(0), arrayList.get(1)}, R.string.settings_voice_upsell_promax_2);
            }
            EnumC2336Wl2 enumC2336Wl23 = EnumC2336Wl2.P;
            EnumC2336Wl2 enumC2336Wl24 = EnumC2336Wl2.O;
            if (enumC2336Wl2 == enumC2336Wl23 && enumC2336Wl22 == enumC2336Wl24) {
                a2 = g.a(new Object[]{a, g.a(new Object[i4], R.string.settings_voice_upsell_hunter_tts)}, R.string.settings_voice_upsell_body_upgrade);
            } else if (enumC2336Wl2 == enumC2336Wl23) {
                String a3 = i7 > 0 ? g.a(new Object[]{String.valueOf(i7)}, R.string.settings_voice_upsell_licence_price) : g.a(new Object[0], R.string.settings_voice_upsell_licence_unpriced);
                boolean z = i8 > 0 || i9 > 0;
                boolean z2 = i10 > 0;
                a2 = g.a(new Object[]{a3, a, (z && z2) ? g.a(new Object[0], R.string.settings_voice_upsell_terms_both) : z ? g.a(new Object[0], R.string.settings_voice_upsell_terms_recurring) : z2 ? g.a(new Object[0], R.string.settings_voice_upsell_terms_once) : g.a(new Object[0], R.string.settings_voice_upsell_terms_unknown)}, R.string.settings_voice_upsell_body_two);
            } else if (enumC2336Wl2 == enumC2336Wl24) {
                a2 = g.a(new Object[]{i7 > 0 ? g.a(new Object[]{String.valueOf(i7)}, R.string.settings_voice_upsell_licence_price) : g.a(new Object[0], R.string.settings_voice_upsell_licence_unpriced)}, R.string.settings_voice_upsell_body_licence);
            } else {
                a2 = g.a(new Object[0], R.string.settings_voice_upsell_body_free);
            }
            C1589Ph.a.a();
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-431864440, to, new L7(interfaceC0439Ef0, context, str2, 20)), null, AbstractC1416Np2.o(515173446, to, new C5476l3(interfaceC0439Ef0, 24)), null, AbstractC1416Np2.o(1462211332, to, new C4909in(str, 25)), AbstractC1416Np2.o(1935730275, to, new C4909in(a2, 26)), null, C1589Ph.c().h, 0L, 0L, 0L, 0.0f, null, to, ((i3 >> 9) & 14) | 1772592, 0, 16020);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) str, (Object) enumC2336Wl2, (Serializable) enumC2336Wl22, interfaceC0439Ef0, i, 21);
        }
    }

    public static final boolean b(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static EnumC5932ms1 c(String str) {
        String obj;
        String lowerCase = (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
        if (lowerCase == null) {
            return null;
        }
        switch (lowerCase.hashCode()) {
            case -1884319283:
                if (lowerCase.equals("stopped")) {
                    return EnumC5932ms1.T;
                }
                return null;
            case -1281977283:
                if (lowerCase.equals("failed")) {
                    return EnumC5932ms1.S;
                }
                return null;
            case 3089282:
                if (lowerCase.equals("done")) {
                    return EnumC5932ms1.R;
                }
                return null;
            case 1550783935:
                if (lowerCase.equals("running")) {
                    return EnumC5932ms1.P;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(int i, Object obj, C7045rK1 c7045rK1, C3370ce0 c3370ce0, int i2) {
        boolean z;
        boolean z2;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        int i3 = 1;
        if ((C2614Zd0.a(i, 1) || C2614Zd0.a(i, 2)) && !TX2.b(c7045rK1.b, c3370ce0)) {
            C3370ce0 c3370ce02 = C3370ce0.Q;
            if (c3370ce0.compareTo(c3370ce02) >= 0 && TX2.c(c7045rK1.b.N, c3370ce02.N) < 0) {
                z = true;
                z2 = (!C2614Zd0.a(i, 1) || C2614Zd0.a(i, 3)) && !C2510Yd0.a(i2, c7045rK1.c);
                if (z2 && !z) {
                    return obj;
                }
                if (Build.VERSION.SDK_INT < 28) {
                    return C2352Wp2.a.a((Typeface) obj, z ? c3370ce0.N : c7045rK1.b.N, z2 ? C2510Yd0.a(i2, 1) : C2510Yd0.a(c7045rK1.c, 1));
                }
                boolean z3 = z2 && C2510Yd0.a(i2, 1);
                if (z3 && z) {
                    i3 = 3;
                } else if (!z) {
                    i3 = z3 ? 2 : 0;
                }
                return Typeface.create((Typeface) obj, i3);
            }
        }
        z = false;
        if (C2614Zd0.a(i, 1)) {
        }
        if (z2) {
        }
        if (Build.VERSION.SDK_INT < 28) {
        }
    }
}
