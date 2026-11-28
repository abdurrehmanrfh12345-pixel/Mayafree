package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: lj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5644lj implements InterfaceC5143jj {
    public final AudioRecord a;
    public final C1289Mk b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicReference e = new AtomicReference(null);
    public final int f;
    public final int g;
    public CP h;
    public Executor i;
    public long j;
    public C5394kj k;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5644lj(C1289Mk c1289Mk, Context context) {
        boolean z;
        int i = c1289Mk.b;
        int i2 = c1289Mk.c;
        int i3 = c1289Mk.d;
        if (i > 0 && i2 > 0) {
            if (AudioRecord.getMinBufferSize(i, i2 == 1 ? 16 : 12, i3) > 0) {
                z = true;
                int i4 = c1289Mk.b;
                if (z) {
                    throw new UnsupportedOperationException(String.format("The combination of sample rate %d, channel count %d and audio format %d is not supported.", Integer.valueOf(i4), Integer.valueOf(i2), Integer.valueOf(i3)));
                }
                this.b = c1289Mk;
                this.g = c1289Mk.a();
                int minBufferSize = AudioRecord.getMinBufferSize(i4, i2 == 1 ? 16 : 12, i3);
                AbstractC9082zT2.h(null, minBufferSize > 0);
                int i5 = minBufferSize * 2;
                this.f = i5;
                int i6 = Build.VERSION.SDK_INT;
                AudioFormat build = new AudioFormat.Builder().setSampleRate(i4).setChannelMask(i2 == 1 ? 16 : 12).setEncoding(i3).build();
                AudioRecord.Builder b = AbstractC1677Qd.b();
                if (i6 >= 31 && context != null) {
                    AbstractC2509Yd.c(b, context);
                }
                AbstractC1677Qd.d(b, c1289Mk.a);
                AbstractC1677Qd.c(b, build);
                AbstractC1677Qd.e(b, i5);
                AudioRecord a = AbstractC1677Qd.a(b);
                this.a = a;
                if (a.getState() == 1) {
                    return;
                }
                a.release();
                throw new Exception("Unable to initialize AudioRecord");
            }
        }
        z = false;
        int i42 = c1289Mk.b;
        if (z) {
        }
    }

    public final void a() {
        AbstractC9082zT2.h("AudioStream has been released.", !this.c.get());
    }

    public final void b(boolean z) {
        Executor executor = this.i;
        CP cp = this.h;
        if (executor == null || cp == null || Objects.equals(this.e.getAndSet(Boolean.valueOf(z)), Boolean.valueOf(z))) {
            return;
        }
        executor.execute(new RunnableC3890ej(cp, z, 1));
    }

    @Override // defpackage.InterfaceC5143jj
    public final void d() {
        a();
        AtomicBoolean atomicBoolean = this.d;
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        AudioRecord audioRecord = this.a;
        audioRecord.startRecording();
        boolean z = false;
        if (audioRecord.getRecordingState() != 3) {
            atomicBoolean.set(false);
            throw new Exception("Unable to start AudioRecord with state: " + audioRecord.getRecordingState());
        }
        this.j = 0L;
        this.e.set(null);
        if (Build.VERSION.SDK_INT >= 29) {
            AudioRecordingConfiguration a = AbstractC2301Wd.a(audioRecord);
            z = a != null && AbstractC2301Wd.b(a);
        }
        b(z);
    }

    @Override // defpackage.InterfaceC5143jj
    public final void e() {
        C5394kj c5394kj;
        if (this.c.getAndSet(true)) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        AudioRecord audioRecord = this.a;
        if (i >= 29 && (c5394kj = this.k) != null) {
            AbstractC2301Wd.d(audioRecord, c5394kj);
        }
        audioRecord.release();
    }

    @Override // defpackage.InterfaceC5143jj
    public final void f() {
        a();
        if (this.d.getAndSet(false)) {
            AudioRecord audioRecord = this.a;
            audioRecord.stop();
            if (audioRecord.getRecordingState() != 1) {
                audioRecord.getRecordingState();
            }
        }
    }

    @Override // defpackage.InterfaceC5143jj
    public final void g(CP cp, ExecutorC3081bU1 executorC3081bU1) {
        AbstractC9082zT2.h("AudioStream can not be started when setCallback.", !this.d.get());
        a();
        this.h = cp;
        this.i = executorC3081bU1;
        if (Build.VERSION.SDK_INT >= 29) {
            C5394kj c5394kj = this.k;
            AudioRecord audioRecord = this.a;
            if (c5394kj != null) {
                AbstractC2301Wd.d(audioRecord, c5394kj);
            }
            if (this.k == null) {
                this.k = new C5394kj(this);
            }
            AbstractC2301Wd.c(audioRecord, executorC3081bU1, this.k);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    @Override // defpackage.InterfaceC5143jj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1601Pk read(ByteBuffer byteBuffer) {
        a();
        AbstractC9082zT2.h("AudioStream has not been started.", this.d.get());
        AudioRecord audioRecord = this.a;
        int read = audioRecord.read(byteBuffer, this.f);
        long j = 0;
        if (read > 0) {
            byteBuffer.limit(read);
            if (KX.a.b(C6894qj.class) == null) {
                AudioTimestamp audioTimestamp = new AudioTimestamp();
                if (AbstractC1781Rd.b(audioRecord, audioTimestamp, 0) == 0) {
                    long a = audioTimestamp.nanoTime + AbstractC6087nU2.a(this.b.b, this.j - audioTimestamp.framePosition);
                    if (a >= 0) {
                        j = a;
                    }
                    if (j == -1) {
                        j = System.nanoTime();
                    }
                    this.j = AbstractC6087nU2.c(this.g, read) + this.j;
                }
            }
            j = -1;
            if (j == -1) {
            }
            this.j = AbstractC6087nU2.c(this.g, read) + this.j;
        }
        return new C1601Pk(read, j);
    }
}
