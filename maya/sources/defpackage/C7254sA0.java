package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: sA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7254sA0 extends AbstractC8504xA0 implements Iterable {
    public final ArrayList N;

    public C7254sA0() {
        this.N = new ArrayList();
    }

    @Override // defpackage.AbstractC8504xA0
    public final AbstractC8504xA0 d() {
        ArrayList arrayList = this.N;
        if (arrayList.isEmpty()) {
            return new C7254sA0();
        }
        C7254sA0 c7254sA0 = new C7254sA0(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c7254sA0.m(((AbstractC8504xA0) it.next()).d());
        }
        return c7254sA0;
    }

    @Override // defpackage.AbstractC8504xA0
    public final boolean e() {
        ArrayList arrayList = this.N;
        if (arrayList.size() == 1) {
            return ((AbstractC8504xA0) arrayList.get(0)).e();
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof C7254sA0) && ((C7254sA0) obj).N.equals(this.N));
    }

    @Override // defpackage.AbstractC8504xA0
    public final double f() {
        ArrayList arrayList = this.N;
        if (arrayList.size() == 1) {
            return ((AbstractC8504xA0) arrayList.get(0)).f();
        }
        throw new IllegalStateException();
    }

    public final int hashCode() {
        return this.N.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.N.iterator();
    }

    @Override // defpackage.AbstractC8504xA0
    public final long j() {
        ArrayList arrayList = this.N;
        if (arrayList.size() == 1) {
            return ((AbstractC8504xA0) arrayList.get(0)).j();
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.AbstractC8504xA0
    public final Number k() {
        ArrayList arrayList = this.N;
        if (arrayList.size() == 1) {
            return ((AbstractC8504xA0) arrayList.get(0)).k();
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.AbstractC8504xA0
    public final String l() {
        ArrayList arrayList = this.N;
        if (arrayList.size() == 1) {
            return ((AbstractC8504xA0) arrayList.get(0)).l();
        }
        throw new IllegalStateException();
    }

    public final void m(AbstractC8504xA0 abstractC8504xA0) {
        if (abstractC8504xA0 == null) {
            abstractC8504xA0 = C9004zA0.N;
        }
        this.N.add(abstractC8504xA0);
    }

    public final void n(String str) {
        this.N.add(str == null ? C9004zA0.N : new CA0(str));
    }

    public final AbstractC8504xA0 o(int i) {
        return (AbstractC8504xA0) this.N.get(i);
    }

    public C7254sA0(int i) {
        this.N = new ArrayList(i);
    }
}
