package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* renamed from: eO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3808eO1 extends Thread {
    public static final ConcurrentHashMap V = new ConcurrentHashMap();
    public final File N;
    public final Surface O;
    public final Semaphore P;
    public final C1476Oe2 Q;
    public volatile boolean R;
    public volatile long S;
    public volatile boolean T;
    public volatile long U;

    public C3808eO1(File file, Surface surface, Semaphore semaphore, long j, C1476Oe2 c1476Oe2) {
        super("maya-scene-loop");
        this.N = file;
        this.O = surface;
        this.P = semaphore;
        this.Q = c1476Oe2;
        this.S = j;
    }

    public static boolean a(MediaCodec mediaCodec) {
        Object rk1;
        boolean isHardwareAccelerated;
        if (Build.VERSION.SDK_INT < 29) {
            String lowerCase = mediaCodec.getName().toLowerCase(Locale.ROOT);
            return (AbstractC2396Xa2.u(lowerCase, "omx.google.", false) || AbstractC2396Xa2.u(lowerCase, "c2.android.", false)) ? false : true;
        }
        try {
            isHardwareAccelerated = mediaCodec.getCodecInfo().isHardwareAccelerated();
            rk1 = Boolean.valueOf(isHardwareAccelerated);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.TRUE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [H30] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    public static MediaCodec c(int i, String str, int i2) {
        ?? arrayList;
        Object rk1;
        if (str.equalsIgnoreCase("video/avc")) {
            C3057bO1 c3057bO1 = C3057bO1.a;
            if (C3057bO1.c) {
                arrayList = H30.N;
            } else {
                List list = (List) C3057bO1.b.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                    C3057bO1 c3057bO12 = C3057bO1.a;
                    if (C3057bO1.a(mediaCodecInfo)) {
                        try {
                            rk1 = Boolean.valueOf(mediaCodecInfo.getCapabilitiesForType("video/avc").getVideoCapabilities().isSizeSupported(i, i2));
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (rk1 instanceof RK1) {
                            rk1 = obj2;
                        }
                        if (((Boolean) rk1).booleanValue()) {
                            arrayList2.add(obj);
                        }
                    }
                }
                arrayList = new ArrayList(UK.t(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MediaCodecInfo) it.next()).getName());
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                try {
                    return MediaCodec.createByCodecName((String) it2.next());
                } catch (Exception unused) {
                }
            }
        }
        try {
            return MediaCodec.createDecoderByType(str);
        } catch (IOException e) {
            throw new IllegalStateException(AbstractC5894mj.s("no decoder available: ", e.getMessage()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b1, code lost:
    
        if (java.lang.Math.abs(r16 - r9) < (r7 / 2)) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C3558dO1 b(MediaExtractor mediaExtractor, MediaFormat mediaFormat) {
        long j;
        double integer;
        int i;
        long sampleTime = mediaExtractor.getSampleTime();
        if (sampleTime < 0) {
            throw new Exception("clip has no frames");
        }
        long j2 = mediaFormat.containsKey("durationUs") ? mediaFormat.getLong("durationUs") : -1L;
        mediaExtractor.seekTo(j2 > 0 ? sampleTime + j2 : 2305843009213693951L, 0);
        long sampleTime2 = mediaExtractor.getSampleTime();
        if (sampleTime2 < 0 && j2 > 2000000) {
            mediaExtractor.seekTo((sampleTime + j2) - 2000000, 0);
            sampleTime2 = mediaExtractor.getSampleTime();
        }
        if (sampleTime2 < 0) {
            mediaExtractor.seekTo(sampleTime, 2);
            sampleTime2 = mediaExtractor.getSampleTime();
        }
        long j3 = sampleTime2;
        int i2 = 1;
        while (!this.R && mediaExtractor.advance()) {
            j = j2;
            long sampleTime3 = mediaExtractor.getSampleTime();
            if (sampleTime3 < 0) {
                break;
            }
            j3 = Math.max(j3, sampleTime3);
            i2++;
            j2 = j;
        }
        j = j2;
        if (this.R) {
            throw new InterruptedException();
        }
        if (j3 <= sampleTime) {
            throw new Exception("clip has one frame");
        }
        if (i2 > 1) {
            integer = (j3 - sampleTime2) / (i2 - 1);
        } else {
            if (!mediaFormat.containsKey("frame-rate")) {
                throw new Exception("clip has no frame rate");
            }
            integer = 1000000.0d / mediaFormat.getInteger("frame-rate");
        }
        long f = AbstractC4078fT0.f((j3 - sampleTime) + integer);
        if (j2 > 0) {
            i = 2;
        } else {
            i = 2;
        }
        j = f;
        mediaExtractor.seekTo(sampleTime, i);
        return new C3558dO1(integer, sampleTime, j);
    }

    public final void d() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Semaphore semaphore = this.P;
        if (!semaphore.tryAcquire(2500L, timeUnit)) {
            throw new IllegalStateException("surface still in use");
        }
        try {
            if (this.R) {
                throw new InterruptedException();
            }
            e();
        } finally {
            semaphore.release();
        }
    }

    public final void e() {
        MediaCodec mediaCodec;
        MediaFormat mediaFormat;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        String str = "%.2f";
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            if (!this.N.isFile() || this.N.length() <= 0) {
                throw new Exception("file is gone");
            }
            mediaExtractor.setDataSource(this.N.getAbsolutePath());
            if (this.R) {
                throw new InterruptedException();
            }
            int trackCount = mediaExtractor.getTrackCount();
            int i2 = 0;
            while (true) {
                if (i2 >= trackCount) {
                    i2 = -1;
                    mediaFormat = null;
                    break;
                }
                mediaFormat = mediaExtractor.getTrackFormat(i2);
                String string = mediaFormat.getString("mime");
                if (string != null && AbstractC2396Xa2.u(string, "video/", false)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0 || mediaFormat == null) {
                throw new Exception("no video track");
            }
            mediaExtractor.selectTrack(i2);
            String str2 = this.N.getAbsolutePath() + "|" + this.N.length() + "|" + this.N.lastModified();
            ConcurrentHashMap concurrentHashMap = V;
            C3558dO1 c3558dO1 = (C3558dO1) concurrentHashMap.get(str2);
            if (c3558dO1 == null) {
                c3558dO1 = b(mediaExtractor, mediaFormat);
                concurrentHashMap.put(str2, c3558dO1);
            }
            long j6 = c3558dO1.a;
            long j7 = c3558dO1.b;
            double d = 1000000.0d / c3558dO1.c;
            if (this.R) {
                throw new InterruptedException();
            }
            String string2 = mediaFormat.getString("mime");
            int integer = mediaFormat.getInteger("width");
            int integer2 = mediaFormat.getInteger("height");
            mediaCodec = c(integer, string2, integer2);
            try {
                if (Math.max(integer, integer2) > 1600 && !a(mediaCodec)) {
                    throw new IllegalStateException("only the software decoder was free (" + mediaCodec.getName() + ")");
                }
                C1476Oe2 c1476Oe2 = this.Q;
                C3808eO1 c3808eO1 = ((E61) c1476Oe2.O).k;
                Object obj = ((UG1) c1476Oe2.P).N;
                if (c3808eO1 == (obj == null ? null : (C3808eO1) obj)) {
                    ((E61) c1476Oe2.O).A.n = integer;
                    ((E61) c1476Oe2.O).A.o = integer2;
                }
                mediaCodec.configure(mediaFormat, this.O, (MediaCrypto) null, 0);
                if (this.R) {
                    throw new InterruptedException();
                }
                mediaCodec.start();
                long m = BU2.m(this.S, 0L, Math.max(0L, j7 - ((long) c3558dO1.c)));
                mediaExtractor.seekTo(j6 + m, 0);
                String name = mediaCodec.getName();
                String format = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                long j8 = 1000;
                long j9 = j6;
                String str3 = name + " " + integer + "x" + integer2 + " fps=" + format + " loop=" + (j7 / j8) + "ms resume=" + (m / j8) + "ms";
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                long nanoTime = System.nanoTime();
                long nanoTime2 = System.nanoTime();
                boolean z = true;
                long j10 = 0;
                long j11 = 0;
                long j12 = 0;
                long j13 = 0;
                long j14 = Long.MIN_VALUE;
                while (!this.R) {
                    long j15 = 2000;
                    String str4 = str;
                    int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(2000L);
                    if (dequeueInputBuffer >= 0) {
                        ByteBuffer inputBuffer = mediaCodec.getInputBuffer(dequeueInputBuffer);
                        int readSampleData = mediaExtractor.readSampleData(inputBuffer, 0);
                        if (readSampleData < 0) {
                            j = nanoTime;
                            j2 = j9;
                            mediaExtractor.seekTo(j2, 2);
                            long j16 = j10 + j7;
                            int readSampleData2 = mediaExtractor.readSampleData(inputBuffer, 0);
                            if (readSampleData2 < 0) {
                                throw new IOException("clip unreadable after the wrap");
                            }
                            i = readSampleData2;
                            j5 = j16;
                        } else {
                            j = nanoTime;
                            j2 = j9;
                            j5 = j10;
                            i = readSampleData;
                        }
                        mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, i, (mediaExtractor.getSampleTime() - j2) + j5, 0);
                        mediaExtractor.advance();
                        j10 = j5;
                        j15 = 2000;
                    } else {
                        j = nanoTime;
                        j2 = j9;
                    }
                    int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j15);
                    if (dequeueOutputBuffer >= 0) {
                        nanoTime2 = System.nanoTime();
                        long j17 = bufferInfo.presentationTimeUs;
                        MediaCodec.BufferInfo bufferInfo2 = bufferInfo;
                        long j18 = j2;
                        long j19 = j17 % j7;
                        if (!z || j17 >= m) {
                            long nanoTime3 = System.nanoTime();
                            long j20 = j17 * 1000;
                            if (j14 == Long.MIN_VALUE) {
                                j14 = (nanoTime3 + 24000000) - j20;
                            }
                            long j21 = j14 + j20;
                            long j22 = nanoTime3 - j21;
                            if (j22 > 200000000) {
                                j14 = (nanoTime3 + 24000000) - j20;
                                j21 = j14 + j20;
                                j3 = 0;
                            } else {
                                j3 = j22;
                            }
                            long j23 = m;
                            long j24 = j21;
                            long j25 = (j24 - 24000000) - nanoTime3;
                            if (j25 > 0) {
                                j4 = j3;
                                Thread.sleep(j25 / 1000000, (int) (j25 % 1000000));
                            } else {
                                j4 = j3;
                            }
                            if (this.R) {
                                mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                break;
                            }
                            z = false;
                            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, j24);
                            this.S = j19;
                            this.U++;
                            C1476Oe2 c1476Oe22 = this.Q;
                            C3808eO1 c3808eO12 = ((E61) c1476Oe22.O).k;
                            Object obj2 = ((UG1) c1476Oe22.P).N;
                            if (c3808eO12 == (obj2 == null ? null : (C3808eO1) obj2)) {
                                ((E61) c1476Oe22.O).m = j19;
                            }
                            this.T = true;
                            long nanoTime4 = System.nanoTime();
                            j13++;
                            if (j13 == 30) {
                                C1476Oe2 c1476Oe23 = this.Q;
                                c1476Oe23.getClass();
                                File file = W5.a;
                                W5.c("WALLPAPER scene playing " + ((C6906qm) c1476Oe23.Q).a + " " + str3);
                            }
                            if (j4 > 0) {
                                j11++;
                                j12 = Math.max(j12, j4);
                            }
                            long j26 = j11;
                            if (j13 % 1200 == 0) {
                                long nanoTime5 = System.nanoTime();
                                String str5 = String.format(str4, Arrays.copyOf(new Object[]{Double.valueOf(1200 / ((nanoTime5 - j) / 1.0E9d))}, 1)) + " fps shown, late " + j26 + " of 1200, worst " + (j12 / 1000000) + " ms";
                                if (j13 == 1200) {
                                    C1476Oe2 c1476Oe24 = this.Q;
                                    c1476Oe24.getClass();
                                    File file2 = W5.a;
                                    W5.c("WALLPAPER scene stats " + ((C6906qm) c1476Oe24.Q).a + " " + str5);
                                }
                                str = str4;
                                j12 = 0;
                                bufferInfo = bufferInfo2;
                                j9 = j18;
                                nanoTime = nanoTime5;
                                m = j23;
                                nanoTime2 = nanoTime4;
                                j11 = 0;
                            } else {
                                j11 = j26;
                                bufferInfo = bufferInfo2;
                                j9 = j18;
                                str = str4;
                                m = j23;
                                nanoTime = j;
                                nanoTime2 = nanoTime4;
                            }
                        } else {
                            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                            bufferInfo = bufferInfo2;
                            j9 = j18;
                        }
                    } else {
                        if (System.nanoTime() - nanoTime2 > 3000000000L) {
                            throw new IllegalStateException("decoder stalled");
                        }
                        j9 = j2;
                    }
                    str = str4;
                    nanoTime = j;
                }
                try {
                    mediaCodec.stop();
                } catch (Throwable unused) {
                }
                try {
                    mediaCodec.release();
                } catch (Throwable unused2) {
                }
                try {
                    mediaExtractor.release();
                } catch (Throwable unused3) {
                }
            } catch (Throwable th) {
                th = th;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused4) {
                    }
                    try {
                        mediaCodec.release();
                    } catch (Throwable unused5) {
                    }
                }
                try {
                    mediaExtractor.release();
                    throw th;
                } catch (Throwable unused6) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            mediaCodec = null;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        String str = "";
        int i = 0;
        boolean z2 = false;
        while (true) {
            if (i >= 3) {
                z = z2;
                break;
            }
            if (this.R) {
                return;
            }
            i++;
            long j = this.U;
            try {
                d();
                return;
            } catch (InterruptedException unused) {
                return;
            } catch (Throwable th) {
                String simpleName = th.getClass().getSimpleName();
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                String j2 = AbstractC3830eU.j(simpleName, ": ", AbstractC1564Pa2.p0(80, message));
                if (this.U - j > 300) {
                    i = 1;
                }
                z2 = ((th instanceof C3307cO1) || (th instanceof IOException)) && !this.T;
                if (i >= 3) {
                    z = z2;
                    str = j2;
                    if (this.R) {
                        return;
                    }
                    C1476Oe2 c1476Oe2 = this.Q;
                    c1476Oe2.getClass();
                    File file = W5.a;
                    String str2 = ((C6906qm) c1476Oe2.Q).a;
                    StringBuilder sb = new StringBuilder("WALLPAPER scene gave up ");
                    sb.append(str2);
                    sb.append(" fileFault=");
                    sb.append(z);
                    sb.append(": ");
                    AbstractC8195vw.y(sb, str);
                    E61 e61 = (E61) c1476Oe2.O;
                    KX2.d(e61.x, null, 0, new A61(e61, this, z, (C6906qm) c1476Oe2.Q, (MayaWallpaperService) c1476Oe2.R, null), 3);
                    return;
                }
                try {
                    Thread.sleep(i * 400);
                    str = j2;
                } catch (InterruptedException unused2) {
                    return;
                }
            }
        }
    }
}
