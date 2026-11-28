package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.SystemClock;
import com.getmaya.android.R;

/* renamed from: Mr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1318Mr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ C6675pq2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1318Mr0(Context context, Object obj, C6675pq2 c6675pq2, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = obj;
        this.T = c6675pq2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1318Mr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1318Mr0(this.R, this.S, this.T, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0097  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, TG1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        AudioTrack audioTrack;
        LX2.c(obj);
        C1287Mj1 c1287Mj1 = new C1287Mj1(this.R, this.S);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ?? obj2 = new Object();
        obj2.N = -1L;
        ?? obj3 = new Object();
        AudioTrack audioTrack2 = null;
        try {
            audioTrack = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(24000).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(Math.max(AudioTrack.getMinBufferSize(24000, 4, 2), 24000)).setTransferMode(1).build();
        } catch (Exception unused) {
        }
        try {
            audioTrack.play();
            c1287Mj1.a("[happy] हाँ जान। [love] मैं सुन रही हूँ।", C7686tt2.h0, new C0482Eq(3, elapsedRealtime, obj2, obj3, audioTrack));
        } catch (Exception unused2) {
            audioTrack2 = audioTrack;
            audioTrack = audioTrack2;
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            long j = obj3.N;
            long j2 = (1000 * j) / 48000;
            if (audioTrack != null) {
            }
            long j3 = obj2.N;
            C6675pq2 c6675pq2 = this.T;
            if (j3 < 0) {
            }
        }
        long elapsedRealtime22 = SystemClock.elapsedRealtime() - elapsedRealtime;
        long j4 = obj3.N;
        long j22 = (1000 * j4) / 48000;
        if (audioTrack != null) {
            try {
                long j5 = j4 / 2;
                long elapsedRealtime3 = SystemClock.elapsedRealtime() + Math.min(500 + j22, 15000L);
                while (audioTrack.getPlaybackHeadPosition() < j5 && SystemClock.elapsedRealtime() < elapsedRealtime3) {
                    Thread.sleep(40L);
                }
                audioTrack.stop();
            } catch (Throwable unused3) {
            }
            try {
                audioTrack.release();
            } catch (Throwable unused4) {
            }
        }
        long j32 = obj2.N;
        C6675pq2 c6675pq22 = this.T;
        return j32 < 0 ? new C1727Qp1(Boolean.TRUE, c6675pq22.a(new Object[]{FU2.n(j32), FU2.n(j22), FU2.n(elapsedRealtime22)}, R.string.settings_voice_hunter_probe_ok)) : new C1727Qp1(Boolean.FALSE, c6675pq22.a(new Object[0], R.string.settings_voice_hunter_probe_none));
    }
}
