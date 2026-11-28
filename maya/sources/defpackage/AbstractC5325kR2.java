package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: kR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5325kR2 {
    public static final void a(EnumC7725u3 enumC7725u3, EnumC7975v3 enumC7975v3, EnumC3704dz0 enumC3704dz0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, C8073vR1 c8073vR1, CR1 cr1, C2571Ys1 c2571Ys1, TO to, int i) {
        int i2;
        to.d0(-940685431);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC7725u3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(enumC7975v3) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(enumC3704dz0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i2 |= to.i(c8073vR1) ? 131072 : 65536;
        }
        if ((i & 3670016) == 0) {
            i2 |= to.i(cr1) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i2 |= to.i(c2571Ys1) ? 8388608 : 4194304;
        }
        if ((i2 & 23967451) == 4793490 && to.F()) {
            to.V();
        } else {
            int ordinal = enumC7725u3.ordinal();
            C0767Hj0 c0767Hj0 = OO.a;
            if (ordinal == 0) {
                to.b0(1687004651);
                to.b0(1687011833);
                boolean z = ((458752 & i2) == 131072) | ((i2 & 112) == 32) | ((i2 & 7168) == 2048);
                Object Q = to.Q();
                if (z || Q == c0767Hj0) {
                    Q = new C4224g3(c8073vR1, enumC7975v3, interfaceC0543Ff0, 0);
                    to.l0(Q);
                }
                to.r(false);
                f(enumC7975v3, interfaceC0439Ef0, (InterfaceC0439Ef0) Q, to, ((i2 >> 9) & 112) | ((i2 >> 3) & 14));
                to.r(false);
            } else if (ordinal == 1) {
                to.b0(1687016857);
                b(interfaceC0439Ef0, cr1, to, ((i2 >> 12) & 14) | ((i2 >> 15) & 112));
                to.r(false);
            } else if (ordinal == 2) {
                to.b0(1687020825);
                to.b0(1687023202);
                boolean z2 = (i2 & 7168) == 2048;
                Object Q2 = to.Q();
                if (z2 || Q2 == c0767Hj0) {
                    Q2 = new C4475h3(0, interfaceC0543Ff0);
                    to.l0(Q2);
                }
                to.r(false);
                e(interfaceC0439Ef0, (InterfaceC0439Ef0) Q2, to, (i2 >> 12) & 14);
                to.r(false);
            } else if (ordinal == 3) {
                to.b0(1687025861);
                d(interfaceC0439Ef0, c2571Ys1, to, ((i2 >> 12) & 14) | ((i2 >> 18) & 112));
                to.r(false);
            } else if (ordinal != 4) {
                to.b0(758421123);
                to.r(false);
            } else {
                to.b0(1687030077);
                c(enumC3704dz0, interfaceC0439Ef0, to, ((i2 >> 6) & 14) | ((i2 >> 9) & 112));
                to.r(false);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4726i3(enumC7725u3, enumC7975v3, enumC3704dz0, interfaceC0543Ff0, interfaceC0439Ef0, c8073vR1, cr1, c2571Ys1, i);
        }
    }

    public static final void b(InterfaceC0439Ef0 interfaceC0439Ef0, CR1 cr1, TO to, int i) {
        int i2;
        to.d0(299071696);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(cr1) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            to.b0(1896798957);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g("", c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(1896800525, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g("", c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1896802148, to, false);
            if (k2 == c0767Hj0) {
                k2 = Integer.valueOf(Calendar.getInstance().get(1));
                to.l0(k2);
            }
            int intValue = ((Number) k2).intValue();
            to.r(false);
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-189486824, to, new C5226k3(intValue, interfaceC1367Nd1, interfaceC1367Nd12, cr1, p13.g(R.string.settings_core_adult_err_no_year, to), p13.g(R.string.settings_core_adult_err_bad_year, to), p13.h(R.string.settings_core_adult_err_under_age, new Object[]{"18"}, to))), null, AbstractC1416Np2.o(-1836849766, to, new C5476l3(interfaceC0439Ef0, 0)), null, AbstractC6552pM.h, AbstractC1416Np2.o(-12926883, to, new C5976n3(interfaceC1367Nd1, interfaceC1367Nd12, 0)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, (i3 & 14) | 1772592, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6226o3(interfaceC0439Ef0, cr1, i, 0);
        }
    }

    public static final void c(EnumC3704dz0 enumC3704dz0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-793544396);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC3704dz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(1241010668, to, new C5476l3(interfaceC0439Ef0, 1)), null, null, null, AbstractC6552pM.b, AbstractC1416Np2.o(-1875565753, to, new K(enumC3704dz0, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i3 >> 3) & 14) | 1769520, 0, 16284);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(enumC3704dz0, interfaceC0439Ef0, i, 1);
        }
    }

    public static final void d(InterfaceC0439Ef0 interfaceC0439Ef0, C2571Ys1 c2571Ys1, TO to, int i) {
        int i2;
        to.d0(66484824);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c2571Ys1) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            to.b0(1109672703);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(1209211664, to, new C6726q3(c2571Ys1, interfaceC1367Nd1, 0)), null, AbstractC1416Np2.o(116576462, to, new C5476l3(interfaceC0439Ef0, 2)), null, AbstractC6552pM.q, AbstractC1416Np2.o(625107307, to, new C7225s3(interfaceC1367Nd1, 0)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, (i3 & 14) | 1772592, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7475t3(interfaceC0439Ef0, c2571Ys1, i, 0);
        }
    }

    public static final void e(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        to.d0(-945070210);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(1235827142, to, new C5476l3(interfaceC0439Ef02, 3)), null, AbstractC1416Np2.o(-486175544, to, new C5476l3(interfaceC0439Ef0, 4)), null, AbstractC6552pM.m, AbstractC6552pM.n, null, 0L, 0L, 0L, 0L, 0.0f, null, to, (i3 & 14) | 1772592, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7475t3(interfaceC0439Ef0, interfaceC0439Ef02, i, 1);
        }
    }

    public static final void f(EnumC7975v3 enumC7975v3, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        to.d0(-1406848022);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC7975v3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-622311886, to, new C5476l3(interfaceC0439Ef02, 5)), null, AbstractC1416Np2.o(-1328908492, to, new C5476l3(interfaceC0439Ef0, 6)), null, AbstractC6552pM.e, AbstractC1416Np2.o(-241319753, to, new K(enumC7975v3, 2)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i3 >> 3) & 14) | 1772592, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) enumC7975v3, interfaceC0439Ef0, (Object) interfaceC0439Ef02, i, 1);
        }
    }

    public static final void g(int i, TO to, String str) {
        int i2;
        to.d0(1026734109);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b("•  ", null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 6, 0, 65530);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, i2 & 14, 0, 65530);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, 8));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 0);
        }
    }

    public static C6682ps1 h(String str) {
        Object rk1;
        JSONArray optJSONArray;
        int i;
        int i2;
        JSONArray jSONArray;
        EnumC6109na0 enumC6109na0;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("rows")) == null) {
            return null;
        }
        C6682ps1 c6682ps1 = new C6682ps1();
        int length = optJSONArray.length();
        int i3 = 0;
        while (i3 < length) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i3);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("id");
                String optString2 = optJSONObject.optString("dir");
                int[] D = AbstractC8195vw.D(2);
                int length2 = D.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i = 0;
                        break;
                    }
                    int i5 = D[i4];
                    if (AbstractC2628Zg2.c(i5).equals(optString2)) {
                        i = i5;
                        break;
                    }
                    i4++;
                }
                if (i != 0) {
                    String optString3 = optJSONObject.optString("stage");
                    int[] D2 = AbstractC8195vw.D(9);
                    int length3 = D2.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            i2 = 0;
                            break;
                        }
                        int i7 = D2[i6];
                        if (AbstractC2628Zg2.d(i7).equals(optString3)) {
                            i2 = i7;
                            break;
                        }
                        i6++;
                    }
                    if (i2 != 0 && !AbstractC2396Xa2.p(optString)) {
                        LinkedHashMap linkedHashMap = c6682ps1.a;
                        String optString4 = optJSONObject.optString("name");
                        long optLong = optJSONObject.optLong("size");
                        String optString5 = optJSONObject.optString("mime");
                        String optString6 = optJSONObject.optString("sha");
                        String optString7 = optJSONObject.optString("file_id");
                        long optLong2 = optJSONObject.optLong("done");
                        String optString8 = optJSONObject.optString("failure");
                        EnumC6109na0[] values = EnumC6109na0.values();
                        int length4 = values.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= length4) {
                                jSONArray = optJSONArray;
                                enumC6109na0 = null;
                                break;
                            }
                            jSONArray = optJSONArray;
                            EnumC6109na0 enumC6109na02 = values[i8];
                            int i9 = length4;
                            if (TX2.b(enumC6109na02.N, optString8)) {
                                enumC6109na0 = enumC6109na02;
                                break;
                            }
                            i8++;
                            length4 = i9;
                            optJSONArray = jSONArray;
                        }
                        linkedHashMap.put(optString, new C6432os1(optString, i, optString4, optLong, optString5, optString6, optString7, i2, optLong2, enumC6109na0, optJSONObject.optString("detail"), optJSONObject.optString("saved_as"), optJSONObject.optString("where"), optJSONObject.optString("open_uri"), optJSONObject.optString("note"), optJSONObject.optString("source"), optJSONObject.optString("from"), optJSONObject.optLong("started"), optJSONObject.optLong("updated"), optJSONObject.optBoolean("told"), optJSONObject.optBoolean("acked"), optJSONObject.optBoolean("hidden"), optJSONObject.optBoolean("force")));
                        i3++;
                        optJSONArray = jSONArray;
                    }
                }
            }
            jSONArray = optJSONArray;
            i3++;
            optJSONArray = jSONArray;
        }
        return c6682ps1;
    }

    public static final int i(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static int j(int i, String str) {
        if (i != 429) {
            return 1;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (AbstractC1564Pa2.x(lowerCase, "per-day", false) || AbstractC1564Pa2.x(lowerCase, "per day", false) || AbstractC1564Pa2.x(lowerCase, "daily", false)) {
            return 2;
        }
        if (AbstractC1564Pa2.x(lowerCase, "per-min", false) || AbstractC1564Pa2.x(lowerCase, "per minute", false)) {
            return 3;
        }
        return (AbstractC1564Pa2.x(lowerCase, "upstream", false) || AbstractC1564Pa2.x(lowerCase, "provider returned", false) || AbstractC1564Pa2.x(lowerCase, "temporarily", false)) ? 4 : 5;
    }
}
