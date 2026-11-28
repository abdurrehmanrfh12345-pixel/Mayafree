package defpackage;

/* renamed from: Vr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2256Vr2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2360Wr2 R;
    public final /* synthetic */ C0801Hr2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2256Vr2(C2360Wr2 c2360Wr2, C0801Hr2 c0801Hr2, CS cs) {
        super(2, cs);
        this.R = c2360Wr2;
        this.S = c0801Hr2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2256Vr2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2256Vr2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.p(this.S);
    }
}
