package defpackage;

/* renamed from: Wh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2317Wh implements InterfaceC2421Xh, InterfaceC2629Zh {
    public final /* synthetic */ int N;
    public float O;

    public C2317Wh(int i) {
        this.N = i;
        switch (i) {
            case 1:
                this.O = 0;
                return;
            case 2:
                this.O = 0;
                return;
            case 3:
                this.O = 0;
                return;
            case 4:
                return;
            default:
                this.O = 0;
                return;
        }
    }

    public static float a(int i, int i2, float[] fArr) {
        if (i2 <= 0) {
            return 0.0f;
        }
        int i3 = i + i2;
        double d = 0.0d;
        while (i < i3) {
            float f = fArr[i];
            d += f * f;
            i++;
        }
        return (float) Math.sqrt(d / i2);
    }

    @Override // defpackage.InterfaceC2421Xh, defpackage.InterfaceC2629Zh
    public float b() {
        switch (this.N) {
            case 0:
                return this.O;
            case 1:
                return this.O;
            case 2:
                return this.O;
            default:
                return this.O;
        }
    }

    @Override // defpackage.InterfaceC2629Zh
    public void d(PW pw, int i, int[] iArr, int[] iArr2) {
        switch (this.N) {
            case 0:
                AbstractC3385ci.a(i, iArr, iArr2, false);
                return;
            case 1:
                AbstractC3385ci.d(i, iArr, iArr2, false);
                return;
            case 2:
                AbstractC3385ci.e(i, iArr, iArr2, false);
                return;
            default:
                AbstractC3385ci.f(i, iArr, iArr2, false);
                return;
        }
    }

    @Override // defpackage.InterfaceC2421Xh
    public void i(PW pw, int i, int[] iArr, HD0 hd0, int[] iArr2) {
        switch (this.N) {
            case 0:
                if (hd0 == HD0.N) {
                    AbstractC3385ci.a(i, iArr, iArr2, false);
                    return;
                } else {
                    AbstractC3385ci.a(i, iArr, iArr2, true);
                    return;
                }
            case 1:
                if (hd0 == HD0.N) {
                    AbstractC3385ci.d(i, iArr, iArr2, false);
                    return;
                } else {
                    AbstractC3385ci.d(i, iArr, iArr2, true);
                    return;
                }
            case 2:
                if (hd0 == HD0.N) {
                    AbstractC3385ci.e(i, iArr, iArr2, false);
                    return;
                } else {
                    AbstractC3385ci.e(i, iArr, iArr2, true);
                    return;
                }
            default:
                if (hd0 == HD0.N) {
                    AbstractC3385ci.f(i, iArr, iArr2, false);
                    return;
                } else {
                    AbstractC3385ci.f(i, iArr, iArr2, true);
                    return;
                }
        }
    }

    public String toString() {
        switch (this.N) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            case 3:
                return "Arrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }
}
