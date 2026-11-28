package defpackage;

import android.content.Context;
import java.io.File;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: nz0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC6209nz0 {
    public static final C6870qd a = new C6870qd(Float.POSITIVE_INFINITY);
    public static final C7119rd b = new C7119rd(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final C7369sd c = new C7369sd(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final C7619td d = new C7619td(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final C6870qd e = new C6870qd(Float.NEGATIVE_INFINITY);
    public static final C7119rd f = new C7119rd(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final C7369sd g = new C7369sd(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final C7619td h = new C7619td(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static C1569Pc a(float f2) {
        return new C1569Pc(Float.valueOf(f2), AbstractC7936ut2.a, Float.valueOf(0.01f), 8);
    }

    public static final InterfaceC5580lT b(InterfaceC5580lT interfaceC5580lT, InterfaceC5580lT interfaceC5580lT2, boolean z) {
        Boolean bool = Boolean.FALSE;
        C6060nO c6060nO = C6060nO.k0;
        boolean booleanValue = ((Boolean) interfaceC5580lT.D(bool, c6060nO)).booleanValue();
        boolean booleanValue2 = ((Boolean) interfaceC5580lT2.D(bool, c6060nO)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return interfaceC5580lT.I(interfaceC5580lT2);
        }
        F30 f30 = F30.N;
        InterfaceC5580lT interfaceC5580lT3 = (InterfaceC5580lT) interfaceC5580lT.D(f30, new C2955az2(2, 11));
        Object obj = interfaceC5580lT2;
        if (booleanValue2) {
            obj = interfaceC5580lT2.D(f30, C6060nO.j0);
        }
        return interfaceC5580lT3.I((InterfaceC5580lT) obj);
    }

    public static C4363gb2 c(JSONObject jSONObject) {
        String optString = jSONObject.optString("id", UUID.randomUUID().toString());
        String optString2 = jSONObject.optString("tag");
        String f2 = f(jSONObject.optString("baseUrl"));
        String e2 = e(jSONObject.optString("apiKey"));
        String k = AbstractC8195vw.k("model", jSONObject);
        String optString3 = jSONObject.optString("baseUrl");
        if (C4363gb2.h.contains(k) && AbstractC1564Pa2.x(optString3, "groq", true)) {
            k = "openai/gpt-oss-120b";
        }
        return new C4363gb2(optString, optString2, f2, e2, k, jSONObject.optString("kind", "openai"), jSONObject.optBoolean("enabled", true));
    }

    public static final InterfaceC5580lT d(InterfaceC7329sT interfaceC7329sT, InterfaceC5580lT interfaceC5580lT) {
        InterfaceC5580lT b2 = b(interfaceC7329sT.i(), interfaceC5580lT, true);
        RV rv = AbstractC7349sY.a;
        return (b2 == rv || b2.P(C7363sb1.f0) != null) ? b2 : b2.I(rv);
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!AbstractC5857mZ2.c(charAt)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static String f(String str) {
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), '/');
        return v0.length() == 0 ? "" : (AbstractC2396Xa2.u(v0, "http://", false) || AbstractC2396Xa2.u(v0, "https://", false)) ? v0 : AbstractC2396Xa2.u(v0, "/", false) ? "" : "https://".concat(v0);
    }

    public static void g(Context context, String str, String str2, byte[] bArr) {
        if (bArr.length > 15728640) {
            return;
        }
        try {
            AbstractC1250Ma0.n(new File(context.getCacheDir(), "memory_last_attach.bin"), bArr);
            N71.e = new C1727Qp1(str, str2);
        } catch (Throwable unused) {
        }
    }

    public static final C9174zq2 h(CS cs, InterfaceC5580lT interfaceC5580lT, Object obj) {
        C9174zq2 c9174zq2 = null;
        if (!(cs instanceof InterfaceC7829uT)) {
            return null;
        }
        if (interfaceC5580lT.P(C0069Aq2.N) != null) {
            InterfaceC7829uT interfaceC7829uT = (InterfaceC7829uT) cs;
            while (true) {
                if ((interfaceC7829uT instanceof C6600pY) || (interfaceC7829uT = interfaceC7829uT.e()) == null) {
                    break;
                }
                if (interfaceC7829uT instanceof C9174zq2) {
                    c9174zq2 = (C9174zq2) interfaceC7829uT;
                    break;
                }
            }
            if (c9174zq2 != null) {
                c9174zq2.x0(interfaceC5580lT, obj);
            }
        }
        return c9174zq2;
    }
}
