package defpackage;

import java.io.IOException;

/* renamed from: Hq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0797Hq2 {
    public static C0693Gq2 a(Object obj) {
        AbstractC1382Nh0 abstractC1382Nh0 = (AbstractC1382Nh0) obj;
        C0693Gq2 c0693Gq2 = abstractC1382Nh0.unknownFields;
        if (c0693Gq2 != C0693Gq2.f) {
            return c0693Gq2;
        }
        C0693Gq2 c0693Gq22 = new C0693Gq2(0, new int[8], new Object[8], true);
        abstractC1382Nh0.unknownFields = c0693Gq22;
        return c0693Gq22;
    }

    public static void b(Object obj) {
        ((AbstractC1382Nh0) obj).unknownFields.e = false;
    }

    public static boolean c(Object obj, NK nk) {
        int i = nk.b;
        int i2 = i >>> 3;
        int i3 = i & 7;
        MK mk = (MK) nk.e;
        if (i3 == 0) {
            nk.C(0);
            ((C0693Gq2) obj).c(i2 << 3, Long.valueOf(mk.r()));
            return true;
        }
        if (i3 == 1) {
            nk.C(1);
            ((C0693Gq2) obj).c((i2 << 3) | 1, Long.valueOf(mk.o()));
            return true;
        }
        if (i3 == 2) {
            ((C0693Gq2) obj).c((i2 << 3) | 2, nk.k());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw C8958yz0.b();
            }
            nk.C(5);
            ((C0693Gq2) obj).c((i2 << 3) | 5, Integer.valueOf(mk.n()));
            return true;
        }
        C0693Gq2 c0693Gq2 = new C0693Gq2(0, new int[8], new Object[8], true);
        int i4 = i2 << 3;
        int i5 = i4 | 4;
        while (nk.b() != Integer.MAX_VALUE && c(c0693Gq2, nk)) {
        }
        if (i5 != nk.b) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
        c0693Gq2.e = false;
        ((C0693Gq2) obj).c(i4 | 3, c0693Gq2);
        return true;
    }
}
