package defpackage;

/* renamed from: Wf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2309Wf extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2876ag R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2309Wf(C2876ag c2876ag, CS cs) {
        super(2, cs);
        this.R = c2876ag;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2309Wf) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2309Wf(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        LX2.c(obj);
        C2876ag c2876ag = this.R;
        synchronized (c2876ag.c) {
            c2876ag.d();
            if (c2876ag.e != null) {
                z = System.currentTimeMillis() - c2876ag.g >= 86400000;
            }
        }
        if (z) {
            C2876ag.a(this.R);
        }
        return Boolean.valueOf(z);
    }
}
