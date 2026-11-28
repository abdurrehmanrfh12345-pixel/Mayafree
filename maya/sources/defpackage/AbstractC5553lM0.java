package defpackage;

import java.util.Iterator;

/* renamed from: lM0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC5553lM0 implements Iterable, PA0 {
    public final long N;
    public final long O;
    public final long P;

    public AbstractC5553lM0(long j, long j2) {
        this.N = j;
        if (j < j2) {
            long j3 = j2 % 1;
            long j4 = j % 1;
            long j5 = ((j3 < 0 ? j3 + 1 : j3) - (j4 < 0 ? j4 + 1 : j4)) % 1;
            j2 -= j5 < 0 ? j5 + 1 : j5;
        }
        this.O = j2;
        this.P = 1L;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C5803mM0(this.N, this.O, this.P);
    }
}
