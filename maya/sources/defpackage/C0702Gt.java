package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Gt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0702Gt extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1221Lt R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0702Gt(C1221Lt c1221Lt, long j, CS cs) {
        super(2, cs);
        this.R = c1221Lt;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0702Gt) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0702Gt(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        long longValue;
        boolean z;
        Boolean valueOf;
        LX2.c(obj);
        C1221Lt c1221Lt = this.R;
        Object obj2 = c1221Lt.b;
        long j = this.S;
        synchronized (obj2) {
            try {
                c1221Lt.d();
                Iterable iterable = (Iterable) c1221Lt.e.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((C8683xt) obj3).a != j) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.size() == ((List) c1221Lt.e.getValue()).size()) {
                    z = false;
                } else {
                    if (((Number) c1221Lt.g.getValue()).longValue() == j) {
                        C8683xt c8683xt = (C8683xt) SK.T(arrayList);
                        longValue = c8683xt != null ? c8683xt.a : 0L;
                    } else {
                        longValue = ((Number) c1221Lt.g.getValue()).longValue();
                    }
                    c1221Lt.e(arrayList, longValue);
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
