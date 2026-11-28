package defpackage;

import java.util.List;
import java.util.ListIterator;

/* renamed from: gK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4295gK2 extends RJ2 implements ListIterator {
    public final /* synthetic */ C5046jK2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4295gK2(C5046jK2 c5046jK2) {
        super(c5046jK2);
        this.R = c5046jK2;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C5046jK2 c5046jK2 = this.R;
        boolean isEmpty = c5046jK2.isEmpty();
        a();
        ((ListIterator) this.O).add(obj);
        c5046jK2.S.Q++;
        if (isEmpty) {
            c5046jK2.d();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.O).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.O).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.O).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.O).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.O).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4295gK2(C5046jK2 c5046jK2, int i) {
        super(c5046jK2, ((List) c5046jK2.O).listIterator(i));
        this.R = c5046jK2;
    }
}
