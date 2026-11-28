package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: Qw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1753Qw {
    public static final Set h = Collections.unmodifiableSet(EnumSet.of(EnumC3695dx.Q, EnumC3695dx.R, EnumC3695dx.S, EnumC3695dx.T));
    public static final Set i = Collections.unmodifiableSet(EnumSet.of(EnumC3946ex.Q, EnumC3946ex.N));
    public static final Set j;
    public static final Set k;
    public final C6446ow a;
    public final C8655xm b;
    public final boolean c;
    public final C6522pE1 d;
    public final Executor e;
    public final boolean f;
    public int g = 1;

    static {
        EnumC3445cx enumC3445cx = EnumC3445cx.R;
        EnumC3445cx enumC3445cx2 = EnumC3445cx.Q;
        EnumC3445cx enumC3445cx3 = EnumC3445cx.N;
        Set unmodifiableSet = Collections.unmodifiableSet(EnumSet.of(enumC3445cx, enumC3445cx2, enumC3445cx3));
        j = unmodifiableSet;
        EnumSet copyOf = EnumSet.copyOf((Collection) unmodifiableSet);
        copyOf.remove(enumC3445cx2);
        copyOf.remove(enumC3445cx3);
        k = Collections.unmodifiableSet(copyOf);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [xm, java.lang.Object] */
    public C1753Qw(C6446ow c6446ow, C7199rx c7199rx, C6522pE1 c6522pE1, ExecutorC3081bU1 executorC3081bU1) {
        this.a = c6446ow;
        Integer num = (Integer) c7199rx.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f = num != null && num.intValue() == 2;
        this.e = executorC3081bU1;
        this.d = c6522pE1;
        ?? obj = new Object();
        obj.a = c6522pE1.a(InterfaceC7932us2.class);
        this.b = obj;
        this.c = AbstractC5821mQ2.e(new N2(c7199rx, 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (defpackage.C1753Qw.k.contains(r1.n()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005c, code lost:
    
        if (defpackage.C1753Qw.j.contains(r1.n()) != false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(TotalCaptureResult totalCaptureResult, boolean z) {
        boolean z2;
        boolean z3;
        if (totalCaptureResult == null) {
            return false;
        }
        C7700tx0 c7700tx0 = new C7700tx0(3, C8380wf2.b, totalCaptureResult);
        if (c7700tx0.C() != 2 && c7700tx0.C() != 1) {
            if (!h.contains(c7700tx0.v())) {
                z2 = false;
                boolean z4 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() != 0;
                if (z) {
                    if (!z4) {
                    }
                    boolean z5 = true;
                } else {
                    if (!z4) {
                    }
                    boolean z52 = true;
                }
                if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AWB_MODE)).intValue() != 0) {
                    if (!i.contains(c7700tx0.o())) {
                        z3 = false;
                        c7700tx0.n().toString();
                        c7700tx0.v().toString();
                        c7700tx0.o().toString();
                        return z2 ? false : false;
                    }
                }
                z3 = true;
                c7700tx0.n().toString();
                c7700tx0.v().toString();
                c7700tx0.o().toString();
                return z2 ? false : false;
            }
        }
        z2 = true;
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() != 0) {
        }
        if (z) {
        }
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AWB_MODE)).intValue() != 0) {
        }
        z3 = true;
        c7700tx0.n().toString();
        c7700tx0.v().toString();
        c7700tx0.o().toString();
        if (z2) {
        }
    }

    public static boolean b(int i2, TotalCaptureResult totalCaptureResult) {
        if (i2 == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            return num != null && num.intValue() == 4;
        }
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        throw new AssertionError(i2);
    }
}
