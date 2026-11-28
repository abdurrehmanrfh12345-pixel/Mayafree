package defpackage;

import java.util.Arrays;

/* renamed from: Wu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2371Wu1 {
    public final int a;
    public final byte[] b;
    public final int c;
    public final byte[] d;
    public final EnumC2163Uu1 e;
    public final int f;

    public C2371Wu1(int i, byte[] bArr, int i2, byte[] bArr2, EnumC2163Uu1 enumC2163Uu1, int i3) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = bArr2;
        this.e = enumC2163Uu1;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2371Wu1)) {
            return false;
        }
        C2371Wu1 c2371Wu1 = (C2371Wu1) obj;
        return this.a == c2371Wu1.a && TX2.b(this.b, c2371Wu1.b) && this.c == c2371Wu1.c && TX2.b(this.d, c2371Wu1.d) && this.e == c2371Wu1.e && this.f == c2371Wu1.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ((this.e.hashCode() + ((Arrays.hashCode(this.d) + IB0.d(this.c, (Arrays.hashCode(this.b) + (Integer.hashCode(this.a) * 31)) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.b);
        String arrays2 = Arrays.toString(this.d);
        StringBuilder sb = new StringBuilder("Record(version=");
        AbstractC8195vw.t(this.a, ", salt=", arrays, ", iterations=", sb);
        AbstractC8195vw.t(this.c, ", verifier=", arrays2, ", kind=", sb);
        sb.append(this.e);
        sb.append(", length=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }
}
