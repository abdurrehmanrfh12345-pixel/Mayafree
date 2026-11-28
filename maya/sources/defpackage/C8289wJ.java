package defpackage;

import java.util.ArrayList;

/* renamed from: wJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8289wJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8289wJ(C6544pK c6544pK, CS cs) {
        super(2, cs);
        this.R = c6544pK;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8289wJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8289wJ(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String i = C7539tJ.a.i();
        if (C7539tJ.d() || (!AbstractC2396Xa2.p(C7539tJ.d))) {
            return AbstractC8195vw.s("success", "message", i, true);
        }
        ArrayList t = this.R.e.t();
        if (t.isEmpty()) {
            return AbstractC8195vw.s("success", "message", i, true);
        }
        StringBuilder sb = new StringBuilder("Abhi koi coding kaam chal nahi raha, par adhura pada hai:\n");
        for (IK ik : SK.l0(t, 4)) {
            sb.append("- '");
            sb.append(ik.a.b);
            sb.append("' - ");
            sb.append(ik.a());
            sb.append(" step ho chuke the");
            sb.append(ik.c ? " (beech me band ho gaya tha)" : " (tumne rok diya tha)");
            C4446gw1 d = ik.b.d();
            if (d != null) {
                sb.append(", agla: ");
                sb.append(AbstractC1564Pa2.p0(90, d.b));
            }
            sb.append('\n');
        }
        sb.append("User bole to `resume_coding` chala do - kaam wahin se aage badhega, shuru se nahi.");
        return AbstractC8195vw.s("success", "message", sb.toString(), true);
    }
}
