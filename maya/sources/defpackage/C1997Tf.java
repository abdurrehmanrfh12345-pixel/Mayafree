package defpackage;

import java.util.List;

/* renamed from: Tf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1997Tf extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2876ag R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1997Tf(C2876ag c2876ag, CS cs) {
        super(2, cs);
        this.R = c2876ag;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1997Tf) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1997Tf(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List list;
        LX2.c(obj);
        C2876ag c2876ag = this.R;
        synchronized (c2876ag.c) {
            c2876ag.d();
            list = System.currentTimeMillis() - c2876ag.g >= 86400000 ? null : c2876ag.e;
        }
        return list == null ? C2876ag.a(this.R) : list;
    }
}
