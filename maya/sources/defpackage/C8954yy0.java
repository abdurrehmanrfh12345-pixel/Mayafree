package defpackage;

import java.util.NoSuchElementException;

/* renamed from: yy0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8954yy0 extends AbstractC7704ty0 {
    public final int N;
    public final int O;
    public boolean P;
    public int Q;

    public C8954yy0(int i, int i2, int i3) {
        this.N = i3;
        this.O = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.P = z;
        this.Q = z ? i : i2;
    }

    @Override // defpackage.AbstractC7704ty0
    public final int a() {
        int i = this.Q;
        if (i != this.O) {
            this.Q = this.N + i;
        } else {
            if (!this.P) {
                throw new NoSuchElementException();
            }
            this.P = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P;
    }
}
