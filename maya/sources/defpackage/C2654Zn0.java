package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Zn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2654Zn0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2909ao0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2654Zn0(C2909ao0 c2909ao0, String str, String str2, CS cs) {
        super(2, cs);
        this.R = c2909ao0;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2654Zn0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2654Zn0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5744m71 c5744m71 = C2909ao0.d;
        C2909ao0 c2909ao0 = this.R;
        c2909ao0.getClass();
        String c = SJ2.c(this.S);
        C8155vm b = c == null ? null : c2909ao0.b(new C6246o8(c2909ao0, c, "/state", this.T, 16));
        C1406Nn0 c1406Nn0 = C1406Nn0.a;
        if (b == null) {
            return c1406Nn0;
        }
        if (b.a != 401) {
            JSONObject jSONObject = (JSONObject) b.b;
            if (!TX2.b(jSONObject.optString("error"), "key")) {
                JSONArray optJSONArray = jSONObject.optJSONArray("channels");
                if (optJSONArray == null) {
                    return c1406Nn0;
                }
                C7314sP0 c7314sP0 = new C7314sP0();
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        c7314sP0.put(new Integer(optJSONObject.optInt("ch")), optJSONObject.optString("state", "off"));
                    }
                }
                return new C1510On0(c7314sP0.b());
            }
        }
        return C1302Mn0.a;
    }
}
