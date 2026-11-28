package defpackage;

/* loaded from: classes.dex */
public final class NI0 implements InterfaceC2198Vd0 {
    public final float a;

    public NI0(float f) {
        this.a = f;
    }

    @Override // defpackage.InterfaceC2198Vd0
    public final float a(float f) {
        return f / this.a;
    }

    @Override // defpackage.InterfaceC2198Vd0
    public final float b(float f) {
        return f * this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NI0) && Float.compare(this.a, ((NI0) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC4244g8.m(new StringBuilder("LinearFontScaleConverter(fontScale="), this.a, ')');
    }
}
