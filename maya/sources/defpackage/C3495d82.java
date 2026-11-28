package defpackage;

import java.util.Arrays;

/* renamed from: d82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3495d82 extends AbstractC4247g82 {
    public final byte[] a;
    public final int b;

    public C3495d82(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3495d82) {
                C3495d82 c3495d82 = (C3495d82) obj;
                if (this.b != c3495d82.b || !Arrays.equals(this.a, c3495d82.a)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + this.b;
    }

    public final String toString() {
        return AbstractC5894mj.m(AbstractC8232w42.g("Audio(pcm=", Arrays.toString(this.a), ", sampleRate="), this.b, ")");
    }
}
