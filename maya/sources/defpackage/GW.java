package defpackage;

/* loaded from: classes.dex */
public final class GW implements InterfaceC8222w20 {
    public final int a;
    public final int b;

    public GW(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(AbstractC6454oy.e(i, i2, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    @Override // defpackage.InterfaceC8222w20
    public final void a(C20 c20) {
        int i = c20.c;
        int i2 = this.b;
        int i3 = i + i2;
        int i4 = (i ^ i3) & (i2 ^ i3);
        C7866uc0 c7866uc0 = (C7866uc0) c20.f;
        if (i4 < 0) {
            i3 = c7866uc0.e();
        }
        c20.a(c20.c, Math.min(i3, c7866uc0.e()));
        int i5 = c20.b;
        int i6 = this.a;
        int i7 = i5 - i6;
        if (((i5 ^ i7) & (i6 ^ i5)) < 0) {
            i7 = 0;
        }
        c20.a(Math.max(0, i7), c20.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GW)) {
            return false;
        }
        GW gw = (GW) obj;
        return this.a == gw.a && this.b == gw.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.a);
        sb.append(", lengthAfterCursor=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}
