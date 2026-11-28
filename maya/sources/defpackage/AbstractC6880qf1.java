package defpackage;

import androidx.compose.foundation.layout.a;

/* renamed from: qf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6880qf1 {
    public static final /* synthetic */ int a = 0;

    static {
        a.b(12, 0.0f, 2);
    }

    public static BV a(long j, long j2, long j3, long j4, long j5, long j6, TO to, int i) {
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        if ((i & 1) != 0) {
            float f = AbstractC8879yf1.a;
            j7 = AbstractC4798iL.d(32, to);
        } else {
            j7 = j;
        }
        long j12 = (i & 2) != 0 ? ZK.g : j2;
        if ((i & 4) != 0) {
            float f2 = AbstractC8879yf1.a;
            j8 = AbstractC4798iL.d(15, to);
        } else {
            j8 = j3;
        }
        if ((i & 8) != 0) {
            float f3 = AbstractC8879yf1.a;
            j9 = AbstractC4798iL.d(19, to);
        } else {
            j9 = j4;
        }
        if ((i & 16) != 0) {
            float f4 = AbstractC8879yf1.a;
            j10 = AbstractC4798iL.d(15, to);
        } else {
            j10 = j5;
        }
        if ((i & 32) != 0) {
            float f5 = AbstractC8879yf1.a;
            j11 = AbstractC4798iL.d(19, to);
        } else {
            j11 = j6;
        }
        return new BV(j8, j9, j10, j11, j7, j12, j10, j11);
    }
}
