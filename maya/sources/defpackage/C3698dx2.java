package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: dx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3698dx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3698dx2(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3698dx2 c3698dx2 = (C3698dx2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3698dx2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3698dx2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0979Jk0 c0979Jk0 = C0979Jk0.a;
        M92 m92 = C0979Jk0.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) m92.getValue());
        Iterator it = I72.k.iterator();
        while (it.hasNext()) {
            O72 o72 = (O72) it.next();
            AbstractC0459Ek0 abstractC0459Ek0 = (AbstractC0459Ek0) linkedHashMap.get(o72.a());
            if (!(abstractC0459Ek0 instanceof C0043Ak0) && !(abstractC0459Ek0 instanceof C0147Bk0)) {
                linkedHashMap.put(o72.a(), C0979Jk0.h(this.R, o72.a()));
            }
        }
        m92.j(null, linkedHashMap);
        return C0589Fq2.a;
    }
}
