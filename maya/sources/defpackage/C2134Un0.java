package defpackage;

import org.json.JSONObject;

/* renamed from: Un0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2134Un0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2909ao0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2134Un0(C2909ao0 c2909ao0, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.R = c2909ao0;
        this.S = str;
        this.T = str2;
        this.U = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2134Un0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2134Un0(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        JSONObject put = new JSONObject().put("old", this.T).put("new", this.U);
        C5744m71 c5744m71 = C2909ao0.d;
        C8155vm c = this.R.c(this.S, "/password", "", put);
        C6534pH1 c6534pH1 = AbstractC0483Eq0.a;
        return AbstractC0483Eq0.a(c != null ? (JSONObject) c.b : null);
    }
}
