package defpackage;

import java.util.Arrays;

/* renamed from: Lt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1222Lt0 extends AbstractC1326Mt0 {
    public final byte[] a;
    public final C6216o02 b;
    public final String c;

    public C1222Lt0(byte[] bArr, C6216o02 c6216o02, String str) {
        this.a = bArr;
        this.b = c6216o02;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1222Lt0)) {
            return false;
        }
        C1222Lt0 c1222Lt0 = (C1222Lt0) obj;
        return TX2.b(this.a, c1222Lt0.a) && TX2.b(this.b, c1222Lt0.b) && TX2.b(this.c, c1222Lt0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Arrays.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder g = AbstractC8232w42.g("Ok(bytes=", Arrays.toString(this.a), ", size=");
        g.append(this.b);
        g.append(", provider=");
        return AbstractC6454oy.g(g, this.c, ")");
    }
}
