package defpackage;

import java.util.List;

/* renamed from: uT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7831uT1 {
    public final C6332oT1 a;
    public final C6872qd1 b;

    public C7831uT1(C7581tT1 c7581tT1, C6622pd1 c6622pd1) {
        this.a = c7581tT1.d;
        int[] iArr = AbstractC0307Cy0.a;
        this.b = new C6872qd1();
        List h = C7581tT1.h(c7581tT1, true, 4);
        int size = h.size();
        for (int i = 0; i < size; i++) {
            C7581tT1 c7581tT12 = (C7581tT1) h.get(i);
            if (c6622pd1.b(c7581tT12.g)) {
                this.b.a(c7581tT12.g);
            }
        }
    }
}
