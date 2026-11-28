package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* loaded from: classes.dex */
public abstract class MK {
    public int N;
    public int O;
    public int P;
    public Object Q;

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, Hm0] */
    public MK(int i) {
        switch (i) {
            case 2:
                if (C0779Hm0.N == null) {
                    C0779Hm0.N = new Object();
                    return;
                }
                return;
            default:
                this.O = 100;
                this.P = Reader.READ_DONE;
                return;
        }
    }

    public abstract long A();

    public abstract boolean B(int i);

    public int a(int i) {
        if (i < this.P) {
            return ((ByteBuffer) this.Q).getShort(this.O + i);
        }
        return 0;
    }

    public void b() {
        if (((C7314sP0) this.Q).U != this.P) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract void c(int i);

    public abstract int d();

    public void e() {
        while (true) {
            int i = this.N;
            C7314sP0 c7314sP0 = (C7314sP0) this.Q;
            if (i >= c7314sP0.S || c7314sP0.P[i] >= 0) {
                return;
            } else {
                this.N = i + 1;
            }
        }
    }

    public abstract boolean f();

    public abstract void h(int i);

    public boolean hasNext() {
        return this.N < ((C7314sP0) this.Q).S;
    }

    public abstract int i(int i);

    public abstract boolean j();

    public abstract C2573Yt k();

    public abstract double l();

    public abstract int m();

    public abstract int n();

    public abstract long o();

    public abstract float p();

    public abstract int q();

    public abstract long r();

    public void remove() {
        b();
        if (this.O == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
        C7314sP0 c7314sP0 = (C7314sP0) this.Q;
        c7314sP0.c();
        c7314sP0.j(this.O);
        this.O = -1;
        this.P = c7314sP0.U;
    }

    public abstract int s();

    public abstract long t();

    public abstract int u();

    public abstract long v();

    public abstract String w();

    public abstract String x();

    public abstract int y();

    public abstract int z();
}
