package defpackage;

import java.util.List;

/* renamed from: b72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2990b72 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3354ca0 R;
    public final /* synthetic */ V90 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2990b72(C3354ca0 c3354ca0, V90 v90, CS cs) {
        super(2, cs);
        this.R = c3354ca0;
        this.S = v90;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2990b72 c2990b72 = (C2990b72) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2990b72.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2990b72(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C3354ca0 c3354ca0 = this.R;
        long j = this.S.a;
        synchronized (c3354ca0.b) {
            List c = c3354ca0.c();
            YK.y(c, new C0938Ja(2, j));
            c3354ca0.f(c);
        }
        return C0589Fq2.a;
    }
}
