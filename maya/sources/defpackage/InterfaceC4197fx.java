package defpackage;

import android.hardware.camera2.CaptureResult;
import java.util.ArrayList;

/* renamed from: fx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC4197fx {
    default void c(C3234c60 c3234c60) {
        int i;
        int s = s();
        if (s == 1) {
            return;
        }
        int C = AbstractC8195vw.C(s);
        if (C == 1) {
            i = 32;
        } else if (C == 2) {
            i = 0;
        } else {
            if (C != 3) {
                if (s != 1 && s != 2 && s != 3 && s != 4) {
                    throw null;
                }
                return;
            }
            i = 1;
        }
        int i2 = i & 1;
        ArrayList arrayList = c3234c60.a;
        if (i2 == 1) {
            c3234c60.c("LightSource", String.valueOf(4), arrayList);
        }
        c3234c60.c("Flash", String.valueOf(i), arrayList);
    }

    C8380wf2 d();

    long e();

    EnumC3445cx n();

    EnumC3946ex o();

    int s();

    default CaptureResult t() {
        return new UG(22).t();
    }

    EnumC3695dx v();
}
