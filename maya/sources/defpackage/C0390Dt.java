package defpackage;

import java.util.List;

/* renamed from: Dt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0390Dt extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1221Lt R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0390Dt(C1221Lt c1221Lt, CS cs) {
        super(2, cs);
        this.R = c1221Lt;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0390Dt) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0390Dt(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List list;
        LX2.c(obj);
        C1221Lt c1221Lt = this.R;
        synchronized (c1221Lt.b) {
            c1221Lt.d();
            list = (List) c1221Lt.e.getValue();
        }
        return list;
    }
}
