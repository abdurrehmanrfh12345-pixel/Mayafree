package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* renamed from: Ny2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1452Ny2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C2176Ux2 R;
    public ByteArrayOutputStream S;
    public long T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C2076Ty2 W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1452Ny2(C2076Ty2 c2076Ty2, String str, CS cs) {
        super(2, cs);
        this.W = c2076Ty2;
        this.X = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1452Ny2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1452Ny2 c1452Ny2 = new C1452Ny2(this.W, this.X, cs);
        c1452Ny2.V = obj;
        return c1452Ny2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02d1 A[Catch: all -> 0x0232, Exception -> 0x02a3, TryCatch #12 {all -> 0x0232, blocks: (B:72:0x01ec, B:75:0x0204, B:79:0x0217, B:169:0x021f, B:85:0x0248, B:87:0x024e, B:151:0x0254, B:89:0x0269, B:92:0x027c, B:95:0x0282, B:97:0x028f, B:98:0x02cb, B:100:0x02d1, B:102:0x02d7, B:104:0x02db, B:106:0x02ee, B:110:0x02f8, B:111:0x02fb, B:114:0x0306, B:120:0x0316, B:122:0x031c, B:124:0x0322, B:126:0x0328, B:132:0x02a6, B:137:0x0637), top: B:71:0x01ec }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x06ee  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C3452cy2 c3452cy2;
        Object obj2;
        C2176Ux2 c2176Ux2;
        Object rk1;
        ByteArrayOutputStream byteArrayOutputStream;
        Object c;
        C2176Ux2 c2176Ux22;
        long j;
        int i;
        int i2;
        Object rk12;
        Object rk13;
        long j2;
        C2176Ux2 c2176Ux23;
        EnumC2072Tx2 enumC2072Tx2;
        EnumC2072Tx2 enumC2072Tx22;
        UP2 up2;
        C3452cy2 c3452cy22;
        UP2 c7661tn1;
        MediaCodec.BufferInfo bufferInfo;
        double d;
        ArrayList arrayList;
        C0140Bi1 c0140Bi1;
        long j3;
        int dequeueOutputBuffer;
        ByteBuffer byteBuffer;
        boolean z;
        int i3;
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i4 = this.U;
        EnumC2072Tx2 enumC2072Tx23 = EnumC2072Tx2.ENCODER_UNAVAILABLE;
        if (i4 == 0) {
            LX2.c(obj);
            c3452cy2 = FS2.b;
            EnumC2072Tx2 enumC2072Tx24 = EnumC2072Tx2.NO_VOICE;
            if (c3452cy2 == null) {
                return new C0413Dy2(enumC2072Tx24);
            }
            Set set = AbstractC2280Vx2.a;
            String str2 = c3452cy2.b;
            Set keySet = c3452cy2.d.keySet();
            Set set2 = AbstractC2280Vx2.a;
            if (set2.contains(str2) && keySet.contains(str2)) {
                c2176Ux2 = new C2176Ux2(str2, 1);
            } else if (keySet.contains("gemini_tts")) {
                c2176Ux2 = new C2176Ux2("gemini_tts", str2.equals("live") ? 2 : 3);
            } else {
                Iterator it = keySet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (set2.contains((String) obj2)) {
                        break;
                    }
                }
                String str3 = (String) obj2;
                c2176Ux2 = str3 == null ? null : new C2176Ux2(str3, 3);
            }
            if (c2176Ux2 == null) {
                return new C0413Dy2(enumC2072Tx24);
            }
            if (!WP2.b()) {
                return new C0413Dy2(enumC2072Tx23);
            }
            try {
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) c3452cy2.d.get(c2176Ux2.a);
                rk1 = interfaceC0439Ef0 != null ? (InterfaceC7206ry2) interfaceC0439Ef0.a() : null;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            InterfaceC7206ry2 interfaceC7206ry2 = (InterfaceC7206ry2) rk1;
            if (interfaceC7206ry2 == null) {
                return new C0413Dy2(enumC2072Tx24);
            }
            byteArrayOutputStream = new ByteArrayOutputStream();
            ArrayList arrayList2 = new ArrayList();
            long currentTimeMillis = System.currentTimeMillis();
            C1348My2 c1348My2 = new C1348My2(this.X, interfaceC7206ry2, arrayList2, byteArrayOutputStream, null);
            this.V = c3452cy2;
            this.R = c2176Ux2;
            this.S = byteArrayOutputStream;
            this.T = currentTimeMillis;
            this.U = 1;
            c = AbstractC5815mP0.c(c1348My2, this);
            if (c == enumC7579tT) {
                return enumC7579tT;
            }
            c2176Ux22 = c2176Ux2;
            j = currentTimeMillis;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.T;
            byteArrayOutputStream = this.S;
            c2176Ux22 = this.R;
            c3452cy2 = (C3452cy2) this.V;
            LX2.c(obj);
            c = obj;
        }
        C1548Ow2 c1548Ow2 = (C1548Ow2) c;
        long currentTimeMillis2 = System.currentTimeMillis() - j;
        EnumC2072Tx2 enumC2072Tx25 = EnumC2072Tx2.RENDER_FAILED;
        if (c1548Ow2 != null || byteArrayOutputStream.size() < 16000) {
            File file = W5.a;
            StringBuilder o = AbstractC8195vw.o("VOICENOTE render failed voice=", c2176Ux22.a, " kind=", (c1548Ow2 == null || (i2 = c1548Ow2.a) == 0) ? "short" : AbstractC2628Zg2.r(i2).toLowerCase(Locale.ROOT), " ms=");
            o.append(currentTimeMillis2);
            W5.c(o.toString());
            String lowerCase = (c1548Ow2 == null || (i = c1548Ow2.a) == 0) ? null : AbstractC2628Zg2.r(i).toLowerCase(Locale.ROOT);
            if (lowerCase == null) {
                lowerCase = "";
            }
            return new C0413Dy2(enumC2072Tx25, lowerCase);
        }
        File file2 = new File(this.W.a.getCacheDir(), "voicenote");
        file2.mkdirs();
        this.W.getClass();
        long currentTimeMillis3 = System.currentTimeMillis();
        File[] listFiles = file2.listFiles();
        if (listFiles != null) {
            for (File file3 : listFiles) {
                if (currentTimeMillis3 - file3.lastModified() > 660000) {
                    file3.delete();
                }
            }
        }
        File file4 = new File(file2, AbstractC1815Rl1.f(System.currentTimeMillis(), "voice-note-", ".opus"));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        boolean b = WP2.b();
        UP2 up22 = C8161vn1.d;
        if (b) {
            if (byteArray.length < 2) {
                c7661tn1 = new C7661tn1("empty");
                j2 = currentTimeMillis2;
                c2176Ux23 = c2176Ux22;
                enumC2072Tx2 = enumC2072Tx23;
                enumC2072Tx22 = enumC2072Tx25;
            } else {
                MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/opus", 24000, 1);
                createAudioFormat.setInteger("bitrate", 32000);
                createAudioFormat.setInteger("max-input-size", 65536);
                try {
                    rk12 = new MediaCodecList(0).findEncoderForFormat(createAudioFormat);
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                if (rk12 instanceof RK1) {
                    rk12 = null;
                }
                String str4 = (String) rk12;
                if (str4 != null) {
                    try {
                        rk13 = MediaCodec.createByCodecName(str4);
                    } catch (Throwable th3) {
                        rk13 = new RK1(th3);
                    }
                    if (SK1.a(rk13) == null) {
                        MediaCodec mediaCodec = (MediaCodec) rk13;
                        ArrayList arrayList3 = new ArrayList();
                        try {
                            try {
                                mediaCodec.configure(createAudioFormat, (Surface) null, (MediaCrypto) null, 1);
                                mediaCodec.start();
                                bufferInfo = new MediaCodec.BufferInfo();
                                c2176Ux23 = c2176Ux22;
                                d = 48000 / 1000000.0d;
                            } catch (Exception e) {
                                e = e;
                                j2 = currentTimeMillis2;
                                c2176Ux23 = c2176Ux22;
                            }
                            try {
                                long currentTimeMillis4 = System.currentTimeMillis() + 20000;
                                enumC2072Tx22 = enumC2072Tx25;
                                int i5 = 0;
                                boolean z2 = false;
                                boolean z3 = false;
                                Integer num = null;
                                while (!z2) {
                                    try {
                                        if (System.currentTimeMillis() > currentTimeMillis4) {
                                            c7661tn1 = new C7661tn1("deadline");
                                            try {
                                                mediaCodec.stop();
                                            } catch (Throwable unused) {
                                            }
                                            try {
                                                mediaCodec.release();
                                            } catch (Throwable unused2) {
                                            }
                                            j2 = currentTimeMillis2;
                                            enumC2072Tx2 = enumC2072Tx23;
                                        } else {
                                            up2 = up22;
                                            if (z3) {
                                                j2 = currentTimeMillis2;
                                                enumC2072Tx2 = enumC2072Tx23;
                                            } else {
                                                enumC2072Tx2 = enumC2072Tx23;
                                                try {
                                                    int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L);
                                                    if (dequeueInputBuffer >= 0) {
                                                        ByteBuffer inputBuffer = mediaCodec.getInputBuffer(dequeueInputBuffer);
                                                        if (inputBuffer == null) {
                                                            c7661tn1 = new C7661tn1("input");
                                                            try {
                                                                mediaCodec.stop();
                                                            } catch (Throwable unused3) {
                                                            }
                                                            try {
                                                                mediaCodec.release();
                                                            } catch (Throwable unused4) {
                                                            }
                                                            j2 = currentTimeMillis2;
                                                            c3452cy22 = c3452cy2;
                                                            break;
                                                        }
                                                        inputBuffer.clear();
                                                        c3452cy22 = c3452cy2;
                                                        try {
                                                            j2 = currentTimeMillis2;
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            j2 = currentTimeMillis2;
                                                        }
                                                        try {
                                                            int min = Math.min(inputBuffer.capacity() - (inputBuffer.capacity() % 2), Math.min(byteArray.length - i5, 3840));
                                                            long j4 = (long) (i5 / d);
                                                            if (min <= 0) {
                                                                mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, j4, 4);
                                                                j3 = 10000;
                                                                z3 = true;
                                                                dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j3);
                                                                if (dequeueOutputBuffer >= 0) {
                                                                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(dequeueOutputBuffer);
                                                                    if (outputBuffer != null && (i3 = bufferInfo.size) > 0) {
                                                                        byte[] bArr = new byte[i3];
                                                                        outputBuffer.position(bufferInfo.offset);
                                                                        outputBuffer.get(bArr, 0, bufferInfo.size);
                                                                        if ((bufferInfo.flags & 2) != 0) {
                                                                            Integer d2 = AbstractC0452Ei1.d(bArr);
                                                                            if (d2 != null) {
                                                                                num = d2;
                                                                            }
                                                                        } else {
                                                                            arrayList3.add(bArr);
                                                                        }
                                                                    }
                                                                    if ((bufferInfo.flags & 4) != 0) {
                                                                        z = false;
                                                                        z2 = true;
                                                                    } else {
                                                                        z = false;
                                                                    }
                                                                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, z);
                                                                } else if (dequeueOutputBuffer == -2) {
                                                                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                                                                    if (num == null && outputFormat.containsKey("csd-0") && (byteBuffer = outputFormat.getByteBuffer("csd-0")) != null) {
                                                                        byte[] bArr2 = new byte[byteBuffer.remaining()];
                                                                        byteBuffer.duplicate().get(bArr2);
                                                                        num = AbstractC0452Ei1.d(bArr2);
                                                                    }
                                                                }
                                                                up22 = up2;
                                                                enumC2072Tx23 = enumC2072Tx2;
                                                                c3452cy2 = c3452cy22;
                                                                currentTimeMillis2 = j2;
                                                            } else {
                                                                inputBuffer.put(byteArray, i5, min);
                                                                i5 += min;
                                                                mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, min, j4, 0);
                                                                j3 = 10000;
                                                                dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j3);
                                                                if (dequeueOutputBuffer >= 0) {
                                                                }
                                                                up22 = up2;
                                                                enumC2072Tx23 = enumC2072Tx2;
                                                                c3452cy2 = c3452cy22;
                                                                currentTimeMillis2 = j2;
                                                            }
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            UP2 c7661tn12 = new C7661tn1(e.getClass().getSimpleName());
                                                            try {
                                                                mediaCodec.stop();
                                                            } catch (Throwable unused5) {
                                                            }
                                                            try {
                                                                mediaCodec.release();
                                                            } catch (Throwable unused6) {
                                                            }
                                                            c7661tn1 = c7661tn12;
                                                            if (!(c7661tn1 instanceof C7911un1)) {
                                                            }
                                                        }
                                                    } else {
                                                        j2 = currentTimeMillis2;
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    j2 = currentTimeMillis2;
                                                    c3452cy22 = c3452cy2;
                                                    UP2 c7661tn122 = new C7661tn1(e.getClass().getSimpleName());
                                                    mediaCodec.stop();
                                                    mediaCodec.release();
                                                    c7661tn1 = c7661tn122;
                                                    if (!(c7661tn1 instanceof C7911un1)) {
                                                    }
                                                }
                                            }
                                            c3452cy22 = c3452cy2;
                                            j3 = 10000;
                                            dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j3);
                                            if (dequeueOutputBuffer >= 0) {
                                            }
                                            up22 = up2;
                                            enumC2072Tx23 = enumC2072Tx2;
                                            c3452cy2 = c3452cy22;
                                            currentTimeMillis2 = j2;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        j2 = currentTimeMillis2;
                                        enumC2072Tx2 = enumC2072Tx23;
                                        up2 = up22;
                                        c3452cy22 = c3452cy2;
                                        UP2 c7661tn1222 = new C7661tn1(e.getClass().getSimpleName());
                                        mediaCodec.stop();
                                        mediaCodec.release();
                                        c7661tn1 = c7661tn1222;
                                        if (!(c7661tn1 instanceof C7911un1)) {
                                        }
                                    }
                                }
                                j2 = currentTimeMillis2;
                                enumC2072Tx2 = enumC2072Tx23;
                                up2 = up22;
                                c3452cy22 = c3452cy2;
                                try {
                                    mediaCodec.stop();
                                } catch (Throwable unused7) {
                                }
                                try {
                                    mediaCodec.release();
                                } catch (Throwable unused8) {
                                }
                                if (arrayList3.isEmpty()) {
                                    c7661tn1 = new C7661tn1("no_packets");
                                } else {
                                    File parentFile = file4.getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                    }
                                    int nanoTime = (int) (System.nanoTime() & 2147483647L);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                        try {
                                            C0348Di1 c0348Di1 = new C0348Di1(fileOutputStream, nanoTime, num != null ? num.intValue() : 312);
                                            Iterator it2 = arrayList3.iterator();
                                            int i6 = 0;
                                            while (it2.hasNext()) {
                                                if (!c0348Di1.a((byte[]) it2.next())) {
                                                    i6++;
                                                }
                                            }
                                            ArrayList arrayList4 = c0348Di1.d;
                                            arrayList4.isEmpty();
                                            c0348Di1.b(4, c0348Di1.g, SK.q0(arrayList4));
                                            arrayList4.clear();
                                            c0348Di1.e = 0;
                                            c0348Di1.f = 0;
                                            c0348Di1.a.flush();
                                            if (i6 > 0) {
                                                File file5 = W5.a;
                                                W5.c("VOICENOTE encode refused_packets=" + i6);
                                            }
                                            ArrayList arrayList5 = null;
                                            PZ2.s(fileOutputStream, null);
                                            int[] iArr = AbstractC0452Ei1.a;
                                            byte[] i7 = AbstractC1250Ma0.i(file4);
                                            ArrayList arrayList6 = new ArrayList();
                                            int i8 = 0;
                                            while (i8 < i7.length) {
                                                if (i7.length - i8 >= 27) {
                                                    if (i7[i8] != 79 || i7[i8 + 1] != 103 || i7[i8 + 2] != 103 || i7[i8 + 3] != 83) {
                                                        arrayList = null;
                                                        break;
                                                    }
                                                    int i9 = i7[i8 + 26] & 255;
                                                    if (i7.length - i8 >= i9 + 27) {
                                                        int[] iArr2 = new int[i9];
                                                        for (int i10 = 0; i10 < i9; i10++) {
                                                            iArr2[i10] = i7[i8 + 27 + i10] & 255;
                                                        }
                                                        int i11 = 0;
                                                        for (int i12 = 0; i12 < i9; i12++) {
                                                            i11 += iArr2[i12];
                                                        }
                                                        int i13 = i8 + 27 + i9;
                                                        int i14 = i11 + i13;
                                                        if (i14 <= i7.length) {
                                                            byte[] m = AbstractC6140ni.m(i7, i8, i14);
                                                            long b2 = AbstractC0452Ei1.b(22, m);
                                                            for (int i15 = 22; i15 < 26; i15++) {
                                                                m[i15] = 0;
                                                            }
                                                            int a = AbstractC0452Ei1.a(m);
                                                            int i16 = i13;
                                                            boolean z4 = (((long) a) & 4294967295L) == b2;
                                                            ArrayList arrayList7 = new ArrayList();
                                                            int i17 = i16;
                                                            for (int i18 = 0; i18 < i9; i18++) {
                                                                int i19 = iArr2[i18];
                                                                i17 += i19;
                                                                if (i19 < 255) {
                                                                    arrayList7.add(AbstractC6140ni.m(i7, i16, i17));
                                                                    i16 = i17;
                                                                }
                                                            }
                                                            int i20 = i7[i8 + 5] & 255;
                                                            int i21 = i8 + 6;
                                                            int i22 = 0;
                                                            long j5 = 0;
                                                            for (int i23 = 8; i22 < i23; i23 = 8) {
                                                                j5 |= (i7[i21 + i22] & 255) << (i22 * 8);
                                                                i22++;
                                                            }
                                                            arrayList6.add(new C0244Ci1(i20, j5, (int) AbstractC0452Ei1.b(i8 + 14, i7), (int) AbstractC0452Ei1.b(i8 + 18, i7), arrayList7, z4));
                                                            i8 = i14;
                                                            arrayList5 = null;
                                                        }
                                                    }
                                                }
                                                arrayList = arrayList5;
                                            }
                                            arrayList = arrayList6;
                                            if (arrayList == null) {
                                                c0140Bi1 = new C0140Bi1("not_ogg");
                                            } else if (arrayList.size() < 3) {
                                                c0140Bi1 = new C0140Bi1("no_audio");
                                            } else {
                                                if (!arrayList.isEmpty()) {
                                                    Iterator it3 = arrayList.iterator();
                                                    while (it3.hasNext()) {
                                                        if (!((C0244Ci1) it3.next()).f) {
                                                            c0140Bi1 = new C0140Bi1("crc");
                                                            break;
                                                        }
                                                    }
                                                }
                                                byte[] bArr3 = (byte[]) SK.M(((C0244Ci1) arrayList.get(0)).e);
                                                if (bArr3 == null) {
                                                    c0140Bi1 = new C0140Bi1("no_head");
                                                } else if ((((C0244Ci1) arrayList.get(0)).a & 2) == 0) {
                                                    c0140Bi1 = new C0140Bi1("no_bos");
                                                } else {
                                                    if (bArr3.length >= 19) {
                                                        Charset charset = GC.b;
                                                        if (new String(bArr3, 0, 8, charset).equals("OpusHead")) {
                                                            if (bArr3[9] != 1) {
                                                                c0140Bi1 = new C0140Bi1("not_mono");
                                                            } else {
                                                                byte[] bArr4 = (byte[]) SK.M(((C0244Ci1) arrayList.get(1)).e);
                                                                if (bArr4 == null || bArr4.length < 8 || !new String(bArr4, 0, 8, charset).equals("OpusTags")) {
                                                                    c0140Bi1 = new C0140Bi1("no_opustags");
                                                                } else if ((((C0244Ci1) SK.S(arrayList)).a & 4) == 0) {
                                                                    c0140Bi1 = new C0140Bi1("no_eos");
                                                                } else {
                                                                    long f = (BU2.f(((C0244Ci1) SK.S(arrayList)).b - (((bArr3[11] & 255) << 8) | (bArr3[10] & 255)), 0L) * 1000) / 48000;
                                                                    c0140Bi1 = f <= 0 ? new C0140Bi1("empty") : new C0140Bi1(f, "ok", true);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    c0140Bi1 = new C0140Bi1("no_opushead");
                                                }
                                            }
                                            if (c0140Bi1.a) {
                                                c7661tn1 = new C7911un1(file4, c0140Bi1.c, arrayList3.size());
                                            } else {
                                                file4.delete();
                                                c7661tn1 = new C7661tn1("check_" + c0140Bi1.b);
                                            }
                                        } finally {
                                        }
                                    } catch (Exception unused9) {
                                        file4.delete();
                                        c7661tn1 = new C7661tn1("write");
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                j2 = currentTimeMillis2;
                                enumC2072Tx2 = enumC2072Tx23;
                                enumC2072Tx22 = enumC2072Tx25;
                                up2 = up22;
                                c3452cy22 = c3452cy2;
                                UP2 c7661tn12222 = new C7661tn1(e.getClass().getSimpleName());
                                mediaCodec.stop();
                                mediaCodec.release();
                                c7661tn1 = c7661tn12222;
                                if (!(c7661tn1 instanceof C7911un1)) {
                                }
                            }
                        } catch (Throwable th4) {
                            try {
                                mediaCodec.stop();
                            } catch (Throwable unused10) {
                            }
                            try {
                                mediaCodec.release();
                                throw th4;
                            } catch (Throwable unused11) {
                                throw th4;
                            }
                        }
                    } else {
                        j2 = currentTimeMillis2;
                        c2176Ux23 = c2176Ux22;
                        enumC2072Tx2 = enumC2072Tx23;
                        enumC2072Tx22 = enumC2072Tx25;
                        up2 = up22;
                        c3452cy22 = c3452cy2;
                        c7661tn1 = new C7661tn1("create");
                    }
                    if (!(c7661tn1 instanceof C7911un1)) {
                        if (c7661tn1.equals(up2)) {
                            return new C0413Dy2(enumC2072Tx2);
                        }
                        if (!(c7661tn1 instanceof C7661tn1)) {
                            throw new RuntimeException();
                        }
                        File file6 = W5.a;
                        W5.c("VOICENOTE encode failed why=" + ((C7661tn1) c7661tn1).d);
                        return new C0413Dy2(enumC2072Tx22, "encode");
                    }
                    File file7 = W5.a;
                    C2176Ux2 c2176Ux24 = c2176Ux23;
                    String str5 = c2176Ux24.a;
                    C7911un1 c7911un1 = (C7911un1) c7661tn1;
                    long j6 = c7911un1.e;
                    int i24 = c7911un1.f;
                    long length = file4.length() / 1024;
                    StringBuilder n = AbstractC8195vw.n("VOICENOTE made voice=", str5, " render_ms=", j2);
                    YK1.f(n, " dur_ms=", j6, " packets=");
                    n.append(i24);
                    n.append(" kb=");
                    n.append(length);
                    W5.c(n.toString());
                    File file8 = c7911un1.d;
                    long j7 = c7911un1.e;
                    String str6 = c2176Ux24.a;
                    int i25 = c2176Ux24.b;
                    Set set3 = AbstractC2280Vx2.a;
                    String str7 = c3452cy22.c;
                    int C = AbstractC8195vw.C(i25);
                    if (C == 0) {
                        str = TX2.b(c2176Ux24.a, "ultra") ? "meri abhi wali Ultra awaaz me" : "meri abhi wali awaaz me";
                    } else if (C == 1) {
                        str = AbstractC1815Rl1.g("Gemini TTS ki '", str7, "' awaaz me — meri Live awaaz ka hi naam hai, par file wali awaaz bilkul same nahi, thodi alag lag sakti hai");
                    } else {
                        if (C != 2) {
                            throw new RuntimeException();
                        }
                        str = AbstractC1815Rl1.g("Gemini TTS ki '", str7, "' awaaz me (meri abhi wali awaaz se file nahi ban sakti)");
                    }
                    return new C0309Cy2(new C0725Gy2(file8, j7, str6, i25, str));
                }
            }
            up2 = up22;
            c3452cy22 = c3452cy2;
            if (!(c7661tn1 instanceof C7911un1)) {
            }
        }
        j2 = currentTimeMillis2;
        c2176Ux23 = c2176Ux22;
        enumC2072Tx2 = enumC2072Tx23;
        enumC2072Tx22 = enumC2072Tx25;
        c7661tn1 = up22;
        up2 = c7661tn1;
        c3452cy22 = c3452cy2;
        if (!(c7661tn1 instanceof C7911un1)) {
        }
    }
}
