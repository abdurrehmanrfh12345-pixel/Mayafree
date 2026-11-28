package defpackage;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class AD {
    public final C4531hH a;
    public final int[] b;
    public final int c;
    public final List d;
    public final AbstractC6532pH e;
    public final int f;
    public final boolean g;

    public AD(C4531hH c4531hH, int[] iArr, int i, List list, AbstractC6532pH abstractC6532pH, int i2, boolean z) {
        this.a = c4531hH;
        this.b = iArr;
        this.c = i;
        this.d = list;
        this.e = abstractC6532pH;
        this.f = i2;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AD)) {
            return false;
        }
        AD ad = (AD) obj;
        return TX2.b(this.a, ad.a) && TX2.b(this.b, ad.b) && this.c == ad.c && TX2.b(this.d, ad.d) && TX2.b(this.e, ad.e) && this.f == ad.f && this.g == ad.g;
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.d, IB0.d(this.c, (Arrays.hashCode(this.b) + (this.a.hashCode() * 31)) * 31, 31), 31);
        AbstractC6532pH abstractC6532pH = this.e;
        return Boolean.hashCode(this.g) + IB0.d(this.f, (d + (abstractC6532pH == null ? 0 : abstractC6532pH.hashCode())) * 31, 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.b);
        StringBuilder sb = new StringBuilder("LessonView(step=");
        sb.append(this.a);
        sb.append(", board=");
        sb.append(arrays);
        sb.append(", sideToMove=");
        sb.append(this.c);
        sb.append(", legal=");
        sb.append(this.d);
        sb.append(", verdict=");
        sb.append(this.e);
        sb.append(", lastMove=");
        sb.append(this.f);
        sb.append(", showingWrong=");
        return YK1.c(sb, this.g, ")");
    }
}
