package defpackage;

import java.util.Locale;
import org.json.JSONObject;

/* renamed from: Yn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2550Yn0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C2909ao0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2550Yn0(String str, C2909ao0 c2909ao0, String str2, int i, String str3, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c2909ao0;
        this.T = str2;
        this.U = i;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2550Yn0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2550Yn0(this.R, this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Locale locale = Locale.ROOT;
        String lowerCase = this.R.toLowerCase(locale);
        if (!AbstractC7835uU1.h("on", "off", "toggle").contains(lowerCase)) {
            lowerCase = null;
        }
        C1822Rn0 c1822Rn0 = C1822Rn0.a;
        if (lowerCase == null) {
            return c1822Rn0;
        }
        String str = "/relay/" + this.U + "/" + lowerCase;
        C5744m71 c5744m71 = C2909ao0.d;
        C8155vm c = this.S.c(this.T, str, this.V, null);
        if (c == null) {
            return c1822Rn0;
        }
        if (c.a != 401) {
            JSONObject jSONObject = (JSONObject) c.b;
            if (!TX2.b(jSONObject.optString("error"), "key")) {
                if (!jSONObject.optBoolean("ok", false)) {
                    return c1822Rn0;
                }
                String lowerCase2 = AbstractC1564Pa2.s0(jSONObject.optString("state")).toString().toLowerCase(locale);
                return (lowerCase2.equals("on") || lowerCase2.equals("off")) ? new C1926Sn0(lowerCase2) : c1822Rn0;
            }
        }
        return C1718Qn0.a;
    }
}
