package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Arrays;

/* renamed from: Rw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1860Rw2 {
    public final String a;
    public final String b;
    public final float c;
    public final boolean d;
    public final float[] e;
    public final String f;
    public final boolean g;
    public final int h;
    public final float i;

    public C1860Rw2(String str, String str2, float f, boolean z, float[] fArr, String str3, boolean z2, int i, float f2, int i2) {
        str3 = (i2 & 32) != 0 ? "" : str3;
        z2 = (i2 & 64) != 0 ? false : z2;
        f2 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0.0f : f2;
        this.a = str;
        this.b = str2;
        this.c = f;
        this.d = z;
        this.e = fArr;
        this.f = str3;
        this.g = z2;
        this.h = i;
        this.i = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1860Rw2)) {
            return false;
        }
        C1860Rw2 c1860Rw2 = (C1860Rw2) obj;
        return TX2.b(this.a, c1860Rw2.a) && TX2.b(this.b, c1860Rw2.b) && Float.compare(this.c, c1860Rw2.c) == 0 && this.d == c1860Rw2.d && TX2.b(this.e, c1860Rw2.e) && TX2.b(this.f, c1860Rw2.f) && this.g == c1860Rw2.g && this.h == c1860Rw2.h && Float.compare(this.i, c1860Rw2.i) == 0;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(AbstractC3830eU.g(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31, this.d);
        float[] fArr = this.e;
        return Float.hashCode(this.i) + AbstractC3637di0.i(this.h, AbstractC2628Zg2.h(AbstractC2628Zg2.i((h + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31, this.f, 31), 31, this.g), 31);
    }

    public final String toString() {
        return "Match(name=" + this.a + ", role=" + this.b + ", similarity=" + this.c + ", matched=" + this.d + ", embedding=" + Arrays.toString(this.e) + ", candidate=" + this.f + ", held=" + this.g + ", confidence=" + AbstractC2628Zg2.z(this.h) + ", voicedSec=" + this.i + ")";
    }
}
