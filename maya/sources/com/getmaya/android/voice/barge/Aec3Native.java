package com.getmaya.android.voice.barge;

import defpackage.AbstractC1564Pa2;
import defpackage.InterfaceC2073Ty;
import defpackage.InterfaceC6223o20;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0017\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0083 ¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0012\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0083 ¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0015\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0014H\u0083 ¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0006H\u0083 ¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u001c¨\u0006/"}, d2 = {"Lcom/getmaya/android/voice/barge/Aec3Native;", "LTy;", "<init>", "()V", "", "sampleRate", "", "nativeCreate", "(I)J", "handle", "ms", "nativeSetStreamDelayMs", "(JI)I", "", "pcm", "nativeProcessRender", "(J[S)I", "out", "nativeProcessCapture", "(J[S[S)I", "", "nativeMetrics", "(J[F)I", "LFq2;", "nativeDestroy", "(J)V", "", "load", "()Ljava/lang/String;", "path", "loadFrom$app_release", "(Ljava/lang/String;)Ljava/lang/String;", "loadFrom", "Lo20;", "create", "(I)Lo20;", "loadError", "Ljava/lang/String;", "", "loaded", "Z", "", "loadLock", "Ljava/lang/Object;", "getUnavailable", "unavailable", "a5", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class Aec3Native implements InterfaceC2073Ty {
    private static volatile String loadError;
    private static volatile boolean loaded;
    public static final Aec3Native INSTANCE = new Aec3Native();
    private static final Object loadLock = new Object();
    public static final int $stable = 8;

    private Aec3Native() {
    }

    private static final native long nativeCreate(int sampleRate);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeDestroy(long handle);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeMetrics(long handle, float[] out);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeProcessCapture(long handle, short[] pcm, short[] out);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeProcessRender(long handle, short[] pcm);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int nativeSetStreamDelayMs(long handle, int ms);

    /* JADX WARN: Type inference failed for: r9v6, types: [a5, java.lang.Object, o20] */
    @Override // defpackage.InterfaceC2073Ty
    public InterfaceC6223o20 create(int sampleRate) {
        if (load() != null) {
            return null;
        }
        try {
            long nativeCreate = nativeCreate(sampleRate);
            if (nativeCreate != 0) {
                ?? obj = new Object();
                obj.a = nativeCreate;
                return obj;
            }
            synchronized (loadLock) {
                loadError = "create returned no canceller (rate " + sampleRate + ")";
            }
            loaded = false;
            return null;
        } catch (Throwable th) {
            synchronized (loadLock) {
                loadError = "create ".concat(th.getClass().getSimpleName());
                loaded = false;
                return null;
            }
        }
    }

    @Override // defpackage.InterfaceC2073Ty
    public String getEngine() {
        return "aec3";
    }

    @Override // defpackage.InterfaceC2073Ty
    public String getUnavailable() {
        if (loaded) {
            return null;
        }
        return loadError;
    }

    public final String load() {
        String str = null;
        if (loaded) {
            return null;
        }
        synchronized (loadLock) {
            try {
                if (loaded) {
                    return null;
                }
                String str2 = loadError;
                if (str2 != null) {
                    return str2;
                }
                try {
                    System.loadLibrary("maya_aec3");
                    loaded = true;
                } catch (Throwable th) {
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    str = AbstractC1564Pa2.p0(160, AbstractC1564Pa2.s0("load " + simpleName + ": " + message).toString());
                    loadError = str;
                }
                return str;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String loadFrom$app_release(String path) {
        String p0;
        synchronized (loadLock) {
            try {
                System.load(path);
                loaded = true;
                p0 = null;
                loadError = null;
            } catch (Throwable th) {
                try {
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    p0 = AbstractC1564Pa2.p0(160, AbstractC1564Pa2.s0("load " + simpleName + ": " + message).toString());
                    loadError = p0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return p0;
    }
}
