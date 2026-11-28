package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class AA0 extends AbstractC8504xA0 {
    public final C4038fJ0 N = new C4038fJ0();

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof AA0) && ((AA0) obj).N.equals(this.N));
    }

    public final int hashCode() {
        return this.N.hashCode();
    }

    public final void m(String str, AbstractC8504xA0 abstractC8504xA0) {
        if (abstractC8504xA0 == null) {
            abstractC8504xA0 = C9004zA0.N;
        }
        this.N.put(str, abstractC8504xA0);
    }

    public final void n(String str, Long l) {
        m(str, new CA0(l));
    }

    public final void o(String str, String str2) {
        m(str, str2 == null ? C9004zA0.N : new CA0(str2));
    }

    @Override // defpackage.AbstractC8504xA0
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final AA0 d() {
        AA0 aa0 = new AA0();
        Iterator it = ((C3537dJ0) this.N.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aa0.m((String) entry.getKey(), ((AbstractC8504xA0) entry.getValue()).d());
        }
        return aa0;
    }

    public final AbstractC8504xA0 q(String str) {
        return (AbstractC8504xA0) this.N.get(str);
    }
}
