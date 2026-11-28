package defpackage;

import android.graphics.Rect;
import android.media.MediaCodecInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class CP2 implements InterfaceC8199vx {
    public final Object N;

    @Override // defpackage.InterfaceC8199vx
    public InterfaceC5814mP c() {
        return ((InterfaceC8199vx) this.N).c();
    }

    @Override // defpackage.InterfaceC8199vx
    public void f(InterfaceC5814mP interfaceC5814mP) {
        ((InterfaceC8199vx) this.N).f(interfaceC5814mP);
    }

    @Override // defpackage.InterfaceC8199vx
    public void h() {
        ((InterfaceC8199vx) this.N).h();
    }

    @Override // defpackage.InterfaceC8199vx
    public Rect k() {
        return ((InterfaceC8199vx) this.N).k();
    }

    @Override // defpackage.InterfaceC8199vx
    public void l(int i) {
        ((InterfaceC8199vx) this.N).l(i);
    }

    @Override // defpackage.InterfaceC8199vx
    public InterfaceFutureC8790yJ0 m(int i, int i2, ArrayList arrayList) {
        return ((InterfaceC8199vx) this.N).m(i, i2, arrayList);
    }

    @Override // defpackage.InterfaceC8199vx
    public void n(C4083fU1 c4083fU1) {
        ((InterfaceC8199vx) this.N).n(c4083fU1);
    }

    public abstract Object p(Object obj);

    public Object q(Object obj) {
        synchronized (((HashMap) this.N)) {
            try {
                if (((HashMap) this.N).containsKey(obj)) {
                    return ((HashMap) this.N).get(obj);
                }
                Object p = p(obj);
                ((HashMap) this.N).put(obj, p);
                return p;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract double r(long j, Object obj);

    public abstract float s(long j, Object obj);

    public abstract void t(Object obj, long j, boolean z);

    public abstract void u(Object obj, long j, byte b);

    public abstract void v(Object obj, long j, double d);

    public abstract void w(Object obj, long j, float f);

    public abstract boolean x(long j, Object obj);

    public CP2(int i) {
        switch (i) {
            case 4:
                this.N = new HashMap();
                return;
            default:
                this.N = new LinkedHashMap();
                return;
        }
    }

    public CP2(MediaCodecInfo mediaCodecInfo, String str) {
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Objects.requireNonNull(capabilitiesForType);
            this.N = capabilitiesForType;
        } catch (RuntimeException e) {
            throw new Exception(AbstractC5894mj.s("Unable to get CodecCapabilities for mime: ", str), e);
        }
    }
}
