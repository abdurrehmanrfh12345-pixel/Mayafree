package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class SF0 extends AbstractC5963n0 implements TF0, RandomAccess {
    public final ArrayList O;

    static {
        new SF0(10).N = false;
    }

    public SF0(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        d();
        this.O.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.AbstractC5963n0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.O.size(), collection);
    }

    @Override // defpackage.TF0
    public final void c(C2573Yt c2573Yt) {
        d();
        this.O.add(c2573Yt);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.AbstractC5963n0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.O.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        String str;
        ArrayList arrayList = this.O;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof C2573Yt) {
            C2573Yt c2573Yt = (C2573Yt) obj;
            c2573Yt.getClass();
            Charset charset = AbstractC1866Ry0.a;
            if (c2573Yt.size() == 0) {
                str = "";
            } else {
                str = new String(c2573Yt.O, c2573Yt.h(), c2573Yt.size(), charset);
            }
            int h = c2573Yt.h();
            if (AbstractC0701Gs2.a.f(c2573Yt.O, h, c2573Yt.size() + h) == 0) {
                arrayList.set(i, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, AbstractC1866Ry0.a);
            C0493Es2 c0493Es2 = AbstractC0701Gs2.a;
            if (AbstractC0701Gs2.a.f(bArr, 0, bArr.length) == 0) {
                arrayList.set(i, str);
            }
        }
        return str;
    }

    @Override // defpackage.TF0
    public final Object getRaw(int i) {
        return this.O.get(i);
    }

    @Override // defpackage.TF0
    public final List getUnderlyingElements() {
        return Collections.unmodifiableList(this.O);
    }

    @Override // defpackage.TF0
    public final TF0 getUnmodifiableView() {
        return this.N ? new C6679pr2(this) : this;
    }

    @Override // defpackage.InterfaceC1762Qy0
    public final InterfaceC1762Qy0 mutableCopyWithCapacity(int i) {
        ArrayList arrayList = this.O;
        if (i < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new SF0(arrayList2);
    }

    @Override // defpackage.AbstractC5963n0, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        Object remove = this.O.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof C2573Yt)) {
            return new String((byte[]) remove, AbstractC1866Ry0.a);
        }
        C2573Yt c2573Yt = (C2573Yt) remove;
        c2573Yt.getClass();
        Charset charset = AbstractC1866Ry0.a;
        if (c2573Yt.size() == 0) {
            return "";
        }
        return new String(c2573Yt.O, c2573Yt.h(), c2573Yt.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        Object obj2 = this.O.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof C2573Yt)) {
            return new String((byte[]) obj2, AbstractC1866Ry0.a);
        }
        C2573Yt c2573Yt = (C2573Yt) obj2;
        c2573Yt.getClass();
        Charset charset = AbstractC1866Ry0.a;
        if (c2573Yt.size() == 0) {
            return "";
        }
        return new String(c2573Yt.O, c2573Yt.h(), c2573Yt.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.O.size();
    }

    public SF0(ArrayList arrayList) {
        this.O = arrayList;
    }

    @Override // defpackage.AbstractC5963n0, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        if (collection instanceof TF0) {
            collection = ((TF0) collection).getUnderlyingElements();
        }
        boolean addAll = this.O.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
