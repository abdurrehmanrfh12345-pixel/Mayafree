package defpackage;

/* renamed from: Yh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2525Yh implements InterfaceC2421Xh, InterfaceC2629Zh {
    public final float N;
    public final boolean O;
    public final InterfaceC0959Jf0 P;
    public final float Q;

    public C2525Yh(float f, boolean z, InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.N = f;
        this.O = z;
        this.P = interfaceC0959Jf0;
        this.Q = f;
    }

    @Override // defpackage.InterfaceC2421Xh, defpackage.InterfaceC2629Zh
    public final float b() {
        return this.Q;
    }

    @Override // defpackage.InterfaceC2629Zh
    public final void d(PW pw, int i, int[] iArr, int[] iArr2) {
        i(pw, i, iArr, HD0.N, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2525Yh)) {
            return false;
        }
        C2525Yh c2525Yh = (C2525Yh) obj;
        return LZ.a(this.N, c2525Yh.N) && this.O == c2525Yh.O && TX2.b(this.P, c2525Yh.P);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(Float.hashCode(this.N) * 31, 31, this.O);
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.P;
        return h + (interfaceC0959Jf0 == null ? 0 : interfaceC0959Jf0.hashCode());
    }

    @Override // defpackage.InterfaceC2421Xh
    public final void i(PW pw, int i, int[] iArr, HD0 hd0, int[] iArr2) {
        int i2;
        int i3;
        if (iArr.length == 0) {
            return;
        }
        int T = pw.T(this.N);
        boolean z = this.O && hd0 == HD0.O;
        C7562tO2 c7562tO2 = AbstractC3385ci.a;
        if (z) {
            int length = iArr.length - 1;
            i2 = 0;
            i3 = 0;
            while (-1 < length) {
                int i4 = iArr[length];
                int min = Math.min(i2, i - i4);
                iArr2[length] = min;
                int min2 = Math.min(T, (i - min) - i4);
                int i5 = iArr2[length] + i4 + min2;
                length--;
                i3 = min2;
                i2 = i5;
            }
        } else {
            int length2 = iArr.length;
            int i6 = 0;
            i2 = 0;
            i3 = 0;
            int i7 = 0;
            while (i6 < length2) {
                int i8 = iArr[i6];
                int min3 = Math.min(i2, i - i8);
                iArr2[i7] = min3;
                int min4 = Math.min(T, (i - min3) - i8);
                int i9 = iArr2[i7] + i8 + min4;
                i6++;
                i7++;
                i3 = min4;
                i2 = i9;
            }
        }
        int i10 = i2 - i3;
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.P;
        if (interfaceC0959Jf0 == null || i10 >= i) {
            return;
        }
        int intValue = ((Number) interfaceC0959Jf0.j(Integer.valueOf(i - i10), hd0)).intValue();
        int length3 = iArr2.length;
        for (int i11 = 0; i11 < length3; i11++) {
            iArr2[i11] = iArr2[i11] + intValue;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.O ? "" : "Absolute");
        sb.append("Arrangement#spacedAligned(");
        sb.append((Object) LZ.b(this.N));
        sb.append(", ");
        sb.append(this.P);
        sb.append(')');
        return sb.toString();
    }
}
