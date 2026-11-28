package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: Oc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1465Oc extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1465Oc(Object obj, Object obj2, CS cs, int i) {
        super(1, cs);
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                C1465Oc c1465Oc = new C1465Oc((C1569Pc) this.S, this.T, cs, 0);
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                c1465Oc.u(c0589Fq2);
                return c0589Fq2;
            default:
                return new C1465Oc((MayaAccessibilityService) this.S, (String) this.T, cs, 1).u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                LX2.c(obj);
                C1569Pc c1569Pc = (C1569Pc) this.S;
                C1569Pc.b(c1569Pc);
                Object a = C1569Pc.a(c1569Pc, this.T);
                c1569Pc.c.O.setValue(a);
                c1569Pc.e.setValue(a);
                return C0589Fq2.a;
            default:
                LX2.c(obj);
                C4831iT0 c4831iT0 = (C4831iT0) SK.M(((MayaAccessibilityService) this.S).z((String) this.T));
                if (c4831iT0 != null) {
                    return c4831iT0.a;
                }
                return null;
        }
    }
}
