package defpackage;

/* loaded from: classes.dex */
public final class GN0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C3299cM1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GN0(C3299cM1 c3299cM1, CS cs) {
        super(2, cs);
        this.S = c3299cM1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GN0) r((CS) obj2, (C3299cM1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        GN0 gn0 = new GN0(this.S, cs);
        gn0.R = obj;
        return gn0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        LX2.c(obj);
        C3299cM1 c3299cM1 = (C3299cM1) this.R;
        if (c3299cM1 != null) {
            C3299cM1 c3299cM12 = this.S;
            if (TX2.b(c3299cM1.a, c3299cM12 != null ? c3299cM12.a : null)) {
                if (TX2.b(c3299cM1.x, c3299cM12 != null ? c3299cM12.x : null) && c3299cM12 != null && c3299cM1.f == c3299cM12.f) {
                    z = false;
                    return Boolean.valueOf(z);
                }
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }
}
