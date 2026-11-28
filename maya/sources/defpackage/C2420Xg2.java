package defpackage;

/* renamed from: Xg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2420Xg2 {
    public final C0021Ae2 A;
    public final int B;
    public final int a;
    public final String b;
    public final MJ0 c;
    public final String d;
    public final String e;
    public final boolean f;
    public final C0973Ji2 g;
    public volatile boolean h;
    public final long i;
    public final long j;
    public final C4795iK0 l;
    public volatile Integer m;
    public volatile Long n;
    public volatile long p;
    public volatile boolean q;
    public volatile Long r;
    public volatile int s;
    public volatile boolean t;
    public volatile int u;
    public volatile long v;
    public volatile boolean w;
    public final String x;
    public C5411kn0 y;
    public final C0021Ae2 z;
    public final C0861Ig2 k = new C0861Ig2();
    public volatile int C = 1;
    public volatile EnumC2883ah2 o = EnumC2883ah2.N;

    public C2420Xg2(int i, String str, MJ0 mj0, String str2, String str3, int i2, String str4, boolean z, C0973Ji2 c0973Ji2, boolean z2, long j) {
        this.a = i;
        this.b = str;
        this.c = mj0;
        this.d = str3;
        this.B = i2;
        this.e = str4;
        this.f = z;
        this.g = c0973Ji2;
        this.h = z2;
        this.i = j;
        this.j = c0973Ji2.d;
        this.l = new C4795iK0(str, z);
        MJ0 mj02 = MJ0.Q;
        String str5 = mj0 == mj02 ? "ubuntu" : "termux";
        if (mj0 == mj02 || AbstractC2396Xa2.p(str2) || str2.equals("/data/data/com.termux/files/home")) {
            str2 = "~";
        } else if (AbstractC2396Xa2.u(str2, "/data/data/com.termux/files/home".concat("/"), false)) {
            str2 = "~/".concat(AbstractC1564Pa2.X("/data/data/com.termux/files/home".concat("/"), str2));
        }
        this.x = AT0.i("maya@", str5, ":", str2, " $");
        this.z = new C0021Ae2(new C2316Wg2(this, 1));
        this.A = new C0021Ae2(new C2316Wg2(this, 0));
    }

    public final boolean a() {
        return this.C == 1 || this.C == 2;
    }

    public final boolean b() {
        return this.C == 1 && this.h;
    }
}
