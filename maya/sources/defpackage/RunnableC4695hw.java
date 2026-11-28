package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: hw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC4695hw implements Runnable {
    public final /* synthetic */ int N;

    public /* synthetic */ RunnableC4695hw(int i) {
        this.N = i;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                return;
            case 1:
                MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                if (mayaForegroundService != null) {
                    C7539tJ c7539tJ = C7539tJ.a;
                    if (!C7539tJ.d() || C7539tJ.g) {
                        return;
                    }
                    mayaForegroundService.Q4.post(new RunnableC4731i40(11, mayaForegroundService, "Code: ".concat(AbstractC1564Pa2.p0(48, C7539tJ.d))));
                    return;
                }
                return;
            case 2:
                try {
                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                    try {
                        C2172Uw2.F();
                    } catch (Throwable unused) {
                    }
                    return;
                } finally {
                    C2172Uw2.I = false;
                }
            default:
                AudioTrack audioTrack = null;
                try {
                    byte[] bArr = (byte[]) AbstractC2596Yy2.a.getValue();
                    audioTrack = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(16).setContentType(4).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(24000).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(bArr.length).setTransferMode(0).build();
                    if (audioTrack.write(bArr, 0, bArr.length) == bArr.length) {
                        audioTrack.play();
                        AbstractC8766yD0.c("wake-chime", "");
                        Thread.sleep(360L);
                    }
                    try {
                        audioTrack.stop();
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    if (audioTrack != null) {
                        try {
                            audioTrack.stop();
                        } catch (Throwable unused4) {
                        }
                    }
                    if (audioTrack == null) {
                        return;
                    }
                }
                try {
                    audioTrack.release();
                } catch (Throwable unused5) {
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC4695hw(C3841eW2 c3841eW2) {
        this.N = 3;
    }
}
