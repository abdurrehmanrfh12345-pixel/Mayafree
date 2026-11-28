package defpackage;

import android.location.Location;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class KA2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Location S;
    public final /* synthetic */ LA2 T;
    public final /* synthetic */ QG1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KA2(Location location, LA2 la2, QG1 qg1, CS cs) {
        super(2, cs);
        this.S = location;
        this.T = la2;
        this.U = qg1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((KA2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        KA2 ka2 = new KA2(this.S, this.T, this.U, cs);
        ka2.R = obj;
        return ka2;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c1  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        CharSequence charSequence;
        String str;
        JSONObject s;
        Throwable th;
        String str2;
        LA2 la2 = this.T;
        Location location = this.S;
        LX2.c(obj);
        try {
            try {
                String str3 = "https://api.open-meteo.com/v1/forecast?latitude=" + location.getLatitude() + "&longitude=" + location.getLongitude() + "&current=temperature_2m,apparent_temperature,relative_humidity_2m,weather_code,wind_speed_10m";
                OJ1 oj1 = new OJ1();
                oj1.f(str3);
                JK1 f = la2.b.b(oj1.a()).f();
                QG1 qg1 = this.U;
                try {
                    try {
                        if (f.c()) {
                            try {
                                YE1 ye1 = f.T;
                                String y = ye1 != null ? ye1.y() : null;
                                if (y == null) {
                                    y = "";
                                }
                                JSONObject jSONObject = new JSONObject(y).getJSONObject("current");
                                double optDouble = jSONObject.optDouble("temperature_2m");
                                double optDouble2 = jSONObject.optDouble("apparent_temperature");
                                int optInt = jSONObject.optInt("relative_humidity_2m");
                                str = "_reason";
                                try {
                                    double optDouble3 = jSONObject.optDouble("wind_speed_10m");
                                    charSequence = "unreachable";
                                    try {
                                        int optInt2 = jSONObject.optInt("weather_code", -1);
                                        if (optInt2 == 0) {
                                            str2 = "saaf aasman ☀️";
                                        } else if (optInt2 == 1 || optInt2 == 2) {
                                            str2 = "halka baadal ⛅";
                                        } else if (optInt2 == 3) {
                                            str2 = "ghana baadal ☁️";
                                        } else if (optInt2 == 85 || optInt2 == 86) {
                                            str2 = "snow showers ❄️";
                                        } else {
                                            if (optInt2 != 95 && optInt2 != 96) {
                                                switch (optInt2) {
                                                    case 45:
                                                    case ZT2.f /* 48 */:
                                                        str2 = "kohra 🌫️";
                                                        break;
                                                    case 51:
                                                    case 53:
                                                        str2 = "halki boondabaandi 🌦️";
                                                        break;
                                                    case 61:
                                                    case 63:
                                                        str2 = "baarish 🌧️";
                                                        break;
                                                    case 71:
                                                    case 73:
                                                    case 75:
                                                    case 77:
                                                        str2 = "barfbaari ❄️";
                                                        break;
                                                    case 99:
                                                        break;
                                                    default:
                                                        switch (optInt2) {
                                                            case 55:
                                                            case 56:
                                                            case 57:
                                                                break;
                                                            default:
                                                                switch (optInt2) {
                                                                    case 65:
                                                                    case 66:
                                                                    case 67:
                                                                        break;
                                                                    default:
                                                                        switch (optInt2) {
                                                                            case 80:
                                                                            case 81:
                                                                            case 82:
                                                                                str2 = "tej baarish 🌧️";
                                                                                break;
                                                                            default:
                                                                                str2 = "mausam";
                                                                                break;
                                                                        }
                                                                }
                                                        }
                                                }
                                            }
                                            str2 = "toofan/garaj-chamak ⛈️";
                                        }
                                        String str4 = "Abhi " + str2 + " hai — " + String.format("%.0f", Arrays.copyOf(new Object[]{new Double(optDouble)}, 1)) + "°C (feels like " + String.format("%.0f", Arrays.copyOf(new Object[]{new Double(optDouble2)}, 1)) + "°C), humidity " + optInt + "%, hawa " + String.format("%.0f", Arrays.copyOf(new Object[]{new Double(optDouble3)}, 1)) + " km/h." + (qg1.N ? " (last known location ke hisaab se — abhi fresh GPS fix nahi mila.)" : "");
                                        try {
                                            C3160bo0 c3160bo0 = MayaForegroundService.p5;
                                            C3160bo0.d(str4);
                                        } catch (Throwable unused) {
                                        }
                                        s = new JSONObject();
                                        s.put("success", true);
                                        s.put("message", str4);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        th = th;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            PZ2.s(f, th);
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    charSequence = "unreachable";
                                    th = th;
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str = "_reason";
                            }
                        } else {
                            s = new JSONObject();
                            s.put("success", false);
                            s.put("message", "Weather service abhi reply nahi de raha.");
                            if (!AbstractC2396Xa2.p("unreachable")) {
                                s.put("_reason", "unreachable");
                            }
                        }
                        PZ2.s(f, null);
                    } catch (Throwable th6) {
                        th = th6;
                        str = "_reason";
                        charSequence = "unreachable";
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    str = "_reason";
                }
            } catch (Exception e) {
                e = e;
                str = "_reason";
                charSequence = "unreachable";
                s = AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Weather laane me dikkat: ", e.getMessage()), false);
                if (!AbstractC2396Xa2.p(charSequence)) {
                    s.put(str, charSequence);
                }
                return s;
            }
        } catch (Exception e2) {
            e = e2;
            s = AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Weather laane me dikkat: ", e.getMessage()), false);
            if (!AbstractC2396Xa2.p(charSequence)) {
            }
            return s;
        }
        return s;
    }
}
