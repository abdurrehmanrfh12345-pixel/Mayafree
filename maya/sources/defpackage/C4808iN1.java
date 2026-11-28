package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: iN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4808iN1 {
    public final String a;
    public final List b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;
    public final int g;

    public C4808iN1(String str, List list, int i, int i2, int i3, long j, int i4) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = j;
        this.g = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.List] */
    public static C4808iN1 a(C4808iN1 c4808iN1, ArrayList arrayList, int i, int i2, int i3) {
        String str = c4808iN1.a;
        ArrayList arrayList2 = arrayList;
        if ((i3 & 2) != 0) {
            arrayList2 = c4808iN1.b;
        }
        ArrayList arrayList3 = arrayList2;
        int i4 = c4808iN1.c;
        if ((i3 & 8) != 0) {
            i = c4808iN1.d;
        }
        int i5 = i;
        int i6 = c4808iN1.e;
        long j = c4808iN1.f;
        if ((i3 & 64) != 0) {
            i2 = c4808iN1.g;
        }
        c4808iN1.getClass();
        return new C4808iN1(str, arrayList3, i4, i5, i6, j, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4808iN1)) {
            return false;
        }
        C4808iN1 c4808iN1 = (C4808iN1) obj;
        return TX2.b(this.a, c4808iN1.a) && TX2.b(this.b, c4808iN1.b) && this.c == c4808iN1.c && this.d == c4808iN1.d && this.e == c4808iN1.e && this.f == c4808iN1.f && this.g == c4808iN1.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + YK1.b(this.f, IB0.d(this.e, IB0.d(this.d, IB0.d(this.c, AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedGame(startFen=");
        sb.append(this.a);
        sb.append(", moves=");
        sb.append(this.b);
        sb.append(", userColour=");
        sb.append(this.c);
        sb.append(", herElo=");
        sb.append(this.d);
        sb.append(", resignedBy=");
        sb.append(this.e);
        sb.append(", startedAt=");
        sb.append(this.f);
        sb.append(", sinceComment=");
        return AbstractC5894mj.m(sb, this.g, ")");
    }
}
