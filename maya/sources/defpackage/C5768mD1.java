package defpackage;

/* renamed from: mD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5768mD1 {
    public static final C5768mD1 d = new C5768mD1(0.0f, new ZG(0.0f, 0.0f), 0);
    public final float a;
    public final ZG b;
    public final int c;

    public C5768mD1(float f, ZG zg, int i) {
        this.a = f;
        this.b = zg;
        this.c = i;
        if (!(!Float.isNaN(f))) {
            throw new IllegalArgumentException("current must not be NaN".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5768mD1)) {
            return false;
        }
        C5768mD1 c5768mD1 = (C5768mD1) obj;
        return this.a == c5768mD1.a && TX2.b(this.b, c5768mD1.b) && this.c == c5768mD1.c;
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.a);
        sb.append(", range=");
        sb.append(this.b);
        sb.append(", steps=");
        return AbstractC5894mj.l(sb, this.c, ')');
    }
}
