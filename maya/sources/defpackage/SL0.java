package defpackage;

/* loaded from: classes.dex */
public final class SL0 {
    public final EnumC1931So1 a;
    public final int b;
    public final float c;

    public SL0(EnumC1931So1 enumC1931So1, int i, float f) {
        this.a = enumC1931So1;
        this.b = i;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SL0)) {
            return false;
        }
        SL0 sl0 = (SL0) obj;
        return this.a == sl0.a && this.b == sl0.b && Float.compare(this.c, sl0.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LockUi(stage=");
        sb.append(this.a);
        sb.append(", hint=");
        switch (this.b) {
            case 1:
                str = "NO_FACE";
                break;
            case 2:
                str = "COME_CLOSER";
                break;
            case 3:
                str = "HOLD_STILL";
                break;
            case 4:
                str = "TURN_HEAD";
                break;
            case 5:
                str = "NOT_YOU";
                break;
            case 6:
                str = "DONE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", progress=");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }
}
