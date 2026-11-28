package defpackage;

import java.util.Iterator;

/* renamed from: iI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4789iI2 implements Iterator {
    public final /* synthetic */ int N;

    public abstract byte a();

    @Override // java.util.Iterator
    public /* synthetic */ Object next() {
        return Byte.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
