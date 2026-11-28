package defpackage;

/* loaded from: classes.dex */
public final class I12 implements O12 {
    public final C8970z12 a;
    public final boolean b;

    public I12(C8970z12 c8970z12, boolean z) {
        this.a = c8970z12;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I12)) {
            return false;
        }
        I12 i12 = (I12) obj;
        return TX2.b(this.a, i12.a) && this.b == i12.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(device=" + this.a + ", isNew=" + this.b + ")";
    }
}
