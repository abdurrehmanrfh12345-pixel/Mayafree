package defpackage;

import org.json.JSONObject;

/* renamed from: Vn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2238Vn0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2909ao0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2238Vn0(C2909ao0 c2909ao0, String str, String str2, CS cs) {
        super(2, cs);
        this.R = c2909ao0;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2238Vn0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2238Vn0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        JSONObject jSONObject;
        LX2.c(obj);
        C5744m71 c5744m71 = C2909ao0.d;
        C8155vm c = this.R.c(this.S, "/identify", this.T, null);
        boolean z = false;
        if (c != null && (jSONObject = (JSONObject) c.b) != null && jSONObject.optBoolean("ok", false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
