package defpackage;

import android.media.AudioRecord;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class Q82 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1974Sz0 R;
    public Object S;
    public UG1 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ S82 W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ InterfaceC0959Jf0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q82(S82 s82, InterfaceC0439Ef0 interfaceC0439Ef0, long j, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.W = s82;
        this.X = interfaceC0439Ef0;
        this.Y = j;
        this.Z = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Q82) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        Q82 q82 = new Q82(this.W, this.X, this.Y, this.Z, cs);
        q82.V = obj;
        return q82;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01ce A[Catch: all -> 0x01bc, Exception -> 0x01c0, TryCatch #11 {Exception -> 0x01c0, blocks: (B:12:0x01b9, B:14:0x01ce, B:32:0x01d2), top: B:11:0x01b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01e2 A[Catch: all -> 0x01e5, TRY_LEAVE, TryCatch #3 {all -> 0x01e5, blocks: (B:18:0x01dc, B:20:0x01e2), top: B:17:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01eb A[Catch: all -> 0x01ee, TRY_LEAVE, TryCatch #9 {all -> 0x01ee, blocks: (B:23:0x01e5, B:25:0x01eb), top: B:22:0x01e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01d2 A[Catch: all -> 0x01bc, Exception -> 0x01c0, TRY_LEAVE, TryCatch #11 {Exception -> 0x01c0, blocks: (B:12:0x01b9, B:14:0x01ce, B:32:0x01d2), top: B:11:0x01b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x020a A[Catch: all -> 0x01bc, TryCatch #21 {all -> 0x01bc, blocks: (B:12:0x01b9, B:14:0x01ce, B:32:0x01d2, B:36:0x0206, B:38:0x020a, B:39:0x0221, B:42:0x022b), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0238 A[Catch: all -> 0x023b, TRY_LEAVE, TryCatch #19 {all -> 0x023b, blocks: (B:45:0x0232, B:47:0x0238), top: B:44:0x0232 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0241 A[Catch: all -> 0x0244, TRY_LEAVE, TryCatch #2 {all -> 0x0244, blocks: (B:50:0x023b, B:52:0x0241), top: B:49:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0254 A[Catch: all -> 0x0257, TRY_LEAVE, TryCatch #16 {all -> 0x0257, blocks: (B:65:0x024e, B:67:0x0254), top: B:64:0x024e }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x025d A[Catch: all -> 0x0260, TRY_LEAVE, TryCatch #0 {all -> 0x0260, blocks: (B:70:0x0257, B:72:0x025d), top: B:69:0x0257 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a3 A[Catch: all -> 0x01c6, Exception -> 0x01c8, TRY_LEAVE, TryCatch #23 {Exception -> 0x01c8, all -> 0x01c6, blocks: (B:85:0x019a, B:87:0x01a3), top: B:84:0x019a }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ca  */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v24, types: [Sz0] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v16, types: [UG1] */
    /* JADX WARN: Type inference failed for: r3v17, types: [UG1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [UG1] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [Sz0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [Sz0] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v14, types: [Sz0] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [UG1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        CancellationException cancellationException;
        ?? r4;
        ?? r3;
        AudioRecord audioRecord;
        AudioRecord audioRecord2;
        InterfaceC7329sT interfaceC7329sT;
        ?? r8;
        ?? r2;
        String str;
        F82 f82;
        ?? r32;
        int minBufferSize;
        ML ml;
        InterfaceC7329sT interfaceC7329sT2;
        F82 f822;
        String str2;
        Object x;
        F82 f823;
        String message;
        AudioRecord audioRecord3;
        AudioRecord audioRecord4;
        ?? r33;
        AudioRecord audioRecord5;
        AudioRecord audioRecord6;
        Object obj2;
        Object obj3;
        ?? r42;
        Object obj4 = "EARS open — transcriber ";
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        try {
            if (i == 0) {
                LX2.c(obj);
                interfaceC7329sT = (InterfaceC7329sT) this.V;
                this.W.i = this.X;
                S82 s82 = this.W;
                this.V = interfaceC7329sT;
                this.U = 1;
                s82.getClass();
                Object h = KX2.h(AbstractC7349sY.b, new R82(s82, null), this);
                if (h != enumC7579tT) {
                    h = C0589Fq2.a;
                }
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj3 = (UG1) this.S;
                        r42 = this.R;
                        try {
                            LX2.c(obj);
                            x = obj;
                            str = "EARS failed: ";
                            obj2 = obj3;
                            f823 = r42;
                            try {
                                str2 = (String) x;
                                r33 = obj2;
                                f822 = f823;
                                Object i82 = str2 == null ? J82.a : new I82(str2);
                                f822.g(null);
                                try {
                                    audioRecord6 = (AudioRecord) r33.N;
                                    if (audioRecord6 != null) {
                                        audioRecord6.stop();
                                    }
                                } catch (Throwable unused) {
                                }
                                try {
                                    audioRecord5 = (AudioRecord) r33.N;
                                    if (audioRecord5 != null) {
                                        audioRecord5.release();
                                    }
                                } catch (Throwable unused2) {
                                }
                                this.W.a();
                                return i82;
                            } catch (Exception e) {
                                e = e;
                                r32 = obj2;
                                f82 = f823;
                                if (!(e instanceof CancellationException)) {
                                    File file = W5.a;
                                    W5.c(str + e.getMessage());
                                }
                                message = e.getMessage();
                                if (message == null) {
                                    message = "failed";
                                }
                                K82 k82 = new K82(message);
                                f82.g(null);
                                try {
                                    audioRecord4 = (AudioRecord) r32.N;
                                    if (audioRecord4 != null) {
                                        audioRecord4.stop();
                                    }
                                } catch (Throwable unused3) {
                                }
                                try {
                                    audioRecord3 = (AudioRecord) r32.N;
                                    if (audioRecord3 != null) {
                                        audioRecord3.release();
                                    }
                                } catch (Throwable unused4) {
                                }
                                this.W.a();
                                return k82;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str = "EARS failed: ";
                            r32 = obj3;
                            f82 = r42;
                            if (!(e instanceof CancellationException)) {
                            }
                            message = e.getMessage();
                            if (message == null) {
                            }
                            K82 k822 = new K82(message);
                            f82.g(null);
                            audioRecord4 = (AudioRecord) r32.N;
                            if (audioRecord4 != null) {
                            }
                            audioRecord3 = (AudioRecord) r32.N;
                            if (audioRecord3 != null) {
                            }
                            this.W.a();
                            return k822;
                        } catch (Throwable th) {
                            th = th;
                            cancellationException = null;
                            r3 = obj3;
                            r4 = r42;
                            r4.g(cancellationException);
                            try {
                                audioRecord2 = (AudioRecord) r3.N;
                                if (audioRecord2 != null) {
                                    audioRecord2.stop();
                                }
                            } catch (Throwable unused5) {
                            }
                            try {
                                audioRecord = (AudioRecord) r3.N;
                                if (audioRecord != null) {
                                    audioRecord.release();
                                }
                            } catch (Throwable unused6) {
                            }
                            this.W.a();
                            throw th;
                        }
                    }
                    obj3 = this.T;
                    ?? r5 = (InterfaceC1974Sz0) this.S;
                    ml = (ML) this.R;
                    interfaceC7329sT2 = (InterfaceC7329sT) this.V;
                    try {
                        LX2.c(obj);
                        str = "EARS failed: ";
                        r2 = r5;
                        obj4 = obj3;
                        try {
                            if (((C5004jA0) ml).d0()) {
                                f822 = r2;
                                str2 = null;
                                r33 = obj4;
                                if (str2 == null) {
                                }
                                f822.g(null);
                                audioRecord6 = (AudioRecord) r33.N;
                                if (audioRecord6 != null) {
                                }
                                audioRecord5 = (AudioRecord) r33.N;
                                if (audioRecord5 != null) {
                                }
                                this.W.a();
                                return i82;
                            }
                            this.V = interfaceC7329sT2;
                            this.R = r2;
                            this.S = obj4;
                            this.T = null;
                            this.U = 3;
                            x = ((NL) ml).x(this);
                            if (x == enumC7579tT) {
                                return enumC7579tT;
                            }
                            f823 = r2;
                            obj2 = obj4;
                            str2 = (String) x;
                            r33 = obj2;
                            f822 = f823;
                            if (str2 == null) {
                            }
                            f822.g(null);
                            audioRecord6 = (AudioRecord) r33.N;
                            if (audioRecord6 != null) {
                            }
                            audioRecord5 = (AudioRecord) r33.N;
                            if (audioRecord5 != null) {
                            }
                            this.W.a();
                            return i82;
                        } catch (Exception e3) {
                            e = e3;
                            f82 = r2;
                            r32 = obj4;
                            if (!(e instanceof CancellationException)) {
                            }
                            message = e.getMessage();
                            if (message == null) {
                            }
                            K82 k8222 = new K82(message);
                            f82.g(null);
                            audioRecord4 = (AudioRecord) r32.N;
                            if (audioRecord4 != null) {
                            }
                            audioRecord3 = (AudioRecord) r32.N;
                            if (audioRecord3 != null) {
                            }
                            this.W.a();
                            return k8222;
                        } catch (Throwable th2) {
                            th = th2;
                            enumC7579tT = r2;
                            cancellationException = null;
                            r3 = obj4;
                            r4 = enumC7579tT;
                            r4.g(cancellationException);
                            audioRecord2 = (AudioRecord) r3.N;
                            if (audioRecord2 != null) {
                            }
                            audioRecord = (AudioRecord) r3.N;
                            if (audioRecord != null) {
                            }
                            this.W.a();
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str = "EARS failed: ";
                        f82 = r5;
                        r32 = obj3;
                        if (!(e instanceof CancellationException)) {
                        }
                        message = e.getMessage();
                        if (message == null) {
                        }
                        K82 k82222 = new K82(message);
                        f82.g(null);
                        audioRecord4 = (AudioRecord) r32.N;
                        if (audioRecord4 != null) {
                        }
                        audioRecord3 = (AudioRecord) r32.N;
                        if (audioRecord3 != null) {
                        }
                        this.W.a();
                        return k82222;
                    } catch (Throwable th3) {
                        th = th3;
                        r42 = r5;
                        cancellationException = null;
                        r3 = obj3;
                        r4 = r42;
                        r4.g(cancellationException);
                        audioRecord2 = (AudioRecord) r3.N;
                        if (audioRecord2 != null) {
                        }
                        audioRecord = (AudioRecord) r3.N;
                        if (audioRecord != null) {
                        }
                        this.W.a();
                        throw th;
                    }
                }
                interfaceC7329sT = (InterfaceC7329sT) this.V;
                LX2.c(obj);
            }
            String str3 = this.W.e;
            if (str3 != null) {
                return new K82(str3);
            }
            NL a = AbstractC6717q03.a();
            boolean z = false;
            F82 d = KX2.d(interfaceC7329sT, null, 0, new P82(this.W, this.Z, a, null), 3);
            ?? obj5 = new Object();
            try {
                minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
            } catch (Exception e5) {
                e = e5;
                str = "EARS failed: ";
                r8 = obj5;
                r2 = d;
            } catch (Throwable th4) {
                th = th4;
                r8 = obj5;
                r2 = d;
            }
            try {
                if (minBufferSize <= 0) {
                    K82 k823 = new K82("no recorder");
                    d.g(null);
                    try {
                        AudioRecord audioRecord7 = (AudioRecord) obj5.N;
                        if (audioRecord7 != null) {
                            audioRecord7.stop();
                        }
                    } catch (Throwable unused7) {
                    }
                    try {
                        AudioRecord audioRecord8 = (AudioRecord) obj5.N;
                        if (audioRecord8 != null) {
                            audioRecord8.release();
                        }
                    } catch (Throwable unused8) {
                    }
                    this.W.a();
                    return k823;
                }
                AudioRecord audioRecord9 = new AudioRecord(6, 16000, 16, 2, Math.max(minBufferSize, 8000));
                if (audioRecord9.getState() != 1) {
                    K82 k824 = new K82("recorder would not open");
                    d.g(null);
                    try {
                        AudioRecord audioRecord10 = (AudioRecord) obj5.N;
                        if (audioRecord10 != null) {
                            audioRecord10.stop();
                        }
                    } catch (Throwable unused9) {
                    }
                    try {
                        AudioRecord audioRecord11 = (AudioRecord) obj5.N;
                        if (audioRecord11 != null) {
                            audioRecord11.release();
                        }
                    } catch (Throwable unused10) {
                    }
                    this.W.a();
                    return k824;
                }
                obj5.N = audioRecord9;
                audioRecord9.startRecording();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                InterfaceC8166vo2 interfaceC8166vo2 = this.W.b;
                if (interfaceC8166vo2 != null && interfaceC8166vo2.a()) {
                    z = true;
                }
                File file2 = W5.a;
                String str4 = z ? "ready" : "NOT ready yet";
                W5.c("EARS open — transcriber " + str4 + ", warmed " + (elapsedRealtime - this.W.h) + " ms ago");
                XB xb = new XB(1);
                byte[] bArr = new byte[3200];
                long j = this.Y;
                r8 = obj5;
                str = "EARS failed: ";
                r2 = d;
                try {
                    O82 o82 = new O82(a, audioRecord9, bArr, this.W, xb, elapsedRealtime, null);
                    this.V = interfaceC7329sT;
                    this.R = a;
                    this.S = r2;
                    this.T = r8;
                    this.U = 2;
                    if (AbstractC6067nP2.e(j, o82, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj4 = r8;
                    ml = a;
                    interfaceC7329sT2 = interfaceC7329sT;
                    if (((C5004jA0) ml).d0()) {
                    }
                } catch (Exception e6) {
                    e = e6;
                    f82 = r2;
                    r32 = r8;
                    if (!(e instanceof CancellationException)) {
                    }
                    message = e.getMessage();
                    if (message == null) {
                    }
                    K82 k822222 = new K82(message);
                    f82.g(null);
                    audioRecord4 = (AudioRecord) r32.N;
                    if (audioRecord4 != null) {
                    }
                    audioRecord3 = (AudioRecord) r32.N;
                    if (audioRecord3 != null) {
                    }
                    this.W.a();
                    return k822222;
                } catch (Throwable th5) {
                    th = th5;
                    enumC7579tT = r2;
                    obj4 = r8;
                    cancellationException = null;
                    r3 = obj4;
                    r4 = enumC7579tT;
                    r4.g(cancellationException);
                    audioRecord2 = (AudioRecord) r3.N;
                    if (audioRecord2 != null) {
                    }
                    audioRecord = (AudioRecord) r3.N;
                    if (audioRecord != null) {
                    }
                    this.W.a();
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
                str = "EARS failed: ";
                r32 = obj5;
                f82 = d;
                if (!(e instanceof CancellationException)) {
                }
                message = e.getMessage();
                if (message == null) {
                }
                K82 k8222222 = new K82(message);
                f82.g(null);
                audioRecord4 = (AudioRecord) r32.N;
                if (audioRecord4 != null) {
                }
                audioRecord3 = (AudioRecord) r32.N;
                if (audioRecord3 != null) {
                }
                this.W.a();
                return k8222222;
            } catch (Throwable th6) {
                th = th6;
                cancellationException = null;
                r3 = obj5;
                r4 = d;
                r4.g(cancellationException);
                audioRecord2 = (AudioRecord) r3.N;
                if (audioRecord2 != null) {
                }
                audioRecord = (AudioRecord) r3.N;
                if (audioRecord != null) {
                }
                this.W.a();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
