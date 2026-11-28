package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* renamed from: bD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3012bD0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4265gD0 R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3012bD0(C4265gD0 c4265gD0, long j, CS cs) {
        super(2, cs);
        this.R = c4265gD0;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3012bD0 c3012bD0 = (C3012bD0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3012bD0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3012bD0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C4265gD0 c4265gD0 = this.R;
        Object obj2 = c4265gD0.b;
        long j = this.S;
        synchronized (obj2) {
            try {
                c4265gD0.b();
                Iterable iterable = (Iterable) c4265gD0.e.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((SC0) obj3).b != j) {
                        arrayList.add(obj3);
                    }
                }
                c4265gD0.c(arrayList, CP0.i(new Long(j), (Map) c4265gD0.g.getValue()));
            } catch (Throwable th) {
                throw th;
            }
        }
        return C0589Fq2.a;
    }
}
