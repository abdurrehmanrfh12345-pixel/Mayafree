package defpackage;

/* renamed from: bE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3015bE extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4007fB1 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ C6633pg0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3015bE(C4007fB1 c4007fB1, int i, C6633pg0 c6633pg0, CS cs) {
        super(2, cs);
        this.R = c4007fB1;
        this.S = i;
        this.T = c6633pg0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3015bE) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3015bE(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return new XB((C3606da1) C5520lE.v.getValue(), 3, 25000L).a(this.R, this.S, this.T.c.size() - 1, C7294sK0.r0);
    }
}
