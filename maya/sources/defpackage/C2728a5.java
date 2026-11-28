package defpackage;

import com.getmaya.android.voice.barge.Aec3Native;

/* renamed from: a5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2728a5 implements InterfaceC6223o20 {
    public long a;

    @Override // defpackage.InterfaceC6223o20
    public void a(int i) {
        long j = this.a;
        if (j != 0) {
            Aec3Native.nativeSetStreamDelayMs(j, i);
        }
    }

    @Override // defpackage.InterfaceC6223o20
    public boolean b(short[] sArr, short[] sArr2) {
        int nativeProcessCapture;
        long j = this.a;
        if (j != 0) {
            nativeProcessCapture = Aec3Native.nativeProcessCapture(j, sArr, sArr2);
            if (nativeProcessCapture == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC6223o20
    public int c() {
        return 0;
    }

    @Override // defpackage.InterfaceC6223o20
    public void close() {
        long j = this.a;
        this.a = 0L;
        if (j != 0) {
            Aec3Native.nativeDestroy(j);
        }
    }

    @Override // defpackage.InterfaceC6223o20
    public boolean d(float[] fArr) {
        int nativeMetrics;
        long j = this.a;
        if (j != 0) {
            nativeMetrics = Aec3Native.nativeMetrics(j, fArr);
            if (nativeMetrics == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC6223o20
    public float e() {
        return Float.NaN;
    }

    @Override // defpackage.InterfaceC6223o20
    public boolean f(short[] sArr) {
        int nativeProcessRender;
        long j = this.a;
        if (j != 0) {
            nativeProcessRender = Aec3Native.nativeProcessRender(j, sArr);
            if (nativeProcessRender == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC6223o20
    public boolean g() {
        return false;
    }

    public long h() {
        return Math.max(0L, this.a - System.nanoTime());
    }
}
