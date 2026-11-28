package defpackage;

import java.util.Arrays;

/* renamed from: hq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4671hq {
    public int[] a = new int[4];
    public int b;

    public final void a(int i) {
        int i2 = this.b;
        int[] iArr = this.a;
        if (i2 == iArr.length) {
            this.a = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        iArr2[i3] = i;
    }
}
