package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class MC extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ OC R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MC(OC oc, String str, CS cs) {
        super(2, cs);
        this.R = oc;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        MC mc = (MC) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        mc.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new MC(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        OC oc = this.R;
        AbstractC4084fU2.j(oc.a, this.S);
        File file = oc.a;
        new File(file.getParentFile(), AbstractC5894mj.j(file.getName(), ".bak")).delete();
        new File(file.getParentFile(), AbstractC5894mj.j(file.getName(), ".corrupt")).delete();
        return C0589Fq2.a;
    }
}
