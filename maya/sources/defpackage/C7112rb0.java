package defpackage;

import java.io.IOException;

/* renamed from: rb0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7112rb0 extends AbstractC8124ve0 {
    public final long O;
    public final boolean P;
    public long Q;

    public C7112rb0(InterfaceC6994r72 interfaceC6994r72, long j, boolean z) {
        super(interfaceC6994r72);
        this.O = j;
        this.P = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [Ss, java.lang.Object] */
    @Override // defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        long j2 = this.Q;
        long j3 = this.O;
        if (j2 > j3) {
            j = 0;
        } else if (this.P) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1L;
            }
            j = Math.min(j, j4);
        }
        long X = this.N.X(c1945Ss, j);
        if (X != -1) {
            this.Q += X;
        }
        long j5 = this.Q;
        if ((j5 >= j3 || X != -1) && j5 <= j3) {
            return X;
        }
        if (X > 0 && j5 > j3) {
            long j6 = c1945Ss.O - (j5 - j3);
            ?? obj = new Object();
            obj.T(c1945Ss);
            c1945Ss.j(obj, j6);
            obj.c();
        }
        StringBuilder f = AbstractC8232w42.f(j3, "expected ", " bytes but got ");
        f.append(this.Q);
        throw new IOException(f.toString());
    }
}
