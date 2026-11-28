package defpackage;

/* renamed from: sf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7380sf2 implements Comparable {
    public final int N;
    public final int O;
    public final String P;
    public final String Q;

    public C7380sf2(int i, int i2, String str, String str2) {
        this.N = i;
        this.O = i2;
        this.P = str;
        this.Q = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C7380sf2 c7380sf2 = (C7380sf2) obj;
        int i = this.N - c7380sf2.N;
        return i == 0 ? this.O - c7380sf2.O : i;
    }
}
