package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* renamed from: Mw1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1339Mw1 extends AbstractC5713m0 {
    @Override // defpackage.DE1
    public final int g(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // defpackage.DE1
    public final long i(long j) {
        return ThreadLocalRandom.current().nextLong(j);
    }

    @Override // defpackage.DE1
    public final long j(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }

    @Override // defpackage.AbstractC5713m0
    public final Random k() {
        return ThreadLocalRandom.current();
    }
}
