package defpackage;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: jY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5102jY2 {
    public static final long a(float f, float f2) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = FN1.b;
        return floatToRawIntBits;
    }

    public static void b(CaptureRequest.Builder builder, C7411sn1 c7411sn1) {
        C7411sn1 e = C7411sn1.e(C2273Vw.c(c7411sn1).b);
        for (C2641Zk c2641Zk : e.f()) {
            CaptureRequest.Key key = (CaptureRequest.Key) c2641Zk.c;
            try {
                builder.set(key, e.h(c2641Zk));
            } catch (IllegalArgumentException unused) {
                Objects.toString(key);
            }
        }
    }

    public static CaptureRequest c(C5458kz c5458kz, CameraDevice cameraDevice, Map map) {
        InterfaceC4197fx interfaceC4197fx;
        if (cameraDevice == null) {
            return null;
        }
        List unmodifiableList = Collections.unmodifiableList(c5458kz.a);
        ArrayList arrayList = new ArrayList();
        Iterator it = unmodifiableList.iterator();
        while (it.hasNext()) {
            Surface surface = (Surface) map.get((AbstractC4842iW) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int i = c5458kz.c;
        CaptureRequest.Builder a = (i == 5 && (interfaceC4197fx = c5458kz.h) != null && (interfaceC4197fx.t() instanceof TotalCaptureResult)) ? AbstractC1857Rw.a(cameraDevice, (TotalCaptureResult) interfaceC4197fx.t()) : cameraDevice.createCaptureRequest(i);
        InterfaceC5814mP interfaceC5814mP = c5458kz.b;
        b(a, (C7411sn1) interfaceC5814mP);
        C7411sn1 e = C7411sn1.e(C2273Vw.c(interfaceC5814mP).b);
        CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
        if (!e.a(C2377Ww.D(key))) {
            C2641Zk c2641Zk = C5458kz.k;
            Range range = C1086Kl.e;
            Range range2 = (Range) interfaceC5814mP.d(c2641Zk, range);
            Objects.requireNonNull(range2);
            if (!range2.equals(range)) {
                Range range3 = (Range) interfaceC5814mP.d(c2641Zk, range);
                Objects.requireNonNull(range3);
                a.set(key, range3);
            }
        }
        C2641Zk c2641Zk2 = C5458kz.i;
        if (interfaceC5814mP.a(c2641Zk2)) {
            a.set(CaptureRequest.JPEG_ORIENTATION, (Integer) interfaceC5814mP.h(c2641Zk2));
        }
        C2641Zk c2641Zk3 = C5458kz.j;
        if (interfaceC5814mP.a(c2641Zk3)) {
            a.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) interfaceC5814mP.h(c2641Zk3)).byteValue()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a.addTarget((Surface) it2.next());
        }
        a.setTag(c5458kz.g);
        return a.build();
    }

    public static final Class d(OA0 oa0) {
        Class a = ((VF) oa0).a();
        if (!a.isPrimitive()) {
            return a;
        }
        String name = a.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? a : Double.class;
            case 104431:
                return !name.equals("int") ? a : Integer.class;
            case 3039496:
                return !name.equals("byte") ? a : Byte.class;
            case 3052374:
                return !name.equals("char") ? a : Character.class;
            case 3327612:
                return !name.equals("long") ? a : Long.class;
            case 3625364:
                return !name.equals("void") ? a : Void.class;
            case 64711720:
                return !name.equals("boolean") ? a : Boolean.class;
            case 97526364:
                return !name.equals("float") ? a : Float.class;
            case 109413500:
                return !name.equals("short") ? a : Short.class;
            default:
                return a;
        }
    }

    public static final long e(long j, long j2) {
        float d = C5716m02.d(j);
        long j3 = FN1.a;
        if (j2 == j3) {
            EX2.e("ScaleFactor is unspecified");
            throw null;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * d;
        float b = C5716m02.b(j);
        if (j2 != j3) {
            return KZ2.a(intBitsToFloat, Float.intBitsToFloat((int) (j2 & 4294967295L)) * b);
        }
        EX2.e("ScaleFactor is unspecified");
        throw null;
    }
}
