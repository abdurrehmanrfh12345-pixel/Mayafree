package defpackage;

/* loaded from: classes.dex */
public final class SJ0 {
    public static final SJ0 j = new SJ0();
    public final InterfaceC0439Ef0 a = RJ0.V;
    public volatile long b = 0;
    public volatile long c = 0;
    public int d;
    public long e;
    public int f;
    public boolean g;
    public long h;
    public long i;

    public static YJ0 a(C3290cK0 c3290cK0) {
        YJ0 yj0 = c3290cK0.e;
        if (yj0 == null) {
            yj0 = YJ0.FAST;
        }
        YJ0 yj02 = c3290cK0.d;
        if (yj02 != yj0) {
            return yj02;
        }
        YJ0 yj03 = YJ0.FAST;
        return yj0 == yj03 ? YJ0.LIVE_38 : yj03;
    }

    public final boolean b() {
        return ((Number) this.a.a()).longValue() < this.b;
    }
}
