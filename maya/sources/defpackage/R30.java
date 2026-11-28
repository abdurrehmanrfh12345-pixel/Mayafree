package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class R30 {
    public final C7230s40 a;
    public final byte[] b;

    public R30(C7230s40 c7230s40, byte[] bArr) {
        if (c7230s40 == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.a = c7230s40;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R30)) {
            return false;
        }
        R30 r30 = (R30) obj;
        if (this.a.equals(r30.a)) {
            return Arrays.equals(this.b, r30.b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
