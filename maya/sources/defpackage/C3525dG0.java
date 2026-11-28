package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: dG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3525dG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6029nG0 R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3525dG0(C6029nG0 c6029nG0, long j, CS cs) {
        super(2, cs);
        this.R = c6029nG0;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3525dG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3525dG0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        Boolean valueOf;
        LX2.c(obj);
        C6029nG0 c6029nG0 = this.R;
        Object obj2 = c6029nG0.b;
        long j = this.S;
        synchronized (obj2) {
            try {
                c6029nG0.e();
                Iterable iterable = (Iterable) c6029nG0.e.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((VF0) obj3).a != j) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.size() == ((List) c6029nG0.e.getValue()).size()) {
                    z = false;
                } else {
                    c6029nG0.f(arrayList, (List) c6029nG0.g.getValue());
                    z = true;
                }
                valueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return valueOf;
    }
}
