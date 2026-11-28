package defpackage;

/* renamed from: Pg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1588Pg2 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final String d;

    public C1588Pg2(boolean z, boolean z2, boolean z3, String str, int i) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 4) != 0 ? false : z3;
        str = (i & 8) != 0 ? "" : str;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = str;
    }
}
