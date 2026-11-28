package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: lK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5544lK extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5544lK(C6544pK c6544pK, String str, CS cs) {
        super(2, cs);
        this.R = c6544pK;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5544lK c5544lK = (C5544lK) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5544lK.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5544lK(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C6544pK c6544pK = this.R;
        List k = c6544pK.e.k();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : k) {
            if (TX2.b(((FI) obj2).j, this.S)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c6544pK.e.r(FI.a((FI) it.next(), null, null, null, 0L, null, null, "", "", null, null, 6655));
        }
        return C0589Fq2.a;
    }
}
