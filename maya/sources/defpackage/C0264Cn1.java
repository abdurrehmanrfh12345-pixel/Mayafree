package defpackage;

/* renamed from: Cn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0264Cn1 {
    public int a = 1;
    public float b = 1.0f;
    public boolean c;
    public int d;

    public final int a(EnumC5732m41 enumC5732m41, float f) {
        boolean z = false;
        int i = 1;
        if (enumC5732m41 == EnumC5732m41.Q || enumC5732m41 == EnumC5732m41.N) {
            this.c = false;
            this.d = 0;
        } else if (f > 0.06f) {
            this.c = true;
            this.d = 0;
        } else if (this.c) {
            this.d++;
        }
        boolean z2 = this.d >= 18;
        if (this.c && z2) {
            z = true;
        }
        int ordinal = enumC5732m41.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                i = 4;
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        i = 5;
                    } else {
                        if (ordinal != 4) {
                            throw new RuntimeException();
                        }
                        i = 6;
                    }
                } else if (f > 0.06f || !z) {
                    i = 3;
                }
            } else {
                i = 2;
            }
        }
        if (i != this.a) {
            this.a = i;
            this.b = 0.0f;
        } else {
            float f2 = this.b;
            if (f2 < 1.0f) {
                this.b = BU2.h(f2 + 0.04f, 1.0f);
            }
        }
        return this.a;
    }
}
