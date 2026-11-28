package defpackage;

/* loaded from: classes.dex */
public final class LI0 {
    public static final LI0 c = new LI0(KI0.b, 17);
    public final float a;
    public final int b;

    public LI0(float f, int i) {
        this.a = f;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LI0)) {
            return false;
        }
        LI0 li0 = (LI0) obj;
        float f = li0.a;
        float f2 = KI0.a;
        return Float.compare(this.a, f) == 0 && this.b == li0.b;
    }

    public final int hashCode() {
        float f = KI0.a;
        return Integer.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f = this.a;
        if (f == 0.0f) {
            float f2 = KI0.a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f == KI0.a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f == KI0.b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f == KI0.c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        int i = this.b;
        sb.append((Object) (i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid"));
        sb.append(')');
        return sb.toString();
    }
}
