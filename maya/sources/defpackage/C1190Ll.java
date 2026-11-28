package defpackage;

/* renamed from: Ll, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1190Ll {
    public final int a;
    public final int b;

    public C1190Ll(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1190Ll)) {
            return false;
        }
        C1190Ll c1190Ll = (C1190Ll) obj;
        return this.a == c1190Ll.a && this.b == c1190Ll.b;
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureSettings{cameraMode=");
        sb.append(this.a);
        sb.append(", requiredMaxBitDepth=");
        return AbstractC5894mj.m(sb, this.b, "}");
    }
}
