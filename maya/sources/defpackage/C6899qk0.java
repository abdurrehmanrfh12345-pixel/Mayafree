package defpackage;

import java.util.Arrays;

/* renamed from: qk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6899qk0 {
    public final float[] a;
    public final float b;
    public final String c;
    public final float[] d;

    public C6899qk0(float[] fArr, float f, String str, float[] fArr2) {
        this.a = fArr;
        this.b = f;
        this.c = str;
        this.d = fArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6899qk0)) {
            return false;
        }
        C6899qk0 c6899qk0 = (C6899qk0) obj;
        return TX2.b(this.a, c6899qk0.a) && Float.compare(this.b, c6899qk0.b) == 0 && TX2.b(this.c, c6899qk0.c) && TX2.b(this.d, c6899qk0.d);
    }

    public final int hashCode() {
        float[] fArr = this.a;
        int g = AbstractC3830eU.g(this.b, (fArr == null ? 0 : Arrays.hashCode(fArr)) * 31, 31);
        String str = this.c;
        int hashCode = (g + (str == null ? 0 : str.hashCode())) * 31;
        float[] fArr2 = this.d;
        return hashCode + (fArr2 != null ? Arrays.hashCode(fArr2) : 0);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.a);
        String arrays2 = Arrays.toString(this.d);
        StringBuilder g = AbstractC8232w42.g("Phrase(embedding=", arrays, ", voicedSeconds=");
        g.append(this.b);
        g.append(", problem=");
        return AbstractC5894mj.n(g, this.c, ", speech=", arrays2, ")");
    }
}
