package defpackage;

/* loaded from: classes.dex */
public final class QW implements PW {
    public final float N;
    public final float O;

    public QW(float f, float f2) {
        this.N = f;
        this.O = f2;
    }

    @Override // defpackage.PW
    public final float a() {
        return this.N;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QW)) {
            return false;
        }
        QW qw = (QW) obj;
        return Float.compare(this.N, qw.N) == 0 && Float.compare(this.O, qw.O) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.O) + (Float.hashCode(this.N) * 31);
    }

    @Override // defpackage.PW
    public final float n() {
        return this.O;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.N);
        sb.append(", fontScale=");
        return AbstractC4244g8.m(sb, this.O, ')');
    }
}
