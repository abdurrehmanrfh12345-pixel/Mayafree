package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: mE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5770mE {
    public final int a;
    public final int b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final Set f;
    public final Set g;
    public final String h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C5770mE() {
        this(200, 0, true, 200, false, r7, r7, "");
        M30 m30 = M30.N;
    }

    public static C5770mE a(C5770mE c5770mE, int i, int i2, boolean z, int i3, boolean z2, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, String str, int i4) {
        int i5 = (i4 & 1) != 0 ? c5770mE.a : i;
        int i6 = (i4 & 2) != 0 ? c5770mE.b : i2;
        boolean z3 = (i4 & 4) != 0 ? c5770mE.c : z;
        int i7 = (i4 & 8) != 0 ? c5770mE.d : i3;
        boolean z4 = (i4 & 16) != 0 ? c5770mE.e : z2;
        Set set = (i4 & 32) != 0 ? c5770mE.f : linkedHashSet;
        Set set2 = (i4 & 64) != 0 ? c5770mE.g : linkedHashSet2;
        String str2 = (i4 & 128) != 0 ? c5770mE.h : str;
        c5770mE.getClass();
        return new C5770mE(i5, i6, z3, i7, z4, set, set2, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5770mE)) {
            return false;
        }
        C5770mE c5770mE = (C5770mE) obj;
        return this.a == c5770mE.a && this.b == c5770mE.b && this.c == c5770mE.c && this.d == c5770mE.d && this.e == c5770mE.e && TX2.b(this.f, c5770mE.f) && TX2.b(this.g, c5770mE.g) && TX2.b(this.h, c5770mE.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + AbstractC2628Zg2.h(IB0.d(this.d, AbstractC2628Zg2.h(IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31), 31, this.e)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChessProfile(rating=");
        sb.append(this.a);
        sb.append(", gamesPlayed=");
        sb.append(this.b);
        sb.append(", auto=");
        sb.append(this.c);
        sb.append(", manualElo=");
        sb.append(this.d);
        sb.append(", coach=");
        sb.append(this.e);
        sb.append(", stepsDone=");
        sb.append(this.f);
        sb.append(", puzzlesDone=");
        sb.append(this.g);
        sb.append(", lessonStep=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }

    public C5770mE(int i, int i2, boolean z, int i3, boolean z2, Set set, Set set2, String str) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = i3;
        this.e = z2;
        this.f = set;
        this.g = set2;
        this.h = str;
    }
}
