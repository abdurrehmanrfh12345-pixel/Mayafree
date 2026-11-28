package defpackage;

import java.util.Arrays;

/* renamed from: It0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0911It0 extends AbstractC1015Jt0 {
    public final byte[] a;

    public C0911It0(byte[] bArr) {
        this.a = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0911It0) && TX2.b(this.a, ((C0911It0) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC1815Rl1.g("Image(bytes=", Arrays.toString(this.a), ")");
    }
}
