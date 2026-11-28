package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class B10 implements VT1, C10 {
    public final /* synthetic */ int a;
    public final VT1 b;
    public final int c;

    public B10(VT1 vt1, int i, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = vt1;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
            default:
                this.b = vt1;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
        }
    }

    @Override // defpackage.C10
    public final VT1 a(int i) {
        switch (this.a) {
            case 0:
                int i2 = this.c;
                int i3 = i2 + i;
                return i3 < 0 ? new B10(this, i, 1) : new C0737Hb2(this.b, i2, i3);
            default:
                return i >= this.c ? this : new B10(this.b, i, 1);
        }
    }

    @Override // defpackage.C10
    public final VT1 b(int i) {
        switch (this.a) {
            case 0:
                int i2 = this.c + i;
                return i2 < 0 ? new B10(this, i, 0) : new B10(this.b, i2, 0);
            default:
                int i3 = this.c;
                return i >= i3 ? L30.a : new C0737Hb2(this.b, i, i3);
        }
    }

    @Override // defpackage.VT1
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new A10(this);
            default:
                return new A10(this, (byte) 0);
        }
    }
}
