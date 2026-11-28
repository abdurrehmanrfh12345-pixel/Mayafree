package defpackage;

import java.util.List;
import java.util.Set;

/* renamed from: aY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2844aY extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ J92 R;
    public final /* synthetic */ C3846eY S;
    public final /* synthetic */ C6986r52 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2844aY(InterfaceC1367Nd1 interfaceC1367Nd1, C3846eY c3846eY, C6986r52 c6986r52, CS cs) {
        super(2, cs);
        this.R = interfaceC1367Nd1;
        this.S = c3846eY;
        this.T = c6986r52;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2844aY c2844aY = (C2844aY) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2844aY.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2844aY((InterfaceC1367Nd1) this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        for (C1995Te1 c1995Te1 : (Set) this.R.getValue()) {
            C3846eY c3846eY = this.S;
            if (!((List) c3846eY.b().e.N.getValue()).contains(c1995Te1) && !this.T.contains(c1995Te1)) {
                c3846eY.b().b(c1995Te1);
            }
        }
        return C0589Fq2.a;
    }
}
