package defpackage;

import java.util.LinkedHashSet;
import java.util.Objects;

/* renamed from: ve2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC8126ve2 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C8626xe2 O;
    public final /* synthetic */ C8626xe2 P;

    public /* synthetic */ RunnableC8126ve2(C8626xe2 c8626xe2, C8626xe2 c8626xe22, int i) {
        this.N = i;
        this.O = c8626xe2;
        this.P = c8626xe22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C8626xe2 c8626xe2 = this.O;
                C8626xe2 c8626xe22 = this.P;
                C4911in1 c4911in1 = c8626xe2.b;
                synchronized (c4911in1.b) {
                    ((LinkedHashSet) c4911in1.c).remove(c8626xe2);
                    ((LinkedHashSet) c4911in1.d).remove(c8626xe2);
                }
                c8626xe2.g(c8626xe22);
                Objects.requireNonNull(c8626xe2.f);
                c8626xe2.f.c(c8626xe22);
                return;
            default:
                C8626xe2 c8626xe23 = this.O;
                Objects.requireNonNull(c8626xe23.f);
                c8626xe23.f.g(this.P);
                return;
        }
    }
}
