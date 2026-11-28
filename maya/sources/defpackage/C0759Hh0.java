package defpackage;

import java.util.Arrays;

/* renamed from: Hh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0759Hh0 {
    public int a;
    public long[] b;

    public void a(long j) {
        if (b(j)) {
            return;
        }
        int i = this.a;
        long[] jArr = this.b;
        if (i >= jArr.length) {
            this.b = Arrays.copyOf(jArr, Math.max(i + 1, jArr.length * 2));
        }
        this.b[i] = j;
        if (i >= this.a) {
            this.a = i + 1;
        }
    }

    public boolean b(long j) {
        int i = this.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.b[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public void c(long j) {
        int i = this.a;
        long[] jArr = this.b;
        if (i == jArr.length) {
            this.b = Arrays.copyOf(jArr, i * 2);
        }
        int i2 = this.a;
        this.a = i2 + 1;
        this.b[i2] = j;
        while (i2 > 0) {
            int i3 = (i2 - 1) >>> 1;
            long[] jArr2 = this.b;
            long j2 = jArr2[i3];
            long j3 = jArr2[i2];
            if (j2 <= j3) {
                return;
            }
            jArr2[i3] = j3;
            jArr2[i2] = j2;
            i2 = i3;
        }
    }

    public void d(int i) {
        int i2 = this.a;
        if (i < i2) {
            int i3 = i2 - 1;
            while (i < i3) {
                long[] jArr = this.b;
                int i4 = i + 1;
                jArr[i] = jArr[i4];
                i = i4;
            }
            this.a--;
        }
    }
}
