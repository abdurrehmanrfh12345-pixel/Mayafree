package defpackage;

/* renamed from: Zy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2698Zy0 {
    public final int a;
    public final int b;
    public final Object c;

    public C2698Zy0(int i, int i2, ZE0 ze0) {
        this.a = i;
        this.b = i2;
        this.c = ze0;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("startIndex should be >= 0, but was ", i).toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("size should be >0, but was ", i2).toString());
        }
    }
}
