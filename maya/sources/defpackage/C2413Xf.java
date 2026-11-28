package defpackage;

/* renamed from: Xf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2413Xf extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2876ag R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2413Xf(C2876ag c2876ag, CS cs) {
        super(2, cs);
        this.R = c2876ag;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2413Xf) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2413Xf(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return new Integer(C2876ag.a(this.R).size());
    }
}
