package defpackage;

import java.util.Iterator;

/* renamed from: Hb2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0737Hb2 implements VT1, C10 {
    public final VT1 a;
    public final int b;
    public final int c;

    public C0737Hb2(VT1 vt1, int i, int i2) {
        this.a = vt1;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("startIndex should be non-negative, but is ", i).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("endIndex should be non-negative, but is ", i2).toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i2, i, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // defpackage.C10
    public final VT1 a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        if (i >= i2 - i3) {
            return this;
        }
        return new C0737Hb2(this.a, i3, i + i3);
    }

    @Override // defpackage.C10
    public final VT1 b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        if (i >= i2 - i3) {
            return L30.a;
        }
        return new C0737Hb2(this.a, i3 + i, i2);
    }

    @Override // defpackage.VT1
    public final Iterator iterator() {
        return new C1486Oh0(this);
    }
}
