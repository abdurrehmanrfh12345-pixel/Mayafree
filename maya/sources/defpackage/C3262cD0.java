package defpackage;

/* renamed from: cD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3262cD0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4265gD0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3262cD0(C4265gD0 c4265gD0, CS cs) {
        super(2, cs);
        this.R = c4265gD0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3262cD0 c3262cD0 = (C3262cD0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3262cD0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3262cD0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C4265gD0 c4265gD0 = this.R;
        synchronized (c4265gD0.b) {
            c4265gD0.b();
        }
        return C0589Fq2.a;
    }
}
