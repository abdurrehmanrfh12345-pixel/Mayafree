package defpackage;

import java.util.Arrays;

/* renamed from: uJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7792uJ2 {
    public static final R50 a = new R50("REMOVED_TASK", 2);
    public static final R50 b = new R50("CLOSED_EMPTY", 2);
    public static C1854Rv0 c;

    public static final void a(AbstractC5385kg2 abstractC5385kg2, C6635pg2 c6635pg2, String str) {
        C6885qg2.i.fine(c6635pg2.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + abstractC5385kg2.a);
    }

    public static final String b(long j) {
        String h;
        if (j <= -999500000) {
            h = AbstractC5894mj.h((j - 500000000) / 1000000000, " s ", new StringBuilder());
        } else if (j <= -999500) {
            h = AbstractC5894mj.h((j - 500000) / 1000000, " ms", new StringBuilder());
        } else if (j <= 0) {
            h = AbstractC5894mj.h((j - 500) / 1000, " µs", new StringBuilder());
        } else if (j < 999500) {
            h = AbstractC5894mj.h((j + 500) / 1000, " µs", new StringBuilder());
        } else if (j < 999500000) {
            h = AbstractC5894mj.h((j + 500000) / 1000000, " ms", new StringBuilder());
        } else {
            h = AbstractC5894mj.h((j + 500000000) / 1000000000, " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{h}, 1));
    }
}
