package defpackage;

/* renamed from: cv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3438cv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1438Nv0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3438cv0(C1438Nv0 c1438Nv0, CS cs) {
        super(2, cs);
        this.R = c1438Nv0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3438cv0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3438cv0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1438Nv0 c1438Nv0 = this.R;
        C0391Dt0 c0391Dt0 = c1438Nv0.d;
        boolean z = (c0391Dt0.a.l().isEmpty() ^ true) || c0391Dt0.f();
        C5744m71 c5744m71 = C2586Yw0.a;
        boolean a = C2586Yw0.a();
        C1581Pf c1581Pf = C1581Pf.a;
        boolean z2 = C1581Pf.b(c1438Nv0.a) != null;
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        if (z) {
            c5040jJ0.add(B20.N);
        }
        if (a) {
            c5040jJ0.add(B20.O);
        }
        if (z2) {
            c5040jJ0.add(B20.P);
        }
        return AbstractC4716i03.e(c5040jJ0);
    }
}
