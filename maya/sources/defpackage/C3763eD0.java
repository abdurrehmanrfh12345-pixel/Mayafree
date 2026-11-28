package defpackage;

import java.util.Map;

/* renamed from: eD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3763eD0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4265gD0 R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3763eD0(C4265gD0 c4265gD0, long j, CS cs) {
        super(2, cs);
        this.R = c4265gD0;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3763eD0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3763eD0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        LX2.c(obj);
        C4265gD0 c4265gD0 = this.R;
        Object obj3 = c4265gD0.b;
        long j = this.S;
        synchronized (obj3) {
            c4265gD0.b();
            obj2 = (Map) ((Map) c4265gD0.g.getValue()).get(new Long(j));
            if (obj2 == null) {
                obj2 = I30.N;
            }
        }
        return obj2;
    }
}
