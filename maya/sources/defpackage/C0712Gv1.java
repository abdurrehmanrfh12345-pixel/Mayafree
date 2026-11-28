package defpackage;

import android.location.Location;
import android.net.Uri;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Gv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0712Gv1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6069nQ0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ Location T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0712Gv1(C6069nQ0 c6069nQ0, String str, Location location, CS cs) {
        super(2, cs);
        this.R = c6069nQ0;
        this.S = str;
        this.T = location;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0712Gv1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0712Gv1(this.R, this.S, this.T, cs);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d5, code lost:
    
        if (r13.equals("OK") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e0, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00de, code lost:
    
        if (r13.equals("ZERO_RESULTS") != false) goto L37;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        int i;
        String str;
        LX2.c(obj);
        Location location = this.T;
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        C6069nQ0 c6069nQ0 = this.R;
        c6069nQ0.getClass();
        String str2 = "https://maps.googleapis.com/maps/api/place/textsearch/json?query=" + Uri.encode(this.S) + "&location=" + latitude + "," + longitude + "&radius=3000&key=" + ((String) c6069nQ0.d);
        OJ1 oj1 = new OJ1();
        oj1.f(str2);
        C6510pB1 b = AbstractC4586hU2.b((C0868Ii1) c6069nQ0.e, oj1.a());
        boolean n = b.n();
        Integer num = (Integer) b.O;
        if (!n) {
            return new C0192Bv1(q13.k(4, b.l(), null, num != null ? num.intValue() : 0, null, false, 52));
        }
        try {
            String str3 = (String) b.P;
            if (str3 == null) {
                str3 = "";
            }
            rk1 = new JSONObject(str3);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null) {
            return new C0192Bv1("Maps ka jawab samajh nahi aaya.");
        }
        String upperCase = AbstractC8195vw.k("status", jSONObject).toUpperCase(Locale.ROOT);
        switch (upperCase.hashCode()) {
            case -1698126997:
                if (upperCase.equals("REQUEST_DENIED")) {
                    i = 2;
                    break;
                }
                i = 8;
                break;
            case -1125000185:
                if (upperCase.equals("INVALID_REQUEST")) {
                    i = 6;
                    break;
                }
                i = 8;
                break;
            case -813482689:
                break;
            case 2524:
                break;
            case 1023286998:
                if (upperCase.equals("NOT_FOUND")) {
                    i = 4;
                    break;
                }
                i = 8;
                break;
            case 1831775833:
                if (upperCase.equals("OVER_QUERY_LIMIT")) {
                    i = 5;
                    break;
                }
                i = 8;
                break;
            default:
                i = 8;
                break;
        }
        if (i != 0) {
            jSONObject.optString("error_message");
            return new C0192Bv1(q13.k(4, i, null, num != null ? num.intValue() : 0, jSONObject.optString("error_message"), false, 36));
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("results");
        C0400Dv1 c0400Dv1 = C0400Dv1.a;
        if (optJSONArray == null || optJSONArray.length() == 0) {
            return c0400Dv1;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (r1 < optJSONArray.length() && i2 < 5) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(r1);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("name");
                double optDouble = optJSONObject.optDouble("rating", Double.NaN);
                String optString2 = optJSONObject.optString("formatted_address");
                if (AbstractC2396Xa2.p(optString2)) {
                    optString2 = optJSONObject.optString("vicinity");
                }
                if (Double.isNaN(optDouble)) {
                    str = "";
                } else {
                    str = " ⭐" + optDouble;
                }
                sb.append("• ");
                sb.append(optString);
                sb.append(str);
                if (!AbstractC2396Xa2.p(optString2)) {
                    sb.append(" — ");
                    sb.append(optString2);
                }
                sb.append("\n");
                i2++;
            }
            r1++;
        }
        String l = AbstractC4244g8.l(sb);
        return AbstractC2396Xa2.p(l) ? c0400Dv1 : new C0296Cv1(l);
    }
}
