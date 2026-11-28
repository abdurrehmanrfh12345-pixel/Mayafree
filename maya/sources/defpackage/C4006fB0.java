package defpackage;

/* renamed from: fB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4006fB0 {
    public final C3419cq1 a;
    public final C3419cq1 b;
    public final C3419cq1 c;
    public final C3419cq1 d;
    public final C2663Zp1 e;
    public final C3419cq1 f;

    public C4006fB0() {
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.a = AbstractC6217o03.g("", c7562tO2);
        Boolean bool = Boolean.FALSE;
        this.b = AbstractC6217o03.g(bool, c7562tO2);
        this.c = AbstractC6217o03.g(bool, c7562tO2);
        this.d = AbstractC6217o03.g(null, c7562tO2);
        this.e = AbstractC5717m03.i(0);
        this.f = AbstractC6217o03.g(bool, c7562tO2);
    }

    public final C2753aB0 a() {
        return (C2753aB0) this.d.getValue();
    }

    public final boolean b() {
        C2753aB0 a;
        if (!AbstractC2396Xa2.p(c())) {
            UU1 uu1 = IW1.g;
            String c = c();
            uu1.getClass();
            if (UU1.b(c) == null && !((Boolean) this.c.getValue()).booleanValue() && !((Boolean) this.f.getValue()).booleanValue() && (a = a()) != null) {
                switch (AbstractC8195vw.C(a.a)) {
                    case 0:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    case 1:
                    case 2:
                    case 3:
                        break;
                    default:
                        throw new RuntimeException();
                }
            }
        }
        return false;
    }

    public final String c() {
        return (String) this.a.getValue();
    }

    public final void d(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }
}
