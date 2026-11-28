package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.audiofx.EnvironmentalReverb;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import java.nio.ByteBuffer;

/* renamed from: ny2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6207ny2 {
    public final Context a;
    public AudioTrack b;
    public C9126ze2 c;
    public Thread d;
    public final Handler e = new Handler(Looper.getMainLooper());
    public volatile int f;

    public C6207ny2(Context context) {
        this.a = context;
    }

    public final void a(String str, C1640Pt2 c1640Pt2, int i) {
        Object obj;
        int i2;
        boolean z;
        byte[] bArr;
        int dequeueInputBuffer;
        C1640Pt2 c1640Pt22 = c1640Pt2;
        MediaExtractor mediaExtractor = new MediaExtractor();
        byte[] bArr2 = new byte[8192];
        MediaCodec mediaCodec = null;
        try {
            AssetFileDescriptor openFd = this.a.getAssets().openFd(str);
            try {
                mediaExtractor.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
                PZ2.s(openFd, null);
                int i3 = 0;
                C8954yy0 it = BU2.v(0, mediaExtractor.getTrackCount()).iterator();
                while (true) {
                    if (!it.P) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    String string = mediaExtractor.getTrackFormat(((Number) obj).intValue()).getString("mime");
                    if (string != null && AbstractC2396Xa2.u(string, "audio/", false)) {
                        break;
                    }
                }
                Integer num = (Integer) obj;
                if (num == null) {
                    try {
                        mediaExtractor.release();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                int intValue = num.intValue();
                mediaExtractor.selectTrack(intValue);
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(intValue);
                String string2 = trackFormat.getString("mime");
                if (string2 == null) {
                    try {
                        mediaExtractor.release();
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string2);
                createDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                createDecoderByType.start();
                try {
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    int integer = trackFormat.getInteger("sample-rate");
                    int integer2 = trackFormat.getInteger("channel-count");
                    boolean z2 = false;
                    boolean z3 = false;
                    while (i == this.f && !Thread.currentThread().isInterrupted()) {
                        byte[] bArr3 = bArr2;
                        if (!z2 && (dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(10000L)) >= 0) {
                            ByteBuffer inputBuffer = createDecoderByType.getInputBuffer(dequeueInputBuffer);
                            if (inputBuffer == null) {
                                bArr2 = bArr3;
                            } else {
                                int readSampleData = mediaExtractor.readSampleData(inputBuffer, i3 == true ? 1 : 0);
                                if (readSampleData < 0) {
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                    z2 = true;
                                } else {
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor.getSampleTime(), 0);
                                    mediaExtractor.advance();
                                }
                            }
                        }
                        int dequeueOutputBuffer = createDecoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                        if (dequeueOutputBuffer == -2) {
                            int i4 = i3 == true ? 1 : 0;
                            MediaFormat outputFormat = createDecoderByType.getOutputFormat();
                            integer = outputFormat.getInteger("sample-rate");
                            integer2 = outputFormat.getInteger("channel-count");
                            i3 = i4;
                            bArr2 = bArr3;
                        } else if (dequeueOutputBuffer != -1) {
                            if (dequeueOutputBuffer >= 0) {
                                ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(dequeueOutputBuffer);
                                if (outputBuffer == null || bufferInfo.size <= 0) {
                                    i2 = integer2;
                                    bArr = bArr3;
                                    z = false;
                                } else {
                                    if (!z3) {
                                        if (i != this.f) {
                                            break;
                                        }
                                        c(integer, integer2, c1640Pt22 != null ? true : i3 == true ? 1 : 0);
                                        z3 = true;
                                    }
                                    int i5 = bufferInfo.size;
                                    while (i5 > 0) {
                                        int i6 = integer2;
                                        int min = Math.min(i5, 8192);
                                        byte[] bArr4 = bArr3;
                                        outputBuffer.get(bArr4, i3, min);
                                        if (c1640Pt22 != null) {
                                            c1640Pt22.a(min, bArr4);
                                        }
                                        AudioTrack audioTrack = this.b;
                                        if (audioTrack != null) {
                                            audioTrack.write(bArr4, 0, min);
                                        }
                                        i5 -= min;
                                        c1640Pt22 = c1640Pt2;
                                        bArr3 = bArr4;
                                        integer2 = i6;
                                        i3 = 0;
                                    }
                                    i2 = integer2;
                                    bArr = bArr3;
                                    z = i3;
                                }
                                createDecoderByType.releaseOutputBuffer(dequeueOutputBuffer, z);
                                if ((bufferInfo.flags & 4) != 0) {
                                    break;
                                }
                            } else {
                                i2 = integer2;
                                z = i3 == true ? 1 : 0;
                                bArr = bArr3;
                            }
                            i3 = z;
                            bArr2 = bArr;
                            integer2 = i2;
                        } else {
                            i2 = integer2;
                            z = i3 == true ? 1 : 0;
                            bArr = bArr3;
                            if (z2 && (bufferInfo.flags & 4) != 0) {
                                break;
                            }
                            i3 = z;
                            bArr2 = bArr;
                            integer2 = i2;
                        }
                        c1640Pt22 = c1640Pt2;
                    }
                    if (i == this.f) {
                        AudioTrack audioTrack2 = this.b;
                        if (audioTrack2 != null) {
                            try {
                                audioTrack2.stop();
                            } catch (Throwable unused3) {
                            }
                        }
                    }
                    try {
                        createDecoderByType.stop();
                    } catch (Throwable unused4) {
                    }
                    try {
                        createDecoderByType.release();
                    } catch (Throwable unused5) {
                    }
                    try {
                        mediaExtractor.release();
                    } catch (Throwable unused6) {
                    }
                } catch (Throwable th) {
                    th = th;
                    mediaCodec = createDecoderByType;
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.stop();
                        } catch (Throwable unused7) {
                        }
                    }
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.release();
                        } catch (Throwable unused8) {
                        }
                    }
                    try {
                        mediaExtractor.release();
                        throw th;
                    } catch (Throwable unused9) {
                        throw th;
                    }
                }
            } finally {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void b() {
        C9126ze2 c9126ze2 = this.c;
        if (c9126ze2 != null) {
            EnvironmentalReverb environmentalReverb = (EnvironmentalReverb) c9126ze2.O;
            try {
                environmentalReverb.setEnabled(false);
            } catch (Throwable unused) {
            }
            try {
                environmentalReverb.release();
            } catch (Throwable unused2) {
            }
        }
        this.c = null;
        AudioTrack audioTrack = this.b;
        if (audioTrack != null) {
            try {
                audioTrack.pause();
            } catch (Throwable unused3) {
            }
            try {
                audioTrack.flush();
            } catch (Throwable unused4) {
            }
            try {
                audioTrack.release();
            } catch (Throwable unused5) {
            }
        }
        this.b = null;
    }

    public final void c(int i, int i2, boolean z) {
        int i3 = i2 >= 2 ? 12 : 4;
        int minBufferSize = AudioTrack.getMinBufferSize(i, i3, 2);
        if (minBufferSize < 4096) {
            minBufferSize = 4096;
        }
        AudioTrack build = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i).setChannelMask(i3).build()).setBufferSizeInBytes(minBufferSize * 2).setTransferMode(1).build();
        build.play();
        this.b = build;
        if (z) {
            this.c = JR2.a(build.getAudioSessionId());
        }
    }

    public final void d() {
        this.f++;
        b();
        Thread thread = this.d;
        if (thread != null && thread.isAlive()) {
            thread.interrupt();
        }
        this.d = null;
    }
}
