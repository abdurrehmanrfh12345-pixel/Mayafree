package defpackage;

import android.media.MediaCodecInfo;
import android.util.Range;
import java.util.Objects;

/* renamed from: Ju2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1021Ju2 extends CP2 implements InterfaceC0917Iu2 {
    public final MediaCodecInfo.VideoCapabilities O;

    public C1021Ju2(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = ((MediaCodecInfo.CodecCapabilities) this.N).getVideoCapabilities();
        Objects.requireNonNull(videoCapabilities);
        this.O = videoCapabilities;
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final int a() {
        return this.O.getWidthAlignment();
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final Range b() {
        return this.O.getBitrateRange();
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final Range d(int i) {
        try {
            return this.O.getSupportedWidthsFor(i);
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException(th);
        }
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final Range e(int i) {
        try {
            return this.O.getSupportedHeightsFor(i);
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException(th);
        }
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final int g() {
        return this.O.getHeightAlignment();
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final Range i() {
        return this.O.getSupportedWidths();
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final boolean j(int i, int i2) {
        return this.O.isSizeSupported(i, i2);
    }

    @Override // defpackage.InterfaceC0917Iu2
    public final Range o() {
        return this.O.getSupportedHeights();
    }
}
