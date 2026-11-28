package defpackage;

/* renamed from: An1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0056An1 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public boolean p;
    public float q;
    public float r;
    public EnumC5732m41 h = EnumC5732m41.N;
    public int i = 1;
    public float j = 1.0f;
    public int k = -11567873;
    public int l = -9524993;
    public EnumC1719Qn1 m = EnumC1719Qn1.PERSONA;
    public String n = "M.A.Y.A";
    public C8911yn1 o = C8911yn1.i;
    public C0795Hq0 s = C0795Hq0.e;

    public final int a(int i) {
        return this.m.a() ? i : this.m.Q;
    }

    public final boolean b() {
        EnumC5732m41 enumC5732m41 = this.h;
        return (enumC5732m41 == EnumC5732m41.N || enumC5732m41 == EnumC5732m41.R) ? false : true;
    }

    public final float c() {
        return (b() ? 1.0f : 0.55f) * (this.g ? 0.72f : 1.0f);
    }

    public final boolean d() {
        return this.h == EnumC5732m41.Q;
    }

    public final boolean e() {
        return this.i == 4;
    }

    public final int f(int i) {
        if (!this.m.a()) {
            i = this.m.P;
        }
        return h(i);
    }

    public final int g(int i) {
        if (!this.m.a()) {
            i = this.m.O;
        }
        return h(i);
    }

    public final int h(int i) {
        int C = AbstractC8195vw.C(this.i);
        if (C == 0) {
            return AbstractC3567dQ2.b(0.45f, i, -12958368);
        }
        if (C == 1) {
            return AbstractC3567dQ2.b(this.j * 0.18f, i, -13703488);
        }
        if (C == 2) {
            return AbstractC3567dQ2.b(this.j * 0.26f, i, -13703488);
        }
        if (C == 3) {
            return AbstractC3567dQ2.b(this.j * 0.34f, i, -8626945);
        }
        if (C == 4) {
            return AbstractC3567dQ2.b(this.j * 0.16f, i, -1);
        }
        if (C == 5) {
            return AbstractC3567dQ2.b(0.72f, i, -1096636);
        }
        throw new RuntimeException();
    }
}
