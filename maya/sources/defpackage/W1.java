package defpackage;

import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class W1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C4971j2 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W1(C4971j2 c4971j2, String str, CS cs) {
        super(2, cs);
        this.S = c4971j2;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((W1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        W1 w1 = new W1(this.S, this.T, cs);
        w1.R = obj;
        return w1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C1727Qp1 l;
        Object rk1;
        C1727Qp1 l2;
        Object obj2 = C0589Fq2.a;
        LX2.c(obj);
        C4971j2 c4971j2 = this.S;
        C3841eW2 c3841eW2 = C4971j2.f;
        String string = c4971j2.h().getString("access", null);
        if (string == null) {
            return new SK1(new RK1(new ZI0(9)));
        }
        JSONObject jSONObject = new JSONObject();
        C4971j2 c4971j22 = this.S;
        String str = this.T;
        jSONObject.put("platform", "android");
        c4971j22.getClass();
        jSONObject.put("device_name", Build.MANUFACTURER + " " + Build.MODEL);
        String string2 = Settings.Secure.getString(c4971j22.a.getContentResolver(), "android_id");
        if (string2 == null) {
            string2 = "unknown";
        }
        jSONObject.put("device_id", string2);
        if (str != null && !AbstractC2396Xa2.p(str)) {
            jSONObject.put("license_key", str);
        }
        l = r6.l("/auth/link-device", string, this.S.e(), jSONObject);
        int intValue = ((Number) l.N).intValue();
        Object obj3 = l.O;
        if (intValue == 401) {
            String o = this.S.o();
            if (o == null) {
                return new SK1(new RK1(new ZI0(9)));
            }
            l2 = r4.l("/auth/link-device", o, this.S.e(), jSONObject);
            intValue = ((Number) l2.N).intValue();
            obj3 = l2.O;
        }
        if (((JSONObject) obj3) == null) {
            this.S.getClass();
            return new SK1(C4971j2.f(intValue, false));
        }
        C4971j2 c4971j23 = this.S;
        try {
            String string3 = ((JSONObject) obj3).getString("access");
            long j = ((JSONObject) obj3).getJSONObject("device").getLong("id");
            SharedPreferences.Editor edit = c4971j23.h().edit();
            edit.putString("access", string3);
            String optString = ((JSONObject) obj3).optString("refresh");
            String str2 = AbstractC2396Xa2.p(optString) ^ true ? optString : null;
            if (str2 != null) {
                edit.putString("refresh", str2);
            }
            edit.putLong("device_row_id", j);
            edit.putString("base_url", c4971j23.e());
            edit.apply();
            rk1 = obj2;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (!(!(rk1 instanceof RK1))) {
            return new SK1(new RK1(new ZI0(7)));
        }
        this.S.d = false;
        C4971j2 c4971j24 = this.S;
        c4971j24.getClass();
        try {
            InterfaceC0439Ef0 interfaceC0439Ef0 = c4971j24.e;
            if (interfaceC0439Ef0 != null) {
                interfaceC0439Ef0.a();
            }
        } catch (Throwable unused) {
        }
        return new SK1(obj2);
    }
}
