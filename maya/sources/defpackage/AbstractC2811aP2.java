package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: aP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2811aP2 {
    public static final R50 a = new R50("STATE_REG", 2);
    public static final R50 b = new R50("STATE_COMPLETED", 2);
    public static final R50 c = new R50("STATE_CANCELLED", 2);
    public static final R50 d = new R50("NO_RESULT", 2);
    public static final R50 e = new R50("PARAM_CLAUSE_0", 2);

    public static void a() {
        AbstractC9082zT2.h("Not in application's main thread", d());
    }

    public static C3904em1 b(String str) {
        Object rk1;
        JSONObject optJSONObject;
        if (!AbstractC2396Xa2.u(str, "data:", false)) {
            return null;
        }
        String obj = AbstractC1564Pa2.s0(str.substring(5)).toString();
        if (obj.length() == 0 || obj.equals("[DONE]")) {
            return null;
        }
        try {
            rk1 = new JSONObject(obj);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null) {
            return null;
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("error");
        if (optJSONObject2 != null) {
            String optString = optJSONObject2.optString("message");
            if (optString.length() == 0) {
                optString = AbstractC4244g8.j("error ", optJSONObject2.optInt("code"));
            }
            return new C3904em1(null, optString);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("choices");
        JSONObject optJSONObject3 = (optJSONArray == null || (optJSONObject = optJSONArray.optJSONObject(0)) == null) ? null : optJSONObject.optJSONObject("delta");
        if (optJSONObject3 == null) {
            return null;
        }
        JSONObject optJSONObject4 = optJSONObject3.optJSONObject("audio");
        String optString2 = optJSONObject4 != null ? optJSONObject4.optString("data") : null;
        if (optString2 == null) {
            optString2 = "";
        }
        if (optString2.length() == 0) {
            return null;
        }
        return new C3904em1(optString2, null);
    }

    public static List c(EX ex) {
        String obj = AbstractC1564Pa2.s0(ex.b).toString();
        if (AbstractC1564Pa2.x(obj, "maya", true)) {
            obj = "";
        }
        switch (ex.a.ordinal()) {
            case 0:
                return TK.m("Charger lag gaya.", "Charging shuru.", "Power aa gaya.");
            case 1:
                return TK.m("Charger nikal gaya.", "Charging band.", "Charger hat gaya.");
            case 2:
                return TK.m("Battery full ho gayi, charger nikaal do.", "Sau percent ho gaya, ab charger hata do.");
            case 3:
                return TK.m("Battery kam hai, charge laga lo.", "Battery kam ho gayi hai, charger laga lo.");
            case 4:
                return TK.m("Battery bilkul khatam hone wali hai, abhi charge lagao.", "Battery khatam hone wali hai, phone band ho jayega.");
            case 5:
                return Collections.singletonList("Battery saver on ho gaya.");
            case 6:
                return Collections.singletonList("Battery saver band ho gaya.");
            case 7:
                return TK.m("Headphone lag gaya.", "Headphone connect ho gaya.");
            case 8:
                return TK.m("Headphone nikal gaya.", "Headphone hat gaya.");
            case 9:
                return Collections.singletonList(obj.length() == 0 ? "Bluetooth device connect ho gaya." : obj.concat(" connect ho gaya."));
            case 10:
                return Collections.singletonList(obj.length() == 0 ? "Bluetooth device disconnect ho gaya." : obj.concat(" disconnect ho gaya."));
            case 11:
                return Collections.singletonList("Wi-Fi connect ho gaya.");
            case 12:
                return Collections.singletonList("Wi-Fi chala gaya, ab mobile data pe ho.");
            case TYPE_UINT32_VALUE:
                return Collections.singletonList("Airplane mode on ho gaya, ab network nahi milega.");
            case TYPE_ENUM_VALUE:
                return Collections.singletonList("Airplane mode band ho gaya.");
            case 15:
                return Collections.singletonList("Phone silent pe chala gaya.");
            case 16:
                return Collections.singletonList("Ringer wapas on ho gaya.");
            case TYPE_SINT32_VALUE:
                return Collections.singletonList(obj.length() == 0 ? "Nayi app install ho gayi." : obj.concat(" install ho gaya."));
            case TYPE_SINT64_VALUE:
                return Collections.singletonList(obj.length() == 0 ? "Ek app uninstall ho gayi." : obj.concat(" uninstall ho gaya."));
            default:
                throw new RuntimeException();
        }
    }

    public static boolean d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static C1548Ow2 e(int i, String str) {
        Object rk1;
        C1548Ow2 c1548Ow2;
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("error");
            String optString = optJSONObject != null ? optJSONObject.optString("message") : null;
            if (optString == null) {
                optString = "";
            }
            rk1 = AbstractC1564Pa2.p0(120, optString);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        String str2 = (String) (rk1 instanceof RK1 ? "" : rk1);
        if (i == 401 || i == 403) {
            c1548Ow2 = new C1548Ow2(600000L, 1, AbstractC4244g8.j("http ", i));
        } else {
            if (i == 402) {
                return new C1548Ow2(600000L, 2, AbstractC1564Pa2.s0("credits: ".concat(str2)).toString());
            }
            if (i == 429) {
                return new C1548Ow2(3, "rate limited");
            }
            if (i == 400 || i == 404) {
                c1548Ow2 = new C1548Ow2(5, AbstractC1564Pa2.s0("http " + i + " " + str2).toString());
            } else if (i >= 500) {
                c1548Ow2 = new C1548Ow2(20000L, 6, AbstractC4244g8.j("http ", i));
            } else {
                c1548Ow2 = new C1548Ow2(5, AbstractC1564Pa2.s0("http " + i + " " + str2).toString());
            }
        }
        return c1548Ow2;
    }

    public static ArrayList f(EX ex, int i) {
        int ordinal;
        List c2 = c(ex);
        String str = (String) c2.get(Math.floorMod(i, c2.size()));
        int i2 = ex.c;
        String str2 = null;
        if (i2 >= 0 && i2 < 101 && ((ordinal = ex.a.ordinal()) == 0 || ordinal == 1 || ordinal == 3 || ordinal == 4)) {
            str2 = AbstractC8195vw.f(i2, " percent.");
        }
        return AbstractC6140ni.v(new String[]{str, str2});
    }
}
