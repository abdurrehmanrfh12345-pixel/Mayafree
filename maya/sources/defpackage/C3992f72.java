package defpackage;

/* renamed from: f72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3992f72 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3354ca0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3992f72(C3354ca0 c3354ca0, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, CS cs) {
        super(2, cs);
        this.R = c3354ca0;
        this.S = str;
        this.T = str2;
        this.U = i;
        this.V = z;
        this.W = z2;
        this.X = z3;
        this.Y = z4;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3992f72) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3992f72(this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.h(this.S, this.T, this.U, this.V, this.W, this.X, this.Y);
    }
}
