package defpackage;

import java.util.List;

/* renamed from: ce0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3370ce0 implements Comparable {
    public static final C3370ce0 O;
    public static final C3370ce0 P;
    public static final C3370ce0 Q;
    public static final C3370ce0 R;
    public static final C3370ce0 S;
    public static final C3370ce0 T;
    public static final C3370ce0 U;
    public static final C3370ce0 V;
    public static final C3370ce0 W;
    public static final List X;
    public final int N;

    static {
        C3370ce0 c3370ce0 = new C3370ce0(100);
        C3370ce0 c3370ce02 = new C3370ce0(200);
        C3370ce0 c3370ce03 = new C3370ce0(300);
        C3370ce0 c3370ce04 = new C3370ce0(400);
        O = c3370ce04;
        C3370ce0 c3370ce05 = new C3370ce0(500);
        P = c3370ce05;
        C3370ce0 c3370ce06 = new C3370ce0(600);
        Q = c3370ce06;
        C3370ce0 c3370ce07 = new C3370ce0(700);
        C3370ce0 c3370ce08 = new C3370ce0(800);
        C3370ce0 c3370ce09 = new C3370ce0(900);
        R = c3370ce04;
        S = c3370ce05;
        T = c3370ce06;
        U = c3370ce07;
        V = c3370ce08;
        W = c3370ce09;
        X = TK.m(c3370ce0, c3370ce02, c3370ce03, c3370ce04, c3370ce05, c3370ce06, c3370ce07, c3370ce08, c3370ce09);
    }

    public C3370ce0(int i) {
        this.N = i;
        if (1 > i || i >= 1001) {
            throw new IllegalArgumentException(AbstractC4244g8.j("Font weight can be in range [1, 1000]. Current value: ", i).toString());
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C3370ce0 c3370ce0) {
        return TX2.c(this.N, c3370ce0.N);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3370ce0) {
            return this.N == ((C3370ce0) obj).N;
        }
        return false;
    }

    public final int hashCode() {
        return this.N;
    }

    public final String toString() {
        return AbstractC5894mj.l(new StringBuilder("FontWeight(weight="), this.N, ')');
    }
}
