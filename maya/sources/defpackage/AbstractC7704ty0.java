package defpackage;

import java.util.Iterator;

/* renamed from: ty0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC7704ty0 implements Iterator, PA0 {
    public abstract int a();

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
