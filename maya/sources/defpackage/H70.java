package defpackage;

/* loaded from: classes.dex */
public final class H70 {
    public final float a;
    public final float b;

    public H70(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H70)) {
            return false;
        }
        H70 h70 = (H70) obj;
        return Float.compare(this.a, h70.a) == 0 && Float.compare(this.b, h70.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Pose(yaw=" + this.a + ", pitch=" + this.b + ")";
    }
}
