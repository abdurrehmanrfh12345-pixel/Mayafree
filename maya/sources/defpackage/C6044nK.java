package defpackage;

import org.json.JSONObject;

/* renamed from: nK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6044nK extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;
    public final /* synthetic */ JSONObject S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6044nK(C6544pK c6544pK, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = c6544pK;
        this.S = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6044nK) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6044nK(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C6544pK c6544pK = this.R;
        return c6544pK.e.e(c6544pK.p(this.S, true));
    }
}
