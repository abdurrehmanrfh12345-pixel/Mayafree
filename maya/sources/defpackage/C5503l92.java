package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* renamed from: l92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5503l92 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public UG1 R;
    public int S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C3495d82 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ InterfaceC0439Ef0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5503l92(C3495d82 c3495d82, int i, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.V = c3495d82;
        this.W = i;
        this.X = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5503l92) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5503l92 c5503l92 = new C5503l92(this.V, this.W, this.X, cs);
        c5503l92.U = obj;
        return c5503l92;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0138, code lost:
    
        if (r14 != null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x013a, code lost:
    
        r14.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0173, code lost:
    
        if (r14 != null) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0163 A[Catch: all -> 0x0166, TRY_LEAVE, TryCatch #1 {all -> 0x0166, blocks: (B:32:0x015d, B:34:0x0163), top: B:31:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016c A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #5 {all -> 0x016f, blocks: (B:37:0x0166, B:39:0x016c), top: B:36:0x0166 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0147 A[Catch: all -> 0x014a, TRY_LEAVE, TryCatch #2 {all -> 0x014a, blocks: (B:47:0x0141, B:49:0x0147), top: B:46:0x0141 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0150 A[Catch: all -> 0x0153, TRY_LEAVE, TryCatch #7 {all -> 0x0153, blocks: (B:52:0x014a, B:54:0x0150), top: B:51:0x014a }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0159 A[Catch: all -> 0x015c, TRY_LEAVE, TryCatch #16 {all -> 0x015c, blocks: (B:57:0x0153, B:59:0x0159), top: B:56:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0, types: [d82] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, UG1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        UG1 ug1;
        AudioTrack audioTrack;
        AudioTrack audioTrack2;
        AudioTrack audioTrack3;
        AudioTrack audioTrack4;
        AudioTrack audioTrack5;
        AudioTrack audioTrack6;
        ?? r0 = this.V;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.U;
                ?? obj2 = new Object();
                try {
                    try {
                        int i2 = r0.b;
                        int i3 = r0.b;
                        byte[] bArr = r0.a;
                        int minBufferSize = AudioTrack.getMinBufferSize(i2, 4, 2);
                        int i4 = i3 / 2;
                        if (minBufferSize < i4) {
                            minBufferSize = i4;
                        }
                        AudioTrack.Builder audioFormat = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(this.W).setContentType(1).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i3).setChannelMask(4).build());
                        int length = bArr.length;
                        int i5 = minBufferSize * 4;
                        if (length > i5) {
                            length = i5;
                        }
                        AudioTrack build = audioFormat.setBufferSizeInBytes(Math.max(minBufferSize, length)).setTransferMode(1).build();
                        obj2.N = build;
                        build.play();
                        int i6 = 0;
                        while (i6 < bArr.length && AbstractC3599dY2.g(this.O)) {
                            try {
                                InterfaceC0439Ef0 interfaceC0439Ef0 = this.X;
                                if (interfaceC0439Ef0 != null && ((Boolean) interfaceC0439Ef0.a()).booleanValue()) {
                                    W5.c("TTS playback cut - a live session took the speaker");
                                    try {
                                        build.pause();
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        build.flush();
                                    } catch (Throwable unused2) {
                                    }
                                    Boolean bool = Boolean.TRUE;
                                    try {
                                        AudioTrack audioTrack7 = (AudioTrack) obj2.N;
                                        if (audioTrack7 != null) {
                                            audioTrack7.pause();
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                    try {
                                        AudioTrack audioTrack8 = (AudioTrack) obj2.N;
                                        if (audioTrack8 != null) {
                                            audioTrack8.flush();
                                        }
                                    } catch (Throwable unused4) {
                                    }
                                    try {
                                        AudioTrack audioTrack9 = (AudioTrack) obj2.N;
                                        if (audioTrack9 != null) {
                                            audioTrack9.release();
                                        }
                                    } catch (Throwable unused5) {
                                    }
                                    return bool;
                                }
                                int write = build.write(bArr, i6, Math.min(4096, bArr.length - i6));
                                if (write <= 0) {
                                    break;
                                }
                                i6 += write;
                            } catch (Exception unused6) {
                                ug1 = obj2;
                                r0 = 1;
                                audioTrack6 = (AudioTrack) ug1.N;
                                if (audioTrack6 != null) {
                                    audioTrack6.pause();
                                }
                                audioTrack5 = (AudioTrack) ug1.N;
                                if (audioTrack5 != null) {
                                    audioTrack5.flush();
                                }
                                audioTrack4 = (AudioTrack) ug1.N;
                                r0 = r0;
                            }
                        }
                        long f = (BU2.f((bArr.length / 2) - build.getPlaybackHeadPosition(), 0L) * 1000) / i3;
                        build.stop();
                        long min = Math.min(f + 120, 30000L);
                        this.U = interfaceC7329sT;
                        this.R = obj2;
                        this.S = 1;
                        this.T = 1;
                        if (AbstractC4040fJ2.d(min, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ug1 = obj2;
                        r0 = 1;
                    } catch (Exception unused7) {
                        ug1 = obj2;
                        r0 = 0;
                    }
                } catch (Throwable th) {
                    th = th;
                    ug1 = obj2;
                    audioTrack3 = (AudioTrack) ug1.N;
                    if (audioTrack3 != null) {
                        audioTrack3.pause();
                    }
                    audioTrack2 = (AudioTrack) ug1.N;
                    if (audioTrack2 != null) {
                        audioTrack2.flush();
                    }
                    audioTrack = (AudioTrack) ug1.N;
                    if (audioTrack != null) {
                        throw th;
                    }
                    audioTrack.release();
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0 = this.S;
                ug1 = this.R;
                try {
                    LX2.c(obj);
                    r0 = r0;
                } catch (Exception unused8) {
                    try {
                        audioTrack6 = (AudioTrack) ug1.N;
                        if (audioTrack6 != null) {
                        }
                    } catch (Throwable unused9) {
                    }
                    try {
                        audioTrack5 = (AudioTrack) ug1.N;
                        if (audioTrack5 != null) {
                        }
                    } catch (Throwable unused10) {
                    }
                    audioTrack4 = (AudioTrack) ug1.N;
                    r0 = r0;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        audioTrack3 = (AudioTrack) ug1.N;
                        if (audioTrack3 != null) {
                        }
                    } catch (Throwable unused11) {
                    }
                    try {
                        audioTrack2 = (AudioTrack) ug1.N;
                        if (audioTrack2 != null) {
                        }
                    } catch (Throwable unused12) {
                    }
                    try {
                        audioTrack = (AudioTrack) ug1.N;
                        if (audioTrack != null) {
                        }
                    } catch (Throwable unused13) {
                        throw th;
                    }
                }
            }
            try {
                AudioTrack audioTrack10 = (AudioTrack) ug1.N;
                if (audioTrack10 != null) {
                    audioTrack10.pause();
                }
            } catch (Throwable unused14) {
            }
            try {
                AudioTrack audioTrack11 = (AudioTrack) ug1.N;
                if (audioTrack11 != null) {
                    audioTrack11.flush();
                }
            } catch (Throwable unused15) {
            }
            audioTrack4 = (AudioTrack) ug1.N;
            r0 = r0;
        } catch (Throwable unused16) {
        }
        return Boolean.valueOf(r0 != 0);
    }
}
