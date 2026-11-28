package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class Z8 {
    public final List a;
    public final List b;
    public final int[] c;
    public final int[][] d;
    public final boolean e;

    public Z8(ArrayList arrayList, List list, int[] iArr, int[][] iArr2, boolean z) {
        this.a = arrayList;
        this.b = list;
        this.c = iArr;
        this.d = iArr2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z8)) {
            return false;
        }
        Z8 z8 = (Z8) obj;
        return TX2.b(this.a, z8.a) && TX2.b(this.b, z8.b) && TX2.b(this.c, z8.c) && TX2.b(this.d, z8.d) && this.e == z8.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.c);
        String arrays2 = Arrays.toString(this.d);
        StringBuilder sb = new StringBuilder("Analysis(moves=");
        sb.append(this.a);
        sb.append(", turningPoints=");
        sb.append(this.b);
        sb.append(", averageLoss=");
        sb.append(arrays);
        sb.append(", counts=");
        sb.append(arrays2);
        sb.append(", complete=");
        return YK1.c(sb, this.e, ")");
    }
}
