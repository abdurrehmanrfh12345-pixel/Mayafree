package defpackage;

import java.util.Locale;
import org.json.JSONObject;

/* renamed from: Xn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2446Xn0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2909ao0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2446Xn0(C2909ao0 c2909ao0, String str, String str2, CS cs) {
        super(2, cs);
        this.R = c2909ao0;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2446Xn0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2446Xn0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        JSONObject put = new JSONObject().put("password", this.T);
        C5744m71 c5744m71 = C2909ao0.d;
        C8155vm c = this.R.c(this.S, "/pair", "", put);
        C0783Hn0 c0783Hn0 = C0783Hn0.a;
        if (c == null) {
            return c0783Hn0;
        }
        JSONObject jSONObject = (JSONObject) c.b;
        String lowerCase = AbstractC8195vw.k("key", jSONObject).toLowerCase(Locale.ROOT);
        if (jSONObject.optBoolean("ok", false)) {
            C6534pH1 c6534pH1 = AbstractC0483Eq0.a;
            if (AbstractC0483Eq0.a.e(lowerCase)) {
                return new C0991Jn0(lowerCase, jSONObject.optBoolean("default", false));
            }
        }
        return TX2.b(jSONObject.optString("error"), "wrong") ? C1095Kn0.a : TX2.b(jSONObject.optString("error"), "locked") ? new C0887In0(jSONObject.optInt("retry_after", 60)) : c0783Hn0;
    }
}
