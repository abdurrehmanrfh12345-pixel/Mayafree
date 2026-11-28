package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: bT0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3076bT0 extends AbstractC3708e0 {
    public final /* synthetic */ int N = 0;
    public final Object O;

    public C3076bT0(List list) {
        this.O = list;
    }

    @Override // defpackage.J, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.N) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // defpackage.J
    public final int d() {
        switch (this.N) {
            case 0:
                return ((C3577dT0) this.O).a.groupCount() + 1;
            default:
                return ((List) this.O).size();
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        switch (this.N) {
            case 0:
                String group = ((C3577dT0) this.O).a.group(i);
                return group == null ? "" : group;
            default:
                return ((List) this.O).get(SK.A(i, this));
        }
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.N) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.AbstractC3708e0, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.N) {
            case 1:
                return new WK1(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.N) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public ListIterator listIterator() {
        switch (this.N) {
            case 1:
                return new WK1(this, 0);
            default:
                return super.listIterator();
        }
    }

    public C3076bT0(C3577dT0 c3577dT0) {
        this.O = c3577dT0;
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.N) {
            case 1:
                return new WK1(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
