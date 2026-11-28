package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: qP0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6815qP0 extends MK implements Iterator, PA0 {
    public final /* synthetic */ int R;

    public C6815qP0(C7314sP0 c7314sP0, int i) {
        this.R = i;
        this.Q = c7314sP0;
        this.O = -1;
        this.P = c7314sP0.U;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                b();
                int i = this.N;
                C7314sP0 c7314sP0 = (C7314sP0) this.Q;
                if (i >= c7314sP0.S) {
                    throw new NoSuchElementException();
                }
                this.N = i + 1;
                this.O = i;
                C7064rP0 c7064rP0 = new C7064rP0(c7314sP0, i);
                e();
                return c7064rP0;
            case 1:
                b();
                int i2 = this.N;
                C7314sP0 c7314sP02 = (C7314sP0) this.Q;
                if (i2 >= c7314sP02.S) {
                    throw new NoSuchElementException();
                }
                this.N = i2 + 1;
                this.O = i2;
                Object obj = c7314sP02.N[i2];
                e();
                return obj;
            default:
                b();
                int i3 = this.N;
                C7314sP0 c7314sP03 = (C7314sP0) this.Q;
                if (i3 >= c7314sP03.S) {
                    throw new NoSuchElementException();
                }
                this.N = i3 + 1;
                this.O = i3;
                Object obj2 = c7314sP03.O[i3];
                e();
                return obj2;
        }
    }
}
