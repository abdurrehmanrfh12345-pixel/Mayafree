package defpackage;

import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import org.json.JSONObject;

/* renamed from: d2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3468d2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C4971j2 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3468d2(C4971j2 c4971j2, CS cs, String str, String str2, String str3) {
        super(2, cs);
        this.S = str;
        this.T = str2;
        this.U = c4971j2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3468d2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3468d2 c3468d2 = new C3468d2(this.U, cs, this.S, this.T, this.V);
        c3468d2.R = obj;
        return c3468d2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        int i = 0;
        Object obj2 = C0589Fq2.a;
        LX2.c(obj);
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(this.S).toString(), '/');
        String str = this.T;
        if (AbstractC2396Xa2.p(str)) {
            return new SK1(new RK1(new ZI0(6)));
        }
        String str2 = C4971j2.h;
        String v02 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(v0).toString(), '/');
        if (v02.length() == 0) {
            i = 10;
        } else {
            String v03 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str2).toString(), '/');
            String e = AbstractC9106zZ2.e(v02);
            if (e.length() != 0) {
                String e2 = AbstractC9106zZ2.e(v03);
                if (e.equals("https") || (e.equals(e2) && e.equals("http"))) {
                    String a = AbstractC9106zZ2.a(v02);
                    if (a.length() != 0) {
                        if (!a.equals(AbstractC9106zZ2.a(v03)) || !AbstractC9106zZ2.c(v02).equals(AbstractC9106zZ2.c(v03)) || !TX2.b(AbstractC9106zZ2.b(v02), AbstractC9106zZ2.b(v03))) {
                            i = 13;
                        }
                    }
                } else {
                    i = 12;
                }
            }
            i = 11;
        }
        if (i != 0) {
            return new SK1(new RK1(new ZI0(i)));
        }
        JSONObject r = AbstractC8195vw.r("code", str, "platform", "android");
        C4971j2 c4971j2 = this.U;
        c4971j2.getClass();
        r.put("device_name", Build.MANUFACTURER + " " + Build.MODEL);
        String string = Settings.Secure.getString(c4971j2.a.getContentResolver(), "android_id");
        if (string == null) {
            string = "unknown";
        }
        r.put("device_id", string);
        String str3 = this.V;
        if (str3 != null && !AbstractC2396Xa2.p(str3)) {
            r.put("license_key", str3);
        }
        C1727Qp1 l = c4971j2.l("/auth/redeem-link-token", null, v0, r);
        int intValue = ((Number) l.N).intValue();
        JSONObject jSONObject = (JSONObject) l.O;
        if (jSONObject == null) {
            return new SK1(C4971j2.f(intValue, true));
        }
        try {
            String string2 = jSONObject.getString("access");
            long j = jSONObject.getJSONObject("device").getLong("id");
            SharedPreferences.Editor edit = c4971j2.h().edit();
            edit.putString("access", string2);
            String optString = jSONObject.optString("refresh");
            String str4 = AbstractC2396Xa2.p(optString) ^ true ? optString : null;
            if (str4 != null) {
                edit.putString("refresh", str4);
            }
            edit.putLong("device_row_id", j);
            edit.putString("base_url", v0);
            edit.apply();
            rk1 = obj2;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (!(!(rk1 instanceof RK1))) {
            return new SK1(new RK1(new ZI0(7)));
        }
        try {
            InterfaceC0439Ef0 interfaceC0439Ef0 = c4971j2.e;
            if (interfaceC0439Ef0 != null) {
                interfaceC0439Ef0.a();
            }
        } catch (Throwable unused) {
        }
        return new SK1(obj2);
    }
}
