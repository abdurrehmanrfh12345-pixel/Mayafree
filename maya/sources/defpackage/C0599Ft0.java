package defpackage;

import java.util.Arrays;

/* renamed from: Ft0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0599Ft0 extends AbstractC0703Gt0 {
    public final byte[] a;

    public C0599Ft0(byte[] bArr) {
        this.a = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0599Ft0) && TX2.b(this.a, ((C0599Ft0) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC1815Rl1.g("Image(bytes=", Arrays.toString(this.a), ")");
    }
}
