package defpackage;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class UI0 implements Iterator, PA0 {
    public String N;
    public boolean O;
    public final /* synthetic */ C6390oi P;

    public UI0(C6390oi c6390oi) {
        this.P = c6390oi;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.N == null && !this.O) {
            String readLine = ((BufferedReader) this.P.b).readLine();
            this.N = readLine;
            if (readLine == null) {
                this.O = true;
            }
        }
        return this.N != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.N;
        this.N = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
