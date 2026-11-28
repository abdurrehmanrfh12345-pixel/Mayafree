package defpackage;

/* loaded from: classes.dex */
public final class HW implements InterfaceC8222w20 {
    public final int a;
    public final int b;

    public HW(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(AbstractC6454oy.e(i, i2, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    @Override // defpackage.InterfaceC8222w20
    public final void a(C20 c20) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 < this.a) {
                int i4 = i3 + 1;
                int i5 = c20.b;
                if (i5 <= i4) {
                    i3 = i5;
                    break;
                } else {
                    i3 = (Character.isHighSurrogate(c20.b((i5 - i4) + (-1))) && Character.isLowSurrogate(c20.b(c20.b - i4))) ? i3 + 2 : i4;
                    i2++;
                }
            } else {
                break;
            }
        }
        int i6 = 0;
        while (true) {
            if (i >= this.b) {
                break;
            }
            int i7 = i6 + 1;
            int i8 = c20.c + i7;
            C7866uc0 c7866uc0 = (C7866uc0) c20.f;
            if (i8 >= c7866uc0.e()) {
                i6 = c7866uc0.e() - c20.c;
                break;
            } else {
                i6 = (Character.isHighSurrogate(c20.b((c20.c + i7) + (-1))) && Character.isLowSurrogate(c20.b(c20.c + i7))) ? i6 + 2 : i7;
                i++;
            }
        }
        int i9 = c20.c;
        c20.a(i9, i6 + i9);
        int i10 = c20.b;
        c20.a(i10 - i3, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HW)) {
            return false;
        }
        HW hw = (HW) obj;
        return this.a == hw.a && this.b == hw.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.a);
        sb.append(", lengthAfterCursor=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}
