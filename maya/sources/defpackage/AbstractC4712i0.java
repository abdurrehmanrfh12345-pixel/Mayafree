package defpackage;

import java.util.AbstractList;
import java.util.List;

/* renamed from: i0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC4712i0 extends AbstractList implements List, RA0 {
    public abstract int d();

    public abstract Object e(int i);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return e(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return d();
    }
}
