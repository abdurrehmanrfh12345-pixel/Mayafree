package defpackage;

import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: wg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8384wg2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8384wg2(String str, CS cs) {
        super(2, cs);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8384wg2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8384wg2 c8384wg2 = new C8384wg2(this.S, cs);
        c8384wg2.R = obj;
        return c8384wg2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        JSONObject optJSONObject;
        LX2.c(obj);
        String str = this.S;
        try {
            OJ1 oj1 = new OJ1();
            oj1.f("https://api.telegram.org/bot" + AbstractC1564Pa2.s0(str).toString() + "/getUpdates?limit=20");
            JK1 f = C8634xg2.b.b(oj1.a()).f();
            try {
                YE1 ye1 = f.T;
                rk1 = ye1 != null ? new JSONObject(ye1.y()) : null;
                PZ2.s(f, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null) {
            return new SK1(new RK1(new IOException("network")));
        }
        if (!jSONObject.optBoolean("ok")) {
            return new SK1(new RK1(new IllegalStateException("Bot token galat lag raha hai")));
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("result");
        if (optJSONArray == null || optJSONArray.length() == 0) {
            return new SK1(new RK1(new IllegalStateException("Koi message nahi mila — pehle apne bot ko Telegram pe message bhejo")));
        }
        int length = optJSONArray.length();
        while (true) {
            length--;
            if (-1 >= length) {
                return new SK1(new RK1(new IllegalStateException("Koi chat nahi mili — bot ko ek message bhejo")));
            }
            JSONObject optJSONObject2 = optJSONArray.optJSONObject(length);
            JSONObject optJSONObject3 = (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("message")) == null) ? null : optJSONObject.optJSONObject("chat");
            if (optJSONObject3 != null) {
                Object opt = optJSONObject3.opt("id");
                String obj2 = opt != null ? opt.toString() : null;
                if (obj2 == null) {
                    obj2 = "";
                }
                if (!AbstractC2396Xa2.p(obj2)) {
                    String optString = optJSONObject3.optString("title");
                    if (!(!AbstractC2396Xa2.p(optString))) {
                        optString = null;
                    }
                    String optString2 = optJSONObject3.optString("username");
                    if (!(!AbstractC2396Xa2.p(optString2))) {
                        optString2 = null;
                    }
                    String concat = optString2 != null ? "@".concat(optString2) : null;
                    String optString3 = optJSONObject3.optString("first_name");
                    String str2 = (String) SK.M(AbstractC6140ni.v(new String[]{optString, concat, AbstractC2396Xa2.p(optString3) ^ true ? optString3 : null}));
                    if (str2 == null) {
                        str2 = "chat ".concat(obj2);
                    }
                    return new SK1(new C7884ug2(obj2, str2));
                }
            }
        }
    }
}
