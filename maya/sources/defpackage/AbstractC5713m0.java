package defpackage;

import java.util.Random;

/* renamed from: m0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC5713m0 extends DE1 {
    @Override // defpackage.DE1
    public final int a(int i) {
        return ((-i) >> 31) & (k().nextInt() >>> (32 - i));
    }

    @Override // defpackage.DE1
    public final boolean b() {
        return k().nextBoolean();
    }

    @Override // defpackage.DE1
    public final double c() {
        return k().nextDouble();
    }

    @Override // defpackage.DE1
    public final float d() {
        return k().nextFloat();
    }

    @Override // defpackage.DE1
    public final int e() {
        return k().nextInt();
    }

    @Override // defpackage.DE1
    public final int f(int i) {
        return k().nextInt(i);
    }

    @Override // defpackage.DE1
    public final long h() {
        return k().nextLong();
    }

    public abstract Random k();
}
