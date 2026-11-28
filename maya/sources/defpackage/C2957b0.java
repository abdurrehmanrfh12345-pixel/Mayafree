package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: b0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C2957b0 implements Iterator, PA0 {
    public final /* synthetic */ int N;
    public int O;
    public final Object P;

    public /* synthetic */ C2957b0(Object obj, int i) {
        this.N = i;
        this.P = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.N) {
            case 0:
                return this.O < ((AbstractC3708e0) this.P).d();
            case 1:
                return this.O < ((Object[]) this.P).length;
            default:
                return this.O < ((C8494x72) this.P).g();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.N) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.O;
                this.O = i + 1;
                return ((AbstractC3708e0) this.P).get(i);
            case 1:
                try {
                    Object[] objArr = (Object[]) this.P;
                    int i2 = this.O;
                    this.O = i2 + 1;
                    return objArr[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.O--;
                    throw new NoSuchElementException(e.getMessage());
                }
            default:
                int i3 = this.O;
                this.O = i3 + 1;
                return ((C8494x72) this.P).h(i3);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
