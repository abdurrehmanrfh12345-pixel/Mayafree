package defpackage;

/* loaded from: classes.dex */
public final class SR1 {
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final C2332Wk2 f;

    public SR1(long j, int i, int i2, int i3, int i4, C2332Wk2 c2332Wk2) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = c2332Wk2;
    }

    public final VR1 a(int i) {
        return new VR1(ZY2.a(this.f, i), i, this.a);
    }

    public final int b() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return 2;
        }
        return i > i2 ? 1 : 3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionInfo(id=");
        sb.append(this.a);
        sb.append(", range=(");
        int i = this.c;
        sb.append(i);
        sb.append('-');
        C2332Wk2 c2332Wk2 = this.f;
        sb.append(ZY2.a(c2332Wk2, i));
        sb.append(',');
        int i2 = this.d;
        sb.append(i2);
        sb.append('-');
        sb.append(ZY2.a(c2332Wk2, i2));
        sb.append("), prevOffset=");
        return AbstractC5894mj.l(sb, this.e, ')');
    }
}
