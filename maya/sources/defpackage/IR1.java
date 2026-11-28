package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class IR1 {
    public static final FR1 a = new FR1(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(FR1 fr1) {
        if (fr1.f != null || fr1.g != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (fr1.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        FR1 fr12 = a;
        FR1 fr13 = (FR1) atomicReference.getAndSet(fr12);
        if (fr13 == fr12) {
            return;
        }
        int i = fr13 != null ? fr13.c : 0;
        if (i >= 65536) {
            atomicReference.set(fr13);
            return;
        }
        fr1.f = fr13;
        fr1.b = 0;
        fr1.c = i + 8192;
        atomicReference.set(fr1);
    }

    public static final FR1 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        FR1 fr1 = a;
        FR1 fr12 = (FR1) atomicReference.getAndSet(fr1);
        if (fr12 == fr1) {
            return new FR1();
        }
        if (fr12 == null) {
            atomicReference.set(null);
            return new FR1();
        }
        atomicReference.set(fr12.f);
        fr12.f = null;
        fr12.c = 0;
        return fr12;
    }
}
