package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* renamed from: Ul, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2125Ul {
    public final String a;
    public final byte[] b;
    public final EnumC7763uC1 c;

    public C2125Ul(String str, byte[] bArr, EnumC7763uC1 enumC7763uC1) {
        this.a = str;
        this.b = bArr;
        this.c = enumC7763uC1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2125Ul)) {
            return false;
        }
        C2125Ul c2125Ul = (C2125Ul) obj;
        return this.a.equals(c2125Ul.a) && Arrays.equals(this.b, c2125Ul.b) && this.c.equals(c2125Ul.c);
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.b;
        return "TransportContext(" + this.a + ", " + this.c + ", " + (bArr == null ? "" : Base64.encodeToString(bArr, 2)) + ")";
    }
}
