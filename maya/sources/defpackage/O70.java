package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.R;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class O70 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7996v80 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C2663Zp1 R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O70(int i, C7996v80 c7996v80, boolean z, C2663Zp1 c2663Zp1, Context context) {
        super(3);
        this.O = i;
        this.P = c7996v80;
        this.Q = z;
        this.R = c2663Zp1;
        this.S = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        SharedPreferences sharedPreferences;
        C9113zb1 c9113zb1;
        ?? r1;
        String str;
        C7996v80 c7996v80;
        C2663Zp1 c2663Zp1;
        Object obj4;
        C7797uL c7797uL = (C7797uL) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(c7797uL) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.settings_safety_ffeat_hello_on, to);
            int i = this.O;
            C7996v80 c7996v802 = this.P;
            boolean z = i >= 0 && c7996v802.a.getBoolean("hello_on", false);
            String g2 = p13.g(R.string.settings_safety_ffeat_hello_on_sub, to);
            C2663Zp1 c2663Zp12 = this.R;
            AbstractC5106jZ2.l(g, z, new N70(c7996v802, c2663Zp12, 1), g2, null, false, "face_lock.morning_hello", to, 1572864, 48);
            AbstractC5106jZ2.g(null, to, 0);
            AbstractC5106jZ2.l(p13.g(R.string.settings_safety_ffeat_greet_on, to), i >= 0 && c7996v802.a.getBoolean("open_greet_on", false), new N70(c7996v802, c2663Zp12, 2), p13.g(R.string.settings_safety_ffeat_greet_on_sub, to), null, false, "face_lock.greet", to, 1572864, 48);
            to.b0(775006858);
            boolean z2 = c7996v802.a.getBoolean("hello_on", false);
            C9113zb1 c9113zb12 = C9113zb1.b;
            SharedPreferences sharedPreferences2 = c7996v802.a;
            if ((z2 || sharedPreferences2.getBoolean("open_greet_on", false)) && !this.Q) {
                AbstractC5106jZ2.a(IB0.h(c9113zb12, 8, to, R.string.settings_safety_ffeat_hello_overlay, to), null, EnumC2685Zv.O, to, 384, 2);
                sharedPreferences = sharedPreferences2;
                c9113zb1 = c9113zb12;
                r1 = 0;
                str = "hello_on";
                c7996v80 = c7996v802;
                c2663Zp1 = c2663Zp12;
                RX2.c(new E0(c7797uL, this.S, 19), null, false, null, null, null, null, null, null, ZM.a, to, 805306368, 510);
            } else {
                sharedPreferences = sharedPreferences2;
                c9113zb1 = c9113zb12;
                r1 = 0;
                str = "hello_on";
                c7996v80 = c7996v802;
                c2663Zp1 = c2663Zp12;
            }
            to.r(r1);
            SharedPreferences sharedPreferences3 = sharedPreferences;
            if (sharedPreferences3.getBoolean(str, r1)) {
                AbstractC5106jZ2.g(null, to, r1);
                C1310Mp0 c1310Mp0 = EnumC1879Sb1.P;
                int i2 = sharedPreferences3.getInt("hello_from", 5);
                int i3 = sharedPreferences3.getInt("hello_to", 12);
                c1310Mp0.getClass();
                Iterator it = EnumC1879Sb1.U.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj4 = null;
                        break;
                    }
                    obj4 = it.next();
                    EnumC1879Sb1 enumC1879Sb1 = (EnumC1879Sb1) obj4;
                    if (enumC1879Sb1.N == i2 && enumC1879Sb1.O == i3) {
                        break;
                    }
                }
                EnumC1879Sb1 enumC1879Sb12 = (EnumC1879Sb1) obj4;
                if (enumC1879Sb12 == null) {
                    enumC1879Sb12 = EnumC1879Sb1.Q;
                }
                EnumC1879Sb1 enumC1879Sb13 = enumC1879Sb12;
                C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(8), C7363sb1.a0, to, 6);
                int i4 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
                YQ2.c(to, JO.f, a);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                    AbstractC4244g8.n(i4, to, i4, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                C7996v80 c7996v803 = c7996v80;
                C2663Zp1 c2663Zp13 = c2663Zp1;
                AbstractC5106jZ2.f(p13.g(R.string.settings_safety_ffeat_hello_morning, to), p13.g(R.string.settings_safety_ffeat_hello_morning_sub, to), enumC1879Sb13 == EnumC1879Sb1.Q ? true : r1, new K70(c7996v803, c2663Zp13, 2), null, false, null, null, false, null, "face_lock.morning_hello", to, 0, 6, 1008);
                AbstractC5106jZ2.f(p13.g(R.string.settings_safety_ffeat_hello_early, to), p13.g(R.string.settings_safety_ffeat_hello_early_sub, to), enumC1879Sb13 == EnumC1879Sb1.R, new K70(c7996v803, c2663Zp13, 3), null, false, null, null, false, null, "face_lock.morning_hello", to, 0, 6, 1008);
                AbstractC5106jZ2.f(p13.g(R.string.settings_safety_ffeat_hello_any, to), p13.g(R.string.settings_safety_ffeat_hello_any_sub, to), enumC1879Sb13 == EnumC1879Sb1.S, new K70(c7996v803, c2663Zp13, 4), null, false, null, null, false, null, "face_lock.morning_hello", to, 0, 6, 1008);
                to.r(true);
                boolean z3 = false;
                AbstractC5106jZ2.g(null, to, 0);
                String g3 = p13.g(R.string.settings_safety_ffeat_hello_talk, to);
                if (i >= 0 && sharedPreferences3.getBoolean("hello_talk", true)) {
                    z3 = true;
                }
                AbstractC5106jZ2.l(g3, z3, new N70(c7996v803, c2663Zp13, 3), p13.g(R.string.settings_safety_ffeat_hello_talk_sub, to), null, false, "face_lock.hello_talk", to, 1572864, 48);
            }
        }
        return C0589Fq2.a;
    }
}
