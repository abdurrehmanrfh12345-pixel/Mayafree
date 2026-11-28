package defpackage;

import java.text.SimpleDateFormat;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PJ extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6544pK P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PJ(C6544pK c6544pK, int i) {
        super(1);
        this.O = i;
        this.P = c6544pK;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        C6544pK c6544pK = this.P;
        switch (this.O) {
            case 0:
                FI fi = (FI) obj;
                StringBuilder sb = new StringBuilder("- ");
                sb.append(fi.b);
                sb.append(" (");
                sb.append(fi.d);
                sb.append(") — banaya ");
                SimpleDateFormat simpleDateFormat = C6544pK.i;
                c6544pK.getClass();
                long j = fi.f;
                sb.append(C6544pK.f(j));
                long j2 = fi.g;
                if (j2 - j > 60000) {
                    sb.append(", last change ");
                    sb.append(C6544pK.f(j2));
                }
                List list = fi.l;
                if (list.size() > 1) {
                    sb.append(", ");
                    sb.append(list.size());
                    sb.append(" baar kaam hua");
                }
                String str2 = fi.i;
                if (!AbstractC2396Xa2.p(str2)) {
                    sb.append(", GitHub: ");
                    sb.append(str2);
                }
                String str3 = fi.k;
                if (!AbstractC2396Xa2.p(str3)) {
                    sb.append(", online: ");
                    sb.append(str3);
                }
                return sb.toString();
            default:
                JSONObject jSONObject = (JSONObject) obj;
                long optLong = jSONObject.optLong("created");
                c6544pK.getClass();
                String f = C6544pK.f(optLong);
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                if (optJSONObject == null || (str = optJSONObject.toString()) == null) {
                    str = "{}";
                }
                return AbstractC3830eU.k("- ", f, ": ", AbstractC1564Pa2.p0(400, str));
        }
    }
}
