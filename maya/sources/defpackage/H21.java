package defpackage;

/* loaded from: classes.dex */
public final class H21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H21(boolean z, CS cs) {
        super(2, cs);
        this.R = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((H21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new H21(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5744m71 c5744m71 = C2586Yw0.a;
        return C2586Yw0.o(1, this.R ? 600000L : 0L);
    }
}
