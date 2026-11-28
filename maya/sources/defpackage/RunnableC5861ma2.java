package defpackage;

import java.util.Set;

/* renamed from: ma2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC5861ma2 implements Runnable {
    public final PC1 N;
    public final C92 O;
    public final boolean P;
    public final int Q;

    public RunnableC5861ma2(PC1 pc1, C92 c92, boolean z, int i) {
        this.N = pc1;
        this.O = c92;
        this.P = z;
        this.Q = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RunnableC7776uF2 b;
        if (this.P) {
            PC1 pc1 = this.N;
            C92 c92 = this.O;
            int i = this.Q;
            pc1.getClass();
            String str = c92.a.a;
            synchronized (pc1.k) {
                b = pc1.b(str);
            }
            PC1.d(b, i);
        } else {
            PC1 pc12 = this.N;
            C92 c922 = this.O;
            int i2 = this.Q;
            pc12.getClass();
            String str2 = c922.a.a;
            synchronized (pc12.k) {
                try {
                    if (pc12.f.get(str2) != null) {
                        C7363sb1.m().getClass();
                    } else {
                        Set set = (Set) pc12.h.get(str2);
                        if (set != null && set.contains(c922)) {
                            PC1.d(pc12.b(str2), i2);
                        }
                    }
                } finally {
                }
            }
        }
        C7363sb1 m = C7363sb1.m();
        C7363sb1.t("StopWorkRunnable");
        String str3 = this.O.a.a;
        m.getClass();
    }
}
