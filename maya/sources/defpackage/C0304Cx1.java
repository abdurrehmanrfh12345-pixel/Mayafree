package defpackage;

import java.util.List;

/* renamed from: Cx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0304Cx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0304Cx1(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.R = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0304Cx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0304Cx1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0204By1 c0204By1 = this.R;
        boolean a = ((AbstractC2825aT0) c0204By1.n.getValue()).a();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!a) {
            return c0589Fq2;
        }
        c0204By1.w(C7076rS0.d);
        C0204By1.S("queue leave");
        C3271cF1 c3271cF1 = c0204By1.E;
        if (c3271cF1 != null && c0204By1.F) {
            try {
                int incrementAndGet = c0204By1.S.incrementAndGet();
                List list = C2954az1.a;
                c3271cF1.j(C2954az1.o(incrementAndGet));
            } catch (Throwable unused) {
            }
        }
        return c0589Fq2;
    }
}
