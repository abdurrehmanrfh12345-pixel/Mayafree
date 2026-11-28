package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;

/* renamed from: x0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC8462x0 {
    public AbstractC8712y0[] N;
    public int O;
    public int P;
    public C1880Sb2 Q;

    public final AbstractC8712y0 c() {
        AbstractC8712y0 abstractC8712y0;
        C1880Sb2 c1880Sb2;
        synchronized (this) {
            try {
                AbstractC8712y0[] abstractC8712y0Arr = this.N;
                if (abstractC8712y0Arr == null) {
                    abstractC8712y0Arr = e();
                    this.N = abstractC8712y0Arr;
                } else if (this.O >= abstractC8712y0Arr.length) {
                    Object[] copyOf = Arrays.copyOf(abstractC8712y0Arr, abstractC8712y0Arr.length * 2);
                    this.N = (AbstractC8712y0[]) copyOf;
                    abstractC8712y0Arr = (AbstractC8712y0[]) copyOf;
                }
                int i = this.P;
                do {
                    abstractC8712y0 = abstractC8712y0Arr[i];
                    if (abstractC8712y0 == null) {
                        abstractC8712y0 = d();
                        abstractC8712y0Arr[i] = abstractC8712y0;
                    }
                    i++;
                    if (i >= abstractC8712y0Arr.length) {
                        i = 0;
                    }
                } while (!abstractC8712y0.a(this));
                this.P = i;
                this.O++;
                c1880Sb2 = this.Q;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c1880Sb2 != null) {
            c1880Sb2.x(1);
        }
        return abstractC8712y0;
    }

    public abstract AbstractC8712y0 d();

    public abstract AbstractC8712y0[] e();

    public final void f(AbstractC8712y0 abstractC8712y0) {
        C1880Sb2 c1880Sb2;
        int i;
        CS[] b;
        synchronized (this) {
            try {
                int i2 = this.O - 1;
                this.O = i2;
                c1880Sb2 = this.Q;
                if (i2 == 0) {
                    this.P = 0;
                }
                b = abstractC8712y0.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (CS cs : b) {
            if (cs != null) {
                cs.k(C0589Fq2.a);
            }
        }
        if (c1880Sb2 != null) {
            c1880Sb2.x(-1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [xY1, Sb2] */
    public final C1880Sb2 g() {
        C1880Sb2 c1880Sb2;
        synchronized (this) {
            C1880Sb2 c1880Sb22 = this.Q;
            c1880Sb2 = c1880Sb22;
            if (c1880Sb22 == null) {
                int i = this.O;
                ?? c8601xY1 = new C8601xY1(1, Reader.READ_DONE, 2);
                c8601xY1.o(Integer.valueOf(i));
                this.Q = c8601xY1;
                c1880Sb2 = c8601xY1;
            }
        }
        return c1880Sb2;
    }
}
