package defpackage;

import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: pa1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6610pa1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ JSONObject P;
    public final /* synthetic */ Set Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6610pa1(JSONObject jSONObject, Set set, int i) {
        super(1);
        this.O = i;
        this.P = jSONObject;
        this.Q = set;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String optString;
        String optString2;
        switch (this.O) {
            case 0:
                String str = (String) obj;
                JSONObject optJSONObject = this.P.optJSONObject(str);
                String lowerCase = (optJSONObject == null || (optString = optJSONObject.optString("type")) == null) ? "string" : optString.toLowerCase(Locale.ROOT);
                return this.Q.contains(str) ? AbstractC3830eU.j(str, ":", lowerCase) : AbstractC2628Zg2.l(str, ":", lowerCase, "?");
            default:
                String str2 = (String) obj;
                JSONObject optJSONObject2 = this.P.optJSONObject(str2);
                String lowerCase2 = (optJSONObject2 == null || (optString2 = optJSONObject2.optString("type")) == null) ? "string" : optString2.toLowerCase(Locale.ROOT);
                return this.Q.contains(str2) ? AbstractC3830eU.j(str2, ":", lowerCase2) : AbstractC2628Zg2.l(str2, ":", lowerCase2, "?");
        }
    }
}
