package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: xp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8668xp0 extends AbstractC5385kg2 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8668xp0(String str, int i, Object obj) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.AbstractC5385kg2
    public final long a() {
        switch (this.e) {
            case 0:
                C0063Ap0 c0063Ap0 = (C0063Ap0) this.f;
                c0063Ap0.getClass();
                try {
                    c0063Ap0.l0.w(2, 0, false);
                    return -1L;
                } catch (IOException e) {
                    c0063Ap0.c(2, 2, e);
                    return -1L;
                }
            case 1:
                U00 u00 = (U00) this.f;
                long nanoTime = System.nanoTime();
                Iterator it = ((ConcurrentLinkedQueue) u00.e).iterator();
                int i = 0;
                long j = Long.MIN_VALUE;
                WE1 we1 = null;
                int i2 = 0;
                while (it.hasNext()) {
                    WE1 we12 = (WE1) it.next();
                    synchronized (we12) {
                        if (u00.b(we12, nanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = nanoTime - we12.q;
                            if (j2 > j) {
                                we1 = we12;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = u00.b;
                if (j < j3 && i <= u00.a) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                synchronized (we1) {
                    if (!we1.p.isEmpty()) {
                        return 0L;
                    }
                    if (we1.q + j != nanoTime) {
                        return 0L;
                    }
                    we1.j = true;
                    ((ConcurrentLinkedQueue) u00.e).remove(we1);
                    AbstractC1013Js2.e(we1.d);
                    if (!((ConcurrentLinkedQueue) u00.e).isEmpty()) {
                        return 0L;
                    }
                    ((C6635pg2) u00.c).a();
                    return 0L;
                }
            default:
                ((InterfaceC0439Ef0) this.f).a();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8668xp0(U00 u00, String str) {
        super(str, true);
        this.e = 1;
        this.f = u00;
    }
}
