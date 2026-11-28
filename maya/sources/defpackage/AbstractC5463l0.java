package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5463l0 extends AbstractC3708e0 implements InterfaceC6197nw0, Collection, PA0 {
    @Override // defpackage.J, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.J, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract AbstractC5463l0 e(int i, Object obj);

    public abstract AbstractC5463l0 f(Object obj);

    public AbstractC5463l0 h(Collection collection) {
        C7185rt1 i = i();
        i.addAll(collection);
        return i.f();
    }

    public abstract C7185rt1 i();

    @Override // defpackage.AbstractC3708e0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract AbstractC5463l0 j(C5212k0 c5212k0);

    public abstract AbstractC5463l0 k(int i);

    public abstract AbstractC5463l0 l(int i, Object obj);

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final List subList(int i, int i2) {
        return new C5947mw0(this, i, i2);
    }
}
