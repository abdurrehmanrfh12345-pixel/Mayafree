package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* renamed from: yp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8918yp0 extends AbstractC5385kg2 {
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8918yp0(String str, Object obj, long j, int i) {
        super(str, true);
        this.e = i;
        this.g = obj;
        this.f = j;
    }

    @Override // defpackage.AbstractC5385kg2
    public final long a() {
        C0063Ap0 c0063Ap0;
        boolean z;
        switch (this.e) {
            case 0:
                synchronized (((C0063Ap0) this.g)) {
                    c0063Ap0 = (C0063Ap0) this.g;
                    long j = c0063Ap0.a0;
                    long j2 = c0063Ap0.Z;
                    if (j < j2) {
                        z = true;
                    } else {
                        c0063Ap0.Z = j2 + 1;
                        z = false;
                    }
                }
                if (z) {
                    c0063Ap0.c(2, 2, null);
                    return -1L;
                }
                try {
                    c0063Ap0.l0.w(1, 0, false);
                } catch (IOException e) {
                    c0063Ap0.c(2, 2, e);
                }
                return this.f;
            default:
                C3271cF1 c3271cF1 = (C3271cF1) this.g;
                synchronized (c3271cF1) {
                    try {
                        if (!c3271cF1.t) {
                            GB2 gb2 = c3271cF1.j;
                            if (gb2 != null) {
                                int i = c3271cF1.v ? c3271cF1.u : -1;
                                c3271cF1.u++;
                                c3271cF1.v = true;
                                if (i != -1) {
                                    StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                                    sb.append(c3271cF1.c);
                                    sb.append("ms (after ");
                                    c3271cF1.d(new SocketTimeoutException(AbstractC5894mj.m(sb, i - 1, " successful ping/pongs)")), null);
                                } else {
                                    try {
                                        gb2.c(9, C2677Zt.Q);
                                    } catch (IOException e2) {
                                        c3271cF1.d(e2, null);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return this.f;
        }
    }
}
