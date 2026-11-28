package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: Tm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2026Tm0 {
    public final float a;
    public final float b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final int g;
    public final float h;
    public final float i;
    public final int j;
    public final float k;
    public final float l;
    public final long m;
    public final long n;

    public C2026Tm0(float f, int i, float f2, int i2) {
        f = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? Float.NaN : f;
        i = (i2 & 512) != 0 ? 2 : i;
        f2 = (i2 & 1024) != 0 ? 2.0f : f2;
        this.a = 0.25f;
        this.b = 0.45f;
        this.c = 2;
        this.d = 3;
        this.e = 0.6f;
        this.f = 0.4f;
        this.g = 2;
        this.h = -42.0f;
        this.i = f;
        this.j = i;
        this.k = f2;
        this.l = 0.5f;
        this.m = 12000L;
        this.n = 20000L;
    }
}
