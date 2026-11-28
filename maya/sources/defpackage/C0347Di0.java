package defpackage;

import java.util.List;
import org.json.JSONObject;

/* renamed from: Di0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0347Di0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ JSONObject S;
    public final /* synthetic */ C0451Ei0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0347Di0(JSONObject jSONObject, C0451Ei0 c0451Ei0, CS cs) {
        super(2, cs);
        this.S = jSONObject;
        this.T = c0451Ei0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0347Di0) r((CS) obj2, (C0659Gi0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0347Di0 c0347Di0 = new C0347Di0(this.S, this.T, cs);
        c0347Di0.R = obj;
        return c0347Di0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0659Gi0 c0659Gi0 = (C0659Gi0) this.R;
        String g = C0659Gi0.g(c0659Gi0, this.S);
        List list = C0451Ei0.d;
        this.T.getClass();
        return AbstractC8195vw.s("success", "message", C0451Ei0.g(c0659Gi0, g, true), true);
    }
}
