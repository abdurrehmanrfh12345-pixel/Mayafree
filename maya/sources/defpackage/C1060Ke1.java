package defpackage;

import android.content.Context;

/* renamed from: Ke1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1060Ke1 {
    public final C1017Jt2 a;
    public final short[] b;
    public int c;
    public float d;

    public C1060Ke1(Context context) {
        C1017Jt2 c1017Jt2;
        try {
            c1017Jt2 = new C1017Jt2(C6711pz2.a.b(context));
        } catch (Throwable unused) {
            c1017Jt2 = null;
        }
        this.a = c1017Jt2;
        this.b = new short[1280];
    }

    public final void a(int i, byte[] bArr) {
        C7960uz2 c7960uz2;
        C1017Jt2 c1017Jt2 = this.a;
        if (c1017Jt2 == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= i) {
                return;
            }
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            short s = (short) ((bArr[i3] << 8) | (bArr[i2] & 255));
            short[] sArr = this.b;
            sArr[i4] = s;
            i2 += 2;
            if (i5 == 1280) {
                this.c = 0;
                try {
                    c7960uz2 = c1017Jt2.h(sArr);
                } catch (Throwable unused) {
                    c7960uz2 = null;
                }
                if (c7960uz2 != null) {
                    float max = Math.max(c7960uz2.a, c7960uz2.b);
                    if (max > this.d) {
                        this.d = max;
                    }
                }
            }
        }
    }
}
