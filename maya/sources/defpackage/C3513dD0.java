package defpackage;

/* renamed from: dD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3513dD0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4265gD0 R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3513dD0(C4265gD0 c4265gD0, long j, CS cs) {
        super(2, cs);
        this.R = c4265gD0;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3513dD0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3513dD0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.a(this.S);
    }
}
