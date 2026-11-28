package defpackage;

/* loaded from: classes.dex */
public final class Z32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C3299cM1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z32(C3299cM1 c3299cM1, CS cs) {
        super(2, cs);
        this.S = c3299cM1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Z32) r((CS) obj2, (C3299cM1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        Z32 z32 = new Z32(this.S, cs);
        z32.R = obj;
        return z32;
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
