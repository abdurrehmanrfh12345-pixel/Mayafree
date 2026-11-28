package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: l30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5477l30 extends AbstractC9062zO2 {
    public final /* synthetic */ AbstractC9062zO2 b;
    public final /* synthetic */ ThreadPoolExecutor c;

    public C5477l30(AbstractC9062zO2 abstractC9062zO2, ThreadPoolExecutor threadPoolExecutor) {
        this.b = abstractC9062zO2;
        this.c = threadPoolExecutor;
    }

    @Override // defpackage.AbstractC9062zO2
    public final void d(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.c;
        try {
            this.b.d(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.AbstractC9062zO2
    public final void e(C1476Oe2 c1476Oe2) {
        ThreadPoolExecutor threadPoolExecutor = this.c;
        try {
            this.b.e(c1476Oe2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
