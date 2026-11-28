package defpackage;

import java.util.List;

/* renamed from: lG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5529lG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6029nG0 R;
    public final /* synthetic */ List S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5529lG0(C6029nG0 c6029nG0, List list, CS cs) {
        super(2, cs);
        this.R = c6029nG0;
        this.S = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5529lG0 c5529lG0 = (C5529lG0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5529lG0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5529lG0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C6029nG0 c6029nG0 = this.R;
        Object obj2 = c6029nG0.b;
        List list = this.S;
        synchronized (obj2) {
            c6029nG0.e();
            c6029nG0.h = list;
            c6029nG0.f((List) c6029nG0.e.getValue(), (List) c6029nG0.g.getValue());
        }
        return C0589Fq2.a;
    }
}
