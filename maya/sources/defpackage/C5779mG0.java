package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: mG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5779mG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6029nG0 R;
    public final /* synthetic */ VF0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5779mG0(C6029nG0 c6029nG0, VF0 vf0, CS cs) {
        super(2, cs);
        this.R = c6029nG0;
        this.S = vf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5779mG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5779mG0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        VF0 vf0;
        ArrayList arrayList;
        Boolean valueOf;
        LX2.c(obj);
        C6029nG0 c6029nG0 = this.R;
        Object obj2 = c6029nG0.b;
        VF0 vf02 = this.S;
        synchronized (obj2) {
            try {
                c6029nG0.e();
                Iterable iterable = (Iterable) c6029nG0.e.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((VF0) it.next()).a == vf02.a) {
                            Iterable<VF0> iterable2 = (Iterable) c6029nG0.e.getValue();
                            ArrayList arrayList2 = new ArrayList(UK.t(iterable2, 10));
                            for (VF0 vf03 : iterable2) {
                                if (vf03.a == vf02.a) {
                                    vf0 = vf02;
                                    vf03 = VF0.a(vf02, 0L, 0L, null, null, null, null, null, null, null, null, null, null, 0L, System.currentTimeMillis(), 0L, 0L, 0, 122879);
                                    arrayList = arrayList2;
                                } else {
                                    vf0 = vf02;
                                    arrayList = arrayList2;
                                }
                                arrayList.add(vf03);
                                arrayList2 = arrayList;
                                vf02 = vf0;
                            }
                            c6029nG0.f(arrayList2, (List) c6029nG0.g.getValue());
                            z = true;
                            valueOf = Boolean.valueOf(z);
                        }
                    }
                }
                z = false;
                valueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return valueOf;
    }
}
