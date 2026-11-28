package defpackage;

/* renamed from: aG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2773aG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6029nG0 R;
    public final /* synthetic */ VF0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2773aG0(C6029nG0 c6029nG0, VF0 vf0, CS cs) {
        super(2, cs);
        this.R = c6029nG0;
        this.S = vf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2773aG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2773aG0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        VF0 a;
        LX2.c(obj);
        C6029nG0 c6029nG0 = this.R;
        Object obj2 = c6029nG0.b;
        VF0 vf0 = this.S;
        synchronized (obj2) {
            a = C6029nG0.a(c6029nG0, vf0);
        }
        return a;
    }
}
